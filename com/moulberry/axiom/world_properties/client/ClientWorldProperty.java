/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.packets.AxiomServerboundSetWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyWidgetType;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ public abstract class ClientWorldProperty<T>
/*    */ {
/* 12 */   private static int GLOBAL_UPDATE_ID = 0;
/*    */   
/*    */   private final class_2960 id;
/*    */   private final String name;
/*    */   protected final boolean localizeName;
/* 17 */   protected int updateId = -1;
/*    */   protected T value;
/*    */   protected T serverValue;
/*    */   
/*    */   public ClientWorldProperty(class_2960 id, String name, boolean localizeName, T initialValue) {
/* 22 */     this.id = id;
/* 23 */     this.name = name;
/* 24 */     this.localizeName = localizeName;
/* 25 */     this.value = this.serverValue = initialValue;
/*    */   }
/*    */ 
/*    */   
/*    */   public abstract void renderImgui();
/*    */   
/*    */   public class_2960 getId() {
/* 32 */     return this.id;
/*    */   }
/*    */   public abstract WorldPropertyDataType<T> getType();
/*    */   public String getLocalizedName() {
/* 36 */     if (this.localizeName) {
/* 37 */       return AxiomI18n.get(this.name);
/*    */     }
/* 39 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public T getLocalValue() {
/* 44 */     return this.value;
/*    */   }
/*    */   
/*    */   public void setRemoteValue(byte[] bytes) {
/* 48 */     this.serverValue = (T)getType().deserialize(bytes);
/* 49 */     if (this.updateId < 0) {
/* 50 */       this.value = this.serverValue;
/*    */     }
/*    */   }
/*    */   
/*    */   public void changeLocalValue(T value) {
/* 55 */     GLOBAL_UPDATE_ID++;
/* 56 */     if (GLOBAL_UPDATE_ID < 0) GLOBAL_UPDATE_ID = 0;
/*    */     
/* 58 */     this.updateId = GLOBAL_UPDATE_ID;
/* 59 */     this.value = value;
/*    */     
/* 61 */     (new AxiomServerboundSetWorldProperty(getId(), getType().getTypeId(), 
/* 62 */         getType().serialize(this.value), this.updateId)).send();
/*    */   }
/*    */   
/*    */   public void ackChangesUpTo(int updateId) {
/* 66 */     if (this.updateId < 0)
/* 67 */       return;  if (this.updateId <= updateId) {
/* 68 */       this.updateId = -1;
/* 69 */       this.value = this.serverValue;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static ClientWorldProperty<?> read(class_2540 friendlyByteBuf) {
/* 74 */     class_2960 id = friendlyByteBuf.method_10810();
/* 75 */     String name = friendlyByteBuf.method_19772();
/* 76 */     boolean localizeName = friendlyByteBuf.readBoolean();
/* 77 */     WorldPropertyWidgetType<?> widgetType = WorldPropertyWidgetType.read(friendlyByteBuf);
/* 78 */     byte[] data = friendlyByteBuf.method_10795();
/*    */     
/* 80 */     return widgetType.create(id, name, localizeName, data);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldProperty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */