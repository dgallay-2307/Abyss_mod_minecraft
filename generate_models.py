import os
import json
import struct
import zlib
import math
import random

ROOT = "/home/dgallay/dev-mod-minecraft/mod-abyss/src/main/resources"
ASSETS = os.path.join(ROOT, "assets/abyssalrealm")

def make_png(width, height, rgba_data):
    raw = bytearray()
    for y in range(height):
        raw.append(0)
        for x in range(width):
            raw.extend(rgba_data[y * width + x])
    compressed = zlib.compress(bytes(raw))
    def chunk(tag, data):
        return struct.pack('>I', len(data)) + tag + data + struct.pack('>I', zlib.crc32(tag + data))
    ihdr = struct.pack('>IIBBBBB', width, height, 8, 6, 0, 0, 0)
    return b'\x89PNG\r\n\x1a\n' + chunk(b'IHDR', ihdr) + chunk(b'IDAT', compressed) + chunk(b'IEND', b'')

def save_png(path, width, height, pixels):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(make_png(width, height, pixels))

def save_json(path, data):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(data, f, indent=2)

# --- 1. BLOCKSTATES & MODELS ---
blocks_cube = [
    "shadow_wood_planks",
    "bioluminescent_leaves",
    "void_rock",
    "purple_crystal_block",
    "aetherium_ore",
    "charred_stone",
    "purple_magma_block",
    "citadel_stone",
    "astral_crystal_block",
    "abyssal_core_block",
    "abyssal_portal"
]

for b in blocks_cube:
    save_json(f"{ASSETS}/blockstates/{b}.json", {
        "variants": { "": { "model": f"abyssalrealm:block/{b}" } }
    })
    save_json(f"{ASSETS}/models/block/{b}.json", {
        "parent": "minecraft:block/cube_all",
        "textures": { "all": f"abyssalrealm:block/{b}" }
    })
    save_json(f"{ASSETS}/models/item/{b}.json", {
        "parent": f"abyssalrealm:block/{b}"
    })

# Midnight grass block
save_json(f"{ASSETS}/blockstates/midnight_grass_block.json", {
    "variants": { "": { "model": "abyssalrealm:block/midnight_grass_block" } }
})
save_json(f"{ASSETS}/models/block/midnight_grass_block.json", {
    "parent": "minecraft:block/cube_bottom_top",
    "textures": {
        "top": "abyssalrealm:block/midnight_grass_block_top",
        "bottom": "abyssalrealm:block/midnight_dirt",
        "side": "abyssalrealm:block/midnight_grass_block_side"
    }
})
save_json(f"{ASSETS}/models/item/midnight_grass_block.json", {
    "parent": "abyssalrealm:block/midnight_grass_block"
})

# Pillar blocks (shadow_wood_log, purple_crystal_pillar, petrified_wood_log)
pillars = ["shadow_wood_log", "purple_crystal_pillar", "petrified_wood_log"]
for p in pillars:
    save_json(f"{ASSETS}/blockstates/{p}.json", {
        "variants": {
            "axis=y": { "model": f"abyssalrealm:block/{p}" },
            "axis=z": { "model": f"abyssalrealm:block/{p}_horizontal", "x": 90 },
            "axis=x": { "model": f"abyssalrealm:block/{p}_horizontal", "x": 90, "y": 90 }
        }
    })
    save_json(f"{ASSETS}/models/block/{p}.json", {
        "parent": "minecraft:block/cube_column",
        "textures": {
            "end": f"abyssalrealm:block/{p}_top",
            "side": f"abyssalrealm:block/{p}"
        }
    })
    save_json(f"{ASSETS}/models/block/{p}_horizontal.json", {
        "parent": "minecraft:block/cube_column_horizontal",
        "textures": {
            "end": f"abyssalrealm:block/{p}_top",
            "side": f"abyssalrealm:block/{p}"
        }
    })
    save_json(f"{ASSETS}/models/item/{p}.json", {
        "parent": f"abyssalrealm:block/{p}"
    })

# Items
gen_items = [
    "raw_aetherium",
    "aetherium_ingot",
    "eclipse_heart",
    "abyssal_core",
    "aetherium_helmet",
    "aetherium_chestplate",
    "aetherium_leggings",
    "aetherium_boots"
]
for item in gen_items:
    save_json(f"{ASSETS}/models/item/{item}.json", {
        "parent": "minecraft:item/generated",
        "textures": { "layer0": f"abyssalrealm:item/{item}" }
    })

# Tools & Weapons
tools = [
    "void_blade",
    "aetherium_sword",
    "aetherium_pickaxe",
    "aetherium_axe",
    "aetherium_shovel",
    "aetherium_hoe"
]
for t in tools:
    save_json(f"{ASSETS}/models/item/{t}.json", {
        "parent": "minecraft:item/handheld",
        "textures": { "layer0": f"abyssalrealm:item/{t}" }
    })

# Spawn Eggs
eggs = [
    "shadow_stalker_spawn_egg",
    "crystal_sentinel_spawn_egg",
    "rock_colossus_spawn_egg",
    "void_archon_spawn_egg",
    "forged_titan_spawn_egg"
]
for egg in eggs:
    save_json(f"{ASSETS}/models/item/{egg}.json", {
        "parent": "minecraft:item/template_spawn_egg"
    })

print("JSON models and blockstates written successfully.")
