import sys
import json
from skimage.metrics import structural_similarity as ssim
import cv2

def compare_images(ref_path, cand_path, json_path):
    try:
        ref_img = cv2.imread(ref_path)
        cand_img = cv2.imread(cand_path)

        if ref_img is None or cand_img is None:
            raise ValueError("Could not read one or both images.")

        # Resize images to the same size for comparison
        height, width, _ = ref_img.shape
        cand_img_resized = cv2.resize(cand_img, (width, height))

        # Convert images to grayscale
        ref_gray = cv2.cvtColor(ref_img, cv2.COLOR_BGR2GRAY)
        cand_gray = cv2.cvtColor(cand_img_resized, cv2.COLOR_BGR2GRAY)

        # Calculate SSIM
        similarity_index, _ = ssim(ref_gray, cand_gray, full=True)

        result = {
            "ssim": similarity_index,
            "phash_diff": 0,  # Placeholder for pHash difference
            "ok": similarity_index >= 0.95
        }
    except Exception as e:
        result = {
            "ssim": 0,
            "phash_diff": -1,
            "ok": False,
            "error": str(e)
        }

    with open(json_path, 'w') as f:
        json.dump(result, f)

if __name__ == "__main__":
    if len(sys.argv) != 4:
        print("Usage: python compare_images.py <reference_image> <candidate_image> <output_json>")
        sys.exit(1)
    
    compare_images(sys.argv[1], sys.argv[2], sys.argv[3])