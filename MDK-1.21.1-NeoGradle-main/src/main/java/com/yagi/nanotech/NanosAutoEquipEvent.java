package com.yagi.nanotech;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/**
 * ナノスアイテムを持つとアーマーが自動装備されるシステム
 */
@EventBusSubscriber(modid = NanotechMod.MODID, bus = EventBusSubscriber.Bus.NEOFORGE)
public class NanosAutoEquipEvent {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        // プレイヤーがナノスアイテムを持っているか確認
        boolean hasNanos = player.getInventory().contains(new ItemStack(NanotechMod.NANOS.get()));

        if (hasNanos) {
            // ナノスアイテムを持っている場合、全防具を装備
            autoEquipNanosArmor(player);
        }
    }

    private static void autoEquipNanosArmor(Player player) {
        // ヘルメット
        if (!(player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof NanosArmor)) {
            player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(NanotechMod.NANOS_HELMET.get()));
        }

        // チェストプレート
        if (!(player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof NanosArmor)) {
            player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(NanotechMod.NANOS_CHESTPLATE.get()));
        }

        // レギンス
        if (!(player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof NanosArmor)) {
            player.setItemSlot(EquipmentSlot.LEGS, new ItemStack(NanotechMod.NANOS_LEGGINGS.get()));
        }

        // ブーツ
        if (!(player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof NanosArmor)) {
            player.setItemSlot(EquipmentSlot.FEET, new ItemStack(NanotechMod.NANOS_BOOTS.get()));
        }
    }
}
