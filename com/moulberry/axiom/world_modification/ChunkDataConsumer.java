package com.moulberry.axiom.world_modification;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import net.minecraft.class_2680;
import net.minecraft.class_2841;

@FunctionalInterface
public interface ChunkDataConsumer {
  void accept(Long2ObjectMap<CompressedBlockEntity> paramLong2ObjectMap, Long2ObjectMap<class_2841<class_2680>> paramLong2ObjectMap1);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\ChunkDataConsumer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */