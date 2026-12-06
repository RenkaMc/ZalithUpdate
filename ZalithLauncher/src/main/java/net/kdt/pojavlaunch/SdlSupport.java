
package net.kdt.pojavlaunch;

import net.kdt.pojavlaunch.value.DependentLibrary;
import org.jackhuang.hmcl.util.versioning.VersionNumber;

/**
 * Detects Minecraft versions that require SDL3 support.
 */
public final class SdlSupport {

    private SdlSupport() {
    }

    public static boolean isSdl3Version(
            JMinecraftVersionList.Version versionInfo) {

        if (versionInfo == null) {
            return false;
        }

        // Detect SDL3 from Minecraft libraries.
        if (versionInfo.libraries != null) {
            for (DependentLibrary library : versionInfo.libraries) {

                if (library == null || library.name == null) {
                    continue;
                }

                if (library.name.startsWith("org.lwjgl:lwjgl-sdl")
                        || library.name.startsWith("org.lwjgl.lwjgl:lwjgl-sdl")) {
                    return true;
                }
            }
        }

        // Fallback: detect Minecraft 26.3 and newer.
        if (versionInfo.id == null || versionInfo.id.isEmpty()) {
            return false;
        }

        try {
            return VersionNumber.compare(
                    VersionNumber.asVersion(versionInfo.id).getCanonical(),
                    "26.3"
            ) >= 0;
        } catch (Exception e) {
            return false;
        }
    }
}
