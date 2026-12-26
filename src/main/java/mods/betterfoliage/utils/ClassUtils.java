package mods.betterfoliage.utils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;

public final class ClassUtils {

    public static final boolean isFastUtilsLoaded = isClassLoaded("it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap")
        && isClassLoaded("it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap")
        && isClassLoaded("it.unimi.dsi.fastutil.objects.ObjectOpenHashSet");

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
        if (isFastUtilsLoaded && map instanceof Object2ObjectOpenHashMap<?, ?> fastUtilsMap) {
            fastUtilsMap.trim();
        }
    }

    // Sets
    public static <K> Set<K> newSet() {
        return newSet(16);
    }

    public static <K> Set<K> newSet(int initialCapacity) {
        if (isFastUtilsLoaded) {
            return new ObjectOpenHashSet<>(initialCapacity);
        }
        return new HashSet<>(initialCapacity);
    }

    public static void tryTrim(Set<?> set) {
        if (isFastUtilsLoaded && set instanceof ObjectOpenHashSet<?> fastUtilsSet) {
            fastUtilsSet.trim();
        }
    }
}
