/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*    */ import com.moulberry.axiom.annotations.ServerAnnotations;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundAnnotationUpdate
/*    */   implements AxiomServerboundPacket {
/* 16 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:annotation_update");
/*    */   private final List<AnnotationUpdateAction> actions;
/*    */   
/*    */   public AxiomServerboundAnnotationUpdate(List<AnnotationUpdateAction> actions) {
/* 20 */     this.actions = List.copyOf(actions);
/*    */   }
/*    */   
/*    */   public AxiomServerboundAnnotationUpdate(class_2540 friendlyByteBuf) {
/* 24 */     int length = friendlyByteBuf.method_10816();
/* 25 */     this.actions = new ArrayList<>();
/* 26 */     for (int i = 0; i < length; i++) {
/* 27 */       AnnotationUpdateAction action = AnnotationUpdateAction.read(friendlyByteBuf);
/* 28 */       if (action != null) {
/* 29 */         this.actions.add(action);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 36 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 41 */     friendlyByteBuf.method_34062(this.actions, (buffer, action) -> action.write(buffer));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 46 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.ANNOTATION_CREATE)) {
/*    */       return;
/*    */     }
/* 49 */     ServerAnnotations.handleUpdates(player.method_51469(), this.actions);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 53 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundAnnotationUpdate::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundAnnotationUpdate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */