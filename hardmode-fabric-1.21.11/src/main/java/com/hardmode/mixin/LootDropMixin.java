package com.hardmode.mixin;

import com.hardmode.HardmodeMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntity.class)
public class LootDropMixin {

    @Inject(method = "dropLoot", at = @At("TAIL"))
    private void hardmodeMultiplyDrops(ServerWorld world, DamageSource source, boolean causedByPlayer, CallbackInfo ci) {
        if (!HardmodeMod.hardmodeActive) return;
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof PlayerEntity) return;

        Entity attacker = source.getAttacker();
        if (attacker == null) return;

        List<ItemEntity> items = world.getEntitiesByClass(
            ItemEntity.class,
            self.getBoundingBox().expand(4.0),
            item -> item.isAlive() && item.getStack().getCount() > 0
        );

        for (ItemEntity itemEntity : items) {
            ItemStack stack = itemEntity.getStack();
            int original = stack.getCount();
            int multiplied = Math.min((int) (original * 2.0), 64);
            if (multiplied > original) {
                stack.setCount(multiplied);
                itemEntity.setStack(stack);
            }

            if (Math.random() < 0.15) {
                ItemStack bonus = stack.copy();
                bonus.setCount(1);
                ItemEntity bonusEntity = new ItemEntity(world, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), bonus);
                world.spawnEntity(bonusEntity);
            }
        }
    }
}
