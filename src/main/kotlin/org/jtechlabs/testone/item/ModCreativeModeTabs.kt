package org.jtechlabs.testone.item

import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredRegister
import org.jtechlabs.testone.TestOne
import org.jtechlabs.testone.block.ModBlocks
import java.util.function.Supplier

class ModCreativeModeTabs {
    companion object {
        public val CREATIVE_MODE_TAB: DeferredRegister<CreativeModeTab> =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TestOne.MOD_ID)

        public val BISMUTH_ITEMS_TAB: Supplier<CreativeModeTab> = CREATIVE_MODE_TAB.register("bismuth_items_tab",
            { ->
                CreativeModeTab.builder().icon({ -> ItemStack(ModItems.BISMUTH.get())})
                    .title(Component.translatable("creativetab.jtechlabstestone.bismuth_items"))
                    .displayItems { itemDisplayParameters, output ->
                        output.accept(ModItems.BISMUTH)
                        output.accept(ModItems.RAW_BISMUTH)
                        output.accept(ModItems.CHISEL)
                        output.accept(ModItems.RADISH)
                        output.accept(ModItems.FROSTFIRE_ICE)
                        output.accept(ModItems.STARLIGHT_ASHES)
                    }.build()})

        public val BISMUTH_BLOCKS_TAB: Supplier<CreativeModeTab> = CREATIVE_MODE_TAB.register("bismuth_blocks_tab",
            { ->
                CreativeModeTab.builder().icon({ -> ItemStack(ModItems.BISMUTH.get())})
                    .title(Component.translatable("creativetab.jtechlabstestone.bismuth_blocks"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TestOne.MOD_ID, "bismuth_items_tab"))
                    .displayItems { itemDisplayParameters, output ->
                        output.accept(ModBlocks.BISMUTH_BLOCK)
                        output.accept(ModBlocks.BISMUTH_ORE)
                        output.accept(ModBlocks.BISMUTH_DEEPSLATE_ORE)
                        output.accept(ModBlocks.MAGIC_BLOCK)
                }.build()})

        public fun register(eventBus: IEventBus) {
            CREATIVE_MODE_TAB.register(eventBus)
        }
    }
}