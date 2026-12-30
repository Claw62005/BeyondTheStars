package org.beyondthestars.testone.item

import net.minecraft.network.chat.Component
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredItem
import net.neoforged.neoforge.registries.DeferredRegister
import org.beyondthestars.testone.TestOne
import org.beyondthestars.testone.item.custom.ChiselItem
import org.beyondthestars.testone.item.custom.FuelItem

class ModItems {

    companion object {
        val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(TestOne.MOD_ID)

        val LEAD_INGOT: DeferredItem<Item> = ITEMS.register("lead_ingot")
            { -> Item(Item.Properties()) }

        val RAW_LEAD: DeferredItem<Item> = ITEMS.register("raw_lead")
            { -> Item(Item.Properties())}

        val CHISEL: DeferredItem<Item> = ITEMS.register("chisel")
            { -> ChiselItem(Item.Properties().durability(32))}

        val THERMAL_FOODPACK: DeferredItem<Item> = ITEMS.register("thermal_foodpack")
            { -> object : Item(Properties().food(ModFoodProperties.THERMAL_FOODPACK)) {
                override fun appendHoverText(stack: ItemStack, context: TooltipContext, tooltipComponents: MutableList<Component?>,
                                             tooltipFlag: TooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.beyondthestars.thermal_foodpack.tooltip"))
                    super.appendHoverText(stack, context, tooltipComponents, tooltipFlag)
                    }
                }
            }

        val REHYDRATED_STEAK: DeferredItem<Item> = ITEMS.register("rehydrated_steak")
        { ->
            object : Item(Properties().food(ModFoodProperties.REHYDRATED_STEAK)) {
                override fun appendHoverText(
                    stack: ItemStack, context: TooltipContext, tooltipComponents: MutableList<Component?>,
                    tooltipFlag: TooltipFlag
                ) {
                    tooltipComponents.add(Component.translatable("tooltip.beyondthestars.rehydrated_steak.tooltip"))
                    super.appendHoverText(stack, context, tooltipComponents, tooltipFlag)
                }
            }
        }
        val FROSTFIRE_ICE: DeferredItem<Item> = ITEMS.register("frostfire_ice")
            { -> FuelItem(Item.Properties(), 800)}
        val STARLIGHT_ASHES: DeferredItem<Item> = ITEMS.register("starlight_ashes")
        { -> Item(Item.Properties())}

        public fun register(eventBus: IEventBus) {
            ITEMS.register(eventBus)

        }
    }

}