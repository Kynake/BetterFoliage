package mods.betterfoliage.utils;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class ClassUtils {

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
}
