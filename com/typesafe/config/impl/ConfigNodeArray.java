/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.Collection;
/*    */ 
/*    */ final class ConfigNodeArray extends ConfigNodeComplexValue {
/*    */   ConfigNodeArray(Collection<AbstractConfigNode> children) {
/*  7 */     super(children);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ConfigNodeArray newNode(Collection<AbstractConfigNode> nodes) {
/* 12 */     return new ConfigNodeArray(nodes);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeArray.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */