
from Generator.rules import (
    transform_class,
    transform_association
)


def transform_model(pim_model):

    psm_model = {
        "model": pim_model["model"],
        "level": "PSM",
        "platform": "Java",
        "classes": [],
        "associations": []
    }
    

    # Transform classes
    for source_class in pim_model["classes"]:

        target_class = transform_class(source_class)

        psm_model["classes"].append(target_class)

    # Transform associations
    for association in pim_model["associations"]:

        target_association = transform_association(association)

        psm_model["associations"].append(target_association)

    return psm_model
