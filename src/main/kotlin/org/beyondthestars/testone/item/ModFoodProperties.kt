package org.beyondthestars.testone.item

import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.food.FoodProperties

class ModFoodProperties {
    companion object {

        public val REHYDRATED_STEAK: FoodProperties = FoodProperties.Builder().nutrition(7).saturationModifier(0.5f)
            .effect({ -> MobEffectInstance(MobEffects.HEALTH_BOOST, 400) }, 1.0f).build()

        public val THERMAL_FOODPACK: FoodProperties = FoodProperties.Builder().nutrition(5).saturationModifier(0.35f)
            .effect({ -> MobEffectInstance(MobEffects.POISON, 400) }, 0.8f).build()
    }
}