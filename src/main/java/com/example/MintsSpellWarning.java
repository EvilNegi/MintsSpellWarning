package com.example;
import com.google.inject.Provides;
import net.runelite.client.config.ConfigManager;
import net.runelite.api.Client;
import net.runelite.api.EquipmentInventorySlot;
import net.runelite.api.InventoryID;
import net.runelite.api.Item;
import net.runelite.api.ItemComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameTick;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemEquipmentStats;
import net.runelite.client.game.ItemManager;
import net.runelite.client.game.ItemStats;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

import javax.inject.Inject;

@PluginDescriptor(
        name = "Mint's Spell Warning",
        description = "Flashes when you have a cast-capable magic weapon equipped but no autocast selected"
)
public class MintsSpellWarning extends Plugin
{
    @Provides
    ExampleConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(ExampleConfig.class);
    }

    @Inject
    private Client client;

    @Inject
    private ItemManager itemManager;

    @Inject
    private OverlayManager overlayManager;

    @Inject
    private ExampleConfig config;

    private SpellWarningOverlay overlay;

    private boolean warningActive = false;

    @Override
    protected void startUp()
    {
        overlay = new SpellWarningOverlay(config);
        overlayManager.add(overlay);
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
        overlay = null;
    }

    @Subscribe
    public void onGameTick(GameTick event)
    {
        boolean castCapableMagicWeapon = hasCastCapableMagicWeaponEquipped();

        // Varp 108 tracks autocast spell selection.
        boolean autocastSelected = client.getVarpValue(108) != 0;

        warningActive = castCapableMagicWeapon && !autocastSelected;
        overlay.setWarningActive(warningActive);
    }

    private boolean hasCastCapableMagicWeaponEquipped()
    {
        ItemContainer equipment = client.getItemContainer(InventoryID.EQUIPMENT);

        if (equipment == null)
        {
            return false;
        }

        Item weapon = equipment.getItem(EquipmentInventorySlot.WEAPON.getSlotIdx());

        if (weapon == null || weapon.getId() <= 0)
        {
            return false;
        }

        int itemId = itemManager.canonicalize(weapon.getId());
        ItemComposition itemComposition = itemManager.getItemComposition(itemId);

        if (itemComposition == null)
        {
            return false;
        }

        String name = itemComposition.getName().toLowerCase();

        if (isPoweredStaffName(name))
        {
            return false;
        }

        ItemStats itemStats = itemManager.getItemStats(itemId);

        if (itemStats != null)
        {
            ItemEquipmentStats equipmentStats = itemStats.getEquipment();

            if (equipmentStats != null)
            {
                if (equipmentStats.getAmagic() > 0 || equipmentStats.getMdmg() > 0)
                {
                    return true;
                }
            }
        }

        return name.contains("staff")
                || name.contains("wand")
                || name.contains("sceptre")
                || name.contains("scepter");
    }

    private boolean isPoweredStaffName(String name)
    {
        return name.contains("trident")
                || name.contains("sanguinesti")
                || name.contains("sang staff")
                || name.contains("toxic staff of the dead")
                || name.contains("shadow")
                || name.contains("tumeken")
                || name.contains("warped sceptre")
                || name.contains("accursed sceptre")
                || name.contains("crystal staff")
                || name.contains("dawnbringer");
    }
}