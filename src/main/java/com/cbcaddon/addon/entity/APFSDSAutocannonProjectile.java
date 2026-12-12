package com.cbcaddon.addon.entity;

import com.cbcaddon.addon.item.HighVelocitySupport;
import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import rbasamoyai.createbigcannons.munitions.autocannon.ap_round.APAutocannonProjectile;

public class APFSDSAutocannonProjectile extends APAutocannonProjectile {
    private boolean highVelocity = false;
    private boolean highVelocityBoost;

    public APFSDSAutocannonProjectile(EntityType<? extends APFSDSAutocannonProjectile> type, Level level) {
        super(type, level);
    }

    public void setHighVelocity(boolean hv) {
        this.highVelocity = hv;
        this.highVelocityBoost = hv;
    }

    @Override
    public void tick() {
        if (this.highVelocityBoost && this.tickCount == 0) {
            this.setDeltaMovement(this.getDeltaMovement().scale(2.0));
            this.highVelocityBoost = false;
        }
        super.tick();
        if (!this.isInGround() && this.getDeltaMovement().lengthSqr() > 0.001) {
            this.setOrientation(this.getDeltaMovement());
        }
    }

    @Override
    protected BallisticPropertiesComponent getBallisticProperties() {
        return HighVelocitySupport.scalePenetration(super.getBallisticProperties(), this.highVelocity);
    }
}
