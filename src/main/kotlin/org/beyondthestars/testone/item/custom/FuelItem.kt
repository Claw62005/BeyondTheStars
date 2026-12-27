package org.beyondthestars.testone.item.custom

import net.minecraft.world.item.Item
import net.minecraft.world.item.Item.Properties
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.RecipeType

class FuelItem(properties: Properties, private val burnTime: Int = 0) : Item(properties){

    override fun getBurnTime(itemStack: ItemStack, recipeType: RecipeType<*>?): Int {
        return this.burnTime
    }

}