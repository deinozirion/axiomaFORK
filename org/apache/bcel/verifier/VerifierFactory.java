/*    */ package org.apache.bcel.verifier;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Vector;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VerifierFactory
/*    */ {
/* 36 */   private static final Map<String, Verifier> MAP = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 41 */   private static final List<VerifierFactoryObserver> OBSVERVERS = new Vector<>();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void attach(VerifierFactoryObserver o) {
/* 47 */     OBSVERVERS.add(o);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static void clear() {
/* 54 */     MAP.clear();
/* 55 */     OBSVERVERS.clear();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void detach(VerifierFactoryObserver o) {
/* 62 */     OBSVERVERS.remove(o);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Verifier getVerifier(String fullyQualifiedClassName) {
/* 72 */     return MAP.computeIfAbsent(fullyQualifiedClassName, k -> {
/*    */           Verifier v = new Verifier(k);
/*    */           notify(k);
/*    */           return v;
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Verifier[] getVerifiers() {
/* 84 */     return (Verifier[])MAP.values().toArray((Object[])Verifier.EMPTY_ARRAY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void notify(String fullyQualifiedClassName) {
/* 92 */     OBSVERVERS.forEach(vfo -> vfo.update(fullyQualifiedClassName));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\VerifierFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */