/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.lang.reflect.Type;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Objects;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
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
/*    */ final class FileSerializer
/*    */   implements TypeSerializer<File>
/*    */ {
/* 34 */   static final FileSerializer INSTANCE = new FileSerializer();
/* 35 */   static final Class<File> TYPE = File.class;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public File deserialize(Type type, ConfigurationNode node) throws SerializationException {
/* 42 */     return ((Path)Objects.<Path>requireNonNull((Path)node.get(Path.class), "node did not contain a valid path")).toFile();
/*    */   }
/*    */ 
/*    */   
/*    */   public void serialize(Type type, File obj, ConfigurationNode node) throws SerializationException {
/* 47 */     if (obj == null) {
/* 48 */       node.set(null);
/*    */     } else {
/* 50 */       node.set(Path.class, obj.toPath());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\FileSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */