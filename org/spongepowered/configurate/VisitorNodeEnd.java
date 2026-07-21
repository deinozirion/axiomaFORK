/*    */ package org.spongepowered.configurate;
/*    */ 
/*    */ import java.util.Objects;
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
/*    */ final class VisitorNodeEnd
/*    */ {
/*    */   private final ConfigurationNode end;
/*    */   private final boolean isMap;
/*    */   
/*    */   VisitorNodeEnd(ConfigurationNode end, boolean isMap) {
/* 33 */     this.end = end;
/* 34 */     this.isMap = isMap;
/*    */   }
/*    */   
/*    */   ConfigurationNode end() {
/* 38 */     return this.end;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 43 */     if (this == o) {
/* 44 */       return true;
/*    */     }
/*    */     
/* 47 */     if (!(o instanceof VisitorNodeEnd)) {
/* 48 */       return false;
/*    */     }
/*    */     
/* 51 */     VisitorNodeEnd that = (VisitorNodeEnd)o;
/* 52 */     return end().equals(that.end());
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 57 */     return Objects.hash(new Object[] { end() });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   static <A extends AbstractConfigurationNode<?, A>, S, E extends Exception> A popFromVisitor(Object unknown, ConfigurationVisitor<S, ?, E> visitor, S state) throws E {
/* 63 */     if (unknown instanceof VisitorNodeEnd) {
/* 64 */       ConfigurationNode node = ((VisitorNodeEnd)unknown).end();
/* 65 */       if (((VisitorNodeEnd)unknown).isMap) {
/* 66 */         visitor.exitMappingNode(node, state);
/*    */       } else {
/* 68 */         visitor.exitListNode(node, state);
/*    */       } 
/* 70 */       return null;
/* 71 */     }  if (unknown instanceof AbstractConfigurationNode) {
/* 72 */       return (A)unknown;
/*    */     }
/* 74 */     throw (E)new IllegalStateException("Unknown value type " + unknown);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\VisitorNodeEnd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */