
import json
import os


def save_model(model, file_path):

    os.makedirs(os.path.dirname(file_path), exist_ok=True)

    with open(file_path, "w", encoding="utf-8") as file:
        json.dump(model, file, indent=4, ensure_ascii=False)
