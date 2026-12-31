package org.beyondthestars.testone.worldgen

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceLocation
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.BlockTags
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.Level.OVERWORLD
import net.minecraft.world.level.dimension.BuiltinDimensionTypes
import net.minecraft.world.level.dimension.DimensionType
import net.minecraft.world.level.dimension.DimensionType.MonsterSettings
import net.minecraft.tags.TagKey
import java.util.OptionalLong

object ModDimensions {
    val CUSTOM_DIM_TYPE: ResourceKey<DimensionType> = ResourceKey.create("custom_dim_type")
    fun bootstrapType(context: BootstrapContext<DimensionType>) {
        context.register(
            CUSTOM_DIM_TYPE,
            DimensionType(
                OptionalLong.of(12000L),
                true,
                false,
                true,
                false,
                1.0,
                true,
                true,
                -64,
                384,
                384,
                TagKey<>,
                OVERWORLD,
                0F,
                MonsterSettings(
                    true,
                    false,
                    UniformInt(1),
                    0
                )
            ))
    }
}