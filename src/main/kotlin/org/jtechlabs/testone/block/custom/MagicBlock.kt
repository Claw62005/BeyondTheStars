package org.jtechlabs.testone.block.custom

import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult
import org.jtechlabs.testone.item.ModItems

class MagicBlock(properties: Properties) : Block(properties) {
    companion object {}

    override fun useWithoutItem(state: BlockState, level: Level, pos: BlockPos, player: Player,
                                hitResult: BlockHitResult): InteractionResult {

        level.playSound(player, pos, SoundEvents.AMETHYST_CLUSTER_PLACE, SoundSource.BLOCKS, 1f, 1f)
        return InteractionResult.SUCCESS
    }

    override fun stepOn(level: Level, pos: BlockPos, state: BlockState, entity: Entity) {

        val itemEntity = entity as? ItemEntity
        if (itemEntity != null) {
            if (itemEntity.getItem().getItem() == ModItems.RAW_BISMUTH.get()) {
                itemEntity.setItem(ItemStack(Items.DIAMOND, itemEntity.getItem().getCount()))
            }

            else if (itemEntity.getItem().getItem() == Items.DANDELION) {
                itemEntity.setItem(ItemStack(Items.WITHER_ROSE, itemEntity.getItem().getCount()))
            }
        }

        super.stepOn(level, pos, state, entity)
    }

    override fun appendHoverText(
        stack: ItemStack, context: Item.TooltipContext, tooltipComponents: MutableList<Component?>, tooltipFlag: TooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.jtechlabstestone.magic_block.tooltip"))
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag)
    }

}