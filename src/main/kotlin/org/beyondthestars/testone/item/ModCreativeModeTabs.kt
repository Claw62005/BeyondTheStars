package org.beyondthestars.testone.item

import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredRegister
import org.beyondthestars.testone.TestOne
import org.beyondthestars.testone.block.ModBlocks
import java.util.function.Supplier

class ModCreativeModeTabs {
    companion object {
        public val CREATIVE_MODE_TAB: DeferredRegister<CreativeModeTab> =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TestOne.MOD_ID)

        public val STARRY_ITEMS_TAB: Supplier<CreativeModeTab> = CREATIVE_MODE_TAB.register("starry_items_tab",
            { ->
                CreativeModeTab.builder().icon({ -> ItemStack(ModItems.LEAD_INGOT.get())})
                    .title(Component.translatable("creativetab.beyondthestars.starry_items"))
                    .displayItems { itemDisplayParameters, output ->
                        output.accept(ModItems.LEAD_INGOT)
                        output.accept(ModItems.RAW_LEAD)
                        output.accept(ModItems.CHISEL)
                        output.accept(ModItems.THERMAL_FOODPACK)
                        output.accept(ModItems.REHYDRATED_STEAK)
                        output.accept(ModItems.FROSTFIRE_ICE)
                        output.accept(ModItems.STARLIGHT_ASHES)
                    }.build()})

        public val STARRY_ORES_TAB: Supplier<CreativeModeTab> = CREATIVE_MODE_TAB.register("starry_ores_tab",
            { ->
                CreativeModeTab.builder().icon({ -> ItemStack(ModItems.LEAD_INGOT.get())})
                    .title(Component.translatable("creativetab.beyondthestars.starry_ores"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TestOne.MOD_ID, "starry_items_tab"))
                    .displayItems { itemDisplayParameters, output ->
                        output.accept(ModBlocks.LEAD_BLOCK)
                        output.accept(ModBlocks.LEAD_ORE)
                        output.accept(ModBlocks.LEAD_DEEPSLATE_ORE)
                        output.accept(ModBlocks.MAGIC_BLOCK)
                }.build()})

        public fun register(eventBus: IEventBus) {
            CREATIVE_MODE_TAB.register(eventBus)
        }
    }
}