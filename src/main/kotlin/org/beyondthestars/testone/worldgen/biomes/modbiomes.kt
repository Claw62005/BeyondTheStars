package org.beyondthestars.testone.worldgen.biomes

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.Level
import net.minecraft.world.level.biome.Biome

object modbiomes {
    private lateinit var biomes: modbiomes
    private const val MOD_ID = "beyondthestars"

    val CUSTOM_BIOME_KEY: ResourceKey<Biome?>? = ResourceKey.create(
        Registries.BIOME,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "empty_space")
    )
}