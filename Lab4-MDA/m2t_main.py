
from M2T.java_generator import JavaGenerator


# Input: PSM model
input_file = "output/PSM.json"

# Output: Generated Java source files
output_dir = "output/generated-java"

# Create the generator
generator = JavaGenerator(input_file, output_dir)

# Execute M2T transformation
generator.generate()

print("M2T transformation completed successfully!")
