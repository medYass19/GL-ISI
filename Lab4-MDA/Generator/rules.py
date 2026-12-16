
# Type transformation rules

TYPE_MAPPING = {
    "Integer": "int",
    "String": "String",
    "Double": "double",
    "Float": "float",
    "Boolean": "boolean",
    "Date": "LocalDate"
}


def transform_type(source_type):
    return TYPE_MAPPING.get(source_type, "Object")


# Attribute transformation rule

def transform_attribute(attribute):

    return {
        "name": attribute["name"],
        "type": transform_type(attribute["type"]),
        "visibility": "private"
    }


# Class transformation rule

def transform_class(source_class):

    return {
        "name": source_class["name"],
        "stereotype": "JavaClass",
        "attributes": [
            transform_attribute(attribute)
            for attribute in source_class["attributes"]
        ]
    }


# Association transformation rule

def transform_association(association):

    multiplicity = association["multiplicity"]

    if multiplicity == "1..*":
        target_type = f"List<{association['target']}>"
    else:
        target_type = association["target"]

    return {
        "name": association["name"],
        "source": association["source"],
        "target": association["target"],
        "javaType": target_type,
        "multiplicity": multiplicity
    }
