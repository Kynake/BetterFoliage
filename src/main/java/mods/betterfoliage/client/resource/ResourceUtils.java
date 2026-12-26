package mods.betterfoliage.client.resource;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.FallbackResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;

import org.apache.commons.lang3.StringUtils;

import com.google.common.collect.Lists;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.client.resource.generators.TextureGenerator;
import mods.betterfoliage.utils.ClassUtils;

public class ResourceUtils {

    public static SimpleReloadableResourceManager getResourceManager() {
        return (SimpleReloadableResourceManager) Minecraft.getMinecraft()
            .getResourceManager();
    }

    public static IResource getResource(ResourceLocation location) throws IOException {
        return getResourceManager().getResource(location);
    }

    public static List<IResourcePack> getResourcePacksWithDomain(String domain) {
        Map<String, FallbackResourceManager> resourceManagers = getResourceManager().domainResourceManagers;

        if (!resourceManagers.containsKey(domain)) return Collections.emptyList();

        FallbackResourceManager resourceManager = resourceManagers.get(domain);
        if (resourceManager.resourcePacks.isEmpty()) return Collections.emptyList();

        return Lists.reverse(resourceManager.resourcePacks);
    }

    public static List<InputStream> findAllResourcesAtLocation(ResourceLocation location) {
        List<IResourcePack> packs = getResourcePacksWithDomain(location.getResourceDomain());

        if (packs.isEmpty()) return Collections.emptyList();

        ArrayList<InputStream> files = new ArrayList<>(packs.size());
        for (IResourcePack pack : packs) {
            if (pack.resourceExists(location)) {
                try {
                    files.add(pack.getInputStream(location));
                } catch (IOException e) {
                    BetterFoliageMod.log.error(
                        "Error trying to fetch {} from pack {}: {}",
                        location,
                        pack.getPackName(),
                        e.getMessage());
                }
            }
        }

        files.trimToSize();
        return files;
    }

    public static boolean resourceExists(ResourceLocation location) {
        List<IResourcePack> packs = getResourcePacksWithDomain(location.getResourceDomain());
        for (IResourcePack pack : packs) {
            if (pack.resourceExists(location)) return true;
        }

        return false;
    }

    public static Set<ResourceLocation> findResourcesWithPattern(String domain, String prefix, String suffix) {
        Set<ResourceLocation> res = ClassUtils.newSet();

        List<IResourcePack> packs = getResourcePacksWithDomain(domain);
        for (IResourcePack pack : packs) {
            // Ignore mod's own generated packs
            if (pack instanceof TextureGenerator) continue;

            // Normal resource packs
            if (pack instanceof AbstractResourcePack abstractPack) {
                File packFile = abstractPack.resourcePackFile;
                if (packFile.isDirectory()) {
                    addFromFolderIfPossible(packFile, domain, prefix, suffix, res, "");
                } else if (packFile.isFile()) {
                    try (ZipFile zip = new ZipFile(packFile)) {
                        addFromZipIfPossible(zip, domain, prefix, suffix, res);
                    } catch (IOException e) {
                        BetterFoliageMod.log.error("Error reading zip file in pattern search", e);
                    }
                }
                continue;
            }

            // MC's default textures (mapped in memory)
            if (pack instanceof DefaultResourcePack) {
                BetterFoliageMod.log.warn("DefaultResourcePack objects not supported");
                continue;
            }

            // Others
            BetterFoliageMod.log.error(
                "Unsupported IResourcePack implementation: {}",
                pack.getClass()
                    .getCanonicalName());
        }

        ClassUtils.tryTrim(res);
        return res;
    }

    public static boolean isMcMeta(ResourceLocation location) {
        return location.getResourcePath()
            .endsWith(".mcmeta");
    }

    public static boolean isPropertiesFile(ResourceLocation location) {
        return location.getResourcePath()
            .endsWith(".cfg");
    }

    public static ResourceLocation getResourceMcMeta(ResourceLocation base) {
        if (isMcMeta(base)) {
            return base;
        }

        return new ResourceLocation(base.getResourceDomain(), base.getResourcePath() + ".mcmeta");
    }

    public static ResourceLocation getBaseForMcMeta(ResourceLocation mcMeta) {
        int endIndex = mcMeta.getResourcePath()
            .lastIndexOf(".mcmeta");
        return endIndex > 0 ? new ResourceLocation(
            mcMeta.getResourceDomain(),
            mcMeta.getResourcePath()
                .substring(0, endIndex))
            : mcMeta;
    }

    public static boolean resourceHasMcMeta(ResourceLocation location) {
        if (isMcMeta(location)) return false;

        List<IResourcePack> resourcePacks = getResourcePacksWithDomain(location.getResourceDomain());
        for (IResourcePack pack : resourcePacks) {
            if (pack.resourceExists(location)) {
                // Only the highest priority asset dictates whether it'll use a .mcmeta file or not
                return pack.resourceExists(getResourceMcMeta(location));
            }
        }

        return false;
    }

    public static String convertToSpriteName(ResourceLocation location) {
        return convertToSpriteName(location, location.getResourceDomain());
    }

    /// Strips "textures/blocks/" and ".png" from the beginning and end of a resource's location.
    public static String convertToSpriteName(ResourceLocation location, String domain) {
        String name = location.getResourcePath();
        if (name.startsWith("textures/")) {
            name = name.substring(9);
        }

        if (name.startsWith("blocks/")) {
            name = name.substring(7);
        }

        int endIndex = name.lastIndexOf('.');

        return domain + ":" + name.substring(0, endIndex);
    }

    public static ResourceLocation convertToResourceLocation(IIcon sprite) {
        ResourceLocation partial = new ResourceLocation(sprite.getIconName());
        return new ResourceLocation(
            partial.getResourceDomain(),
            "textures/blocks/" + partial.getResourcePath() + ".png");
    }

    /// Include the other mod's domain as part of the new resource path,
    /// to prevent overlaps in case two mods have equally named textures.
    public static ResourceLocation convertToPrefixedDomain(String domain, ResourceLocation original) {
        String originalPath = original.getResourcePath();

        String path = "";

        if (originalPath.startsWith("textures/")) {
            originalPath = originalPath.substring(9);
            path = "textures/";
        }

        if (originalPath.startsWith("blocks/")) {
            originalPath = originalPath.substring(7);
            path += "blocks/";
        }

        path += original.getResourceDomain() + "/" + originalPath;
        return new ResourceLocation(domain, path);
    }

    /// Given a set of multiple properties.cfg files at a location, assemble a list of non-comment, non-empty unique
    /// filters from all files, ordered by resourcepack priority.
    /// Each resource file's lines will be sorted such that blocking filters will have priority over non-blocking ones
    public static List<String> assembleFiltersByResource(ResourceLocation location) {
        if (!isPropertiesFile(location)) {
            BetterFoliageMod.log.error("Failed to read properties: {} is not a properties file.", location);
            return Collections.emptyList();
        }

        List<InputStream> files = findAllResourcesAtLocation(location);
        if (files.isEmpty()) return Collections.emptyList();

        Set<String> found = ClassUtils.newSet();
        List<String> lines = new ArrayList<>();

        List<String> blockingFileFilters = new ArrayList<>();
        List<String> standardFileFilters = new ArrayList<>();

        for (InputStream is : files) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!isCommentOrEmpty(line) && !found.contains(line)) {
                        found.add(line);
                        if (line.startsWith("-")) {
                            blockingFileFilters.add(line);
                        } else {
                            standardFileFilters.add(line);
                        }
                    }
                }

                lines.addAll(blockingFileFilters);
                blockingFileFilters.clear();

                lines.addAll(standardFileFilters);
                standardFileFilters.clear();
            } catch (IOException e) {
                BetterFoliageMod.log
                    .error("Failed to read InputStream for ResourceLocation {}. {}", location, e.getMessage());
            }
        }

        return lines;
    }

    /// Given a set of multiple properties.cfg files at a location, assemble a list of unique "key=value" properties.
    public static Map<String, String> assemblePropertiesByResource(ResourceLocation location) {
        if (!isPropertiesFile(location)) {
            BetterFoliageMod.log.error("Failed to read properties: {} is not a properties file.", location);
            return Collections.emptyMap();
        }

        List<InputStream> files = findAllResourcesAtLocation(location);
        if (files.isEmpty()) return Collections.emptyMap();

        Map<String, String> properties = ClassUtils.newMap();

        for (InputStream is : files) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    parsePropertyLine(line, properties);
                }
            } catch (IOException e) {
                BetterFoliageMod.log
                    .error("Failed to read InputStream for ResourceLocation {}. {}", location, e.getMessage());
            }
        }

        ClassUtils.tryTrim(properties);
        return properties;
    }

    private static void parsePropertyLine(String line, Map<String, String> outputMap) {
        if (isCommentOrEmpty(line)) return;

        line = line.trim();

        String[] parts = StringUtils.split(line, "=");
        if (parts == null || parts.length != 2) {
            BetterFoliageMod.log.warn("Skipping unparseable line: {}", line);
            return;
        }

        String key = parts[0].trim();

        if (key.isEmpty()) {
            BetterFoliageMod.log.warn("Skipping unparseable key in line: {}", line);
            return;
        }

        String value = parts[1].trim();
        if (value.isEmpty()) {
            BetterFoliageMod.log.warn("Skipping unparseable value in line: {}", line);
            return;
        }

        if (outputMap.containsKey(key)) {
            BetterFoliageMod.log
                .debug("Skipping existing key: {}. Original: {}, New: {}", key, outputMap.get(key), value);
            return;
        }

        outputMap.put(key, value);
    }

    public static boolean isCommentOrEmpty(final String line) {
        if (line == null) {
            return true;
        }

        final int length = line.length();
        for (int i = 0; i < length; i++) {
            final char lineChar = line.charAt(i);
            if (lineChar <= ' ') continue;

            return switch (lineChar) {
                case '#', '!' -> true;
                case '/' -> i < length - 1 && line.charAt(i + 1) == '/';
                default -> false;
            };
        }

        return true;
    }

    private static void addFromFolderIfPossible(File dir, String domain, String prefix, String suffix,
        Set<ResourceLocation> output, String basePath) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    String path = basePath + file.getName() + "/";
                    addFromFolderIfPossible(file, domain, prefix, suffix, output, path);
                } else if (file.isFile()) {
                    String fileName = basePath + file.getName();
                    addMatchingFiles(fileName, domain, prefix, suffix, output);
                }
            }
        }
    }

    private static void addFromZipIfPossible(ZipFile zipFile, String domain, String prefix, String suffix,
        Set<ResourceLocation> output) {
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            ZipEntry entry = entries.nextElement();
            if (entry.isDirectory()) {
                continue;
            }
            addMatchingFiles(entry.getName(), domain, prefix, suffix, output);
        }
    }

    private static void addMatchingFiles(String filePath, String domain, String prefix, String suffix,
        Set<ResourceLocation> output) {
        String rootPrefix = "assets/" + domain + "/";
        if (!(filePath.startsWith(rootPrefix + prefix) && filePath.endsWith(suffix))) {
            return;
        }

        String resourcePath = filePath.substring(rootPrefix.length());

        output.add(new ResourceLocation(domain, resourcePath));
    }
}
