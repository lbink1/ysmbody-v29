package com.example.ysmbody.data;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.INBTSerializable;

public class PlayerBodyAttachment implements INBTSerializable<CompoundTag> {
    private ItemStack equippedBody = ItemStack.EMPTY;
    private BlockPos lastSafePos = BlockPos.ZERO;
    private String lastSafeDim = "minecraft:overworld";
    private boolean excretionActive = false;
    private int excretionLastDuration = 0;
    private int climaxCooldownTicks = -1;
    private int postClimaxImmunityTicks = 0;
    private boolean charmClimaxActive = false;
    private boolean eggClimaxSustained = false;

    public ItemStack getEquippedBody() {
        return equippedBody;
    }

    public void setEquippedBody(ItemStack stack) {
        this.equippedBody = (stack == null || stack.isEmpty()) ? ItemStack.EMPTY : stack;
    }

    public boolean hasBody() {
        return !equippedBody.isEmpty();
    }

    public BlockPos getLastSafePos() {
        return lastSafePos;
    }

    public String getLastSafeDim() {
        return lastSafeDim;
    }

    public void updateSafePos(BlockPos pos, String dim) {
        this.lastSafePos = pos;
        this.lastSafeDim = dim;
    }

    public boolean isExcretionActive() {
        return excretionActive;
    }

    public void setExcretionActive(boolean excretionActive) {
        this.excretionActive = excretionActive;
    }

    public int getExcretionLastDuration() {
        return excretionLastDuration;
    }

    public void setExcretionLastDuration(int excretionLastDuration) {
        this.excretionLastDuration = excretionLastDuration;
    }

    public int getClimaxCooldownTicks() {
        return climaxCooldownTicks;
    }

    public void setClimaxCooldownTicks(int climaxCooldownTicks) {
        this.climaxCooldownTicks = climaxCooldownTicks;
    }

    public int getPostClimaxImmunityTicks() {
        return postClimaxImmunityTicks;
    }

    public void setPostClimaxImmunityTicks(int postClimaxImmunityTicks) {
        this.postClimaxImmunityTicks = Math.max(0, postClimaxImmunityTicks);
    }

    public boolean isCharmClimaxActive() {
        return charmClimaxActive;
    }

    public void setCharmClimaxActive(boolean charmClimaxActive) {
        this.charmClimaxActive = charmClimaxActive;
    }

    public boolean isEggClimaxSustained() {
        return eggClimaxSustained;
    }

    public void setEggClimaxSustained(boolean eggClimaxSustained) {
        this.eggClimaxSustained = eggClimaxSustained;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        if (!equippedBody.isEmpty()) {
            tag.put("EquippedBody", equippedBody.save(provider));
        }
        tag.putLong("LastSafePos", lastSafePos.asLong());
        tag.putString("LastSafeDim", lastSafeDim);
        tag.putBoolean("ExcretionActive", excretionActive);
        tag.putInt("ExcretionLastDuration", excretionLastDuration);
        tag.putInt("ClimaxCooldownTicks", climaxCooldownTicks);
        tag.putInt("PostClimaxImmunityTicks", postClimaxImmunityTicks);
        tag.putBoolean("CharmClimaxActive", charmClimaxActive);
        tag.putBoolean("EggClimaxSustained", eggClimaxSustained);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        if (tag.contains("EquippedBody")) {
            this.equippedBody = ItemStack.parseOptional(provider, tag.getCompound("EquippedBody"));
        } else {
            this.equippedBody = ItemStack.EMPTY;
        }
        if (tag.contains("LastSafePos")) {
            this.lastSafePos = BlockPos.of(tag.getLong("LastSafePos"));
        }
        if (tag.contains("LastSafeDim")) {
            this.lastSafeDim = tag.getString("LastSafeDim");
        }
        this.excretionActive = tag.getBoolean("ExcretionActive");
        this.excretionLastDuration = tag.getInt("ExcretionLastDuration");
        this.climaxCooldownTicks = tag.contains("ClimaxCooldownTicks") ? tag.getInt("ClimaxCooldownTicks") : -1;
        this.postClimaxImmunityTicks = tag.getInt("PostClimaxImmunityTicks");
        this.charmClimaxActive = tag.getBoolean("CharmClimaxActive");
        this.eggClimaxSustained = tag.getBoolean("EggClimaxSustained");
    }
}
