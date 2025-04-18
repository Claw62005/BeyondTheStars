package org.jtechlabs.testone.item

import net.minecraft.world.item.Item
import net.neoforged.bus.EventBus
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredItem
import net.neoforged.neoforge.registries.DeferredRegister
import org.jtechlabs.testone.TestOne
import java.util.function.Supplier
import org.jtechlabs.testone.item.custom.ChiselItem

class ModItems {

    companion object {
        val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(TestOne.MOD_ID)

        val BISMUTH: DeferredItem<Item> = ITEMS.register("bismuth")
            { -> Item(Item.Properties()) }

        val RAW_BISMUTH: DeferredItem<Item> = ITEMS.register("raw_bismuth")
            { -> Item(Item.Properties())}

        val CHISEL: DeferredItem<Item> = ITEMS.register("chisel")
            { -> ChiselItem(Item.Properties().durability(32))}

        val RADISH: DeferredItem<Item> = ITEMS.register("radish",
            { -> Item(Item.Properties().food(ModFoodProperties.RADISH)) })

        public fun register(eventBus: IEventBus) {
            ITEMS.register(eventBus)

        }
    }

}