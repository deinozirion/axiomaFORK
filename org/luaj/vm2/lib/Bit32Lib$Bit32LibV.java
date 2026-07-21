/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.Varargs;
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
/*     */ final class Bit32LibV
/*     */   extends VarArgFunction
/*     */ {
/*     */   public Varargs invoke(Varargs args) {
/*  96 */     switch (this.opcode) {
/*     */       case 0:
/*  98 */         return Bit32Lib.band(args);
/*     */       case 1:
/* 100 */         return Bit32Lib.bnot(args);
/*     */       case 2:
/* 102 */         return Bit32Lib.bor(args);
/*     */       case 3:
/* 104 */         return Bit32Lib.btest(args);
/*     */       case 4:
/* 106 */         return Bit32Lib.bxor(args);
/*     */       case 5:
/* 108 */         return (Varargs)Bit32Lib.extract(args.checkint(1), args.checkint(2), args.optint(3, 1));
/*     */       case 6:
/* 110 */         return (Varargs)Bit32Lib.replace(args.checkint(1), args.checkint(2), args.checkint(3), args.optint(4, 1));
/*     */     } 
/* 112 */     return (Varargs)NIL;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\Bit32Lib$Bit32LibV.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */