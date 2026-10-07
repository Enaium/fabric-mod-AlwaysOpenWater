package cn.enaium.aow.config;

import cn.enaium.mineconf.core.MineConf;
import cn.enaium.mineconf.core.MineConfService;
import cn.enaium.mineconf.core.gui.render.ScreenExtension;

import java.util.Collection;
import java.util.Collections;

/**
 * @author Enaium
 */
public class MineConfServiceImpl implements MineConfService {
    @Override
    public MineConf conf() {
        return new MineConf("aow", "AlwaysOpenWater", new AowConfig());
    }

    @Override
    public Collection<ScreenExtension> extensions() {
        return Collections.emptyList();
    }
}
