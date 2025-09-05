package com.qdd.halo.cap;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.INBTSerializable;

public class HaloData implements INBTSerializable<CompoundTag> {
    private boolean haloopen = false;

    public boolean haloopen() {
        return this.haloopen;
    }

    public void sethaloopen(boolean haloopen) {
        this.haloopen = haloopen;
    }


    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("haloopen", haloopen);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        haloopen = tag.getBoolean("haloopen");
    }
}
