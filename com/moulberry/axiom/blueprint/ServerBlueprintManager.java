/*    */ package com.moulberry.axiom.blueprint;
/*    */ 
/*    */ import com.moulberry.axiom.packets.blueprint.AxiomClientboundBlueprintManifest;
/*    */ import java.io.BufferedInputStream;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.DirectoryStream;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_3222;
/*    */ 
/*    */ 
/*    */ public class ServerBlueprintManager
/*    */ {
/* 16 */   private static ServerBlueprintRegistry registry = null;
/*    */   
/*    */   public static void initialize(Path blueprintDirectory) {
/* 19 */     Map<String, RawBlueprint> map = new HashMap<>();
/* 20 */     loadRegistryFromFolder(map, blueprintDirectory, "/");
/* 21 */     registry = new ServerBlueprintRegistry(map);
/*    */   }
/*    */   
/*    */   public static void sendManifest(class_3222 serverPlayer) {
/* 25 */     if (registry != null) {
/* 26 */       AxiomClientboundBlueprintManifest.sendMulti(serverPlayer, registry);
/*    */     }
/*    */   }
/*    */   
/*    */   public static ServerBlueprintRegistry getRegistry() {
/* 31 */     return registry;
/*    */   }
/*    */   
/*    */   private static void loadRegistryFromFolder(Map<String, RawBlueprint> map, Path folder, String location) {
/* 35 */     if (!Files.isDirectory(folder, new java.nio.file.LinkOption[0])) {
/*    */       return;
/*    */     }
/*    */     
/* 39 */     try { DirectoryStream<Path> directoryStream = Files.newDirectoryStream(folder); 
/* 40 */       try { for (Path path : directoryStream) {
/* 41 */           String filename = path.getFileName().toString();
/* 42 */           if (filename.endsWith(".bp")) {
/*    */             try {
/* 44 */               RawBlueprint rawBlueprint = BlueprintIo.readRawBlueprint(new BufferedInputStream(Files.newInputStream(path, new java.nio.file.OpenOption[0])));
/* 45 */               String newLocation = location + location;
/* 46 */               map.put(newLocation, rawBlueprint);
/* 47 */             } catch (Exception e) {
/* 48 */               e.printStackTrace();
/*    */             }  continue;
/* 50 */           }  if (Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/* 51 */             String newLocation = location + location + "/";
/* 52 */             loadRegistryFromFolder(map, path, newLocation);
/*    */           } 
/*    */         } 
/* 55 */         if (directoryStream != null) directoryStream.close();  } catch (Throwable throwable) { if (directoryStream != null) try { directoryStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException) {}
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\ServerBlueprintManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */