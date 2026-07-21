package org.apache.bcel.verifier.structurals;

import org.apache.bcel.generic.InstructionHandle;

public interface Subroutine {
  boolean contains(InstructionHandle paramInstructionHandle);
  
  int[] getAccessedLocalsIndices();
  
  InstructionHandle[] getEnteringJsrInstructions();
  
  InstructionHandle[] getInstructions();
  
  InstructionHandle getLeavingRET();
  
  int[] getRecursivelyAccessedLocalsIndices();
  
  Subroutine[] subSubs();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\Subroutine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */