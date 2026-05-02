package com.example;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

import java.awt.Color;

@ConfigGroup("Mint's Spell warnings")
public interface ExampleConfig extends Config
{
    @ConfigItem(
            keyName = "WarningText",
            name = "Warning Text",
            description = "Text shown when the warning flashes",
            position = 0
    )
    default String warningText()
    {
        return "!NO Spell Selected!";
    }

    @ConfigItem(
            keyName = "flashColor",
            name = "Flash Color",
            description = "Color used for the warning flash",
            position = 1
    )
    default Color flashColor()
    {
        return new Color(255, 0, 0, 170);
    }

    @Range(
            min = 100,
            max = 2000
    )
    @ConfigItem(
            keyName = "flashRateMs",
            name = "Flash Rate",
            description = "How fast the warning flashes, in milliseconds",
            position = 2
    )
    default int flashRateMs()
    {
        return 500;
    }
}