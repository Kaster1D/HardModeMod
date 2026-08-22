package com.hardmode.mixin;

import com.hardmode.HardmodeMod;
import com.hardmode.HardmodeManager;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderDragonFight.class)
public class DragonKillMixin {

    @Inject(method = "dragonKilled(Lnet/minecraft/entity/boss/dragon/EnderDragonEntity;)V", at = @At("HEAD"))
    private void onDragonKilled(EnderDragonEntity dragon, CallbackInfo ci) {
        if (!HardmodeMod.hardmodeActive) {
            activateHardmode();
        }
    }

    private void activateHardmode() {
        HardmodeMod.activateHardmode();
        HardmodeManager.setActive(true);
        HardmodeManager.save();

        if (HardmodeMod.getServer() != null) {
            for (ServerPlayerEntity player : HardmodeMod.getServer().getPlayerManager().getPlayerList()) {
                sendHardmodeMessage(player);
            }
        }
    }

    private void sendHardmodeMessage(ServerPlayerEntity player) {
        player.sendMessage(Text.literal(""), false);
        player.sendMessage(Text.literal("\u00a7c\u00a7l\u00a7k||| \u00a76\u00a7lHARDMODE ACTIVATED \u00a7c\u00a7l\u00a7k|||")
            .formatted(Formatting.DARK_RED, Formatting.BOLD), false);
        player.sendMessage(Text.literal("\u00a77Enemies are stronger. Loot is better. Forever.")
            .formatted(Formatting.GRAY), false);
        player.sendMessage(Text.literal("\u00a7eGood luck, survivor.")
            .formatted(Formatting.YELLOW), false);
        player.sendMessage(Text.literal(""), false);
    }
}
