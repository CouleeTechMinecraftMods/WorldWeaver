package org.betterx.wover.config.api.generator;

import org.betterx.wover.config.api.Configs;

/**
 * Provides access to the config files of the wover-generator module.
 */
public class GeneratorConfigs {
    /**
     * The main config file of the wover-generator module.
     */
    public static final GeneratorConfig GENERATOR = Configs.register(GeneratorConfig::new);

    public static void saveConfigs() {
        Configs.saveConfigs();
    }
}
