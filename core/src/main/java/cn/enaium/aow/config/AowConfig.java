package cn.enaium.aow.config;

import cn.enaium.mineconf.core.ConfBuilder;
import cn.enaium.mineconf.core.conf.Conf;

/**
 * @author Enaium
 */
public class AowConfig {
    /**
     * Whether any water counts as open water for fishing.
     */
    public static final Conf<Boolean> enabled = ConfBuilder.create()
            .id("enabled")
            .name("Enabled")
            .description("Treat any water as open water for fishing")
            .<Boolean>literal()
            .build(true);
}
