package com.cbcaddon.addon.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;

/**
 * The "high velocity" marker is stored on the <b>round</b> (CUSTOM_DATA key
 * {@code high_velocity}), not on the cartridge that wraps it.
 *
 * <p>Why: a cartridge is just a container - CBC's
 * {@code AutocannonCartridgeItem#getAutocannonProjectile} reads the projectile
 * component and delegates to the round item, so any round can carry the marker
 * with it. Several CBC addons however only accept cartridges whose item id is in
 * the {@code createbigcannons} namespace (notably the Create: Fire Control
 * adapter for the Mianbao autocannon, which hard-codes
 * {@code "createbigcannons".equals(itemNamespace)} for both the cartridge and the
 * contents of an ammo box). Keeping the marker on the round means the outer
 * cartridge can stay a vanilla CBC one, so high-velocity rounds keep working in
 * those cannons as well as in CBC's own.</p>
 */
public final class HighVelocitySupport {

    /** NBT key inside {@link DataComponents#CUSTOM_DATA}, same style as {@code soul_fire}. */
    public static final String KEY = "high_velocity";

    /** Registry namespace of this mod; only our own rounds know how to read the marker. */
    public static final String MOD_NAMESPACE = "cbcaddon";

    private HighVelocitySupport() {
    }

    /** True when this round stack is marked as high velocity. */
    public static boolean isHighVelocity(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).contains(KEY);
    }

    /**
     * True when the stack is one of this mod's autocannon rounds. Cartridges holding
     * foreign rounds must not be "upgraded": the marker would be stored but no code would
     * read it, so the player would only lose gunpowder.
     */
    public static boolean isCbcAddonRound(ItemStack stack) {
        if (stack.isEmpty()) return false;
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id != null && MOD_NAMESPACE.equals(id.getNamespace());
    }

    /** Returns a copy of {@code stack} (count 1) that carries the high-velocity marker. */
    public static ItemStack mark(ItemStack stack) {
        ItemStack copy = stack.copy();
        copy.setCount(1);
        CompoundTag tag = copy.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putBoolean(KEY, true);
        copy.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        return copy;
    }

    /**
     * Doubles the penetration of a ballistic profile while leaving every other field
     * (gravity, drag, toughness, deflection) untouched. Used by the projectiles so a
     * high-velocity round also hits armour twice as hard.
     */
    public static BallisticPropertiesComponent scalePenetration(BallisticPropertiesComponent base, boolean highVelocity) {
        if (!highVelocity || base == null) return base;
        return new BallisticPropertiesComponent(
                base.gravity(), base.drag(), base.isQuadraticDrag(),
                base.durabilityMass(),
                base.penetration() * 2.0F,
                base.toughness(),
                base.deflection());
    }
}
