package org.beyondthestars.testone.util

import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.BlockTags
import net.minecraft.tags.ItemTags
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import org.beyondthestars.testone.TestOne

class ModTags {
    public class Blocks {
        companion object {
            fun createTag(name: String): TagKey<Block> {
                return BlockTags.create(ResourceLocation.fromNamespaceAndPath(TestOne.MOD_ID, name))
            }
        }
    }

    public class Items {
        companion object {
            val TRANSFORMABLE_ITEMS: TagKey<Item> = createTag("transformable_items")

            fun createTag(name: String): TagKey<Item> {
                return ItemTags.create(ResourceLocation.fromNamespaceAndPath(TestOne.MOD_ID, name))
            }
        }
    }
}