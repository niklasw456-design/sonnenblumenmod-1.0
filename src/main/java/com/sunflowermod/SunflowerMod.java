package com.sunflowermod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public class SunflowerMod implements ModInitializer {
    public static final String MOD_ID = "sunflowermod";

    public static final SunflowerCarpetFeature SUNFLOWER_CARPET = new SunflowerCarpetFeature();

    @Override
    public void onInitialize() {
        Registry.register(Registries.FEATURE, Identifier.of(MOD_ID, "sunflower_carpet"), SUNFLOWER_CARPET);

        RegistryKey<PlacedFeature> placed = RegistryKey.of(
                RegistryKeys.PLACED_FEATURE, Identifier.of(MOD_ID, "sunflower_carpet"));

        // Laeuft nach der gesamten normalen Vegetation und ersetzt dort Gras und Blumen durch Sonnenblumen.
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(BiomeKeys.PLAINS, BiomeKeys.SUNFLOWER_PLAINS),
                GenerationStep.Feature.TOP_LAYER_MODIFICATION,
                placed);
    }
}
