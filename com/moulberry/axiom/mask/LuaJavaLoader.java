/*    */ package com.moulberry.axiom.mask;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import org.luaj.vm2.LuaFunction;
/*    */ import org.luaj.vm2.LuaValue;
/*    */ import org.luaj.vm2.Prototype;
/*    */ import org.luaj.vm2.luajc.JavaGen;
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
/*    */ 
/*    */ 
/*    */ public class LuaJavaLoader
/*    */   extends ClassLoader
/*    */ {
/* 34 */   private final Map<String, byte[]> unloaded = (Map)new HashMap<>();
/*    */   
/*    */   public LuaJavaLoader(ClassLoader parent) {
/* 37 */     super(parent);
/*    */   }
/*    */   
/*    */   public LuaFunction load(Prototype p, String classname, String filename, LuaValue env) {
/* 41 */     JavaGen jg = new JavaGen(p, classname, filename, false);
/* 42 */     return load(jg, env);
/*    */   }
/*    */   
/*    */   public LuaFunction load(JavaGen jg, LuaValue env) {
/* 46 */     include(jg);
/* 47 */     return load(jg.classname, env);
/*    */   }
/*    */   
/*    */   public LuaFunction load(String classname, LuaValue env) {
/*    */     try {
/* 52 */       Class<?> c = loadClass(classname);
/* 53 */       LuaFunction v = (LuaFunction)c.newInstance();
/* 54 */       v.initupvalue1(env);
/* 55 */       return v;
/* 56 */     } catch (Exception e) {
/* 57 */       e.printStackTrace();
/* 58 */       throw new IllegalStateException("bad class gen: " + String.valueOf(e));
/*    */     } 
/*    */   }
/*    */   
/*    */   public void include(JavaGen jg) {
/* 63 */     this.unloaded.put(jg.classname, jg.bytecode);
/* 64 */     for (int i = 0, n = (jg.inners != null) ? jg.inners.length : 0; i < n; i++) {
/* 65 */       include(jg.inners[i]);
/*    */     }
/*    */   }
/*    */   
/*    */   public Class findClass(String classname) throws ClassNotFoundException {
/* 70 */     byte[] bytes = this.unloaded.get(classname);
/* 71 */     if (bytes != null)
/* 72 */       return defineClass(classname, bytes, 0, bytes.length); 
/* 73 */     return super.findClass(classname);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\LuaJavaLoader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */