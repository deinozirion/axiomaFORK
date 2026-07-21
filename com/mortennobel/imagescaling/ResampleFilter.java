package com.mortennobel.imagescaling;

public interface ResampleFilter {
  float getSamplingRadius();
  
  float apply(float paramFloat);
  
  String getName();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\ResampleFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */