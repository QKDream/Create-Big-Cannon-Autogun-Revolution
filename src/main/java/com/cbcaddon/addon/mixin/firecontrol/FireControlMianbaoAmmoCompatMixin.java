package com.cbcaddon.addon.mixin.firecontrol;

import com.cbcaddon.addon.item.HighVelocityAutocannonCartridgeItem;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rbasamoyai.createbigcannons.munitions.autocannon.AutocannonCartridgeItem;
import rbasamoyai.createbigcannons.munitions.autocannon.ammo_container.AutocannonAmmoContainerItem;

/**
 * Create: Fire Control ("机械动力：先进火控") adapts the Mianbao autocannon to Create
 * Big Cannons, but its ammo check hard-codes a namespace whitelist:
 *
 * <pre>
 * private static boolean isOriginalCbcAutocannonRound(ItemStack stack) {
 *     return stack.getItem() instanceof AutocannonAmmoItem
 *         &amp;&amp; "createbigcannons".equals(BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace());
 * }
 * </pre>
 *
 * <p>so {@code cbcaddon:high_velocity_autocannon_cartridge} is rejected when loading a
 * magazine, when inserting through automation and when firing. We only widen that check
 * for our own, <em>filled</em> cartridge - nothing else changes, and the mod stays
 * optional thanks to {@code @Pseudo} + the {@link com.cbcaddon.addon.mixin.CBCAddonMixinPlugin}
 * gate + {@code require = 0}.</p>
 *
 * <p>Since 2.8fix4 new high-velocity rounds can also be made from a vanilla CBC cartridge
 * (the marker lives on the round), which needs no mixin at all. This class only exists so
 * cartridges crafted before that change (and the old assembly path) keep working.</p>
 */
@Pseudo
@Mixin(targets = "com.hooya.stabilizedturret.compat.mianbao.MianbaoMountedAutocannonContraption", remap = false)
public abstract class FireControlMianbaoAmmoCompatMixin {

    @Inject(method = "isOriginalCbcAutocannonRound", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void cbcaddon$acceptOwnCartridge(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (isFilledOwnCartridge(stack)) cir.setReturnValue(true);
    }

    @Inject(method = "isOriginalCbcAmmoContainer", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void cbcaddon$acceptContainerWithOwnCartridges(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!(stack.getItem() instanceof AutocannonAmmoContainerItem)) return;
        if (isAllowedContent(AutocannonAmmoContainerItem.getMainAmmoStack(stack))
                && isAllowedContent(AutocannonAmmoContainerItem.getTracerAmmoStack(stack))) {
            cir.setReturnValue(true);
        }
    }

    private static boolean isAllowedContent(ItemStack stack) {
        return stack.isEmpty() || isFilledOwnCartridge(stack) || isVanillaCbcStack(stack);
    }

    private static boolean isFilledOwnCartridge(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getItem() instanceof HighVelocityAutocannonCartridgeItem
                && AutocannonCartridgeItem.hasProjectile(stack);
    }

    private static boolean isVanillaCbcStack(ItemStack stack) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id != null && "createbigcannons".equals(id.getNamespace());
    }
}
