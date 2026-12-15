package com.example.zombiehate.mixin;

import com.example.zombiehate.ZombieSmiter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * addFreshEntity is used for every brand-new entity spawn (spawn eggs, /summon,
 * spawners, natural spawns). Entities loaded back from disk do NOT go through it,
 * so already-existing zombies in old chunks are left alone.
 */
@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {

    @Inject(method = "addFreshEntity", at = @At("RETURN"))
    private void zombiehate$onFreshEntity(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && entity.getType() == EntityType.ZOMBIE) {
            ZombieSmiter.smite((ServerLevel) (Object) this, entity);
        }
    }
}
