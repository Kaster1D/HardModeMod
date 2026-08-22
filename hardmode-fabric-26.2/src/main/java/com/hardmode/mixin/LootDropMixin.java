package com.hardmode.mixin;

import com.hardmode.HardmodeMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntity.class)
public class LootDropMixin {

    @Inject(method = "dropAllDeathLoot", at = @At("TAIL"))
    private void hardmodeMultiplyDrops(ServerLevel level, DamageSource source, CallbackInfo ci) {
        if (!HardmodeMod.hardmodeActive) return;
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof Player) return;

        List<ItemEntity> items = level.getEntitiesOfClass(
            ItemEntity.class,
            self.getBoundingBox().inflate(4.0),
            item -> item.isAlive() && item.getItem().getCount() > 0
        );

        for (ItemEntity itemEntity : items) {
            ItemStack stack = itemEntity.getItem();
            int original = stack.getCount();
            int multiplied = Math.min((int) (original * 2.0), 64);
            if (multiplied > original) {
                stack.setCount(multiplied);
                itemEntity.setItem(stack);
            }

            if (Math.random() < 0.15) {
                ItemStack bonus = stack.copy();
                bonus.setCount(1);
                ItemEntity bonusEntity = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), bonus);
                level.addFreshEntity(bonusEntity);
            }
        }
    }
}
