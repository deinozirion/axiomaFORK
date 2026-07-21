package org.spongepowered.configurate.util;

import java.util.Map;

@FunctionalInterface
public interface MapFactory {
  <K, V> Map<K, V> create();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\MapFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */