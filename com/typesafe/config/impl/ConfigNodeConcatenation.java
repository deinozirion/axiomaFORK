/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.Collection;
/*    */ 
/*    */ final class ConfigNodeConcatenation extends ConfigNodeComplexValue {
/*    */   ConfigNodeConcatenation(Collection<AbstractConfigNode> children) {
/*  7 */     super(children);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ConfigNodeConcatenation newNode(Collection<AbstractConfigNode> nodes) {
/* 12 */     return new ConfigNodeConcatenation(nodes);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeConcatenation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */