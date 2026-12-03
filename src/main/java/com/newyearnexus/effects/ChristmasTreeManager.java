package com.newyearnexus.effects;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.type.Leaves;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChristmasTreeManager {

    private ChristmasTreeManager() {
    }

    public static boolean create(Location base) {
        World world = base.getWorld();
        if (world == null) {
            return false;
        }

        int x = base.getBlockX();
        int y = base.getBlockY();
        int z = base.getBlockZ();
        Map<Block, Material> blocks = new LinkedHashMap<>();

        // Trunk
        for (int level = 0; level < 5; level++) {
            blocks.put(world.getBlockAt(x, y + level, z), Material.SPRUCE_LOG);
        }

        // Three foliage layers and a crown
        addLeafLayer(blocks, world, x, y + 1, z, 2);
        addLeafLayer(blocks, world, x, y + 2, z, 2);
        addLeafLayer(blocks, world, x, y + 3, z, 1);
        addLeafLayer(blocks, world, x, y + 4, z, 1);
        blocks.put(world.getBlockAt(x, y + 5, z), Material.GLOWSTONE);

        // Colorful ornaments
        blocks.put(world.getBlockAt(x + 1, y + 2, z), Material.RED_WOOL);
        blocks.put(world.getBlockAt(x - 1, y + 2, z), Material.YELLOW_WOOL);
        blocks.put(world.getBlockAt(x, y + 3, z + 1), Material.BLUE_WOOL);
        blocks.put(world.getBlockAt(x, y + 3, z - 1), Material.RED_WOOL);

        // Never replace existing builds or terrain.
        for (Block block : blocks.keySet()) {
            if (!isReplaceable(block.getType())) {
                return false;
            }
        }

        for (Map.Entry<Block, Material> entry : blocks.entrySet()) {
            Block block = entry.getKey();
            block.setType(entry.getValue(), false);
            if (entry.getValue() == Material.SPRUCE_LEAVES) {
                Leaves leaves = (Leaves) block.getBlockData();
                leaves.setPersistent(true);
                block.setBlockData(leaves, false);
            }
        }
        return true;
    }

    private static void addLeafLayer(Map<Block, Material> blocks, World world,
                                     int x, int y, int z, int radius) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (Math.abs(dx) + Math.abs(dz) <= radius + 1
                        && (dx != 0 || dz != 0)) {
                    blocks.put(world.getBlockAt(x + dx, y, z + dz),
                            Material.SPRUCE_LEAVES);
                }
            }
        }
    }

    private static boolean isReplaceable(Material material) {
        return material.isAir()
                || material == Material.SNOW
                || material == Material.SHORT_GRASS
                || material == Material.TALL_GRASS
                || material == Material.FERN
                || material == Material.LARGE_FERN;
    }
}
