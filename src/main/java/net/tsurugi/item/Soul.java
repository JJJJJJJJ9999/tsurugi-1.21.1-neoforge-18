package net.tsurugi.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/** The "has a soul" mark on a briefcase. */
public final class Soul {
    private static final String KEY = "TsurugiSoul";

    private Soul() {}

    public static boolean has(ItemStack s) {
        return s.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBoolean(KEY);
    }

    public static void set(ItemStack s) {
        CustomData.update(DataComponents.CUSTOM_DATA, s, t -> t.putBoolean(KEY, true));
    }
}
