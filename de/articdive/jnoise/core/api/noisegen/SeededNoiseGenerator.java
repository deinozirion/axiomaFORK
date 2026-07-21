package de.articdive.jnoise.core.api.noisegen;

public interface SeededNoiseGenerator extends NoiseGenerator {
  double evaluateNoise(double paramDouble, long paramLong);
  
  double evaluateNoise(double paramDouble1, double paramDouble2, long paramLong);
  
  double evaluateNoise(double paramDouble1, double paramDouble2, double paramDouble3, long paramLong);
  
  double evaluateNoise(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, long paramLong);
  
  long getSeed();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\core\api\noisegen\SeededNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */