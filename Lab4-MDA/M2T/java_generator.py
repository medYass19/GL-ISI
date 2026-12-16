
import json
import os


class JavaGenerator:

    def __init__(self, input_file, output_dir):
        self.input_file = input_file
        self.output_dir = output_dir

    def load_psm(self):
        """Load the PSM model from JSON."""
        with open(self.input_file, "r", encoding="utf-8") as file:
            return json.load(file)

    def get_associations(self, model, class_name):
        """Get associations where the current class is the source."""
        result = []

        for association in model.get("associations", []):
            if association["source"] == class_name:
                result.append({
                    "name": association["name"],
                    "type": association["javaType"]
                })

        return result

    def get_imports(self, attributes):
        """Determine the required Java imports."""
        imports = set()

        for attribute in attributes:
            java_type = attribute["type"]

            if java_type == "LocalDate":
                imports.add("java.time.LocalDate")

            if java_type.startswith("List<"):
                imports.add("java.util.List")
                imports.add("java.util.ArrayList")

        return sorted(imports)

    def generate_class(self, model, class_data):
        """Generate the Java source code for one class."""

        class_name = class_data["name"]

        # Get normal attributes
        attributes = []

        for attribute in class_data.get("attributes", []):
            attributes.append({
                "name": attribute["name"],
                "type": attribute["type"]
            })

        # Add association attributes
        associations = self.get_associations(model, class_name)
        attributes.extend(associations)

        # Generate imports
        imports = self.get_imports(attributes)

        lines = []

        # Imports
        for java_import in imports:
            lines.append(f"import {java_import};")

        if imports:
            lines.append("")

        # Class declaration
        lines.append(f"public class {class_name} {{")
        lines.append("")

        # Attributes
        for attribute in attributes:
            lines.append(
                f"    private {attribute['type']} {attribute['name']};"
            )

        lines.append("")

        # No-argument constructor
        lines.append(f"    public {class_name}() {{")

        for attribute in attributes:
            if attribute["type"].startswith("List<"):
                lines.append(
                    f"        this.{attribute['name']} = new ArrayList<>();"
                )

        lines.append("    }")
        lines.append("")

        # Getters and setters
        for attribute in attributes:

            name = attribute["name"]
            java_type = attribute["type"]

            method_suffix = name[0].upper() + name[1:]

            # Getter
            lines.append(
                f"    public {java_type} get{method_suffix}() {{"
            )
            lines.append(f"        return this.{name};")
            lines.append("    }")
            lines.append("")

            # Setter
            lines.append(
                f"    public void set{method_suffix}({java_type} {name}) {{"
            )
            lines.append(f"        this.{name} = {name};")
            lines.append("    }")
            lines.append("")

        lines.append("}")

        return "\n".join(lines)

    def generate(self):
        """Generate all Java files from the PSM model."""

        model = self.load_psm()

        os.makedirs(self.output_dir, exist_ok=True)

        for class_data in model.get("classes", []):

            class_name = class_data["name"]

            java_code = self.generate_class(model, class_data)

            output_file = os.path.join(
                self.output_dir,
                f"{class_name}.java"
            )

            with open(output_file, "w", encoding="utf-8") as file:
                file.write(java_code)

            print(f"Generated: {output_file}")





class SpringBootGenerator:

    def __init__(self, input_file, output_dir):
        self.input_file = input_file
        self.output_dir = output_dir

    def load_psm(self):
        """Load the PSM model from JSON."""
        with open(self.input_file, "r", encoding="utf-8") as file:
            return json.load(file)

    def get_associations(self, model, class_name):
        """Get associations where the current class is the source."""
        result = []

        for association in model.get("associations", []):

            if association["source"] == class_name:

                result.append({
                    "name": association["name"],
                    "type": association["javaType"],
                    "target": association.get("target")
                })

        return result

    def get_imports(self, attributes):
        """Determine the required Java and Spring Boot imports."""

        imports = {
            "jakarta.persistence.Entity",
            "jakarta.persistence.Table",
            "jakarta.persistence.Id",
            "jakarta.persistence.GeneratedValue",
            "jakarta.persistence.GenerationType"
        }

        for attribute in attributes:

            java_type = attribute["type"]

            if java_type == "LocalDate":
                imports.add("java.time.LocalDate")

            if java_type.startswith("List<"):
                imports.add("java.util.List")
                imports.add("java.util.ArrayList")
                imports.add("jakarta.persistence.OneToMany")

            elif attribute.get("target"):
                imports.add("jakarta.persistence.ManyToOne")

        return sorted(imports)

    def generate_class(self, model, class_data):
        """Generate a Spring Boot JPA Entity."""

        class_name = class_data["name"]

        # Get normal attributes
        attributes = []

        for attribute in class_data.get("attributes", []):

            attributes.append({
                "name": attribute["name"],
                "type": attribute["type"],
                "is_id": attribute["name"].lower() == "id"
            })

        # Get association attributes
        associations = self.get_associations(model, class_name)

        for association in associations:

            attributes.append({
                "name": association["name"],
                "type": association["type"],
                "target": association["target"],
                "is_id": False
            })

        # Generate imports
        imports = self.get_imports(attributes)

        lines = []

        # Imports
        for java_import in imports:
            lines.append(f"import {java_import};")

        lines.append("")

        # Entity declaration
        lines.append("@Entity")
        lines.append(f'@Table(name = "{class_name.lower()}")')
        lines.append(f"public class {class_name} {{")
        lines.append("")

        # Attributes
        for attribute in attributes:

            name = attribute["name"]
            java_type = attribute["type"]

            if attribute.get("is_id"):

                lines.append("    @Id")
                lines.append(
                    "    @GeneratedValue(strategy = GenerationType.IDENTITY)"
                )

            elif attribute.get("target"):

                if java_type.startswith("List<"):
                    lines.append("    @OneToMany")
                else:
                    lines.append("    @ManyToOne")

            lines.append(
                f"    private {java_type} {name};"
            )
            lines.append("")

        # No-argument constructor
        lines.append(f"    public {class_name}() {{")

        for attribute in attributes:

            if attribute["type"].startswith("List<"):

                lines.append(
                    f"        this.{attribute['name']} = new ArrayList<>();"
                )

        lines.append("    }")
        lines.append("")

        # Getters and setters
        for attribute in attributes:

            name = attribute["name"]
            java_type = attribute["type"]

            method_suffix = name[0].upper() + name[1:]

            # Getter
            lines.append(
                f"    public {java_type} get{method_suffix}() {{"
            )
            lines.append(f"        return this.{name};")
            lines.append("    }")
            lines.append("")

            # Setter
            lines.append(
                f"    public void set{method_suffix}({java_type} {name}) {{"
            )
            lines.append(f"        this.{name} = {name};")
            lines.append("    }")
            lines.append("")

        lines.append("}")

        return "\n".join(lines)

    def generate(self):
        """Generate all Spring Boot Entity files."""

        model = self.load_psm()

        os.makedirs(self.output_dir, exist_ok=True)

        for class_data in model.get("classes", []):

            class_name = class_data["name"]

            java_code = self.generate_class(model, class_data)

            output_file = os.path.join(
                self.output_dir,
                f"{class_name}.java"
            )

            with open(output_file, "w", encoding="utf-8") as file:
                file.write(java_code)

            print(f"Generated: {output_file}")
