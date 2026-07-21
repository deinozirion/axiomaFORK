package org.antlr.axiom.v4.runtime.tree;

public interface Tree {
  Tree getParent();
  
  Object getPayload();
  
  Tree getChild(int paramInt);
  
  int getChildCount();
  
  String toStringTree();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\Tree.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */