package com.yagi.nanotech;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.core.Holder;
import net.neoforged.neoforge.registries.DeferredItem;

@Mod(NanotechMod.MODID)
public class NanotechMod {
    public static final String MODID = "nanotech";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    // ナノスアイテム
    public static final DeferredItem<NanosItem> NANOS = ITEMS.register("nanos",
            () -> new NanosItem());

    // ナノスアーマー - 4部位全て
    public static final DeferredItem<NanosArmor> NANOS_HELMET = ITEMS.register("nanos_helmet",
            () -> new NanosArmor(NanosArmorMaterial.NANOS_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties()));

    public static final DeferredItem<NanosArmor> NANOS_CHESTPLATE = ITEMS.register("nanos_chestplate",
            () -> new NanosArmor(NanosArmorMaterial.NANOS_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()));

    public static final DeferredItem<NanosArmor> NANOS_LEGGINGS = ITEMS.register("nanos_leggings",
            () -> new NanosArmor(NanosArmorMaterial.NANOS_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties()));

    public static final DeferredItem<NanosArmor> NANOS_BOOTS = ITEMS.register("nanos_boots",
            () -> new NanosArmor(NanosArmorMaterial.NANOS_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties()));

    public NanotechMod(IEventBus modEventBus, ModContainer modContainer) {
        ITEMS.register(modEventBus);
        NanosArmorMaterial.ARMOR_MATERIALS.register(modEventBus);
    }
}
