package org.beyondthestars.testone.item.custom

import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import org.beyondthestars.testone.block.ModBlocks

class ChiselItem(properties: Properties) : Item(properties) {
    companion object {
        private val CHISEL_MAP: Map<Block, Block> = mapOf(
            Blocks.STONE to Blocks.STONE_BRICKS,
            Blocks.END_STONE to Blocks.END_STONE_BRICKS,
            Blocks.DEEPSLATE to Blocks.DEEPSLATE_BRICKS,
            Blocks.GOLD_BLOCK to Blocks.IRON_BLOCK,
            Blocks.IRON_BLOCK to Blocks.STONE,
            Blocks.NETHERRACK to ModBlocks.LEAD_BLOCK.get()
        )
    }

    override fun useOn(context: UseOnContext): InteractionResult {
        val level: Level = context.getLevel()
        val clickedBlock: Block = level.getBlockState(context.getClickedPos()).getBlock()

        if (CHISEL_MAP.containsKey(clickedBlock)) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(context.getClickedPos(), CHISEL_MAP.get(clickedBlock)?.defaultBlockState())

                context.getItemInHand().hurtAndBreak(1,level as ServerLevel,context.player)
                    { item -> context.getPlayer()!!.onEquippedItemBroken(item, EquipmentSlot.MAINHAND)}

                level.playSound(null, context.getClickedPos(), SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS)
            }
        }

        return InteractionResult.SUCCESS
    }

    override fun appendHoverText(stack: ItemStack, context: TooltipContext, tooltipComponents: MutableList<Component?>, tooltipFlag: TooltipFlag) {
        if(Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.beyondthestars.chisel.shift_down"))
        } else if (!Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.beyondthestars.chisel.shift_down"))

        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag)
    }
}