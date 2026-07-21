/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.LuaTable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class insert
/*     */   extends VarArgFunction
/*     */ {
/*     */   public Varargs invoke(Varargs args) {
/*     */     LuaTable table;
/*     */     int pos;
/*     */     int max;
/* 122 */     switch (args.narg()) {
/*     */       case 2:
/* 124 */         table = args.checktable(1);
/* 125 */         table.insert(table.length() + 1, args.arg(2));
/* 126 */         return (Varargs)NONE;
/*     */       
/*     */       case 3:
/* 129 */         table = args.checktable(1);
/* 130 */         pos = args.checkint(2);
/* 131 */         max = table.length() + 1;
/* 132 */         if (pos < 1 || pos > max)
/* 133 */           argerror(2, "position out of bounds: " + pos + " not between 1 and " + max); 
/* 134 */         table.insert(pos, args.arg(3));
/* 135 */         return (Varargs)NONE;
/*     */     } 
/*     */     
/* 138 */     return (Varargs)error("wrong number of arguments to 'table.insert': " + args.narg() + " (must be 2 or 3)");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\TableLib$insert.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */