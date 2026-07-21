/*     */ package org.luaj.vm2.lib;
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
/*     */ final class Bit32Lib2
/*     */   extends TwoArgFunction
/*     */ {
/*     */   public LuaValue call(LuaValue arg1, LuaValue arg2) {
/* 120 */     switch (this.opcode) {
/*     */       case 0:
/* 122 */         return Bit32Lib.arshift(arg1.checkint(), arg2.checkint());
/*     */       case 1:
/* 124 */         return Bit32Lib.lrotate(arg1.checkint(), arg2.checkint());
/*     */       case 2:
/* 126 */         return Bit32Lib.lshift(arg1.checkint(), arg2.checkint());
/*     */       case 3:
/* 128 */         return Bit32Lib.rrotate(arg1.checkint(), arg2.checkint());
/*     */       case 4:
/* 130 */         return Bit32Lib.rshift(arg1.checkint(), arg2.checkint());
/*     */     } 
/* 132 */     return NIL;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\Bit32Lib$Bit32Lib2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */