
from Generator.parser import load_model
from Generator.transformer import transform_model
from Generator.serializer import save_model


# Step 1: Read PIM
pim = load_model("input/PIM.json")

# Step 2: Apply M2M transformation
psm = transform_model(pim)

# Step 3: Generate PSM JSON
save_model(psm, "output/PSM.json")

print("================================")
print("PIM -> PSM transformation done!")
print("================================")
