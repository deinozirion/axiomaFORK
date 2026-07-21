/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import org.luaj.vm2.LuaValue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class NumericCoercion
/*     */   implements CoerceLuaToJava.Coercion
/*     */ {
/*     */   static final int TARGET_TYPE_BYTE = 0;
/*     */   static final int TARGET_TYPE_CHAR = 1;
/*     */   static final int TARGET_TYPE_SHORT = 2;
/*     */   static final int TARGET_TYPE_INT = 3;
/*     */   static final int TARGET_TYPE_LONG = 4;
/*     */   static final int TARGET_TYPE_FLOAT = 5;
/*     */   static final int TARGET_TYPE_DOUBLE = 6;
/* 115 */   static final String[] TYPE_NAMES = new String[] { "byte", "char", "short", "int", "long", "float", "double" };
/*     */   
/*     */   final int targetType;
/*     */   
/*     */   public String toString() {
/* 120 */     return "NumericCoercion(" + TYPE_NAMES[this.targetType] + ")";
/*     */   }
/*     */   
/*     */   NumericCoercion(int targetType) {
/* 124 */     this.targetType = targetType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int score(LuaValue value) {
/* 129 */     int fromStringPenalty = 0;
/* 130 */     if (value.type() == 4) {
/* 131 */       value = value.tonumber();
/* 132 */       if (value.isnil()) {
/* 133 */         return CoerceLuaToJava.SCORE_UNCOERCIBLE;
/*     */       }
/* 135 */       fromStringPenalty = 4;
/*     */     } 
/* 137 */     if (value.isint()) {
/* 138 */       int i; switch (this.targetType) {
/*     */         case 0:
/* 140 */           i = value.toint();
/* 141 */           return fromStringPenalty + ((i == (byte)i) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE);
/*     */         
/*     */         case 1:
/* 144 */           i = value.toint();
/* 145 */           return fromStringPenalty + ((i == (byte)i) ? 1 : ((i == (char)i) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE));
/*     */         
/*     */         case 2:
/* 148 */           i = value.toint();
/* 149 */           return fromStringPenalty + ((i == (byte)i) ? 1 : ((i == (short)i) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE));
/*     */         
/*     */         case 3:
/* 152 */           i = value.toint();
/* 153 */           return fromStringPenalty + ((i == (byte)i) ? 2 : ((i == (char)i || i == (short)i) ? 1 : 0));
/*     */         
/*     */         case 5:
/* 156 */           return fromStringPenalty + 1;
/*     */         case 4:
/* 158 */           return fromStringPenalty + 1;
/*     */         case 6:
/* 160 */           return fromStringPenalty + 2;
/*     */       } 
/* 162 */       return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */     } 
/* 164 */     if (value.isnumber()) {
/* 165 */       double d; switch (this.targetType) {
/*     */         case 0:
/* 167 */           return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */         case 1:
/* 169 */           return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */         case 2:
/* 171 */           return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */         case 3:
/* 173 */           return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */         case 4:
/* 175 */           d = value.todouble();
/* 176 */           return fromStringPenalty + ((d == (long)d) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE);
/*     */         
/*     */         case 5:
/* 179 */           d = value.todouble();
/* 180 */           return fromStringPenalty + ((d == (float)d) ? 0 : CoerceLuaToJava.SCORE_WRONG_TYPE);
/*     */         
/*     */         case 6:
/* 183 */           d = value.todouble();
/* 184 */           return fromStringPenalty + ((d == (long)d || d == (float)d) ? 1 : 0);
/*     */       } 
/*     */       
/* 187 */       return CoerceLuaToJava.SCORE_WRONG_TYPE;
/*     */     } 
/*     */     
/* 190 */     return CoerceLuaToJava.SCORE_UNCOERCIBLE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object coerce(LuaValue value) {
/* 196 */     switch (this.targetType) {
/*     */       case 0:
/* 198 */         return Byte.valueOf((byte)value.toint());
/*     */       case 1:
/* 200 */         return Character.valueOf((char)value.toint());
/*     */       case 2:
/* 202 */         return Short.valueOf((short)value.toint());
/*     */       case 3:
/* 204 */         return Integer.valueOf(value.toint());
/*     */       case 4:
/* 206 */         return Long.valueOf((long)value.todouble());
/*     */       case 5:
/* 208 */         return Float.valueOf((float)value.todouble());
/*     */       case 6:
/* 210 */         return Double.valueOf(value.todouble());
/*     */     } 
/* 212 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\CoerceLuaToJava$NumericCoercion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */