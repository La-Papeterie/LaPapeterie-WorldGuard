package fr.lapapeterie.worldguard.fabric.mixin;

import fr.lapapeterie.worldguard.event.Guards;
import fr.lapapeterie.worldguard.fabric.SpawnTyped;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** deny-spawn, <mod>:spawn : nouvelles entités (pas celles chargées depuis le disque). */
@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @Inject(method = "addFreshEntity", at = @At("HEAD"), cancellable = true)
    private void lpwg$addFreshEntity(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        ServerLevel self = (ServerLevel) (Object) this;
        if (!Guards.server(self)) return;
        // patrouilles, renforts, événements... ne passent pas par checkSpawnRules
        boolean denied = entity instanceof SpawnTyped s && s.lpwg$spawnType() != null
                && !Guards.mobSpawning(self, entity.blockPosition(), s.lpwg$spawnType());
        if (denied || !Guards.maySpawn(self, entity)) cir.setReturnValue(false);
    }
}
