import os
import struct
import zlib
import math
import random

ROOT = "/home/dgallay/dev-mod-minecraft/mod-abyss/src/main/resources/assets/abyssalrealm"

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

def clamp(v):
    return max(0, min(255, int(v)))

# Helper for procedural noise/shading
def noise_grid(w, h, base_color, variation, seed=42):
    rnd = random.Random(seed)
    pixels = []
    r0, g0, b0, a0 = base_color
    for y in range(h):
        for x in range(w):
            delta = rnd.randint(-variation, variation)
            pixels.append((clamp(r0 + delta), clamp(g0 + delta), clamp(b0 + delta), a0))
    return pixels

# --- BLOCK TEXTURES ---
print("Generating block textures...")

# 1. Midnight Grass Block Top
def gen_midnight_grass_top():
    rnd = random.Random(101)
    px = []
    for y in range(16):
        for x in range(16):
            base = rnd.randint(18, 38)
            r = clamp(base * 0.4)
            g = clamp(base * 0.6 + 5)
            b = clamp(base * 1.8 + 35)
            # Bioluminescent specks
            if rnd.random() < 0.12:
                r, g, b = 0, 220, 255
            elif rnd.random() < 0.08:
                r, g, b = 130, 40, 240
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/midnight_grass_block_top.png", 16, 16, gen_midnight_grass_top())

# 2. Midnight Dirt
def gen_midnight_dirt():
    rnd = random.Random(102)
    px = []
    for y in range(16):
        for x in range(16):
            val = rnd.randint(20, 40)
            r = clamp(val * 0.9)
            g = clamp(val * 0.7)
            b = clamp(val * 1.1 + 10)
            px.append((r, g, b, 255))
    return px

dirt_px = gen_midnight_dirt()
save_png(f"{ROOT}/textures/block/midnight_dirt.png", 16, 16, dirt_px)

# 3. Midnight Grass Block Side
def gen_midnight_grass_side():
    rnd = random.Random(103)
    px = []
    for y in range(16):
        for x in range(16):
            overhang = (y < 3) or (y == 3 and (x % 3 != 0)) or (y == 4 and (x % 4 == 0))
            if overhang:
                base = rnd.randint(25, 45)
                r = clamp(base * 0.4)
                g = clamp(base * 0.7 + 10)
                b = clamp(base * 1.8 + 40)
                if rnd.random() < 0.15:
                    r, g, b = 0, 220, 255
            else:
                d = dirt_px[y * 16 + x]
                r, g, b = d[0], d[1], d[2]
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/midnight_grass_block_side.png", 16, 16, gen_midnight_grass_side())

# 4. Shadow Wood Log (side with cyan veins)
def gen_shadow_wood_log():
    rnd = random.Random(104)
    px = []
    for y in range(16):
        for x in range(16):
            bark = rnd.randint(22, 38)
            r = clamp(bark * 0.9)
            g = clamp(bark * 0.6)
            b = clamp(bark * 1.1 + 15)
            # Glowing cyan vein running down x=6 and x=11
            is_vein = (x in (5, 6) and (y + x) % 3 != 0) or (x in (11, 12) and (y * 2 + x) % 4 != 0)
            if is_vein:
                if x in (6, 11):
                    r, g, b = 0, 245, 255 # core cyan
                else:
                    r, g, b = 0, 160, 200 # outer cyan glow
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/shadow_wood_log.png", 16, 16, gen_shadow_wood_log())

# 5. Shadow Wood Log Top
def gen_shadow_wood_log_top():
    rnd = random.Random(105)
    px = []
    cx, cy = 7.5, 7.5
    for y in range(16):
        for x in range(16):
            d = math.sqrt((x - cx)**2 + (y - cy)**2)
            if d < 1.8:
                r, g, b = 0, 240, 255 # cyan heart
            elif d > 6.8:
                r, g, b = 25, 20, 35 # bark
            else:
                ring = int(d * 1.5) % 2
                shade = 45 if ring == 0 else 35
                r, g, b = shade, shade - 5, shade + 20
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/shadow_wood_log_top.png", 16, 16, gen_shadow_wood_log_top())

# 6. Shadow Wood Planks
def gen_shadow_wood_planks():
    rnd = random.Random(106)
    px = []
    for y in range(16):
        for x in range(16):
            plank_idx = y // 4
            is_line = (y % 4 == 0) or (plank_idx % 2 == 0 and x == 8) or (plank_idx % 2 == 1 and x in (4, 12))
            if is_line:
                r, g, b = 15, 12, 25
            else:
                var = rnd.randint(30, 48)
                r = clamp(var * 0.8)
                g = clamp(var * 0.6)
                b = clamp(var * 1.2 + 25)
                if rnd.random() < 0.05:
                    r, g, b = 0, 210, 240 # faint cyan fleck
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/shadow_wood_planks.png", 16, 16, gen_shadow_wood_planks())

# 7. Bioluminescent Leaves
def gen_bioluminescent_leaves():
    rnd = random.Random(107)
    px = []
    for y in range(16):
        for x in range(16):
            if rnd.random() < 0.2:
                px.append((0, 0, 0, 0)) # translucent leaf gaps
            else:
                if rnd.random() < 0.25:
                    r, g, b = 0, 255, 230 # glowing cyan
                elif rnd.random() < 0.2:
                    r, g, b = 40, 160, 255 # electric blue
                else:
                    r, g, b = 10, 80, 130 # dark foliage
                px.append((r, g, b, 240))
    return px

save_png(f"{ROOT}/textures/block/bioluminescent_leaves.png", 16, 16, gen_bioluminescent_leaves())

# 8. Void Rock
def gen_void_rock():
    rnd = random.Random(108)
    px = []
    for y in range(16):
        for x in range(16):
            v = rnd.randint(16, 28)
            r, g, b = v, v, clamp(v * 1.3)
            if rnd.random() < 0.04:
                r, g, b = 80, 60, 120 # subtle purple mineral
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/void_rock.png", 16, 16, gen_void_rock())

# 9. Purple Crystal Pillar
def gen_purple_crystal_pillar():
    rnd = random.Random(109)
    px = []
    for y in range(16):
        for x in range(16):
            facet = (x % 4)
            shades = [120, 170, 210, 150]
            base = shades[facet] + rnd.randint(-10, 10)
            r = clamp(base * 0.7)
            g = clamp(base * 0.2)
            b = clamp(base * 1.1)
            px.append((r, g, b, 245))
    return px

save_png(f"{ROOT}/textures/block/purple_crystal_pillar.png", 16, 16, gen_purple_crystal_pillar())

def gen_purple_crystal_pillar_top():
    rnd = random.Random(110)
    px = []
    for y in range(16):
        for x in range(16):
            d = math.sqrt((x - 7.5)**2 + (y - 7.5)**2)
            val = clamp(220 - d * 20 + rnd.randint(-10, 10))
            r = clamp(val * 0.7)
            g = clamp(val * 0.2)
            b = clamp(val * 1.1)
            px.append((r, g, b, 245))
    return px

save_png(f"{ROOT}/textures/block/purple_crystal_pillar_top.png", 16, 16, gen_purple_crystal_pillar_top())

# 10. Purple Crystal Block
def gen_purple_crystal_block():
    rnd = random.Random(111)
    px = []
    for y in range(16):
        for x in range(16):
            border = (x == 0 or x == 15 or y == 0 or y == 15)
            if border:
                r, g, b = 80, 20, 130
            else:
                diag = (x + y) % 5 == 0
                val = 210 if diag else rnd.randint(130, 180)
                r = clamp(val * 0.8)
                g = clamp(val * 0.3)
                b = clamp(val * 1.1)
            px.append((r, g, b, 230))
    return px

save_png(f"{ROOT}/textures/block/purple_crystal_block.png", 16, 16, gen_purple_crystal_block())

# 11. Aetherium Ore
def gen_aetherium_ore():
    rnd = random.Random(112)
    px = []
    for y in range(16):
        for x in range(16):
            v = rnd.randint(18, 30)
            r, g, b = v, v, clamp(v * 1.2)
            # Glowing crystalline veins
            is_gem = (x in (4, 5, 10, 11) and y in (4, 5, 6, 9, 10, 11)) or (x in (6, 7) and y in (11, 12))
            if is_gem:
                if rnd.random() < 0.5:
                    r, g, b = 0, 255, 220 # radiant cyan
                else:
                    r, g, b = 210, 80, 255 # brilliant violet
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/aetherium_ore.png", 16, 16, gen_aetherium_ore())

# 12. Charred Stone
def gen_charred_stone():
    rnd = random.Random(113)
    px = []
    for y in range(16):
        for x in range(16):
            v = rnd.randint(12, 24)
            r, g, b = v, v, v
            # Glowing ember crack
            if (x * 3 + y * 2) % 11 == 0:
                r, g, b = 240, 60, 20 # red ember
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/charred_stone.png", 16, 16, gen_charred_stone())

# 13. Purple Magma Block
def gen_purple_magma_block():
    rnd = random.Random(114)
    px = []
    for y in range(16):
        for x in range(16):
            is_crack = ((x + y * 3) % 7 < 2) or ((x * 2 - y) % 9 < 2)
            if is_crack:
                heat = rnd.randint(200, 255)
                r = heat
                g = clamp(heat * 0.3)
                b = clamp(heat * 1.1) # vibrant purple lava
            else:
                crust = rnd.randint(20, 45)
                r, g, b = crust, clamp(crust * 0.7), clamp(crust * 1.2)
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/purple_magma_block.png", 16, 16, gen_purple_magma_block())

# 14. Petrified Wood Log
def gen_petrified_wood_log():
    rnd = random.Random(115)
    px = []
    for y in range(16):
        for x in range(16):
            s = rnd.randint(45, 75)
            r, g, b = s, s, s + 5
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/petrified_wood_log.png", 16, 16, gen_petrified_wood_log())
save_png(f"{ROOT}/textures/block/petrified_wood_log_top.png", 16, 16, gen_petrified_wood_log())

# 15. Citadel Stone
def gen_citadel_stone():
    rnd = random.Random(116)
    px = []
    for y in range(16):
        for x in range(16):
            border = (y % 4 == 0) or (y < 4 and x in (0, 8)) or (y >= 4 and y < 8 and x in (4, 12)) or (y >= 8 and y < 12 and x in (0, 8)) or (y >= 12 and x in (4, 12))
            if border:
                r, g, b = 15, 12, 22
            else:
                v = rnd.randint(35, 55)
                r, g, b = v, v - 5, v + 12
                # Ancient rune carve
                if (x == 4 and y in (2, 6, 10, 14)) or (x == 12 and y in (2, 6, 10, 14)):
                    r, g, b = 120, 60, 200 # glowing purple rune
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/citadel_stone.png", 16, 16, gen_citadel_stone())

# 16. Astral Crystal Block
def gen_astral_crystal_block():
    rnd = random.Random(117)
    px = []
    for y in range(16):
        for x in range(16):
            val = rnd.randint(140, 220)
            r = clamp(val * 0.75)
            g = clamp(val * 0.3)
            b = clamp(val * 1.1)
            # Star fleck
            if rnd.random() < 0.08:
                r, g, b = 255, 255, 255
            px.append((r, g, b, 240))
    return px

save_png(f"{ROOT}/textures/block/astral_crystal_block.png", 16, 16, gen_astral_crystal_block())

# 17. Abyssal Core Block
def gen_abyssal_core_block():
    rnd = random.Random(118)
    px = []
    for y in range(16):
        for x in range(16):
            border = (x in (0, 15) or y in (0, 15))
            if border:
                r, g, b = 20, 10, 35
            else:
                d = math.sqrt((x - 7.5)**2 + (y - 7.5)**2)
                if d < 3.5:
                    # Pulsing white-cyan core
                    r, g, b = 180, 255, 255
                elif d < 5.5:
                    r, g, b = 190, 50, 240 # radiant violet
                else:
                    v = rnd.randint(40, 70)
                    r, g, b = v, v - 10, v + 25
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/block/abyssal_core_block.png", 16, 16, gen_abyssal_core_block())

# 18. Abyssal Portal
def gen_abyssal_portal():
    rnd = random.Random(119)
    px = []
    for y in range(16):
        for x in range(16):
            swirl = int((math.sin(x * 0.6) + math.cos(y * 0.6)) * 60)
            r = clamp(110 + swirl)
            g = clamp(30 + swirl * 0.4)
            b = clamp(180 + swirl * 0.8)
            px.append((r, g, b, 210))
    return px

save_png(f"{ROOT}/textures/block/abyssal_portal.png", 16, 16, gen_abyssal_portal())

# --- ITEM TEXTURES ---
print("Generating item textures...")

# 1. Raw Aetherium
def gen_raw_aetherium():
    rnd = random.Random(201)
    px = [(0, 0, 0, 0)] * 256
    shape = [
        (6, 4), (7, 4), (8, 4),
        (5, 5), (6, 5), (7, 5), (8, 5), (9, 5),
        (4, 6), (5, 6), (6, 6), (7, 6), (8, 6), (9, 6), (10, 6),
        (4, 7), (5, 7), (6, 7), (7, 7), (8, 7), (9, 7), (10, 7),
        (5, 8), (6, 8), (7, 8), (8, 8), (9, 8),
        (6, 9), (7, 9), (8, 9), (9, 9),
        (6, 10), (7, 10), (8, 10)
    ]
    for x, y in shape:
        r, g, b = 0, rnd.randint(200, 255), 230
        if rnd.random() < 0.4:
            r, g, b = 180, 50, 240
        px[y * 16 + x] = (r, g, b, 255)
    return px

save_png(f"{ROOT}/textures/item/raw_aetherium.png", 16, 16, gen_raw_aetherium())

# 2. Aetherium Ingot
def gen_aetherium_ingot():
    px = [(0, 0, 0, 0)] * 256
    for y in range(6, 11):
        for x in range(3, 13):
            # metallic bevel
            if y == 6 or x == 3:
                r, g, b = 0, 240, 255 # cyan highlight
            elif y == 10 or x == 12:
                r, g, b = 60, 20, 100 # dark shade
            else:
                r, g, b = 140, 40, 190 # rich violet body
            px[y * 16 + x] = (r, g, b, 255)
    return px

save_png(f"{ROOT}/textures/item/aetherium_ingot.png", 16, 16, gen_aetherium_ingot())

# 3. Eclipse Heart
def gen_eclipse_heart():
    px = [(0, 0, 0, 0)] * 256
    cx, cy = 7.5, 7.5
    for y in range(16):
        for x in range(16):
            d = math.sqrt((x - cx)**2 + (y - cy)**2)
            if d <= 5.5:
                if d <= 2.2:
                    # Eclipsed black center
                    px[y * 16 + x] = (10, 5, 20, 255)
                elif d <= 4.0:
                    # Corona flame
                    px[y * 16 + x] = (220, 60, 255, 255)
                else:
                    # Outer golden aura
                    px[y * 16 + x] = (255, 215, 0, 255)
    return px

save_png(f"{ROOT}/textures/item/eclipse_heart.png", 16, 16, gen_eclipse_heart())

# 4. Abyssal Core
def gen_abyssal_core():
    px = [(0, 0, 0, 0)] * 256
    cx, cy = 7.5, 7.5
    for y in range(16):
        for x in range(16):
            d = math.sqrt((x - cx)**2 + (y - cy)**2)
            if d <= 5.0:
                if d <= 1.8:
                    px[y * 16 + x] = (255, 255, 255, 255)
                elif d <= 3.4:
                    px[y * 16 + x] = (0, 240, 255, 255)
                else:
                    px[y * 16 + x] = (160, 30, 240, 255)
    return px

save_png(f"{ROOT}/textures/item/abyssal_core.png", 16, 16, gen_abyssal_core())

# 5. Void Blade
def gen_void_blade():
    px = [(0, 0, 0, 0)] * 256
    # Diagonal sword from (2, 13) to (13, 2)
    for i in range(12):
        x = 2 + i
        y = 13 - i
        if i < 3: # Handle & guard
            px[y * 16 + x] = (80, 70, 90, 255)
            if i == 2:
                px[(y - 1) * 16 + x] = (0, 240, 255, 255)
                px[(y + 1) * 16 + x] = (0, 240, 255, 255)
        else: # Glowing void blade
            px[y * 16 + x] = (180, 50, 240, 255)
            px[(y - 1) * 16 + x] = (0, 240, 255, 255) # edge glow
    return px

save_png(f"{ROOT}/textures/item/void_blade.png", 16, 16, gen_void_blade())

# Helper for generic sword, pickaxe, axe, shovel, hoe
def gen_tool_diagonal(head_func):
    px = [(0, 0, 0, 0)] * 256
    # Stick
    for i in range(2, 10):
        px[(15 - i) * 16 + i] = (100, 70, 45, 255)
    head_func(px)
    return px

# Aetherium Sword
def sword_head(px):
    for i in range(6, 14):
        x = i
        y = 15 - i
        px[y * 16 + x] = (170, 40, 230, 255)
        px[(y - 1) * 16 + x] = (0, 240, 255, 255)
    # crossguard
    px[10 * 16 + 4] = (0, 240, 255, 255)
    px[8 * 16 + 6] = (0, 240, 255, 255)

save_png(f"{ROOT}/textures/item/aetherium_sword.png", 16, 16, gen_tool_diagonal(sword_head))

# Aetherium Pickaxe
def pick_head(px):
    for x in range(8, 15):
        y = 15 - x
        px[y * 16 + (x - 2)] = (170, 40, 230, 255)
        px[(y + 2) * 16 + x] = (0, 240, 255, 255)
save_png(f"{ROOT}/textures/item/aetherium_pickaxe.png", 16, 16, gen_tool_diagonal(pick_head))

# Aetherium Axe
def axe_head(px):
    for dx in range(3):
        for dy in range(3):
            px[(4 + dy) * 16 + (9 + dx)] = (170, 40, 230, 255)
    px[3 * 16 + 10] = (0, 240, 255, 255)
save_png(f"{ROOT}/textures/item/aetherium_axe.png", 16, 16, gen_tool_diagonal(axe_head))

# Aetherium Shovel
def shovel_head(px):
    for dx in range(3):
        for dy in range(3):
            px[(2 + dy) * 16 + (11 + dx)] = (0, 240, 255, 255)
save_png(f"{ROOT}/textures/item/aetherium_shovel.png", 16, 16, gen_tool_diagonal(shovel_head))

# Aetherium Hoe
def hoe_head(px):
    for dx in range(4):
        px[3 * 16 + (9 + dx)] = (170, 40, 230, 255)
    px[4 * 16 + 12] = (0, 240, 255, 255)
save_png(f"{ROOT}/textures/item/aetherium_hoe.png", 16, 16, gen_tool_diagonal(hoe_head))

# Armor Icons
def gen_armor_item(fill_coords):
    px = [(0, 0, 0, 0)] * 256
    for x, y in fill_coords:
        if (x + y) % 3 == 0:
            px[y * 16 + x] = (0, 240, 255, 255)
        else:
            px[y * 16 + x] = (160, 40, 220, 255)
    return px

# Helmet
helm_coords = []
for y in range(4, 11):
    for x in range(4, 12):
        if not (y >= 8 and x in (6, 7, 8, 9)):
            helm_coords.append((x, y))
save_png(f"{ROOT}/textures/item/aetherium_helmet.png", 16, 16, gen_armor_item(helm_coords))

# Chestplate
chest_coords = []
for y in range(3, 13):
    for x in range(3, 13):
        if not (y == 3 and x in (6, 7, 8, 9)):
            chest_coords.append((x, y))
save_png(f"{ROOT}/textures/item/aetherium_chestplate.png", 16, 16, gen_armor_item(chest_coords))

# Leggings
leg_coords = []
for y in range(3, 13):
    for x in range(4, 12):
        if not (y >= 6 and x in (7, 8)):
            leg_coords.append((x, y))
save_png(f"{ROOT}/textures/item/aetherium_leggings.png", 16, 16, gen_armor_item(leg_coords))

# Boots
boot_coords = []
for y in range(8, 13):
    for x in range(3, 13):
        if x in (3, 4, 5, 10, 11, 12):
            boot_coords.append((x, y))
save_png(f"{ROOT}/textures/item/aetherium_boots.png", 16, 16, gen_armor_item(boot_coords))

# --- ENTITY TEXTURES ---
print("Generating entity textures...")

# 1. Shadow Stalker (64x32)
def gen_shadow_stalker():
    rnd = random.Random(301)
    px = []
    for y in range(32):
        for x in range(64):
            shade = rnd.randint(15, 30)
            r, g, b = shade, shade, shade + 8
            # Glowing cyan/white eyes on face (x: 8..15, y: 8..15)
            is_eye = (y == 12 and x in (9, 10, 13, 14))
            if is_eye:
                r, g, b = 0, 240, 255
            px.append((r, g, b, 230))
    return px

save_png(f"{ROOT}/textures/entity/shadow_stalker.png", 64, 32, gen_shadow_stalker())

# 2. Crystal Sentinel (64x32)
def gen_crystal_sentinel():
    rnd = random.Random(302)
    px = []
    for y in range(32):
        for x in range(64):
            val = rnd.randint(120, 210)
            r = clamp(val * 0.7)
            g = clamp(val * 0.25)
            b = clamp(val * 1.1)
            # Glowing eye
            if y in (11, 12) and x in (10, 13):
                r, g, b = 0, 255, 230
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/entity/crystal_sentinel.png", 64, 32, gen_crystal_sentinel())

# 3. Rock Colossus (128x64)
def gen_rock_colossus():
    rnd = random.Random(303)
    px = []
    for y in range(64):
        for x in range(128):
            v = rnd.randint(35, 60)
            r, g, b = v, v - 5, v + 8
            # Luminous runes
            if (x * 3 + y * 2) % 19 == 0 and x < 64:
                r, g, b = 0, 230, 255 # cyan runes
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/entity/rock_colossus.png", 128, 64, gen_rock_colossus())

# 4. Void Archon (64x64)
def gen_void_archon():
    rnd = random.Random(304)
    px = []
    for y in range(64):
        for x in range(64):
            v = rnd.randint(15, 35)
            r, g, b = v + 10, v, v + 25
            # Eyes and purple mantle runes
            if y == 12 and x in (10, 13):
                r, g, b = 255, 50, 255 # glowing purple eyes
            elif (x + y) % 9 == 0:
                r, g, b = 0, 220, 255
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/entity/void_archon.png", 64, 64, gen_void_archon())

# 5. Forged Titan (128x64)
def gen_forged_titan():
    rnd = random.Random(305)
    px = []
    for y in range(64):
        for x in range(128):
            v = rnd.randint(30, 50)
            r, g, b = v, v - 5, v + 10
            # Glowing core in chest (around x: 20..30, y: 20..30)
            d = math.sqrt((x - 24)**2 + (y - 25)**2)
            if d < 5:
                r, g, b = 255, 50, 255 # radiant titan core
            elif d < 7:
                r, g, b = 0, 240, 255
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/entity/forged_titan.png", 128, 64, gen_forged_titan())

# --- ARMOR MODELS ---
print("Generating armor models...")
def gen_armor_texture(w, h, seed):
    rnd = random.Random(seed)
    px = []
    for y in range(h):
        for x in range(w):
            v = rnd.randint(40, 70)
            r = clamp(v * 1.1)
            g = clamp(v * 0.4)
            b = clamp(v * 1.4)
            if (x + y) % 7 == 0:
                r, g, b = 0, 240, 255
            px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/textures/models/armor/aetherium_layer_1.png", 64, 32, gen_armor_texture(64, 32, 401))
save_png(f"{ROOT}/textures/models/armor/aetherium_layer_2.png", 64, 32, gen_armor_texture(64, 32, 402))

# --- MOD ICON ---
print("Generating mod icon...")
def gen_icon():
    px = []
    cx, cy = 31.5, 31.5
    for y in range(64):
        for x in range(64):
            d = math.sqrt((x - cx)**2 + (y - cy)**2)
            if d > 29:
                px.append((0, 0, 0, 0))
            else:
                angle = math.atan2(y - cy, x - cx)
                swirl = math.sin(d * 0.2 + angle * 3.0)
                if d < 10: # eclipsed center
                    r, g, b = 15, 5, 25
                elif d < 18: # glowing violet corona
                    r, g, b = 210, 60, 255
                else: # starry cosmic aura
                    val = clamp(80 + swirl * 60)
                    r, g, b = clamp(val * 0.3), clamp(val * 0.8), clamp(val * 1.2)
                px.append((r, g, b, 255))
    return px

save_png(f"{ROOT}/icon.png", 64, 64, gen_icon())

print("All textures successfully generated!")
