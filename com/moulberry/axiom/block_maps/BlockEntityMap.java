/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2591;
/*    */ import net.minecraft.class_7923;
/*    */ 
/*    */ 
/*    */ public class BlockEntityMap
/*    */ {
/* 12 */   private static final Map<class_2248, class_2591<?>> blockBlockEntityTypeMap = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_2591<?> get(class_2248 block) {
/* 22 */     return blockBlockEntityTypeMap.get(block);
/*    */   }
/*    */   
/*    */   static {
/*    */     for (class_2591<?> blockEntityType : (Iterable<class_2591<?>>)class_7923.field_41181) {
/*    */       for (class_2248 validBlock : blockEntityType.field_19315)
/*    */         blockBlockEntityTypeMap.put(validBlock, blockEntityType); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockEntityMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */