/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.Collection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum ResolveStatus
/*    */ {
/* 12 */   UNRESOLVED, RESOLVED;
/*    */ 
/*    */   
/*    */   static final ResolveStatus fromValues(Collection<? extends AbstractConfigValue> values) {
/* 16 */     for (AbstractConfigValue v : values) {
/* 17 */       if (v.resolveStatus() == UNRESOLVED)
/* 18 */         return UNRESOLVED; 
/*    */     } 
/* 20 */     return RESOLVED;
/*    */   }
/*    */   
/*    */   static final ResolveStatus fromBoolean(boolean resolved) {
/* 24 */     return resolved ? RESOLVED : UNRESOLVED;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ResolveStatus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */