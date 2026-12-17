// Recovered from the Axle 1.0.0 Forge JAR with CFR 0.152; see docs/SOURCE-RECOVERY.md.
import cpw.mods.fml.common.ModContainer;
/**
 * Common contract for an optional mod integration. Integrations identify their provider and initialize only when that provider is present.
 *
 * This file was recovered from the tested 1.0.0 class file; see docs/SOURCE-RECOVERY.md.
 */

public interface AxleCompatibilityIntegration {
    public String getDisplayName();

    public String[] getModNames();

    public String[] getModClassNames();

    public void initialize(ModContainer var1);
}

