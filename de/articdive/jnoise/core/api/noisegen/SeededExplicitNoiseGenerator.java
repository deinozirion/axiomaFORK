package de.articdive.jnoise.core.api.noisegen;

import org.jetbrains.annotations.NotNull;

public interface SeededExplicitNoiseGenerator<NR extends NoiseResult> extends ExplicitNoiseGenerator<NR>, SeededNoiseGenerator {
  @NotNull
  NR evaluateNoiseResult(double paramDouble, long paramLong);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2, long paramLong);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2, double paramDouble3, long paramLong);
  
  @NotNull
  NR evaluateNoiseResult(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, long paramLong);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\core\api\noisegen\SeededExplicitNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */