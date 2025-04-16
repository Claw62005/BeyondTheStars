package org.jtechlabs.testone.block

import jdk.incubator.vector.VectorOperators.Test
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredRegister
import org.jtechlabs.testone.TestOne
import org.jtechlabs.testone.item.ModItems.Companion.ITEMS

class ModBlock {
    companion object {
        val BLOCKS: DeferredRegister.Blocks =
            DeferredRegister.createBlocks(TestOne.MOD_ID)




        public fun register(eventBus: IEventBus) {
            BLOCKS.register(eventBus)
        }
    }
}