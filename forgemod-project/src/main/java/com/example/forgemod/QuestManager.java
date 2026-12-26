package com.example.forgemod;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class QuestManager {
    public static void talk(ServerPlayerEntity p) {
        QuestData d = p.getAttachedOrCreate(ModAttachments.QUEST);
        if (d.stage() >= Quest.ALL.size()) {
            say(p, "Заданий больше нет.");
            return;
        }
        Quest q = Quest.ALL.get(d.stage());
        if (!d.accepted()) {
            say(p, q.dialog());
            say(p, "Задание принято: " + q.title() + ". Принеси: " + q.item().getName().getString() + " x" + q.count() + ".");
            p.setAttached(ModAttachments.QUEST, new QuestData(d.stage(), true));
            return;
        }
        PlayerInventory inv = p.getInventory();
        int have = inv.count(q.item());
        if (have < q.count()) {
            say(p, "Не выполнено. Нужно: " + q.item().getName().getString() + " " + have + "/" + q.count() + ".");
            return;
        }
        int left = q.count();
        for (int i = 0; i < inv.size() && left > 0; i++) {
            ItemStack s = inv.getStack(i);
            if (s.isOf(q.item())) {
                int t = Math.min(left, s.getCount());
                s.decrement(t);
                left -= t;
            }
        }
        inv.offerOrDrop(new ItemStack(q.rewardItem(), q.rewardCount()));
        p.addExperience(q.rewardXp());
        p.setAttached(ModAttachments.QUEST, new QuestData(d.stage() + 1, false));
        say(p, "Задание «" + q.title() + "» выполнено. Награда: "
            + q.rewardItem().getName().getString() + " x" + q.rewardCount() + ", опыт: " + q.rewardXp() + ".");
    }

    private static void say(ServerPlayerEntity p, String msg) {
        p.sendMessage(Text.literal("[" + QuestGiverEntity.NAME + "] " + msg), false);
    }
    private QuestManager() {}
}
