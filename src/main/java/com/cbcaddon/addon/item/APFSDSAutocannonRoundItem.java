package com.cbcaddon.addon.item;

import com.cbcaddon.addon.entity.APFSDSAutocannonProjectile;
import com.cbcaddon.addon.init.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import rbasamoyai.createbigcannons.munitions.autocannon.AbstractAutocannonProjectile;
import rbasamoyai.createbigcannons.munitions.autocannon.ap_round.APAutocannonRoundItem;

import java.util.List;

public class APFSDSAutocannonRoundItem extends APAutocannonRoundItem {
    public APFSDSAutocannonRoundItem(Properties properties) {
        super(properties);
    }

    @Override
    public EntityType<?> getEntityType(ItemStack stack) {
        return ModEntities.APFSDS_AUTOCANNON.get();
    }

    @Override
    public AbstractAutocannonProjectile getAutocannonProjectile(ItemStack stack, Level level) {
        APFSDSAutocannonProjectile projectile = ModEntities.APFSDS_AUTOCANNON.get().create(level);
        if (HighVelocitySupport.isHighVelocity(stack)) projectile.setHighVelocity(true);
        return projectile;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (HighVelocitySupport.isHighVelocity(stack))
            tooltip.add(Component.translatable("tooltip.cbcaddon.high_velocity_marker"));

        tooltip.add(Component.translatable("tooltip.cbcaddon.apfsds_round"));
        tooltip.add(Component.translatable("tooltip.cbcaddon.penetration", 9));
    }
}
