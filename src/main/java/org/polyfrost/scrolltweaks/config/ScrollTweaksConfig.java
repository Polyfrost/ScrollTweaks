package org.polyfrost.scrolltweaks.config;

import org.polyfrost.scrolltweaks.ScrollTweaks;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class ScrollTweaksConfig extends Config {
    public ScrollTweaksConfig() {
        super(ScrollTweaks.ID + ".json", ScrollTweaks.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }


    @Switch(
        title = "scrolltweaks.config.disable-hotbar-scrolling",
        description = "scrolltweaks.config.disable-hotbar-scrolling.description"
    )
    public boolean disableHotbarScrolling;

    @Switch(
        title = "scrolltweaks.config.invert-hotbar-scrolling",
        description = "scrolltweaks.config.invert-hotbar-scrolling.description"
    )
    public boolean invertHotbarScrolling;

    @Switch(
        title = "scrolltweaks.config.prevent-overflow-hotbar-scrolling",
        description = "scrolltweaks.config.prevent-overflow-hotbar-scrolling.description"
    )
    public boolean preventOverflowHotbarScrolling;
}
