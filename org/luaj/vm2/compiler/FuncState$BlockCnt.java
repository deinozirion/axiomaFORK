package org.luaj.vm2.compiler;

class BlockCnt {
  BlockCnt previous;
  
  short firstlabel;
  
  short firstgoto;
  
  short nactvar;
  
  boolean upval;
  
  boolean isloop;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\compiler\FuncState$BlockCnt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */