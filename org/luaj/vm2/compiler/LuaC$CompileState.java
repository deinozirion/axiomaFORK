/*     */ package org.luaj.vm2.compiler;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.Hashtable;
/*     */ import org.luaj.vm2.LuaString;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ import org.luaj.vm2.Prototype;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class CompileState
/*     */ {
/* 130 */   int nCcalls = 0;
/* 131 */   private final Hashtable strings = new Hashtable<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Prototype luaY_parser(InputStream z, String name) throws IOException {
/* 137 */     LexState lexstate = new LexState(this, z);
/* 138 */     FuncState funcstate = new FuncState();
/*     */     
/* 140 */     lexstate.fs = funcstate;
/* 141 */     lexstate.setinput(this, z.read(), z, LuaValue.valueOf(name));
/*     */     
/* 143 */     funcstate.f = new Prototype();
/* 144 */     funcstate.f.source = LuaValue.valueOf(name);
/* 145 */     lexstate.mainfunc(funcstate);
/* 146 */     Constants._assert((funcstate.prev == null));
/*     */     
/* 148 */     Constants._assert((lexstate.dyd == null || (lexstate.dyd.n_actvar == 0 && lexstate.dyd.n_gt == 0 && lexstate.dyd.n_label == 0)));
/*     */     
/* 150 */     return funcstate.f;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaString newTString(String s) {
/* 155 */     return cachedLuaString(LuaString.valueOf(s));
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaString newTString(LuaString s) {
/* 160 */     return cachedLuaString(s);
/*     */   }
/*     */   
/*     */   public LuaString cachedLuaString(LuaString s) {
/* 164 */     LuaString c = (LuaString)this.strings.get(s);
/* 165 */     if (c != null)
/* 166 */       return c; 
/* 167 */     this.strings.put(s, s);
/* 168 */     return s;
/*     */   }
/*     */   
/*     */   public String pushfstring(String string) {
/* 172 */     return string;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\compiler\LuaC$CompileState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */