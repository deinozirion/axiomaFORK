/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ 
/*    */ final class ResolveResult<V extends AbstractConfigValue>
/*    */ {
/*    */   public final ResolveContext context;
/*    */   public final V value;
/*    */   
/*    */   private ResolveResult(ResolveContext context, V value) {
/* 11 */     this.context = context;
/* 12 */     this.value = value;
/*    */   }
/*    */   
/*    */   static <V extends AbstractConfigValue> ResolveResult<V> make(ResolveContext context, V value) {
/* 16 */     return new ResolveResult<>(context, value);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   ResolveResult<AbstractConfigObject> asObjectResult() {
/* 22 */     if (!(this.value instanceof AbstractConfigObject))
/* 23 */       throw new ConfigException.BugOrBroken("Expecting a resolve result to be an object, but it was " + this.value); 
/* 24 */     Object<V> o = (Object<V>)this;
/* 25 */     return (ResolveResult)o;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   ResolveResult<AbstractConfigValue> asValueResult() {
/* 31 */     Object<V> o = (Object<V>)this;
/* 32 */     return (ResolveResult<AbstractConfigValue>)o;
/*    */   }
/*    */   
/*    */   ResolveResult<V> popTrace() {
/* 36 */     return make(this.context.popTrace(), this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 41 */     return "ResolveResult(" + this.value + ")";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ResolveResult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */