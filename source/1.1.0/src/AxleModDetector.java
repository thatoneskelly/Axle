// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.ModContainer;
import java.util.List;
/**
 * Queries the legacy FML loader for optional mods without linking directly to their classes.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public final class AxleModDetector {
    private AxleModDetector() {
    }

    public static ModContainer findLoadedMod(String[] stringArray, String[] stringArray2) {
        List<ModContainer> list;
        if (stringArray == null) {
            stringArray = new String[]{};
        }
        if (stringArray2 == null) {
            stringArray2 = new String[]{};
        }
        if ((list = Loader.getModList()) == null) {
            return null;
        }
        for (ModContainer modContainer : list) {
            String string;
            Object object;
            if (modContainer == null) continue;
            String string2 = AxleModDetector.safeName(modContainer);
            try {
                object = modContainer.getMod();
            }
            catch (RuntimeException runtimeException) {
                object = null;
            }
            catch (LinkageError linkageError) {
                object = null;
            }
            String string3 = object == null ? "" : object.getClass().getName();
            String string4 = string = object == null ? "" : object.getClass().getSimpleName();
            if (!AxleModDetector.matchesAny(string2, stringArray) && !AxleModDetector.matchesAny(string3, stringArray2) && !AxleModDetector.matchesAny(string, stringArray2)) continue;
            return modContainer;
        }
        return null;
    }

    static String safeName(ModContainer modContainer) {
        try {
            String string = modContainer.getName();
            return string == null ? "" : string.trim();
        }
        catch (RuntimeException runtimeException) {
            return "";
        }
        catch (LinkageError linkageError) {
            return "";
        }
    }

    static boolean matchesAny(String string, String[] stringArray) {
        if (string == null || stringArray == null) {
            return false;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return false;
        }
        for (String string3 : stringArray) {
            if (string3 == null || !string2.equalsIgnoreCase(string3.trim())) continue;
            return true;
        }
        return false;
    }

    public static boolean isClassPresent(String string) {
        if (string == null || string.trim().length() == 0) {
            return false;
        }
        try {
            ClassLoader classLoader = Loader.instance().getModClassLoader();
            Class.forName(string, false, classLoader);
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        catch (LinkageError linkageError) {
            return false;
        }
        catch (SecurityException securityException) {
            return false;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }
}

