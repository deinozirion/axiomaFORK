/*    */ package com.moulberry.axiom.world_modification;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import com.moulberry.axiom.packets.SupportedProtocol;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2586;
/*    */ import net.minecraft.class_2591;
/*    */ import net.minecraft.class_7225;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClientBlockEntitySerializer
/*    */ {
/* 19 */   private static final class_2487 EMPTY = new class_2487();
/*    */   
/* 21 */   private static final Set<class_2591<?>> NO_DATA = Set.of(class_2591.field_11901, class_2591.field_11898, class_2591.field_11900, class_2591.field_11910, class_2591.field_16413);
/*    */ 
/*    */ 
/*    */   
/* 25 */   private static final Set<class_2591<?>> CLIENT_DATA = Set.of(class_2591.field_11911, class_2591.field_40330, class_2591.field_11890, class_2591.field_11913, class_2591.field_11905, class_2591.field_11895, class_2591.field_11906, class_2591.field_11902, class_2591.field_16549, class_2591.field_42780);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static class_2487 serialize(class_2586 blockEntity, class_7225.class_7874 provider) {
/* 36 */     class_2591<?> type = blockEntity.method_11017();
/*    */     
/* 38 */     if (NO_DATA.contains(type))
/* 39 */       return EMPTY; 
/* 40 */     if (CLIENT_DATA.contains(type) || !AxiomClient.hasPermission(AxiomPermission.CHUNK_REQUESTBLOCKENTITY) || !ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_CHUNK)) {
/* 41 */       return blockEntity.method_38244(provider);
/*    */     }
/* 43 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\ClientBlockEntitySerializer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */