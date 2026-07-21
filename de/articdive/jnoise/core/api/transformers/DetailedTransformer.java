package de.articdive.jnoise.core.api.transformers;

import de.articdive.jnoise.core.util.vectors.Vector2D;
import de.articdive.jnoise.core.util.vectors.Vector3D;
import de.articdive.jnoise.core.util.vectors.Vector4D;
import org.jetbrains.annotations.NotNull;

public interface DetailedTransformer {
  double transform(double paramDouble);
  
  @NotNull
  Vector2D transform(double paramDouble1, double paramDouble2);
  
  @NotNull
  Vector3D transform(double paramDouble1, double paramDouble2, double paramDouble3);
  
  @NotNull
  Vector4D transform(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\core\api\transformers\DetailedTransformer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */