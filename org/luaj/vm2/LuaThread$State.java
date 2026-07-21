/*     */ package org.luaj.vm2;
/*     */ 
/*     */ import java.lang.ref.WeakReference;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class State
/*     */   implements Runnable
/*     */ {
/*     */   private final Globals globals;
/*     */   final WeakReference lua_thread;
/*     */   public final LuaValue function;
/* 170 */   Varargs args = LuaValue.NONE;
/* 171 */   Varargs result = LuaValue.NONE;
/* 172 */   String error = null;
/*     */   
/*     */   public LuaValue hookfunc;
/*     */   
/*     */   public boolean hookline;
/*     */   
/*     */   public boolean hookcall;
/*     */   
/*     */   public boolean hookrtrn;
/*     */   public int hookcount;
/*     */   public boolean inhook;
/*     */   public int lastline;
/*     */   public int bytecodes;
/* 185 */   public int status = 0;
/*     */   
/*     */   State(Globals globals, LuaThread lua_thread, LuaValue function) {
/* 188 */     this.globals = globals;
/* 189 */     this.lua_thread = new WeakReference<>(lua_thread);
/* 190 */     this.function = function;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void run() {
/*     */     try {
/* 196 */       Varargs a = this.args;
/* 197 */       this.args = LuaValue.NONE;
/* 198 */       this.result = this.function.invoke(a);
/* 199 */     } catch (Throwable t) {
/* 200 */       this.error = t.getMessage();
/*     */     } finally {
/* 202 */       this.status = 4;
/* 203 */       notify();
/*     */     } 
/*     */   }
/*     */   
/*     */   public synchronized Varargs lua_resume(LuaThread new_thread, Varargs args) {
/* 208 */     LuaThread previous_thread = this.globals.running;
/*     */     try {
/* 210 */       this.globals.running = new_thread;
/* 211 */       this.args = args;
/* 212 */       if (this.status == 0) {
/* 213 */         this.status = 2;
/* 214 */         (new Thread(this, "Coroutine-" + ++LuaThread.coroutine_count)).start();
/*     */       } else {
/* 216 */         notify();
/*     */       } 
/* 218 */       if (previous_thread != null)
/* 219 */         previous_thread.state.status = 3; 
/* 220 */       this.status = 2;
/* 221 */       wait();
/* 222 */       return (this.error != null) ? LuaValue.varargsOf(LuaValue.FALSE, LuaValue.valueOf(this.error)) : 
/* 223 */         LuaValue.varargsOf(LuaValue.TRUE, this.result);
/* 224 */     } catch (InterruptedException ie) {
/* 225 */       throw new OrphanedThread();
/*     */     } finally {
/* 227 */       this.args = LuaValue.NONE;
/* 228 */       this.result = LuaValue.NONE;
/* 229 */       this.error = null;
/* 230 */       this.globals.running = previous_thread;
/* 231 */       if (previous_thread != null)
/* 232 */         this.globals.running.state.status = 2; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public synchronized Varargs lua_yield(Varargs args) {
/*     */     try {
/* 238 */       this.result = args;
/* 239 */       this.status = 1;
/* 240 */       notify();
/*     */       while (true)
/* 242 */       { wait(LuaThread.thread_orphan_check_interval);
/* 243 */         if (this.lua_thread.get() == null) {
/* 244 */           this.status = 4;
/* 245 */           throw new OrphanedThread();
/*     */         } 
/* 247 */         if (this.status != 1)
/* 248 */           return this.args;  } 
/* 249 */     } catch (InterruptedException ie) {
/* 250 */       this.status = 4;
/* 251 */       throw new OrphanedThread();
/*     */     } finally {
/* 253 */       this.args = LuaValue.NONE;
/* 254 */       this.result = LuaValue.NONE;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\LuaThread$State.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */