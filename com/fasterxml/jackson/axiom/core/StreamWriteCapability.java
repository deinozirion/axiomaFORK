/*    */ package com.fasterxml.jackson.axiom.core;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.util.JacksonFeature;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum StreamWriteCapability
/*    */   implements JacksonFeature
/*    */ {
/* 24 */   CAN_WRITE_BINARY_NATIVELY(false),
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 34 */   CAN_WRITE_FORMATTED_NUMBERS(false);
/*    */ 
/*    */   
/*    */   private final boolean _defaultState;
/*    */ 
/*    */   
/*    */   private final int _mask;
/*    */ 
/*    */ 
/*    */   
/*    */   StreamWriteCapability(boolean defaultState) {
/* 45 */     this._defaultState = defaultState;
/* 46 */     this._mask = 1 << ordinal();
/*    */   }
/*    */   
/*    */   public boolean enabledByDefault() {
/* 50 */     return this._defaultState;
/*    */   } public boolean enabledIn(int flags) {
/* 52 */     return ((flags & this._mask) != 0);
/*    */   } public int getMask() {
/* 54 */     return this._mask;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\StreamWriteCapability.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */