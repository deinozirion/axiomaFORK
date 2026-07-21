/*     */ package com.moulberry.axiom.packets;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.EntityDataUtils;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ 
/*     */ public class AxiomServerboundRequestEntityData
/*     */   implements AxiomServerboundPacket
/*     */ {
/*  27 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:request_entity_data");
/*     */   
/*     */   private final long id;
/*     */   private final List<UUID> request;
/*     */   
/*     */   public AxiomServerboundRequestEntityData(long id, List<UUID> request) {
/*  33 */     this.id = id;
/*  34 */     this.request = List.copyOf(request);
/*     */   }
/*     */   
/*     */   public AxiomServerboundRequestEntityData(class_2540 friendlyByteBuf) {
/*  38 */     this.id = friendlyByteBuf.readLong();
/*  39 */     this.request = friendlyByteBuf.method_34066(buf -> buf.method_10790());
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/*  44 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  49 */     friendlyByteBuf.method_52974(this.id);
/*  50 */     friendlyByteBuf.method_34062(this.request, (buf, uuid) -> buf.method_10797(uuid));
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/*  55 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.ENTITY_REQUESTDATA)) {
/*  56 */       (new AxiomClientboundResponseEntityData(this.id, true, Map.of())).send(player);
/*     */       
/*     */       return;
/*     */     } 
/*  60 */     class_3218 serverLevel = player.method_51469();
/*     */     
/*  62 */     int maxPacketSize = 1048576;
/*  63 */     int remainingBytes = 1048576;
/*     */     
/*  65 */     Map<UUID, class_2487> entityData = new HashMap<>();
/*     */     
/*  67 */     Set<UUID> visitedEntities = new HashSet<>();
/*     */     
/*  69 */     for (UUID uuid : this.request) {
/*  70 */       if (!visitedEntities.add(uuid)) {
/*     */         continue;
/*     */       }
/*     */       
/*  74 */       class_1297 entity = serverLevel.method_14190(uuid);
/*  75 */       if (entity == null || entity instanceof net.minecraft.class_1657) {
/*     */         continue;
/*     */       }
/*     */       
/*  79 */       class_2487 entityTag = EntityDataUtils.saveRoot(entity);
/*  80 */       if (entityTag != null) {
/*  81 */         int size = entityTag.method_47988();
/*  82 */         if (size >= 1048576) {
/*  83 */           (new AxiomClientboundResponseEntityData(this.id, false, Map.of(uuid, entityTag))).send(player);
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/*  88 */         if (remainingBytes - size < 0) {
/*  89 */           (new AxiomClientboundResponseEntityData(this.id, false, entityData)).send(player);
/*  90 */           entityData.clear();
/*  91 */           remainingBytes = 1048576;
/*     */         } 
/*     */         
/*  94 */         entityData.put(uuid, entityTag);
/*  95 */         remainingBytes -= size;
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     (new AxiomClientboundResponseEntityData(this.id, true, entityData)).send(player);
/*     */   }
/*     */   
/*     */   public static void register() {
/* 103 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundRequestEntityData::new);
/*     */   }
/*     */   
/* 106 */   private static final class_2561 UNSUPPORTED_MESSAGE = (class_2561)class_2561.method_43470("Server doesn't support (or doesn't allow) requesting entity data").method_27692(class_124.field_1061);
/*     */ 
/*     */   
/*     */   public void send() {
/* 110 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_ENTITY)) {
/* 111 */       ChatUtils.error(UNSUPPORTED_MESSAGE);
/*     */       return;
/*     */     } 
/* 114 */     super.send();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundRequestEntityData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */