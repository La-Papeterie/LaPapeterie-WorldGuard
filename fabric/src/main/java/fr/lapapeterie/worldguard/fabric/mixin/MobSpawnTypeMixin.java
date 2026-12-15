package fr.lapapeterie.worldguard.fabric.mixin;

import fr.lapapeterie.worldguard.fabric.SpawnTyped;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobSpawnTypeMixin implements SpawnTyped {
    @Unique private MobSpawnType lpwg$type;

    @Inject(method = "finalizeSpawn", at = @At("HEAD"))
    private void lpwg$remember(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType type,
                               SpawnGroupData data, CompoundTag tag, CallbackInfoReturnable<SpawnGroupData> cir) {
        lpwg$type = type;
    }

    @Override
    public MobSpawnType lpwg$spawnType() {
        return lpwg$type;
    }
}
