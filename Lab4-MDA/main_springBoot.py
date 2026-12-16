
from M2T.java_generator import SpringBootGenerator


# Input: PSM model
input_file = "output/PSM.json"

# Output: Generated Java source files
output_dir = "output/generated-springBoot"

# Create the generator
generator = SpringBootGenerator(input_file, output_dir)

# Execute M2T transformation
generator.generate()

print("M2T for springBoot transformation completed successfully!")
