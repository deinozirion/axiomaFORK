package org.apache.bcel.verifier.structurals;

import java.util.ArrayList;
import org.apache.bcel.generic.InstructionHandle;

public interface InstructionContext {
  boolean execute(Frame paramFrame, ArrayList<InstructionContext> paramArrayList, InstConstraintVisitor paramInstConstraintVisitor, ExecutionVisitor paramExecutionVisitor);
  
  ExceptionHandler[] getExceptionHandlers();
  
  Frame getInFrame();
  
  InstructionHandle getInstruction();
  
  Frame getOutFrame(ArrayList<InstructionContext> paramArrayList);
  
  InstructionContext[] getSuccessors();
  
  int getTag();
  
  void setTag(int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\InstructionContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */