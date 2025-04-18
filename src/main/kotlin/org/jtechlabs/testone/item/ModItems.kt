package org.jtechlabs.testone.item

import net.minecraft.network.chat.Component
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.neoforged.bus.EventBus
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredItem
import net.neoforged.neoforge.registries.DeferredRegister
import org.jtechlabs.testone.TestOne
import java.util.function.Supplier
import org.jtechlabs.testone.item.custom.ChiselItem
import org.jtechlabs.testone.item.custom.FuelItem

class ModItems {

    companion object {
        val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(TestOne.MOD_ID)

        val BISMUTH: DeferredItem<Item> = ITEMS.register("bismuth")
            { -> Item(Item.Properties()) }

        val RAW_BISMUTH: DeferredItem<Item> = ITEMS.register("raw_bismuth")
            { -> Item(Item.Properties())}

        val CHISEL: DeferredItem<Item> = ITEMS.register("chisel")
            { -> ChiselItem(Item.Properties().durability(32))}

        val RADISH: DeferredItem<Item> = ITEMS.register("radish")
            { -> object : Item(Item.Properties().food(ModFoodProperties.RADISH)) {
                override fun appendHoverText(stack: ItemStack, context: TooltipContext, tooltipComponents: MutableList<Component?>,
                                             tooltipFlag: TooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.jtechlabstestone.radish.tooltip"))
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