package org.beyondthestars.testone.compat

import mezz.jei.api.IModPlugin
import mezz.jei.api.JeiPlugin
import mezz.jei.api.constants.RecipeTypes
import mezz.jei.api.registration.IRecipeRegistration
import net.minecraft.core.NonNullList
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ArrowItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.alchemy.PotionContents
import net.minecraft.world.item.alchemy.Potions
import net.minecraft.world.item.crafting.CraftingBookCategory
import net.minecraft.world.item.crafting.CraftingRecipe
import net.minecraft.world.item.crafting.Ingredient
import net.minecraft.world.item.crafting.RecipeHolder
import net.minecraft.world.item.crafting.ShapedRecipe
import net.minecraft.world.item.crafting.ShapedRecipePattern
import net.minecraft.world.item.crafting.SmithingRecipe
import net.minecraft.world.item.crafting.SmithingTransformRecipe
import org.beyondthestars.testone.TestOne
import org.beyondthestars.testone.item.ModItems
import net.neoforged.fml.ModList

if (modlist.get().isLoaded("jei"))
    TargetModCompat.init()
}


class BeyondTheStarsJEI : IModPlugin {

    override fun getPluginUid(): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath(TestOne.MOD_ID, "jei_plugin")

    override fun registerRecipes(registration: IRecipeRegistration) {
        registerlead_from_blasting_lead_ore(registration)
        registerlead_ore_from_smelting_raw_lead(registration)
    }
    private fun registerlead_from_blasting_lead_ore(registration: IRecipeRegistration) {
        val blastingRecipe = registration.vanillaRecipeFactory
        val input = listOf(ItemStack(ModItems.RAW_LEAD.get()))
        val output = listOf(ItemStack(ModItems.LEAD_INGOT.get()))
    }
    private fun registerlead_ore_from_smelting_raw_lead(registration: IRecipeRegistration) {
        val furnaceRecipe = registration.vanillaRecipeFactory
        val input = listOf(ItemStack(ModItems.RAW_LEAD.get()))
        val output = listOf(ItemStack(ModItems.LEAD_INGOT.get()))
    }
}