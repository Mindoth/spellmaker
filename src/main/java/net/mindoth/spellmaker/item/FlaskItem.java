package net.mindoth.spellmaker.item;

import net.mindoth.spellmaker.registries.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BottleItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class FlaskItem extends BottleItem {

    public FlaskItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if ( hitResult.getType() == HitResult.Type.MISS ) return InteractionResult.PASS;
        else {
            if ( hitResult.getType() == HitResult.Type.BLOCK ) {
                BlockPos pos = hitResult.getBlockPos();
                if ( !level.mayInteract(player, pos) ) return InteractionResult.PASS;
                if ( level.getFluidState(pos).is(FluidTags.WATER) ) {
                    level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
                    return InteractionResult.SUCCESS.heldItemTransformedTo(
                            this.turnBottleIntoItem(itemStack, player, PotionContents.createItemStack(ModItems.ARCANE_POTION.get(), Potions.WATER)));
                }
            }
            return InteractionResult.PASS;
        }
    }
}
