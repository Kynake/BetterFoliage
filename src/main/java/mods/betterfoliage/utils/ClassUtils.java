package mods.betterfoliage.utils;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;

public final class ClassUtils {

    public static final boolean isFastUtilsLoaded = isClassLoaded("it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap")
        && isClassLoaded("it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap");

    public static @Nullable Class<?> getClass(@Nonnull String targetClass) {
        try {
            return Class.forName(targetClass);
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static boolean isClassLoaded(@Nonnull String targetClass) {
        return getClass(targetClass) != null;
    }

    // Maps
    public static <K, V> Map<K, V> newMap() {
        return newMap(16);
    }

    public static <K, V> Map<K, V> newMap(int initialCapacity) {
        if (isFastUtilsLoaded) {
            return new Object2ObjectOpenHashMap<>(initialCapacity);
        }
        return new HashMap<>(initialCapacity);
    }

    public static void tryTrim(Map<?, ?> map) {
        if (isFastUtilsLoaded && map instanceof Object2ObjectOpenHashMap<?, ?>fastUtilsMap) {
            fastUtilsMap.trim();
        }
    }
}
