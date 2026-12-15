package fr.lapapeterie.worldguard.fabric;

import net.minecraft.world.entity.MobSpawnType;

/** Origine d'apparition mémorisée sur un mob (null s'il n'est pas passé par finalizeSpawn). */
public interface SpawnTyped {
    MobSpawnType lpwg$spawnType();
}
