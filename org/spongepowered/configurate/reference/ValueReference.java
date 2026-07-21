package org.spongepowered.configurate.reference;

import java.util.function.Function;
import org.spongepowered.configurate.reactive.Publisher;

public interface ValueReference<T, N extends org.spongepowered.configurate.ConfigurationNode> extends Publisher<T> {
  T get();
  
  boolean set(T paramT);
  
  boolean setAndSave(T paramT);
  
  Publisher<Boolean> setAndSaveAsync(T paramT);
  
  boolean update(Function<T, ? extends T> paramFunction);
  
  Publisher<Boolean> updateAsync(Function<T, ? extends T> paramFunction);
  
  N node();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\ValueReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */