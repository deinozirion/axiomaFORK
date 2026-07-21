/*     */ package META-INF.versions.16.org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.RecordComponent;
/*     */ import org.spongepowered.configurate.objectmapping.FieldDiscoverer;
/*     */ import org.spongepowered.configurate.objectmapping.RecordFieldDiscoverer;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.util.Types;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements FieldDiscoverer.InstanceFactory<Object[]>
/*     */ {
/*     */   public Object[] begin() {
/*  98 */     return new Object[recordComponents.length];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object complete(Object[] intermediate) throws SerializationException {
/* 104 */     for (int i = 0, length = intermediate.length; i < length; i++) {
/* 105 */       if (intermediate[i] == null && constructorParams[i].isPrimitive()) {
/* 106 */         intermediate[i] = Types.defaultValue(constructorParams[i]);
/*     */       }
/*     */     } 
/*     */     
/*     */     try {
/* 111 */       return clazzConstructor.newInstance(intermediate);
/* 112 */     } catch (InstantiationException|IllegalAccessException|java.lang.reflect.InvocationTargetException e) {
/* 113 */       throw new SerializationException(target.getType(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canCreateInstances() {
/* 119 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\META-INF\versions\16\org\spongepowered\configurate\objectmapping\RecordFieldDiscoverer$1.class
 * Java compiler version: 16 (60.0)
 * JD-Core Version:       1.1.3
 */