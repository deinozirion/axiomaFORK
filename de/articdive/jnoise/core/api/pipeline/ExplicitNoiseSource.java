package de.articdive.jnoise.core.api.pipeline;

import org.jetbrains.annotations.NotNull;

public interface ExplicitNoiseSource<NR extends de.articdive.jnoise.core.api.noisegen.NoiseResult> extends NoiseSource {
  @NotNull
  NR evaluateNoiseResult(double paramDouble);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2, double paramDouble3);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\core\api\pipeline\ExplicitNoiseSource.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */