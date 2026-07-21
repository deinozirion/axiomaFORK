/*     */ package com.moulberry.axiom.packets;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.EntityDataUtils;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1530;
/*     */ import net.minecraft.class_1533;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3730;
/*     */ import net.minecraft.class_9141;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AxiomServerboundSpawnEntity implements AxiomServerboundPacket {
/*  33 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:spawn_entity"); private final List<SpawnEntry> entries; public static final class SpawnEntry extends Record { private final UUID newUuid; private final class_243 position; private final float yaw; private final float pitch; @Nullable
/*     */     private final UUID copyFrom; private final class_2487 tag;
/*  35 */     public SpawnEntry(UUID newUuid, class_243 position, float yaw, float pitch, @Nullable UUID copyFrom, class_2487 tag) { this.newUuid = newUuid; this.position = position; this.yaw = yaw; this.pitch = pitch; this.copyFrom = copyFrom; this.tag = tag; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  35 */       //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry; } public UUID newUuid() { return this.newUuid; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;
/*  35 */       //   0	8	1	o	Ljava/lang/Object; } public class_243 position() { return this.position; } public float yaw() { return this.yaw; } public float pitch() { return this.pitch; } @Nullable public UUID copyFrom() { return this.copyFrom; } public class_2487 tag() { return this.tag; }
/*     */      public SpawnEntry(class_2540 friendlyByteBuf) {
/*  37 */       this(friendlyByteBuf.method_10790(), friendlyByteBuf.method_52996(), friendlyByteBuf.readFloat(), friendlyByteBuf.readFloat(), (UUID)friendlyByteBuf
/*  38 */           .method_43827(buf -> buf.method_10790()), friendlyByteBuf.method_10798());
/*     */     }
/*     */     
/*     */     public static void write(class_2540 friendlyByteBuf, SpawnEntry entry) {
/*  42 */       friendlyByteBuf.method_10797(entry.newUuid);
/*  43 */       friendlyByteBuf.method_52940(entry.position.field_1352);
/*  44 */       friendlyByteBuf.method_52940(entry.position.field_1351);
/*  45 */       friendlyByteBuf.method_52940(entry.position.field_1350);
/*  46 */       friendlyByteBuf.method_52941(entry.yaw);
/*  47 */       friendlyByteBuf.method_52941(entry.pitch);
/*  48 */       friendlyByteBuf.method_43826(entry.copyFrom, (buf, uuid) -> buf.method_10797(uuid));
/*  49 */       friendlyByteBuf.method_10794((class_2520)entry.tag);
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   public AxiomServerboundSpawnEntity(List<SpawnEntry> entries) {
/*  55 */     this.entries = entries;
/*     */   }
/*     */   
/*     */   public AxiomServerboundSpawnEntity(class_2540 friendlyByteBuf) {
/*  59 */     this.entries = friendlyByteBuf.method_34066(SpawnEntry::new);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/*  64 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  69 */     friendlyByteBuf.method_34062(this.entries, SpawnEntry::write);
/*     */   }
/*     */   
/*  72 */   private static final class_2470[] ROTATION_VALUES = class_2470.values();
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/*  76 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.ENTITY_SPAWN)) {
/*     */       return;
/*     */     }
/*     */     
/*  80 */     for (Iterator<SpawnEntry> iterator = this.entries.iterator(); iterator.hasNext(); ) { SpawnEntry entry = iterator.next();
/*  81 */       class_2338 blockPos = class_2338.method_49638((class_2374)entry.position);
/*  82 */       if (!class_1937.method_25953(blockPos)) {
/*     */         continue;
/*     */       }
/*     */       
/*  86 */       class_2487 tag = (entry.tag == null) ? new class_2487() : entry.tag;
/*     */       
/*  88 */       class_3218 serverLevel = player.method_51469();
/*     */       
/*  90 */       if (serverLevel.method_14190(entry.newUuid) != null)
/*     */         continue; 
/*  92 */       if (entry.copyFrom != null) {
/*  93 */         class_1297 entityCopyFrom = serverLevel.method_14190(entry.copyFrom);
/*  94 */         if (entityCopyFrom != null) {
/*  95 */           class_2487 compoundTag = EntityDataUtils.saveAsPassenger(entityCopyFrom);
/*  96 */           if (compoundTag != null) {
/*  97 */             compoundTag.method_10551("Dimension");
/*  98 */             tag = tag.method_10543(compoundTag);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 103 */       if (!tag.method_10545("id"))
/*     */         continue; 
/* 105 */       BooleanWrapper usedNewUuid = new BooleanWrapper(false);
/*     */       
/* 107 */       class_1297 spawned = class_1299.method_17842(tag, (class_1937)serverLevel, class_3730.field_16462, entity -> {
/*     */             if (usedNewUuid.value) {
/*     */               entity.method_5826(UUID.randomUUID());
/*     */             } else {
/*     */               usedNewUuid.value = true;
/*     */               
/*     */               entity.method_5826(entry.newUuid);
/*     */             } 
/*     */             
/*     */             if (entity instanceof class_1530) {
/*     */               class_1530 hangingEntity = (class_1530)entity;
/*     */               
/*     */               float changedYaw = entry.yaw - entity.method_36454();
/*     */               int rotations = Math.round(changedYaw / 90.0F);
/*     */               hangingEntity.method_5832(ROTATION_VALUES[rotations & 0x3]);
/*     */               if (entity instanceof class_1533) {
/*     */                 class_1533 itemFrame = (class_1533)entity;
/*     */                 if (itemFrame.method_5735().method_10166() == class_2350.class_2351.field_11052) {
/*     */                   itemFrame.method_6939(itemFrame.method_6934() - Math.round(changedYaw / 45.0F));
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             entity.method_5814(entry.position.field_1352, entry.position.field_1351, entry.position.field_1350);
/*     */             entity.method_36456(entry.yaw);
/*     */             entity.method_36457(entry.pitch);
/*     */             entity.method_5847(entity.method_36454());
/*     */             return entity;
/*     */           });
/* 135 */       if (spawned != null) {
/* 136 */         serverLevel.method_30736(spawned);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public static void register() {
/* 142 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSpawnEntity::new);
/*     */   }
/*     */   
/* 145 */   private static final class_2561 UNSUPPORTED_MESSAGE = (class_2561)class_2561.method_43470("Server doesn't support (or doesn't allow) spawning entities").method_27692(class_124.field_1061);
/*     */ 
/*     */   
/*     */   public void send() {
/* 149 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.CREATE_ENTITY)) {
/* 150 */       ChatUtils.error(UNSUPPORTED_MESSAGE);
/*     */       return;
/*     */     } 
/* 153 */     super.send();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSpawnEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */