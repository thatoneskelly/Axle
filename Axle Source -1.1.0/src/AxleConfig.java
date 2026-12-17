// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
/**
 * Loads and validates Axle.cfg, preserves configured block IDs, and performs one-time automatic allocation against the final registries.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleConfig {
    public static final String CONFIG_FILE_NAME = "Axle.cfg";
    public static final int CONFIG_VERSION = 2;
    public static final int MAX_BLOCK_ID = 4095;
    public static final String ALLOCATION_MODE_AUTO = "auto";
    public static final String ALLOCATION_MODE_FIXED = "fixed";
    public static final int WOOD_STAIRS_COUNT = 3;
    public static final int LEGACY_MIXED_BLOCK_COUNT = 7;
    public static final int WOOL_STONE_MIXED_BLOCK_COUNT = 12;
    public static final int WOOL_WOOD_MIXED_BLOCK_COUNT = 8;
    public static final int WOOL_ONLY_MIXED_BLOCK_COUNT = 15;
    public static final int MIXED_DOUBLE_SLAB_BLOCK_COUNT = 43;
    public static final int WOOL_STAIR_COUNT = 16;
    public static final int WOOL_SINGLE_SLAB_COUNT = 2;
    private static final int DEFAULT_WOOD_STAIRS_FIRST_ID = 125;
    private static final int DEFAULT_WOOD_SINGLE_SLAB_ID = 128;
    private static final int DEFAULT_WOOD_DOUBLE_SLAB_ID = 129;
    private static final int DEFAULT_LEGACY_MIXED_FIRST_ID = 130;
    private static final int DEFAULT_WOOD_ONLY_MIXED_ID = 137;
    private static final int DEFAULT_WOOL_STONE_MIXED_FIRST_ID = 138;
    private static final int DEFAULT_WOOL_WOOD_MIXED_FIRST_ID = 150;
    private static final int DEFAULT_WOOL_ONLY_MIXED_FIRST_ID = 158;
    private static final int DEFAULT_WOOL_STAIRS_FIRST_ID = 173;
    private static final int DEFAULT_WOOL_SINGLE_SLAB_FIRST_ID = 189;
    private static final int DEFAULT_WOOL_DOUBLE_SLAB_ID = 191;
    private static final int AUTOMATIC_SEARCH_START_ID = 192;
    private static final String[] GROUP_KEYS = new String[]{"block.woodStairs.first", "block.woodSingleSlab", "block.woodDoubleSlab", "block.mixedSlabs.legacy.first", "block.mixedSlabs.woodOnly", "block.mixedSlabs.woolStone.first", "block.mixedSlabs.woolWood.first", "block.mixedSlabs.woolOnly.first", "block.woolStairs.first", "block.woolSingleSlabs.first", "block.woolDoubleSlab"};
    private static final String[] GROUP_NAMES = new String[]{"wood stairs", "wood single slab", "wood double slab", "legacy mixed slabs", "wood-only mixed slab", "wool/stone mixed slabs", "wool/wood mixed slabs", "wool-only mixed slabs", "wool stairs", "wool single slabs", "wool double slab"};
    private static final int[] GROUP_LENGTHS = new int[]{3, 1, 1, 7, 1, 12, 8, 15, 16, 2, 1};
    public static int WOOD_STAIRS_FIRST_ID = 125;
    public static int WOOD_SINGLE_SLAB_ID = 128;
    public static int WOOD_DOUBLE_SLAB_ID = 129;
    public static int LEGACY_MIXED_FIRST_ID = 130;
    public static int WOOD_ONLY_MIXED_ID = 137;
    public static int WOOL_STONE_MIXED_FIRST_ID = 138;
    public static int WOOL_WOOD_MIXED_FIRST_ID = 150;
    public static int WOOL_ONLY_MIXED_FIRST_ID = 158;
    public static int WOOL_STAIRS_FIRST_ID = 173;
    public static int WOOL_SINGLE_SLAB_FIRST_ID = 189;
    public static int WOOL_DOUBLE_SLAB_ID = 191;
    private static boolean loaded;
    private static File loadedFile;
    private static Properties loadedProperties;
    private static String allocationMode;

    private AxleConfig() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    /** Loads Axle.cfg once, before any Axle block is registered. */
    public static synchronized File load() {
        boolean bl;
        if (loaded) {
            return loadedFile;
        }
        File file = new File(new File("config"), CONFIG_FILE_NAME).getAbsoluteFile();
        Properties properties = new Properties();
        boolean bl2 = bl = !file.isFile();
        try {
            if (!bl) {
                try (FileInputStream fileInputStream = new FileInputStream(file);){
                    properties.load(fileInputStream);
                }
            }
            bl2 |= AxleConfig.migrateConfig(properties, bl);
            int n = properties.size();
            AxleConfig.applyProperties(properties);
            if (properties.size() != n) {
                bl2 = true;
            }
            if (bl2) {
                AxleConfig.storeProperties(properties, file);
            }
        }
        catch (Exception exception) {
            throw new IllegalStateException("Could not load or validate " + file + ": " + exception.getMessage(), exception);
        }
        loaded = true;
        loadedFile = file;
        loadedProperties = properties;
        return file;
    }

    private static boolean migrateConfig(Properties properties, boolean bl) {
        boolean bl2 = false;
        String string = properties.getProperty("config.version");
        if (string == null) {
            if (!bl) {
                throw new IllegalArgumentException("Existing Axle configuration has no config.version marker");
            }
            properties.setProperty("config.version", Integer.toString(2));
            properties.setProperty("allocation.mode", ALLOCATION_MODE_AUTO);
            bl2 = true;
        } else {
            int n;
            try {
                n = Integer.parseInt(string.trim());
            }
            catch (NumberFormatException numberFormatException) {
                throw new IllegalArgumentException("Invalid Axle config.version: '" + string + "'");
            }
            if (n == 1) {
                properties.setProperty("config.version", Integer.toString(2));
                if (!properties.containsKey("allocation.mode")) {
                    properties.setProperty("allocation.mode", ALLOCATION_MODE_FIXED);
                }
                bl2 = true;
            } else if (n != 2) {
                throw new IllegalArgumentException("Unsupported Axle configuration version " + n + "; this build supports version " + 2);
            }
        }
        if (!properties.containsKey("allocation.mode")) {
            properties.setProperty("allocation.mode", ALLOCATION_MODE_FIXED);
            bl2 = true;
        }
        AxleConfig.validateConfigVersion(properties);
        return bl2;
    }

    static void validateConfigVersion(Properties properties) {
        int n;
        if (properties == null) {
            throw new IllegalArgumentException("Axle configuration properties cannot be null");
        }
        String string = properties.getProperty("config.version");
        if (string == null) {
            throw new IllegalArgumentException("Missing Axle config.version");
        }
        try {
            n = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException("Invalid Axle config.version: '" + string + "'");
        }
        if (n != 2) {
            throw new IllegalArgumentException("Unsupported Axle configuration version " + n + "; this build supports version " + 2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void storeProperties(Properties properties, File file) throws IOException {
        File file2 = file.getParentFile();
        if (file2 != null && !file2.isDirectory() && !file2.mkdirs()) {
            throw new IOException("Could not create configuration directory " + file2);
        }
        try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
            properties.store(fileOutputStream, "Axle block IDs. Fixed allocations must not be changed for existing worlds.");
        }
    }

    /** Converts an explicitly requested first-run automatic allocation into persisted fixed IDs. */
    public static synchronized String[] resolveAutomaticBlockIds(Object[] objectArray, Object[] objectArray2) {
        if (!loaded || loadedProperties == null) {
            throw new IllegalStateException("AxleConfig.load() must run before block-ID allocation");
        }
        if (!ALLOCATION_MODE_AUTO.equals(allocationMode)) {
            return new String[0];
        }
        String[] stringArray = AxleConfig.allocateAvailableIds(loadedProperties, objectArray, objectArray2);
        loadedProperties.setProperty("allocation.mode", ALLOCATION_MODE_FIXED);
        try {
            AxleConfig.storeProperties(loadedProperties, loadedFile);
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not persist Axle's automatically selected block IDs to " + loadedFile + ": " + iOException.getMessage(), iOException);
        }
        allocationMode = ALLOCATION_MODE_FIXED;
        return stringArray;
    }

    /** Finds free ID ranges against the final block and item registries; never used for an existing fixed allocation. */
    static synchronized String[] allocateAvailableIds(Properties properties, Object[] objectArray, Object[] objectArray2) {
        if (properties == null || objectArray == null || objectArray2 == null) {
            throw new IllegalArgumentException("Axle allocation requires config properties and both registries");
        }
        AxleConfig.applyProperties(properties);
        if (!ALLOCATION_MODE_AUTO.equals(allocationMode)) {
            return new String[0];
        }
        int n = Math.min(4095, Math.min(objectArray.length - 1, objectArray2.length - 1));
        if (n < 1) {
            throw new IllegalStateException("The active Minecraft block/item registries have no usable IDs");
        }
        boolean[] blArray = new boolean[n + 1];
        String[] stringArray = new String[GROUP_KEYS.length];
        int n2 = 192;
        for (int i = 0; i < GROUP_KEYS.length; ++i) {
            int n3 = AxleConfig.getGroupStart(i);
            int n4 = GROUP_LENGTHS[i];
            int n5 = n3;
            if (!AxleConfig.rangeIsAvailable(n3, n4, n, objectArray, objectArray2, blArray)) {
                n5 = AxleConfig.findAvailableRange(n4, n, n2, objectArray, objectArray2, blArray);
                if (n5 < 0) {
                    throw new IllegalStateException("Could not find a free contiguous range of " + n4 + " block IDs for Axle " + GROUP_NAMES[i] + ". Free up registry IDs or choose a different modpack allocation.");
                }
                AxleConfig.setGroupStart(i, n5);
                stringArray[i] = GROUP_NAMES[i] + ": " + n3 + "-" + (n3 + n4 - 1) + " -> " + n5 + "-" + (n5 + n4 - 1);
                n2 = n5 + n4;
                if (n2 > n) {
                    n2 = 1;
                }
            }
            AxleConfig.reserveRange(n5, n4, blArray);
        }
        AxleConfig.validateConfiguredIds();
        AxleConfig.writeGroupValues(properties);
        return AxleConfig.compact(stringArray);
    }

    private static int findAvailableRange(int n, int n2, int n3, Object[] objectArray, Object[] objectArray2, boolean[] blArray) {
        int n4;
        int n5;
        int n6 = n2 - n + 1;
        if (n6 < 1) {
            return -1;
        }
        for (n5 = n4 = Math.max(1, Math.min(n3, n6)); n5 <= n6; ++n5) {
            if (!AxleConfig.rangeIsAvailable(n5, n, n2, objectArray, objectArray2, blArray)) continue;
            return n5;
        }
        for (n5 = 1; n5 < n4; ++n5) {
            if (!AxleConfig.rangeIsAvailable(n5, n, n2, objectArray, objectArray2, blArray)) continue;
            return n5;
        }
        return -1;
    }

    private static boolean rangeIsAvailable(int n, int n2, int n3, Object[] objectArray, Object[] objectArray2, boolean[] blArray) {
        if (n < 1 || n2 < 1 || n + n2 - 1 > n3) {
            return false;
        }
        for (int i = 0; i < n2; ++i) {
            int n4 = n + i;
            if (!blArray[n4] && objectArray[n4] == null && objectArray2[n4] == null) continue;
            return false;
        }
        return true;
    }

    private static void reserveRange(int n, int n2, boolean[] blArray) {
        for (int i = 0; i < n2; ++i) {
            blArray[n + i] = true;
        }
    }

    private static String[] compact(String[] stringArray) {
        int n = 0;
        for (String string : stringArray) {
            if (string == null) continue;
            ++n;
        }
        String[] stringArray2 = new String[n];
        int n2 = 0;
        for (String string : stringArray) {
            if (string == null) continue;
            stringArray2[n2++] = string;
        }
        return stringArray2;
    }

    private static int getGroupStart(int n) {
        switch (n) {
            case 0: {
                return WOOD_STAIRS_FIRST_ID;
            }
            case 1: {
                return WOOD_SINGLE_SLAB_ID;
            }
            case 2: {
                return WOOD_DOUBLE_SLAB_ID;
            }
            case 3: {
                return LEGACY_MIXED_FIRST_ID;
            }
            case 4: {
                return WOOD_ONLY_MIXED_ID;
            }
            case 5: {
                return WOOL_STONE_MIXED_FIRST_ID;
            }
            case 6: {
                return WOOL_WOOD_MIXED_FIRST_ID;
            }
            case 7: {
                return WOOL_ONLY_MIXED_FIRST_ID;
            }
            case 8: {
                return WOOL_STAIRS_FIRST_ID;
            }
            case 9: {
                return WOOL_SINGLE_SLAB_FIRST_ID;
            }
            case 10: {
                return WOOL_DOUBLE_SLAB_ID;
            }
        }
        throw new IllegalArgumentException("Unknown Axle block-ID group " + n);
    }

    private static void setGroupStart(int n, int n2) {
        switch (n) {
            case 0: {
                WOOD_STAIRS_FIRST_ID = n2;
                break;
            }
            case 1: {
                WOOD_SINGLE_SLAB_ID = n2;
                break;
            }
            case 2: {
                WOOD_DOUBLE_SLAB_ID = n2;
                break;
            }
            case 3: {
                LEGACY_MIXED_FIRST_ID = n2;
                break;
            }
            case 4: {
                WOOD_ONLY_MIXED_ID = n2;
                break;
            }
            case 5: {
                WOOL_STONE_MIXED_FIRST_ID = n2;
                break;
            }
            case 6: {
                WOOL_WOOD_MIXED_FIRST_ID = n2;
                break;
            }
            case 7: {
                WOOL_ONLY_MIXED_FIRST_ID = n2;
                break;
            }
            case 8: {
                WOOL_STAIRS_FIRST_ID = n2;
                break;
            }
            case 9: {
                WOOL_SINGLE_SLAB_FIRST_ID = n2;
                break;
            }
            case 10: {
                WOOL_DOUBLE_SLAB_ID = n2;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown Axle block-ID group " + n);
            }
        }
    }

    private static void writeGroupValues(Properties properties) {
        for (int i = 0; i < GROUP_KEYS.length; ++i) {
            properties.setProperty(GROUP_KEYS[i], Integer.toString(AxleConfig.getGroupStart(i)));
        }
    }

    static synchronized void applyProperties(Properties properties) {
        if (properties == null) {
            throw new IllegalArgumentException("Axle configuration properties cannot be null");
        }
        allocationMode = AxleConfig.readAllocationMode(properties);
        WOOD_STAIRS_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[0], 125);
        WOOD_SINGLE_SLAB_ID = AxleConfig.readInt(properties, GROUP_KEYS[1], 128);
        WOOD_DOUBLE_SLAB_ID = AxleConfig.readInt(properties, GROUP_KEYS[2], 129);
        LEGACY_MIXED_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[3], 130);
        WOOD_ONLY_MIXED_ID = AxleConfig.readInt(properties, GROUP_KEYS[4], 137);
        WOOL_STONE_MIXED_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[5], 138);
        WOOL_WOOD_MIXED_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[6], 150);
        WOOL_ONLY_MIXED_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[7], 158);
        WOOL_STAIRS_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[8], 173);
        WOOL_SINGLE_SLAB_FIRST_ID = AxleConfig.readInt(properties, GROUP_KEYS[9], 189);
        WOOL_DOUBLE_SLAB_ID = AxleConfig.readInt(properties, GROUP_KEYS[10], 191);
        AxleConfig.validateConfiguredIds();
    }

    private static String readAllocationMode(Properties properties) {
        String string = properties.getProperty("allocation.mode");
        if (string == null) {
            properties.setProperty("allocation.mode", ALLOCATION_MODE_FIXED);
            return ALLOCATION_MODE_FIXED;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (!ALLOCATION_MODE_AUTO.equals(string2) && !ALLOCATION_MODE_FIXED.equals(string2)) {
            throw new IllegalArgumentException("Invalid allocation.mode '" + string + "'; expected 'auto' or 'fixed'");
        }
        if (!string2.equals(string)) {
            properties.setProperty("allocation.mode", string2);
        }
        return string2;
    }

    private static int readInt(Properties properties, String string, int n) {
        String string2 = properties.getProperty(string);
        if (string2 == null) {
            properties.setProperty(string, Integer.toString(n));
            return n;
        }
        try {
            return Integer.parseInt(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException("Invalid integer for '" + string + "': '" + string2 + "'");
        }
    }

    public static synchronized void validateConfiguredIds() {
        Map<Integer, String> map = AxleConfig.buildReservedBlockIds();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            int n = entry.getKey();
            if (n > 0 && n <= 4095) continue;
            throw new IllegalArgumentException("Axle block ID " + n + " for " + entry.getValue() + " is outside the Minecraft 1.2.5 block ID range 1-" + 4095);
        }
    }

    public static synchronized String getAllocationMode() {
        return allocationMode;
    }

    public static synchronized Map<Integer, String> getReservedBlockIds() {
        return Collections.unmodifiableMap(AxleConfig.buildReservedBlockIds());
    }

    private static Map<Integer, String> buildReservedBlockIds() {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<Integer, String>();
        AxleConfig.addRange(linkedHashMap, WOOD_STAIRS_FIRST_ID, 3, "wood stairs");
        AxleConfig.addSingle(linkedHashMap, WOOD_SINGLE_SLAB_ID, "wood single slab");
        AxleConfig.addSingle(linkedHashMap, WOOD_DOUBLE_SLAB_ID, "wood double slab");
        AxleConfig.addRange(linkedHashMap, LEGACY_MIXED_FIRST_ID, 7, "legacy mixed slabs");
        AxleConfig.addSingle(linkedHashMap, WOOD_ONLY_MIXED_ID, "wood-only mixed slab");
        AxleConfig.addRange(linkedHashMap, WOOL_STONE_MIXED_FIRST_ID, 12, "wool/stone mixed slabs");
        AxleConfig.addRange(linkedHashMap, WOOL_WOOD_MIXED_FIRST_ID, 8, "wool/wood mixed slabs");
        AxleConfig.addRange(linkedHashMap, WOOL_ONLY_MIXED_FIRST_ID, 15, "wool-only mixed slabs");
        AxleConfig.addRange(linkedHashMap, WOOL_STAIRS_FIRST_ID, 16, "wool stairs");
        AxleConfig.addRange(linkedHashMap, WOOL_SINGLE_SLAB_FIRST_ID, 2, "wool single slabs");
        AxleConfig.addSingle(linkedHashMap, WOOL_DOUBLE_SLAB_ID, "wool double slab");
        return linkedHashMap;
    }

    private static void addRange(Map<Integer, String> map, int n, int n2, String string) {
        if (n2 < 1) {
            throw new IllegalArgumentException("Axle configuration contains an empty ID range: " + string);
        }
        for (int i = 0; i < n2; ++i) {
            AxleConfig.addSingle(map, n + i, string + " (slot " + (i + 1) + ")");
        }
    }

    private static void addSingle(Map<Integer, String> map, int n, String string) {
        Integer n2 = n;
        String string2 = map.get(n2);
        if (string2 != null) {
            throw new IllegalArgumentException("Axle block ID " + n + " is assigned to both " + string2 + " and " + string);
        }
        map.put(n2, string);
    }

    public static int mixedBlockIdForIndex(int n) {
        if (n < 0 || n >= 43) {
            throw new IllegalArgumentException("Invalid Axle mixed-slab block index: " + n);
        }
        if (n < 7) {
            return LEGACY_MIXED_FIRST_ID + n;
        }
        if (n == 7) {
            return WOOD_ONLY_MIXED_ID;
        }
        if ((n -= 8) < 12) {
            return WOOL_STONE_MIXED_FIRST_ID + n;
        }
        if ((n -= 12) < 8) {
            return WOOL_WOOD_MIXED_FIRST_ID + n;
        }
        return WOOL_ONLY_MIXED_FIRST_ID + (n -= 8);
    }

    public static int mixedBlockIndexForId(int n) {
        if (n >= LEGACY_MIXED_FIRST_ID && n < LEGACY_MIXED_FIRST_ID + 7) {
            return n - LEGACY_MIXED_FIRST_ID;
        }
        if (n == WOOD_ONLY_MIXED_ID) {
            return 7;
        }
        int n2 = n - WOOL_STONE_MIXED_FIRST_ID;
        if (n2 >= 0 && n2 < 12) {
            return 8 + n2;
        }
        n2 = n - WOOL_WOOD_MIXED_FIRST_ID;
        if (n2 >= 0 && n2 < 8) {
            return 20 + n2;
        }
        n2 = n - WOOL_ONLY_MIXED_FIRST_ID;
        if (n2 >= 0 && n2 < 15) {
            return 28 + n2;
        }
        return -1;
    }

    public static int[] getMixedBlockIds() {
        int[] nArray = new int[43];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = AxleConfig.mixedBlockIdForIndex(i);
        }
        return nArray;
    }

    static synchronized void resetToDefaults() {
        WOOD_STAIRS_FIRST_ID = 125;
        WOOD_SINGLE_SLAB_ID = 128;
        WOOD_DOUBLE_SLAB_ID = 129;
        LEGACY_MIXED_FIRST_ID = 130;
        WOOD_ONLY_MIXED_ID = 137;
        WOOL_STONE_MIXED_FIRST_ID = 138;
        WOOL_WOOD_MIXED_FIRST_ID = 150;
        WOOL_ONLY_MIXED_FIRST_ID = 158;
        WOOL_STAIRS_FIRST_ID = 173;
        WOOL_SINGLE_SLAB_FIRST_ID = 189;
        WOOL_DOUBLE_SLAB_ID = 191;
        allocationMode = ALLOCATION_MODE_FIXED;
        AxleConfig.validateConfiguredIds();
    }

    static {
        allocationMode = ALLOCATION_MODE_FIXED;
    }
}

