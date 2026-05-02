package com.example;

import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

public class SpellWarningOverlay extends Overlay
{
    private final ExampleConfig config;

    private boolean warningActive = false;

    public SpellWarningOverlay(ExampleConfig config)
    {
        this.config = config;

        setPosition(OverlayPosition.TOP_LEFT);
        setLayer(OverlayLayer.ALWAYS_ON_TOP);
    }

    public void setWarningActive(boolean warningActive)
    {
        this.warningActive = warningActive;
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        if (!warningActive)
        {
            return null;
        }

        int flashRate = Math.max(100, config.flashRateMs());
        boolean redFlash = (System.currentTimeMillis() / flashRate) % 2 == 0;

        String text = config.warningText();

        FontMetrics metrics = graphics.getFontMetrics();
        int width = metrics.stringWidth(text) + 20;
        int height = 30;

        if (redFlash)
        {
            graphics.setColor(config.flashColor());
        }
        else
        {
            graphics.setColor(new Color(255, 255, 255, 90));
        }

        graphics.fillRoundRect(0, 0, width, height, 8, 8);

        graphics.setColor(Color.WHITE);
        graphics.drawString(text, 10, 20);

        return new Dimension(width, height);
    }
}