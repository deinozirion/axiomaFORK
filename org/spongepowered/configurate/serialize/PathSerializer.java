/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.net.URI;
/*    */ import java.nio.file.FileSystems;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.Paths;
/*    */ import java.util.List;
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
/*    */ final class PathSerializer
/*    */   implements TypeSerializer<Path>
/*    */ {
/* 31 */   private static final String[] EMPTY_STRING_ARRAY = new String[0];
/*    */   
/* 33 */   static final PathSerializer INSTANCE = new PathSerializer();
/* 34 */   static final Class<Path> TYPE = Path.class;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Path deserialize(Type type, ConfigurationNode node) throws SerializationException {
/* 41 */     if (node.isList()) {
/* 42 */       List<String> elements = node.getList(String.class);
/* 43 */       if (elements == null || elements.isEmpty())
/* 44 */         return Paths.get(".", new String[0]); 
/* 45 */       if (elements.size() == 1) {
/* 46 */         return Paths.get(elements.get(0), new String[0]);
/*    */       }
/*    */       
/* 49 */       return Paths.get(elements.get(0), (String[])elements.subList(1, elements.size()).toArray((Object[])EMPTY_STRING_ARRAY));
/* 50 */     }  if (node.isMap()) {
/* 51 */       throw new SerializationException("Paths must be a list of strings, or a single string");
/*    */     }
/* 53 */     Object value = node.rawScalar();
/* 54 */     if (value == null) {
/* 55 */       throw new SerializationException("must have scalar value");
/*    */     }
/*    */     
/* 58 */     if (value instanceof URI) {
/* 59 */       return Paths.get((URI)value);
/*    */     }
/* 61 */     return Paths.get(value.toString(), new String[0]);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void serialize(Type type, Path obj, ConfigurationNode node) throws SerializationException {
/* 67 */     if (obj == null) {
/* 68 */       node.set(null);
/*    */       
/*    */       return;
/*    */     } 
/* 72 */     if (node.isList()) {
/* 73 */       node.set(null);
/* 74 */       for (Path element : obj) {
/* 75 */         node.appendListNode().set(element.toString());
/*    */       }
/* 77 */     } else if (!obj.getFileSystem().equals(FileSystems.getDefault())) {
/* 78 */       node.set(URI.class, obj.toUri());
/*    */     } else {
/* 80 */       node.raw(obj.toString());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\PathSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */