package com.example.forgemod;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.util.Identifier;

public final class ModAttachments {
    public static final AttachmentType<QuestData> QUEST = AttachmentRegistry.<QuestData>builder()
        .persistent(QuestData.CODEC)
        .copyOnDeath()
        .initializer(() -> new QuestData(0, false))
        .buildAndRegister(Identifier.of(ForgeMod.MOD_ID, "quest"));
    public static void register() {}
}
