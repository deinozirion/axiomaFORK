/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.LuaFunction;
/*     */ import org.luaj.vm2.LuaTable;
/*     */ import org.luaj.vm2.LuaThread;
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
/*     */ final class getinfo
/*     */   extends VarArgFunction
/*     */ {
/*     */   public Varargs invoke(Varargs args) {
/*     */     LuaFunction luaFunction;
/*     */     DebugLib.CallFrame frame;
/* 186 */     int a = 1;
/* 187 */     LuaThread thread = args.isthread(a) ? args.checkthread(a++) : DebugLib.this.globals.running;
/* 188 */     LuaValue func = args.arg(a++);
/* 189 */     String what = args.optjstring(a++, "flnStu");
/* 190 */     DebugLib.CallStack callstack = DebugLib.this.callstack(thread);
/*     */ 
/*     */ 
/*     */     
/* 194 */     if (func.isnumber()) {
/* 195 */       frame = callstack.getCallFrame(func.toint());
/* 196 */       if (frame == null)
/* 197 */         return (Varargs)NONE; 
/* 198 */       luaFunction = frame.f;
/* 199 */     } else if (luaFunction.isfunction()) {
/* 200 */       frame = callstack.findCallFrame((LuaValue)luaFunction);
/*     */     } else {
/* 202 */       return (Varargs)argerror(a - 2, "function or level");
/*     */     } 
/*     */ 
/*     */     
/* 206 */     DebugLib.DebugInfo ar = callstack.auxgetinfo(what, luaFunction, frame);
/* 207 */     LuaTable info = new LuaTable();
/* 208 */     if (what.indexOf('S') >= 0) {
/* 209 */       info.set((LuaValue)DebugLib.WHAT, (LuaValue)DebugLib.LUA);
/* 210 */       info.set((LuaValue)DebugLib.SOURCE, (LuaValue)valueOf(ar.source));
/* 211 */       info.set((LuaValue)DebugLib.SHORT_SRC, (LuaValue)valueOf(ar.short_src));
/* 212 */       info.set((LuaValue)DebugLib.LINEDEFINED, (LuaValue)valueOf(ar.linedefined));
/* 213 */       info.set((LuaValue)DebugLib.LASTLINEDEFINED, (LuaValue)valueOf(ar.lastlinedefined));
/*     */     } 
/* 215 */     if (what.indexOf('l') >= 0) {
/* 216 */       info.set((LuaValue)DebugLib.CURRENTLINE, (LuaValue)valueOf(ar.currentline));
/*     */     }
/* 218 */     if (what.indexOf('u') >= 0) {
/* 219 */       info.set((LuaValue)DebugLib.NUPS, (LuaValue)valueOf(ar.nups));
/* 220 */       info.set((LuaValue)DebugLib.NPARAMS, (LuaValue)valueOf(ar.nparams));
/* 221 */       info.set((LuaValue)DebugLib.ISVARARG, ar.isvararg ? (LuaValue)ONE : (LuaValue)ZERO);
/*     */     } 
/* 223 */     if (what.indexOf('n') >= 0) {
/* 224 */       info.set((LuaValue)DebugLib.NAME, (LuaValue)LuaValue.valueOf((ar.name != null) ? ar.name : "?"));
/* 225 */       info.set((LuaValue)DebugLib.NAMEWHAT, (LuaValue)LuaValue.valueOf(ar.namewhat));
/*     */     } 
/* 227 */     if (what.indexOf('t') >= 0) {
/* 228 */       info.set((LuaValue)DebugLib.ISTAILCALL, (LuaValue)ZERO);
/*     */     }
/* 230 */     if (what.indexOf('L') >= 0) {
/* 231 */       LuaTable lines = new LuaTable();
/* 232 */       info.set((LuaValue)DebugLib.ACTIVELINES, (LuaValue)lines);
/*     */       DebugLib.CallFrame cf;
/* 234 */       for (int l = 1; (cf = callstack.getCallFrame(l)) != null; l++) {
/* 235 */         if (cf.f == luaFunction)
/* 236 */           lines.insert(-1, (LuaValue)valueOf(cf.currentline())); 
/*     */       } 
/* 238 */     }  if (what.indexOf('f') >= 0 && 
/* 239 */       luaFunction != null) {
/* 240 */       info.set((LuaValue)DebugLib.FUNC, (LuaValue)luaFunction);
/*     */     }
/* 242 */     return (Varargs)info;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\DebugLib$getinfo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */