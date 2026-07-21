/*    */ package com.moulberry.axiom.world_properties.server;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundSetWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyWidgetType;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ServerWorldProperty<T>
/*    */ {
/*    */   private final class_2960 id;
/*    */   private final String name;
/*    */   private final boolean localizeName;
/*    */   private WorldPropertyWidgetType<T> widget;
/*    */   private T value;
/*    */   private Predicate<T> handler;
/*    */   
/*    */   public ServerWorldProperty(class_2960 id, String name, boolean localizeName, WorldPropertyWidgetType<T> widget, T value, Predicate<T> handler) {
/* 26 */     this.id = id;
/* 27 */     this.name = name;
/* 28 */     this.localizeName = localizeName;
/* 29 */     this.widget = widget;
/* 30 */     this.value = value;
/* 31 */     this.handler = handler;
/*    */   }
/*    */   
/*    */   public class_2960 getId() {
/* 35 */     return this.id;
/*    */   }
/*    */   
/*    */   public WorldPropertyDataType<T> getType() {
/* 39 */     return this.widget.dataType();
/*    */   }
/*    */   
/*    */   public void update(class_3218 serverLevel, byte[] data) {
/* 43 */     this.value = (T)this.widget.dataType().deserialize(data);
/* 44 */     if (this.handler.test(this.value)) {
/*    */       
/* 46 */       AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(this.id, this.widget.dataType().getTypeId(), this.widget.dataType().serialize(this.value));
/*    */       
/* 48 */       for (class_3222 player : serverLevel.method_18456()) {
/* 49 */         if (AxiomServer.canUseAxiom(player)) {
/* 50 */           packet.send(player);
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setValue(T value) {
/* 57 */     this.value = value;
/*    */   }
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 61 */     friendlyByteBuf.method_10812(this.id);
/* 62 */     friendlyByteBuf.method_10814(this.name);
/* 63 */     friendlyByteBuf.method_52964(this.localizeName);
/* 64 */     this.widget.write(friendlyByteBuf);
/* 65 */     friendlyByteBuf.method_10813(this.widget.dataType().serialize(this.value));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\server\ServerWorldProperty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */