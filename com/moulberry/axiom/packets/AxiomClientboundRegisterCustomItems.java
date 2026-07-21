/*     */ package com.moulberry.axiom.packets;
/*     */ 
/*     */ import com.moulberry.axiom.displayentity.ItemList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_5455;
/*     */ import net.minecraft.class_8104;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ public class AxiomClientboundRegisterCustomItems
/*     */   implements AxiomClientboundPacket
/*     */ {
/*  21 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:register_custom_items");
/*     */   private final List<ItemList.Entry> entries;
/*     */   
/*     */   public AxiomClientboundRegisterCustomItems(class_2540 friendlyByteBuf) {
/*  25 */     List<ItemList.Entry> entries = new ArrayList<>();
/*     */     
/*  27 */     int count = friendlyByteBuf.method_10816();
/*  28 */     for (int i = 0; i < count; i++) {
/*     */       
/*  30 */       class_1799 itemStack = (class_1799)class_1799.field_48349.decode(friendlyByteBuf);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  35 */       class_2960 location = friendlyByteBuf.method_10810();
/*  36 */       String searchKey = friendlyByteBuf.method_19772();
/*     */       
/*  38 */       class_4590 defaultTransformation = null;
/*  39 */       if (friendlyByteBuf.readBoolean()) {
/*  40 */         Vector3f translation = friendlyByteBuf.method_49069();
/*  41 */         Quaternionf leftRotation = friendlyByteBuf.method_49070();
/*  42 */         Vector3f scale = friendlyByteBuf.method_49069();
/*  43 */         Quaternionf rightRotation = friendlyByteBuf.method_49070();
/*  44 */         defaultTransformation = new class_4590(translation, leftRotation, scale, rightRotation);
/*     */       } 
/*     */       
/*  47 */       class_8104 defaultBrightness = null;
/*  48 */       if (friendlyByteBuf.readBoolean()) {
/*  49 */         defaultBrightness = new class_8104(friendlyByteBuf.readByte(), friendlyByteBuf.readByte());
/*     */       }
/*     */       
/*  52 */       entries.add(new ItemList.Entry(itemStack, location, searchKey, defaultTransformation, defaultBrightness));
/*     */     } 
/*     */     
/*  55 */     this.entries = entries;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 packetIdentifier() {
/*  60 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  65 */     friendlyByteBuf.method_10804(this.entries.size());
/*     */     
/*  67 */     for (ItemList.Entry entry : this.entries) {
/*     */       
/*  69 */       class_1799.field_48349.encode(friendlyByteBuf, entry.itemStack());
/*     */ 
/*     */ 
/*     */       
/*  73 */       friendlyByteBuf.method_10812(entry.location());
/*  74 */       friendlyByteBuf.method_10814(entry.searchKey());
/*     */       
/*  76 */       if (entry.defaultItemDisplayTransformation() != null) {
/*  77 */         friendlyByteBuf.method_52964(true);
/*  78 */         class_4590 transformation = entry.defaultItemDisplayTransformation();
/*  79 */         friendlyByteBuf.method_49068(transformation.method_35865());
/*  80 */         friendlyByteBuf.method_49067(transformation.method_22937());
/*  81 */         friendlyByteBuf.method_49068(transformation.method_35866());
/*  82 */         friendlyByteBuf.method_49067(transformation.method_35867());
/*     */       } else {
/*  84 */         friendlyByteBuf.method_52964(false);
/*     */       } 
/*     */       
/*  87 */       if (entry.defaultItemDisplayBrightness() != null) {
/*  88 */         friendlyByteBuf.method_52964(true);
/*  89 */         friendlyByteBuf.method_52997(entry.defaultItemDisplayBrightness().comp_1240());
/*  90 */         friendlyByteBuf.method_52997(entry.defaultItemDisplayBrightness().comp_1241()); continue;
/*     */       } 
/*  92 */       friendlyByteBuf.method_52964(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handle(class_310 client, class_5455 registryAccess) {
/*  99 */     ItemList.INSTANCE.customEntriesDefinedByPacket = new ArrayList<>(this.entries);
/* 100 */     ItemList.INSTANCE.markDirty();
/*     */   }
/*     */   
/*     */   public static void register() {
/* 104 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundRegisterCustomItems::new);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundRegisterCustomItems.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */