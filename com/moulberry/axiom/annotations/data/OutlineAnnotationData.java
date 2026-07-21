package com.moulberry.axiom.annotations.data;

import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;

public interface OutlineAnnotationData extends AnnotationData {
  int getColour();
  
  void iteratePositions(TriIntConsumer paramTriIntConsumer);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\OutlineAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */