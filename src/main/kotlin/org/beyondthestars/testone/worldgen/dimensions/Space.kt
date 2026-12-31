package org.beyondthestars.testone.worldgen.dimensions

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.Level
import net.minecraft.world.level.dimension.DimensionType

object ModDimensions {
    private const val MOD_ID = "beyondthestars"

    val CUSTOM_DIM_KEY: ResourceKey<Level> = ResourceKey.create(
        Registries.DIMENSION,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "beyondthestars"
        )

        val CUSTOM_DIM_TYPE: ResourceKey<DimensionType> = ResourceKey.create(
            Registries.DIMENSION_TYPE,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "beyondthestars"
        )
}