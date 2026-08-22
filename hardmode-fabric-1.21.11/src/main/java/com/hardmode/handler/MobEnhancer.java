package com.hardmode.handler;

import com.hardmode.HardmodeMod;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;

public class MobEnhancer {

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (HardmodeMod.hardmodeActive && world instanceof ServerWorld) {
                enhanceMob(entity);
            }
        });
    }

    private static void enhanceMob(Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;

        if (entity instanceof ZombieEntity zombie) {
            setAttr(zombie, EntityAttributes.MAX_HEALTH, 30.0);
            setAttr(zombie, EntityAttributes.ATTACK_DAMAGE, 6.0);
            setAttr(zombie, EntityAttributes.MOVEMENT_SPEED, 0.26);
            zombie.setHealth(zombie.getMaxHealth());
        }
        else if (entity instanceof SkeletonEntity skeleton) {
            setAttr(skeleton, EntityAttributes.MAX_HEALTH, 30.0);
            setAttr(skeleton, EntityAttributes.ATTACK_DAMAGE, 5.0);
            setAttr(skeleton, EntityAttributes.MOVEMENT_SPEED, 0.26);
            skeleton.setHealth(skeleton.getMaxHealth());
        }
        else if (entity instanceof CreeperEntity creeper) {
            setAttr(creeper, EntityAttributes.MAX_HEALTH, 40.0);
            setAttr(creeper, EntityAttributes.MOVEMENT_SPEED, 0.28);
            creeper.setHealth(creeper.getMaxHealth());
        }
        else if (entity instanceof EndermanEntity enderman) {
            setAttr(enderman, EntityAttributes.MAX_HEALTH, 80.0);
            setAttr(enderman, EntityAttributes.ATTACK_DAMAGE, 12.0);
            setAttr(enderman, EntityAttributes.MOVEMENT_SPEED, 0.35);
            setAttr(enderman, EntityAttributes.FOLLOW_RANGE, 64.0);
            enderman.setHealth(enderman.getMaxHealth());
        }
        else if (entity instanceof SpiderEntity spider) {
            setAttr(spider, EntityAttributes.MAX_HEALTH, 36.0);
            setAttr(spider, EntityAttributes.ATTACK_DAMAGE, 6.0);
            setAttr(spider, EntityAttributes.MOVEMENT_SPEED, 0.35);
            spider.setHealth(spider.getMaxHealth());
        }
        else if (entity instanceof SlimeEntity slime) {
            setAttr(slime, EntityAttributes.MAX_HEALTH, 40.0);
            setAttr(slime, EntityAttributes.ATTACK_DAMAGE, 8.0);
            slime.setHealth(slime.getMaxHealth());
        }
        else if (entity instanceof PiglinEntity piglin) {
            setAttr(piglin, EntityAttributes.MAX_HEALTH, 40.0);
            setAttr(piglin, EntityAttributes.ATTACK_DAMAGE, 12.0);
            setAttr(piglin, EntityAttributes.ARMOR, 8.0);
            piglin.setHealth(piglin.getMaxHealth());
        }
        else if (entity instanceof VindicatorEntity vindicator) {
            setAttr(vindicator, EntityAttributes.MAX_HEALTH, 60.0);
            setAttr(vindicator, EntityAttributes.ATTACK_DAMAGE, 15.0);
            vindicator.setHealth(vindicator.getMaxHealth());
        }
        else if (entity instanceof EvokerEntity evoker) {
            setAttr(evoker, EntityAttributes.MAX_HEALTH, 45.0);
            evoker.setHealth(evoker.getMaxHealth());
        }
        else if (entity instanceof PillagerEntity pillager) {
            setAttr(pillager, EntityAttributes.MAX_HEALTH, 36.0);
            setAttr(pillager, EntityAttributes.ATTACK_DAMAGE, 8.0);
            pillager.setHealth(pillager.getMaxHealth());
        }
    }

    public static void enhanceMobOnSpawn(MobEntity mob) {
        enhanceMob(mob);
    }

    private static void setAttr(LivingEntity entity, RegistryEntry<EntityAttribute> attribute, double value) {
        var instance = entity.getAttributeInstance(attribute);
        if (instance != null) instance.setBaseValue(value);
    }
}
