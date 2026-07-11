package org.betterx.wover.config.api.generator;

import de.ambertation.wunderlib.configs.ConfigFile;
import org.betterx.wover.config.api.MainConfig;
import org.betterx.wover.entrypoint.LibWoverWorldGenerator;

/**
 * Config file for the wover-generator module. Stored at
 * <code>config/wover/generator.json</code>.
 */
public class GeneratorConfig extends ConfigFile {
    public final static String GENERATOR_CATEGORY = "generator";

    /**
     * When {@code true} (the default), the world presets provided by wover
     * (wover:normal, wover:large, wover:amplified, wover:superflat and the legacy
     * bclib variants) will keep the unmodified vanilla End dimension
     * (vanilla {@code TheEndBiomeSource} with the {@code minecraft:end} noise
     * settings) instead of replacing it with the wover End generator.
     * <p>
     * The Nether replacement is not affected by this setting.
     */
    public final BooleanValue vanillaEndDimension = new BooleanValue(
            GENERATOR_CATEGORY,
            "vanilla_end_dimension",
            true
    ).setGroup(MainConfig.WORLD_LOADING);

    public GeneratorConfig() {
        super(LibWoverWorldGenerator.C, "generator");
    }
}
