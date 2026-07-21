package com.jhlabs.image;

public interface Quantizer {
  void setup(int paramInt);
  
  void addPixels(int[] paramArrayOfint, int paramInt1, int paramInt2);
  
  int[] buildColorTable();
  
  int getIndexForColor(int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\Quantizer.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */