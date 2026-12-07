package com.cbcaddon.addon.util;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

/**
 * Shared "is this one of our projectiles" test.
 *
 * <p><b>Do not use {@code EntityType#toShortString()} here.</b> In 1.21.1 that method
 * returns the substring of the description id after the last {@code '.'}, i.e.
 * {@code "entity.cbcaddon.apfsds_autocannon"} becomes {@code "apfsds_autocannon"} with
 * the namespace stripped. The old
 * {@code getType().toShortString().startsWith("cbcaddon:")} test therefore never
 * matched, which silently disabled the client spawn/move posing fix, the projectile
 * self-destruct mixin, the SABLE render-rotation suppression and the chunk-unload
 * cleanup. Reading the registry key back gives the real {@code cbcaddon:<path>} id.</p>
 */
public final class CBCAddonEntities {

    /** Registry namespace of every entity type registered by this mod. */
    public static final String NAMESPACE = "cbcaddon";

    private CBCAddonEntities() {
    }

    /** True when the entity is one of this mod's projectiles (alive or not). */
    public static boolean isCbcAddon(Entity entity) {
        return entity != null && NAMESPACE.equals(namespaceOf(entity));
    }

    /** True when the entity is one of this mod's projectiles and has not been removed yet. */
    public static boolean isLiveCbcAddon(Entity entity) {
        return entity != null && !entity.isRemoved() && NAMESPACE.equals(namespaceOf(entity));
    }

    private static String namespaceOf(Entity entity) {
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return id == null ? "" : id.getNamespace();
    }
}
