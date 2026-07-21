/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class ResolveMemos
/*    */ {
/*    */   private final BadMap<MemoKey, AbstractConfigValue> memos;
/*    */   
/*    */   private ResolveMemos(BadMap<MemoKey, AbstractConfigValue> memos) {
/* 14 */     this.memos = memos;
/*    */   }
/*    */   
/*    */   ResolveMemos() {
/* 18 */     this(new BadMap<>());
/*    */   }
/*    */   
/*    */   AbstractConfigValue get(MemoKey key) {
/* 22 */     return this.memos.get(key);
/*    */   }
/*    */   
/*    */   ResolveMemos put(MemoKey key, AbstractConfigValue value) {
/* 26 */     return new ResolveMemos(this.memos.copyingPut(key, value));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ResolveMemos.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */