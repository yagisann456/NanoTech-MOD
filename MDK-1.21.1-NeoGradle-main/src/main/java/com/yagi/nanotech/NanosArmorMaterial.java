package com.yagi.nanotech;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * ナノスアーマー用のマテリアル定義
 * 防具の防御力、耐久性、エンチャント適性を定義
 */
public class NanosArmorMaterial {
    public static final DeferredRegister<net.minecraft.world.item.ArmorMaterial> ARMOR_MATERIALS 
        = DeferredRegister.create(BuiltInRegistries.ARMOR_MATERIAL, NanotechMod.MODID);

    public static final DeferredHolder<net.minecraft.world.item.ArmorMaterial, net.minecraft.world.item.ArmorMaterial> NANOS_ARMOR_MATERIAL
        = ARMOR_MATERIALS.register("nanos", () -> new net.minecraft.world.item.ArmorMaterial(
            // 各部位の防御力 [足, 脚, チェスト, 頭]
            new int[]{2, 5, 7, 2},
            // エンチャント適性（高いほど良い）
            15,
            // 装備音
            SoundEvents.ARMOR_EQUIP_GENERIC,
            // 修復素材
            () -> Ingredient.of(NanotechMod.NANOS.get()),
            // 名前
            "nanos",
            // ノックバック耐性
            0.0f
        ));
}
