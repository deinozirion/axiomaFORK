package org.spongepowered.configurate;

public interface CommentedConfigurationNodeIntermediary<N extends CommentedConfigurationNodeIntermediary<N>> extends ScopedConfigurationNode<N> {
  String comment();
  
  N comment(String paramString);
  
  N commentIfAbsent(String paramString);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\CommentedConfigurationNodeIntermediary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */