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

    public static final DeferredItem<NanosItem> NANOS = ITEMS.register("nanos",
            () -> new NanosItem());

    public static final DeferredItem<NanosArmor> NANOS_ARMOR = ITEMS.register("nanos_armor",
            () -> new NanosArmor(ArmorMaterials.LEATHER, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()));

    // ↓これがコンストラクタ（クラス名と同じ名前）
    public NanotechMod(IEventBus modEventBus, ModContainer modContainer) {
        ITEMS.register(modEventBus);
    }
}