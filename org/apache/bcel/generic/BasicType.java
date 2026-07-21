/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.Const;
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
/*    */ public final class BasicType
/*    */   extends Type
/*    */ {
/*    */   public static BasicType getType(byte type) {
/* 28 */     switch (type) {
/*    */       case 12:
/* 30 */         return VOID;
/*    */       case 4:
/* 32 */         return BOOLEAN;
/*    */       case 8:
/* 34 */         return BYTE;
/*    */       case 9:
/* 36 */         return SHORT;
/*    */       case 5:
/* 38 */         return CHAR;
/*    */       case 10:
/* 40 */         return INT;
/*    */       case 11:
/* 42 */         return LONG;
/*    */       case 7:
/* 44 */         return DOUBLE;
/*    */       case 6:
/* 46 */         return FLOAT;
/*    */     } 
/* 48 */     throw new ClassGenException("Invalid type: " + type);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   BasicType(byte type) {
/* 59 */     super(type, Const.getShortTypeName(type));
/* 60 */     if (type < 4 || type > 12) {
/* 61 */       throw new ClassGenException("Invalid type: " + type);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object type) {
/* 70 */     return (type instanceof BasicType && ((BasicType)type).getType() == getType());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 78 */     return getType();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\BasicType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */