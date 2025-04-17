package org.jtechlabs.testone.block

import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.DropExperienceBlock
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.common.data.SoundDefinition
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredRegister
import org.jtechlabs.testone.TestOne
import org.jtechlabs.testone.block.custom.MagicBlock
import org.jtechlabs.testone.item.ModItems
import java.util.function.Supplier

class ModBlocks {
    companion object {
        val BLOCKS: DeferredRegister.Blocks =
            DeferredRegister.createBlocks(TestOne.MOD_ID)

        // blocks
        public val BISMUTH_BLOCK: DeferredBlock<Block> = registerBlock("bismuth_block",
            { -> Block(BlockBehaviour.Properties.of()
                .strength(4f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)) })

        public val BISMUTH_ORE: DeferredBlock<Block> = registerBlock("bismuth_ore",
            { -> DropExperienceBlock(UniformInt.of(2, 4),
                BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops().
                sound(SoundType.STONE)) })

        public val BISMUTH_DEEPSLATE_ORE: DeferredBlock<Block> = registerBlock("bismuth_deepslate_ore",
            { -> DropExperienceBlock(UniformInt.of(3, 6),
                BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().
                sound(SoundType.DEEPSLATE)) })

        public val MAGIC_BLOCK: DeferredBlock<Block> = registerBlock("magic_block",
            { -> MagicBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()) })

        // functions to help with block creation
        private fun <T : Block> registerBlock(name: String, block: Supplier<T>): DeferredBlock<T> {
            val toReturn: DeferredBlock<T> = BLOCKS.register(name, block)
            registerBlockItem(name, toReturn)
            return toReturn
        }

        private fun <T : Block> registerBlockItem(name: String, block: DeferredBlock<T>) {
            ModItems.ITEMS.register(name, { -> BlockItem(block.get(), Item.Properties())})
        }

        public fun register(eventBus: IEventBus) {
            BLOCKS.register(eventBus)
        }
    }
}