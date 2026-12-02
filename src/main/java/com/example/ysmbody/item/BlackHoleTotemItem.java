package com.example.ysmbody.item;

import com.example.ysmbody.YsmBodyMod;
import com.example.ysmbody.data.BodyContents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BlackHoleTotemItem extends Item {
    public BlackHoleTotemItem(Properties properties) {
        super(properties);
    }

    public static ItemStack tryActivateOnBodyStack(ServerPlayer player, ItemStack totemStack, ItemStack bodyStack) {
        if (totemStack == null || !totemStack.is(YsmBodyMod.BLACK_HOLE_TOTEM.get())) return null;
        if (bodyStack == null || !bodyStack.is(YsmBodyMod.BODY_SHELL.get())) return null;

        BodyContents contents = bodyStack.get(YsmBodyMod.BODY_CONTENTS.get());
        if (contents == null || contents.blackHoleActive()) return null;

        ItemStack updated = bodyStack.copy();
        updated.set(YsmBodyMod.BODY_CONTENTS.get(), contents.withBlackHoleActive(true));
        if (!player.getAbilities().instabuild) {
            totemStack.shrink(1);
        }
        return updated;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack totemStack = player.getItemInHand(hand);
        InteractionHand otherHand = (hand == InteractionHand.MAIN_HAND) ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        ItemStack otherStack = player.getItemInHand(otherHand);

        if (otherStack.is(YsmBodyMod.BODY_SHELL.get())) {
            if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
                ItemStack updated = tryActivateOnBodyStack(serverPlayer, totemStack, otherStack);
                if (updated != null) {
                    serverPlayer.setItemInHand(otherHand, updated);
                }
            }
            return InteractionResultHolder.sidedSuccess(totemStack, level.isClientSide);
        }
        return InteractionResultHolder.pass(totemStack);
    }
}
