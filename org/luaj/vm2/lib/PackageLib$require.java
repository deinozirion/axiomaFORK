/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.LuaBoolean;
/*     */ import org.luaj.vm2.LuaString;
/*     */ import org.luaj.vm2.LuaTable;
/*     */ import org.luaj.vm2.LuaValue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class require
/*     */   extends OneArgFunction
/*     */ {
/*     */   public LuaValue call(LuaValue arg) {
/*     */     LuaBoolean luaBoolean;
/* 239 */     LuaString name = arg.checkstring();
/* 240 */     LuaValue loaded = PackageLib.this.package_.get((LuaValue)PackageLib._LOADED);
/* 241 */     LuaValue result = loaded.get((LuaValue)name);
/* 242 */     if (result.toboolean()) {
/* 243 */       if (result == PackageLib._SENTINEL)
/* 244 */         error("loop or previous error loading module '" + name + "'"); 
/* 245 */       return result;
/*     */     } 
/*     */ 
/*     */     
/* 249 */     LuaTable tbl = PackageLib.this.package_.get((LuaValue)PackageLib._SEARCHERS).checktable();
/* 250 */     StringBuffer sb = new StringBuffer();
/* 251 */     Varargs loader = null;
/* 252 */     for (int i = 1;; i++) {
/* 253 */       LuaValue searcher = tbl.get(i);
/* 254 */       if (searcher.isnil()) {
/* 255 */         error("module '" + name + "' not found: " + name + sb);
/*     */       }
/*     */ 
/*     */       
/* 259 */       loader = searcher.invoke((Varargs)name);
/* 260 */       if (loader.isfunction(1))
/*     */         break; 
/* 262 */       if (loader.isstring(1)) {
/* 263 */         sb.append(loader.tojstring(1));
/*     */       }
/*     */     } 
/*     */     
/* 267 */     loaded.set((LuaValue)name, (LuaValue)PackageLib._SENTINEL);
/* 268 */     result = loader.arg1().call((LuaValue)name, loader.arg(2));
/* 269 */     if (!result.isnil()) {
/* 270 */       loaded.set((LuaValue)name, result);
/* 271 */     } else if ((result = loaded.get((LuaValue)name)) == PackageLib._SENTINEL) {
/* 272 */       loaded.set((LuaValue)name, (LuaValue)(luaBoolean = LuaValue.TRUE));
/* 273 */     }  return (LuaValue)luaBoolean;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\PackageLib$require.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */