package org.beyondthestars.testone.item

import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.food.FoodProperties

class ModFoodProperties {
    companion object {

        public val THERMAL_FOODPACK: FoodProperties = FoodProperties.Builder().nutrition(5).saturationModifier(0.5f)
            .effect( { -> MobEffectInstance(MobEffects.HEALTH_BOOST, 400) }, 1.0f) .build()
    }

}