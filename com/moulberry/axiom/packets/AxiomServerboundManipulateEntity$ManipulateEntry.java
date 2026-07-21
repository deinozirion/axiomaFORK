/*     */ package com.moulberry.axiom.packets;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2709;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ManipulateEntry
/*     */   extends Record
/*     */ {
/*     */   private final UUID uuid;
/*     */   @Nullable
/*     */   private final Set<class_2709> relativeMovementSet;
/*     */   @Nullable
/*     */   private final class_243 position;
/*     */   private final float yaw;
/*     */   private final float pitch;
/*     */   private final class_2487 nbt;
/*     */   private final AxiomServerboundManipulateEntity.PassengerManipulation passengerManipulation;
/*     */   private final List<UUID> passengers;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #42	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #42	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #42	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundManipulateEntity$ManipulateEntry;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public UUID uuid() {
/*  42 */     return this.uuid; } @Nullable public Set<class_2709> relativeMovementSet() { return this.relativeMovementSet; } @Nullable public class_243 position() { return this.position; } public float yaw() { return this.yaw; } public float pitch() { return this.pitch; } public class_2487 nbt() { return this.nbt; } public AxiomServerboundManipulateEntity.PassengerManipulation passengerManipulation() { return this.passengerManipulation; } public List<UUID> passengers() { return this.passengers; }
/*     */ 
/*     */   
/*  45 */   public ManipulateEntry(UUID uuid, @Nullable Set<class_2709> relativeMovementSet, @Nullable class_243 position, float yaw, float pitch, class_2487 nbt, AxiomServerboundManipulateEntity.PassengerManipulation passengerManipulation, List<UUID> passengers) { passengers = List.copyOf(passengers); this.uuid = uuid; this.relativeMovementSet = relativeMovementSet; this.position = position; this.yaw = yaw;
/*     */     this.pitch = pitch;
/*     */     this.nbt = nbt;
/*     */     this.passengerManipulation = passengerManipulation;
/*  49 */     this.passengers = passengers; } public ManipulateEntry(UUID uuid, AxiomServerboundManipulateEntity.PassengerManipulation passengerManipulation, List<UUID> passengers) { this(uuid, null, null, 0.0F, 0.0F, null, passengerManipulation, passengers); }
/*     */ 
/*     */   
/*     */   public ManipulateEntry(UUID uuid, @Nullable class_243 position, class_2487 merge) {
/*  53 */     this(uuid, (position == null) ? null : class_2709.field_40711, position, 0.0F, 0.0F, merge, AxiomServerboundManipulateEntity.PassengerManipulation.NONE, 
/*  54 */         List.of());
/*     */   }
/*     */ 
/*     */   
/*     */   public ManipulateEntry(UUID uuid, @Nullable Set<class_2709> relativeMovementSet, @Nullable class_243 position, float yaw, float pitch, class_2487 merge) {
/*  59 */     this(uuid, relativeMovementSet, position, yaw, pitch, merge, AxiomServerboundManipulateEntity.PassengerManipulation.NONE, List.of());
/*     */   }
/*     */   
/*     */   public static ManipulateEntry read(class_2540 friendlyByteBuf) {
/*  63 */     UUID uuid = friendlyByteBuf.method_10790();
/*     */     
/*  65 */     int flags = friendlyByteBuf.readByte();
/*  66 */     Set<class_2709> relativeMovementSet = null;
/*  67 */     class_243 position = null;
/*  68 */     float yaw = 0.0F;
/*  69 */     float pitch = 0.0F;
/*  70 */     if (flags >= 0) {
/*  71 */       relativeMovementSet = class_2709.method_11744(flags);
/*  72 */       position = friendlyByteBuf.method_52996();
/*  73 */       yaw = friendlyByteBuf.readFloat();
/*  74 */       pitch = friendlyByteBuf.readFloat();
/*     */     } 
/*     */     
/*  77 */     class_2487 nbt = friendlyByteBuf.method_10798();
/*     */     
/*  79 */     AxiomServerboundManipulateEntity.PassengerManipulation passengerManipulation = (AxiomServerboundManipulateEntity.PassengerManipulation)friendlyByteBuf.method_10818(AxiomServerboundManipulateEntity.PassengerManipulation.class);
/*  80 */     List<UUID> passengers = List.of();
/*  81 */     if (passengerManipulation == AxiomServerboundManipulateEntity.PassengerManipulation.ADD_LIST || passengerManipulation == AxiomServerboundManipulateEntity.PassengerManipulation.REMOVE_LIST) {
/*  82 */       passengers = friendlyByteBuf.method_34066(buf -> buf.method_10790());
/*     */     }
/*     */     
/*  85 */     return new ManipulateEntry(uuid, relativeMovementSet, position, yaw, pitch, nbt, passengerManipulation, passengers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void write(class_2540 friendlyByteBuf, ManipulateEntry entry) {
/*  90 */     friendlyByteBuf.method_10797(entry.uuid);
/*     */     
/*  92 */     if (entry.position != null && entry.relativeMovementSet != null) {
/*  93 */       friendlyByteBuf.method_52997(class_2709.method_11741(entry.relativeMovementSet));
/*  94 */       friendlyByteBuf.method_52940(entry.position.field_1352);
/*  95 */       friendlyByteBuf.method_52940(entry.position.field_1351);
/*  96 */       friendlyByteBuf.method_52940(entry.position.field_1350);
/*  97 */       friendlyByteBuf.method_52941(entry.yaw);
/*  98 */       friendlyByteBuf.method_52941(entry.pitch);
/*     */     } else {
/* 100 */       friendlyByteBuf.method_52997(-1);
/*     */     } 
/*     */     
/* 103 */     friendlyByteBuf.method_10794((class_2520)entry.nbt);
/*     */     
/* 105 */     friendlyByteBuf.method_10817(entry.passengerManipulation);
/* 106 */     if (entry.passengerManipulation == AxiomServerboundManipulateEntity.PassengerManipulation.ADD_LIST || entry.passengerManipulation == AxiomServerboundManipulateEntity.PassengerManipulation.REMOVE_LIST)
/* 107 */       friendlyByteBuf.method_34062(entry.passengers, (buf, uuid) -> buf.method_10797(uuid)); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundManipulateEntity$ManipulateEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */