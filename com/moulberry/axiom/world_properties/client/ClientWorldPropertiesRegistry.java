/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyCategory;
/*    */ import java.util.HashMap;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ 
/*    */ public class ClientWorldPropertiesRegistry
/*    */ {
/* 13 */   public static LinkedHashMap<WorldPropertyCategory, List<ClientWorldProperty<?>>> PROPERTY_LIST = new LinkedHashMap<>();
/* 14 */   public static final Map<class_2960, ClientWorldProperty<?>> PROPERTY_MAP = new HashMap<>();
/*    */   
/*    */   public static void clear() {
/* 17 */     PROPERTY_MAP.clear();
/* 18 */     PROPERTY_LIST.clear();
/*    */   }
/*    */   
/*    */   public static void loadAll(LinkedHashMap<WorldPropertyCategory, List<ClientWorldProperty<?>>> properties) {
/* 22 */     PROPERTY_LIST = properties;
/*    */     
/* 24 */     PROPERTY_MAP.clear();
/* 25 */     for (List<ClientWorldProperty<?>> propertiesList : PROPERTY_LIST.values()) {
/* 26 */       for (ClientWorldProperty<?> property : propertiesList) {
/* 27 */         class_2960 id = property.getId();
/* 28 */         if (PROPERTY_MAP.containsKey(id)) {
/* 29 */           throw new RuntimeException("Duplicate property: " + String.valueOf(id));
/*    */         }
/* 31 */         PROPERTY_MAP.put(id, property);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertiesRegistry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */