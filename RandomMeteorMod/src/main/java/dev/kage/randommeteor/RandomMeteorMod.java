package dev.kage.randommeteor;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RandomMeteorMod implements ModInitializer {
    public static final String MOD_ID = "randommeteor";

    public static final Item METEOR_HAMMER = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "meteor_hammer"),
        new MeteorHammerItem(new Item.Settings().maxCount(1).maxDamage(850))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
            .register(entries -> entries.add(METEOR_HAMMER));
    }
}
