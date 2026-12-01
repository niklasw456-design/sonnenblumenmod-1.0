package com.sunflowermod;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Setzt in den Biomen Plains und Sunflower Plains auf jeden Grasblock eine Sonnenblume.
 * Vorhandenes Gras, hohes Gras und Blumen ueber dem Grasblock werden ersetzt.
 */
public class SunflowerCarpetFeature extends Feature<DefaultFeatureConfig> {
    // So weit unter der Oberflaeche wird noch gesucht (z. B. Gras unter Baeumen).
    private static final int SCAN_DEPTH = 24;

    public SunflowerCarpetFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        int startX = origin.getX();
        int startZ = origin.getZ();
        int topLimit = world.getTopY();
        BlockState sunflower = Blocks.SUNFLOWER.getDefaultState();
        boolean placedAny = false;

        BlockPos.Mutable pos = new BlockPos.Mutable();

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = startX + dx;
                int z = startZ + dz;

                int surface = world.getTopY(Heightmap.Type.WORLD_SURFACE_WG, x, z);

                pos.set(x, surface, z);
                if (!isTargetBiome(world, pos)) {
                    continue;
                }

                int minY = Math.max(world.getBottomY(), surface - SCAN_DEPTH);
                for (int y = Math.min(surface, topLimit - 3); y >= minY; y--) {
                    pos.set(x, y, z);
                    if (!world.getBlockState(pos).isOf(Blocks.GRASS_BLOCK)) {
                        continue;
                    }

                    BlockPos lower = pos.up();
                    BlockPos upper = lower.up();
                    if (!canReplace(world.getBlockState(lower)) || !canReplace(world.getBlockState(upper))) {
                        continue;
                    }

                    TallPlantBlock.placeAt(world, sunflower, lower, Block.NOTIFY_LISTENERS);
                    placedAny = true;
                }
            }
        }
        return placedAny;
    }

    private static boolean isTargetBiome(StructureWorldAccess world, BlockPos pos) {
        var biome = world.getBiome(pos);
        return biome.matchesKey(BiomeKeys.PLAINS) || biome.matchesKey(BiomeKeys.SUNFLOWER_PLAINS);
    }

    private static boolean canReplace(BlockState state) {
        return state.isAir() || state.isReplaceable() || state.getBlock() instanceof PlantBlock;
    }
}
