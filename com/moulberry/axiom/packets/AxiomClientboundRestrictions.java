/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*    */ import com.moulberry.axiom.restrictions.Restrictions;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomClientboundRestrictions
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 17 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:restrictions");
/*    */   public final Restrictions restrictions;
/*    */   
/*    */   public AxiomClientboundRestrictions(Restrictions restrictions) {
/* 21 */     this.restrictions = restrictions;
/*    */   }
/*    */   
/*    */   public AxiomClientboundRestrictions(class_2540 friendlyByteBuf) {
/* 25 */     this.restrictions = new Restrictions(friendlyByteBuf);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 30 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 35 */     this.restrictions.write(friendlyByteBuf);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 40 */     ClientRestrictions.update(this.restrictions);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 44 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundRestrictions::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundRestrictions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */