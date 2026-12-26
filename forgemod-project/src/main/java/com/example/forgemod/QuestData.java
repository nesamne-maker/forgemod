package com.example.forgemod;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record QuestData(int stage, boolean accepted) {
    public static final Codec<QuestData> CODEC = RecordCodecBuilder.create(i -> i.group(
        Codec.INT.fieldOf("stage").forGetter(QuestData::stage),
        Codec.BOOL.fieldOf("accepted").forGetter(QuestData::accepted)
    ).apply(i, QuestData::new));
}
