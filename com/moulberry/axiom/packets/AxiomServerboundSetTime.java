/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_1928;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_5321;
/*    */ import net.minecraft.class_7924;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundSetTime implements AxiomServerboundPacket {
/* 16 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_world_time");
/*    */   private final class_5321<class_1937> world;
/*    */   private final Integer time;
/*    */   private final Boolean freezeTime;
/*    */   
/*    */   public AxiomServerboundSetTime(class_5321<class_1937> world, Integer time, Boolean freezeTime) {
/* 22 */     this.world = world;
/* 23 */     this.time = time;
/* 24 */     this.freezeTime = freezeTime;
/*    */   }
/*    */   
/*    */   public AxiomServerboundSetTime(class_2540 friendlyByteBuf) {
/* 28 */     this.world = friendlyByteBuf.method_44112(class_7924.field_41223);
/* 29 */     this.time = (Integer)friendlyByteBuf.method_43827(class_2540::readInt);
/* 30 */     this.freezeTime = (Boolean)friendlyByteBuf.method_43827(class_2540::readBoolean);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 35 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 40 */     friendlyByteBuf.method_44116(this.world);
/* 41 */     friendlyByteBuf.method_43826(this.time, class_2540::method_53002);
/* 42 */     friendlyByteBuf.method_43826(this.freezeTime, class_2540::method_52964);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 47 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.WORLD_TIME)) {
/*    */       return;
/*    */     }
/*    */     
/* 51 */     class_3218 level = server.method_3847(this.world);
/* 52 */     if (level != null) {
/* 53 */       if (this.time != null) level.method_29199(this.time.intValue()); 
/* 54 */       if (this.freezeTime != null) ((class_1928.class_4310)level.method_64395().method_20746(class_1928.field_19396)).method_20758(!this.freezeTime.booleanValue(), null); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void register() {
/* 59 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetTime::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetTime.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */