/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundAnnotationUpdate
/*    */   implements AxiomClientboundPacket {
/* 14 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:annotation_update");
/*    */   private final List<AnnotationUpdateAction> actions;
/*    */   
/*    */   public AxiomClientboundAnnotationUpdate(List<AnnotationUpdateAction> actions) {
/* 18 */     this.actions = List.copyOf(actions);
/*    */   }
/*    */   
/*    */   public AxiomClientboundAnnotationUpdate(class_2540 friendlyByteBuf) {
/* 22 */     int length = friendlyByteBuf.method_10816();
/* 23 */     this.actions = new ArrayList<>(Math.min(256, length));
/* 24 */     for (int i = 0; i < length; i++) {
/* 25 */       AnnotationUpdateAction action = AnnotationUpdateAction.read(friendlyByteBuf);
/* 26 */       if (action != null) {
/* 27 */         this.actions.add(action);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 34 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 39 */     friendlyByteBuf.method_34062(this.actions, (buffer, action) -> action.write(buffer));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 44 */     for (AnnotationUpdateAction action : this.actions) {
/* 45 */       action.apply();
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 50 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundAnnotationUpdate::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundAnnotationUpdate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */