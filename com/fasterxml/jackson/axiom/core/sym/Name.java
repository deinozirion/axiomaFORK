/*    */ package com.fasterxml.jackson.axiom.core.sym;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Name
/*    */ {
/*    */   protected final String _name;
/*    */   protected final int _hashCode;
/*    */   
/*    */   protected Name(String name, int hashCode) {
/* 17 */     this._name = name;
/* 18 */     this._hashCode = hashCode;
/*    */   }
/*    */   public String getName() {
/* 21 */     return this._name;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean equals(int paramInt);
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean equals(int paramInt1, int paramInt2);
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean equals(int paramInt1, int paramInt2, int paramInt3);
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean equals(int[] paramArrayOfint, int paramInt);
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 43 */     return this._name;
/*    */   } public final int hashCode() {
/* 45 */     return this._hashCode;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 49 */     return (o == this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\sym\Name.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */