package com.hardmode.handler;

import com.hardmode.HardmodeMod;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.entity.monster.illager.Vindicator;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;

public class MobEnhancer {

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (HardmodeMod.hardmodeActive && world instanceof ServerLevel) {
                enhanceMob(entity);
            }
        });
    }

    private static void enhanceMob(Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;

        if (entity instanceof Zombie zombie) {
            setAttr(zombie, Attributes.MAX_HEALTH, 30.0);
            setAttr(zombie, Attributes.ATTACK_DAMAGE, 6.0);
            setAttr(zombie, Attributes.MOVEMENT_SPEED, 0.26);
            zombie.setHealth(zombie.getMaxHealth());
        }
        else if (entity instanceof Skeleton skeleton) {
            setAttr(skeleton, Attributes.MAX_HEALTH, 30.0);
            setAttr(skeleton, Attributes.ATTACK_DAMAGE, 5.0);
            setAttr(skeleton, Attributes.MOVEMENT_SPEED, 0.26);
            skeleton.setHealth(skeleton.getMaxHealth());
        }
        else if (entity instanceof Creeper creeper) {
            setAttr(creeper, Attributes.MAX_HEALTH, 40.0);
            setAttr(creeper, Attributes.MOVEMENT_SPEED, 0.28);
            creeper.setHealth(creeper.getMaxHealth());
        }
        else if (entity instanceof EnderMan enderman) {
            setAttr(enderman, Attributes.MAX_HEALTH, 80.0);
            setAttr(enderman, Attributes.ATTACK_DAMAGE, 12.0);
            setAttr(enderman, Attributes.MOVEMENT_SPEED, 0.35);
            setAttr(enderman, Attributes.FOLLOW_RANGE, 64.0);
            enderman.setHealth(enderman.getMaxHealth());
        }
        else if (entity instanceof Spider spider) {
            setAttr(spider, Attributes.MAX_HEALTH, 36.0);
            setAttr(spider, Attributes.ATTACK_DAMAGE, 6.0);
            setAttr(spider, Attributes.MOVEMENT_SPEED, 0.35);
            spider.setHealth(spider.getMaxHealth());
        }
        else if (entity instanceof Slime slime) {
            setAttr(slime, Attributes.MAX_HEALTH, 40.0);
            setAttr(slime, Attributes.ATTACK_DAMAGE, 8.0);
            slime.setHealth(slime.getMaxHealth());
        }
        else if (entity instanceof Piglin piglin) {
            setAttr(piglin, Attributes.MAX_HEALTH, 40.0);
            setAttr(piglin, Attributes.ATTACK_DAMAGE, 12.0);
            setAttr(piglin, Attributes.ARMOR, 8.0);
            piglin.setHealth(piglin.getMaxHealth());
        }
        else if (entity instanceof Vindicator vindicator) {
            setAttr(vindicator, Attributes.MAX_HEALTH, 60.0);
            setAttr(vindicator, Attributes.ATTACK_DAMAGE, 15.0);
            vindicator.setHealth(vindicator.getMaxHealth());
        }
        else if (entity instanceof Evoker evoker) {
            setAttr(evoker, Attributes.MAX_HEALTH, 45.0);
            evoker.setHealth(evoker.getMaxHealth());
        }
        else if (entity instanceof Pillager pillager) {
            setAttr(pillager, Attributes.MAX_HEALTH, 36.0);
            setAttr(pillager, Attributes.ATTACK_DAMAGE, 8.0);
            pillager.setHealth(pillager.getMaxHealth());
        }
    }

    private static void setAttr(LivingEntity entity, Holder<Attribute> attribute, double value) {
        var instance = entity.getAttribute(attribute);
        if (instance != null) instance.setBaseValue(value);
    }
}
