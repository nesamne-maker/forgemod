package com.example.forgemod;

import java.util.List;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.monster.Monster;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;

public class AbilitySword extends SwordItem {
    public enum Ability {
        EARTH("Земля: замедляет цель"),
        COPPER("Медь: 30% шанс разряда по ближайшим врагам"),
        IRON("Железо: отбрасывание, владельцу Сопротивление"),
        GOLD("Золото: лечит владельца при ударе"),
        DIAMOND("Алмаз: свечение цели, 25% шанс +4 урона"),
        RAINBOW("Радуга: случайные эффекты цели и владельцу");

        final String description;
        Ability(String description) { this.description = description; }
    }

    private static final List<RegistryEntry<StatusEffect>> DEBUFFS = List.of(
        StatusEffects.SLOWNESS, StatusEffects.WEAKNESS, StatusEffects.POISON,
        StatusEffects.BLINDNESS, StatusEffects.LEVITATION, StatusEffects.WITHER);
    private static final List<RegistryEntry<StatusEffect>> BUFFS = List.of(
        StatusEffects.SPEED, StatusEffects.REGENERATION, StatusEffects.STRENGTH,
        StatusEffects.JUMP_BOOST, StatusEffects.HASTE);

    private final Ability ability;

    public AbilitySword(ToolMaterial material, Ability ability, Settings settings) {
        super(material, settings);
        this.ability = ability;
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker.getWorld() instanceof ServerWorld world) {
            Random r = world.random;
            switch (ability) {
                case EARTH -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
                case COPPER -> {
                    if (r.nextFloat() < 0.3f) {
                        List<LivingEntity> near = world.getEntitiesByClass(LivingEntity.class,
                            target.getBoundingBox().expand(4),
                            e -> e != attacker && e != target && e.isAlive() && e instanceof Monster);
                        int n = 0;
                        for (LivingEntity e : near) {
                            if (n++ >= 2) break;
                            e.timeUntilRegen = 0;
                            e.damage(world.getDamageSources().lightningBolt(), 3f);
                            world.spawnParticles(ParticleTypes.ELECTRIC_SPARK, e.getX(), e.getBodyY(0.5), e.getZ(), 12, 0.3, 0.5, 0.3, 0.1);
                        }
                    }
                }
                case IRON -> {
                    target.takeKnockback(0.8, attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
                    attacker.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 60, 0));
                }
                case GOLD -> attacker.heal(2f);
                case DIAMOND -> {
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 100, 0));
                    if (r.nextFloat() < 0.25f) {
                        target.timeUntilRegen = 0;
                        target.damage(world.getDamageSources().magic(), 4f);
                        world.spawnParticles(ParticleTypes.CRIT, target.getX(), target.getBodyY(0.5), target.getZ(), 15, 0.3, 0.5, 0.3, 0.2);
                    }
                }
                case RAINBOW -> {
                    target.addStatusEffect(new StatusEffectInstance(DEBUFFS.get(r.nextInt(DEBUFFS.size())), 100, 0));
                    attacker.addStatusEffect(new StatusEffectInstance(BUFFS.get(r.nextInt(BUFFS.size())), 100, 0));
                    for (int i = 0; i < 12; i++) {
                        int rgb = MathHelper.hsvToRgb(r.nextFloat(), 1f, 1f);
                        Vector3f color = new Vector3f(((rgb >> 16) & 255) / 255f, ((rgb >> 8) & 255) / 255f, (rgb & 255) / 255f);
                        world.spawnParticles(new DustParticleEffect(color, 1.2f),
                            target.getX(), target.getBodyY(0.5), target.getZ(), 3, 0.4, 0.6, 0.4, 0.05);
                    }
                }
            }
        }
        return super.postHit(stack, target, attacker);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal(ability.description).formatted(Formatting.GRAY));
    }
}
