/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.moulberry.axiom.downgrade.Downgrader;
/*    */ import com.moulberry.axiom.utils.DFUHelper;
/*    */ import java.io.InputStream;
/*    */ import java.net.URL;
/*    */ import java.net.URLConnection;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LegacyBlocks
/*    */ {
/* 20 */   private static class_2680[] LEGACY_BLOCKS = null;
/*    */   
/*    */   public static class_2680[] getLegacyBlocks() {
/* 23 */     if (LEGACY_BLOCKS == null) {
/* 24 */       LEGACY_BLOCKS = new class_2680[4095];
/*    */       
/* 26 */       try { URL url = Downgrader.class.getClassLoader().getResource("legacy.json");
/*    */         
/* 28 */         URLConnection connection = url.openConnection();
/* 29 */         connection.setUseCaches(false);
/* 30 */         InputStream is = connection.getInputStream(); 
/* 31 */         try { byte[] bytes = is.readAllBytes();
/* 32 */           JsonObject jsonObject = (JsonObject)(new Gson()).fromJson(new String(bytes), JsonObject.class);
/* 33 */           for (Map.Entry<String, JsonElement> entry : (Iterable<Map.Entry<String, JsonElement>>)jsonObject.entrySet()) {
/* 34 */             String key = entry.getKey();
/* 35 */             String[] split = key.split(":");
/*    */             
/* 37 */             int blockId = Integer.parseInt(split[0]);
/* 38 */             int blockData = 0;
/* 39 */             if (split.length >= 2) {
/* 40 */               blockData = Integer.parseInt(split[1]);
/*    */             }
/*    */             
/* 43 */             String value = ((JsonElement)entry.getValue()).getAsString();
/*    */             
/* 45 */             class_2487 blockTag = DFUHelper.createBlockTag(value);
/*    */             
/* 47 */             class_2680 blockState = DFUHelper.updateBlockState(blockTag, 1631).result().orElse(class_2246.field_10124.method_9564());
/*    */             
/* 49 */             LEGACY_BLOCKS[blockId * 16 + blockData] = blockState;
/*    */           } 
/* 51 */           if (is != null) is.close();  } catch (Throwable throwable) { if (is != null)
/* 52 */             try { is.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 53 */       { throw new RuntimeException(e); }
/*    */     
/*    */     } 
/* 56 */     return LEGACY_BLOCKS;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\LegacyBlocks.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */