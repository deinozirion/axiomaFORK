/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2520;
/*    */ import net.minecraft.class_2540;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public final class SpawnEntry
/*    */   extends Record
/*    */ {
/*    */   private final UUID newUuid;
/*    */   private final class_243 position;
/*    */   private final float yaw;
/*    */   private final float pitch;
/*    */   @Nullable
/*    */   private final UUID copyFrom;
/*    */   private final class_2487 tag;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/packets/AxiomServerboundSpawnEntity$SpawnEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public SpawnEntry(UUID newUuid, class_243 position, float yaw, float pitch, @Nullable UUID copyFrom, class_2487 tag) {
/* 35 */     this.newUuid = newUuid; this.position = position; this.yaw = yaw; this.pitch = pitch; this.copyFrom = copyFrom; this.tag = tag; } public UUID newUuid() { return this.newUuid; } public class_243 position() { return this.position; } public float yaw() { return this.yaw; } public float pitch() { return this.pitch; } @Nullable public UUID copyFrom() { return this.copyFrom; } public class_2487 tag() { return this.tag; }
/*    */    public SpawnEntry(class_2540 friendlyByteBuf) {
/* 37 */     this(friendlyByteBuf.method_10790(), friendlyByteBuf.method_52996(), friendlyByteBuf.readFloat(), friendlyByteBuf.readFloat(), (UUID)friendlyByteBuf
/* 38 */         .method_43827(buf -> buf.method_10790()), friendlyByteBuf.method_10798());
/*    */   }
/*    */   
/*    */   public static void write(class_2540 friendlyByteBuf, SpawnEntry entry) {
/* 42 */     friendlyByteBuf.method_10797(entry.newUuid);
/* 43 */     friendlyByteBuf.method_52940(entry.position.field_1352);
/* 44 */     friendlyByteBuf.method_52940(entry.position.field_1351);
/* 45 */     friendlyByteBuf.method_52940(entry.position.field_1350);
/* 46 */     friendlyByteBuf.method_52941(entry.yaw);
/* 47 */     friendlyByteBuf.method_52941(entry.pitch);
/* 48 */     friendlyByteBuf.method_43826(entry.copyFrom, (buf, uuid) -> buf.method_10797(uuid));
/* 49 */     friendlyByteBuf.method_10794((class_2520)entry.tag);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSpawnEntity$SpawnEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */