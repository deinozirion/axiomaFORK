/*     */ package org.luaj.vm2.script;
/*     */ 
/*     */ import javax.script.Bindings;
/*     */ import javax.script.CompiledScript;
/*     */ import javax.script.ScriptContext;
/*     */ import javax.script.ScriptEngine;
/*     */ import javax.script.ScriptException;
/*     */ import org.luaj.vm2.Globals;
/*     */ import org.luaj.vm2.LuaClosure;
/*     */ import org.luaj.vm2.LuaFunction;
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
/*     */ class LuajCompiledScript
/*     */   extends CompiledScript
/*     */ {
/*     */   final LuaFunction function;
/*     */   final Globals compiling_globals;
/*     */   
/*     */   LuajCompiledScript(LuaFunction function, Globals compiling_globals) {
/* 151 */     this.function = function;
/* 152 */     this.compiling_globals = compiling_globals;
/*     */   }
/*     */   
/*     */   public ScriptEngine getEngine() {
/* 156 */     return LuaScriptEngine.this;
/*     */   }
/*     */   
/*     */   public Object eval() throws ScriptException {
/* 160 */     return eval(LuaScriptEngine.this.getContext());
/*     */   }
/*     */ 
/*     */   
/*     */   public Object eval(Bindings bindings) throws ScriptException {
/* 165 */     return eval(((LuajContext)LuaScriptEngine.this.getContext()).globals, bindings);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object eval(ScriptContext context) throws ScriptException {
/* 170 */     return eval(((LuajContext)context).globals, context.getBindings(100));
/*     */   } Object eval(Globals g, Bindings b) throws ScriptException {
/*     */     LuaClosure luaClosure;
/*     */     LuaFunction luaFunction1;
/* 174 */     g.setmetatable((LuaValue)new LuaScriptEngine.BindingsMetatable(b));
/* 175 */     LuaFunction f = this.function;
/* 176 */     if (f.isclosure()) {
/* 177 */       luaClosure = new LuaClosure((f.checkclosure()).p, (LuaValue)g);
/*     */     } else {
/*     */       try {
/* 180 */         luaFunction1 = (LuaFunction)luaClosure.getClass().newInstance();
/* 181 */       } catch (Exception e) {
/* 182 */         throw new ScriptException(e);
/*     */       } 
/* 184 */       luaFunction1.initupvalue1((LuaValue)g);
/*     */     } 
/* 186 */     return LuaScriptEngine.toJava(luaFunction1.invoke((Varargs)LuaValue.NONE));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\script\LuaScriptEngine$LuajCompiledScript.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */