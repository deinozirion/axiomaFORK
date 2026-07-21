/*     */ package com.moulberry.axiom.annotations;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundAnnotationUpdate;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.class_18;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_7225;
/*     */ 
/*     */ public class ServerAnnotations
/*     */   extends class_18
/*     */ {
/*  24 */   private final LinkedHashMap<UUID, AnnotationData> annotations = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  33 */   private static final class_18.class_8645<ServerAnnotations> FACTORY = new class_18.class_8645(ServerAnnotations::new, ServerAnnotations::read, null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ServerAnnotations read(class_2487 tag, class_7225.class_7874 provider) {
/*  41 */     ServerAnnotations serverAnnotations = new ServerAnnotations();
/*     */     
/*  43 */     for (String key : tag.method_10541()) {
/*     */       try {
/*  45 */         UUID uuid = UUID.fromString(key);
/*     */         
/*  47 */         byte[] bytes = VersionUtilsNbt.helperCompoundTagGetByteArray(tag, key).get();
/*  48 */         AnnotationData annotation = AnnotationData.read(new class_2540(Unpooled.wrappedBuffer(bytes)));
/*     */         
/*  50 */         serverAnnotations.annotations.put(uuid, annotation);
/*  51 */       } catch (Exception e) {
/*  52 */         Axiom.LOGGER.error("Error reading annotation", e);
/*     */       } 
/*     */     } 
/*     */     
/*  56 */     return serverAnnotations;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class_2487 method_75(class_2487 compoundTag, class_7225.class_7874 provider) {
/*  64 */     class_2540 friendlyByteBuf = new class_2540(Unpooled.buffer());
/*     */     
/*  66 */     for (Map.Entry<UUID, AnnotationData> entry : this.annotations.entrySet()) {
/*     */       try {
/*  68 */         friendlyByteBuf.method_52990(0);
/*  69 */         ((AnnotationData)entry.getValue()).write(friendlyByteBuf);
/*     */         
/*  71 */         byte[] bytes = new byte[friendlyByteBuf.writerIndex()];
/*  72 */         friendlyByteBuf.method_52952(0, bytes);
/*     */         
/*  74 */         compoundTag.method_10570(((UUID)entry.getKey()).toString(), bytes);
/*  75 */       } catch (Exception e) {
/*  76 */         Axiom.LOGGER.error("Error writing annotation", e);
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     return compoundTag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void sendAll(class_3218 serverLevel, class_3222 player) {
/*  87 */     ServerAnnotations serverAnnotations = (ServerAnnotations)serverLevel.method_14178().method_17981().method_20786(FACTORY, "axiom_annotations");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     List<AnnotationUpdateAction> actions = new ArrayList<>();
/*  93 */     actions.add(new AnnotationUpdateAction.ClearAllAnnotations());
/*     */     
/*  95 */     if (serverAnnotations != null) {
/*  96 */       for (Map.Entry<UUID, AnnotationData> entry : serverAnnotations.annotations.entrySet()) {
/*  97 */         actions.add(new AnnotationUpdateAction.CreateAnnotation(entry.getKey(), entry.getValue()));
/*     */       }
/*     */     }
/*     */     
/* 101 */     (new AxiomClientboundAnnotationUpdate(actions)).send(player);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void handleUpdates(class_3218 serverLevel, List<AnnotationUpdateAction> actions) {
/* 108 */     ServerAnnotations serverAnnotations = (ServerAnnotations)serverLevel.method_14178().method_17981().method_17924(FACTORY, "axiom_annotations");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     for (AnnotationUpdateAction action : actions) {
/* 114 */       if (action instanceof AnnotationUpdateAction.CreateAnnotation) { AnnotationUpdateAction.CreateAnnotation create = (AnnotationUpdateAction.CreateAnnotation)action;
/* 115 */         serverAnnotations.annotations.put(create.uuid(), create.annotationData());
/* 116 */         serverAnnotations.method_80(); continue; }
/* 117 */        if (action instanceof AnnotationUpdateAction.DeleteAnnotation) { AnnotationUpdateAction.DeleteAnnotation delete = (AnnotationUpdateAction.DeleteAnnotation)action;
/* 118 */         AnnotationData removed = serverAnnotations.annotations.remove(delete.uuid());
/* 119 */         if (removed != null)
/* 120 */           serverAnnotations.method_80();  continue; }
/*     */       
/* 122 */       if (action instanceof AnnotationUpdateAction.MoveAnnotation) { AnnotationUpdateAction.MoveAnnotation move = (AnnotationUpdateAction.MoveAnnotation)action;
/* 123 */         AnnotationData annotation = serverAnnotations.annotations.get(move.uuid());
/* 124 */         if (annotation != null) {
/* 125 */           annotation.setPosition(move.to());
/* 126 */           serverAnnotations.method_80();
/*     */         }  continue; }
/* 128 */        if (action instanceof AnnotationUpdateAction.ClearAllAnnotations) {
/* 129 */         if (!serverAnnotations.annotations.isEmpty()) {
/* 130 */           serverAnnotations.annotations.clear();
/* 131 */           serverAnnotations.method_80();
/*     */         }  continue;
/* 133 */       }  if (action instanceof AnnotationUpdateAction.RotateAnnotation) { AnnotationUpdateAction.RotateAnnotation rotate = (AnnotationUpdateAction.RotateAnnotation)action;
/* 134 */         AnnotationData annotation = serverAnnotations.annotations.get(rotate.uuid());
/* 135 */         if (annotation != null) {
/* 136 */           annotation.setRotation(rotate.to());
/* 137 */           serverAnnotations.method_80();
/*     */         }  continue; }
/*     */       
/* 140 */       throw new UnsupportedOperationException("Unknown action: " + String.valueOf(action.getClass()));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 145 */     AxiomClientboundAnnotationUpdate packet = new AxiomClientboundAnnotationUpdate(actions);
/* 146 */     for (class_3222 player : serverLevel.method_18456())
/* 147 */       packet.send(player); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\ServerAnnotations.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */