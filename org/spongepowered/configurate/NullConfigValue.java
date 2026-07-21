/*    */ package org.spongepowered.configurate;
/*    */ 
/*    */ import java.util.Collections;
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
/*    */ final class NullConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
/*    */   implements ConfigValue<N, A>
/*    */ {
/* 30 */   private static final NullConfigValue INSTANCE = new NullConfigValue();
/*    */ 
/*    */   
/*    */   static <N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> NullConfigValue<N, A> instance() {
/* 34 */     return INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object get() {
/* 42 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(Object value) {
/* 47 */     throw new UnsupportedOperationException("Value should be changed from null type before setting value");
/*    */   }
/*    */ 
/*    */   
/*    */   public A putChild(Object key, A value) {
/* 52 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public A putChildIfAbsent(Object key, A value) {
/* 57 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public A child(Object key) {
/* 62 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterable<A> iterateChildren() {
/* 67 */     return Collections.emptySet();
/*    */   }
/*    */ 
/*    */   
/*    */   public NullConfigValue<N, A> copy(A holder) {
/* 72 */     return instance();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 77 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 87 */     return o instanceof NullConfigValue;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 92 */     return 1009;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 97 */     return "NullConfigValue{}";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\NullConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */