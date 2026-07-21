/*    */ package org.apache.bcel.verifier.structurals;
/*    */ 
/*    */ import org.apache.bcel.Constants;
/*    */ import org.apache.bcel.generic.ObjectType;
/*    */ import org.apache.bcel.generic.ReferenceType;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UninitializedObjectType
/*    */   extends ReferenceType
/*    */   implements Constants
/*    */ {
/*    */   private final ObjectType initialized;
/*    */   
/*    */   public UninitializedObjectType(ObjectType t) {
/* 35 */     super((byte)15, "<UNINITIALIZED OBJECT OF TYPE '" + t.getClassName() + "'>");
/* 36 */     this.initialized = t;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 46 */     if (!(o instanceof UninitializedObjectType)) {
/* 47 */       return false;
/*    */     }
/* 49 */     return this.initialized.equals(((UninitializedObjectType)o).initialized);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ObjectType getInitialized() {
/* 57 */     return this.initialized;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 65 */     return this.initialized.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\UninitializedObjectType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */