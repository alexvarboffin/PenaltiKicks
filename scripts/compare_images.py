import sys
import json
from PIL import Image
import imagehash
from skimage.metrics import structural_similarity as ssim
import numpy as np

def compare_images(ref_path, cand_path, out_path):
    try:
        ref_img = Image.open(ref_path).convert('RGB')
        cand_img = Image.open(cand_path).convert('RGB')

        if ref_img.size != cand_img.size:
            cand_img = cand_img.resize(ref_img.size)

        ref_arr = np.array(ref_img)
        cand_arr = np.array(cand_img)

        # Calculate SSIM
        ssim_score = ssim(ref_arr, cand_arr, multichannel=True, channel_axis=2, data_range=255)

        # Calculate pHash
        ref_hash = imagehash.phash(ref_img)
        cand_hash = imagehash.phash(cand_img)
        phash_diff = ref_hash - cand_hash

        result = {
            'ssim': float(ssim_score),
            'phash_diff': int(phash_diff),
            'ok': bool(ssim_score >= 0.95)
        }

    except FileNotFoundError as e:
        result = {
            'error': f'File not found: {e.filename}',
            'ssim': 0,
            'phash_diff': 256,
            'ok': False
        }
    except Exception as e:
        result = {
            'error': str(e),
            'ssim': 0,
            'phash_diff': 256,
            'ok': False
        }

    with open(out_path, 'w') as f:
        json.dump(result, f)

if __name__ == "__main__":
    if len(sys.argv) != 4:
        print("Usage: python compare_images.py <reference_image> <candidate_image> <output_json>")
        sys.exit(1)

    compare_images(sys.argv[1], sys.argv[2], sys.argv[3])