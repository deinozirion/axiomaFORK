/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.utils.NetworkHelper;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CustomBlockEntry
/*    */   extends Record
/*    */ {
/*    */   private final class_2960 id;
/*    */   private final String translationKey;
/*    */   private final class_1799 pickBlockStack;
/*    */   private final boolean doNormalInteractions;
/*    */   private final List<class_2769<?>> properties;
/*    */   private final List<class_2960> updaters;
/*    */   private final List<class_2680> blockStates;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #69	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #69	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #69	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/packets/AxiomClientboundCustomBlocks$CustomBlockEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CustomBlockEntry(class_2960 id, String translationKey, class_1799 pickBlockStack, boolean doNormalInteractions, List<class_2769<?>> properties, List<class_2960> updaters, List<class_2680> blockStates) {
/* 69 */     this.id = id; this.translationKey = translationKey; this.pickBlockStack = pickBlockStack; this.doNormalInteractions = doNormalInteractions; this.properties = properties; this.updaters = updaters; this.blockStates = blockStates; } public class_2960 id() { return this.id; } public String translationKey() { return this.translationKey; } public class_1799 pickBlockStack() { return this.pickBlockStack; } public boolean doNormalInteractions() { return this.doNormalInteractions; } public List<class_2769<?>> properties() { return this.properties; } public List<class_2960> updaters() { return this.updaters; } public List<class_2680> blockStates() { return this.blockStates; }
/*    */   
/*    */   public static CustomBlockEntry read(class_2540 friendlyByteBuf) {
/* 72 */     class_2960 id = friendlyByteBuf.method_10810();
/* 73 */     String translationKey = friendlyByteBuf.method_19772();
/* 74 */     class_1799 pickBlockStack = NetworkHelper.readItemStack(friendlyByteBuf);
/* 75 */     boolean doNormalInteractions = friendlyByteBuf.readBoolean();
/* 76 */     List<class_2769<?>> properties = friendlyByteBuf.method_34066(AxiomClientboundCustomBlocks::readProperty);
/* 77 */     List<class_2960> updaters = friendlyByteBuf.method_34066(class_2540::method_10810);
/* 78 */     List<class_2680> blockStates = friendlyByteBuf.method_34066(NetworkHelper::readBlockState);
/*    */     
/* 80 */     return new CustomBlockEntry(id, translationKey, pickBlockStack, doNormalInteractions, properties, updaters, blockStates);
/*    */   }
/*    */   
/*    */   public static void write(class_2540 friendlyByteBuf, CustomBlockEntry entry) {
/* 84 */     friendlyByteBuf.method_10812(entry.id);
/* 85 */     friendlyByteBuf.method_10814(entry.translationKey);
/* 86 */     NetworkHelper.writeItemStack(friendlyByteBuf, entry.pickBlockStack);
/* 87 */     friendlyByteBuf.method_52964(entry.doNormalInteractions);
/* 88 */     friendlyByteBuf.method_34062(entry.properties, AxiomClientboundCustomBlocks::writeProperty);
/* 89 */     friendlyByteBuf.method_34062(entry.updaters, class_2540::method_10812);
/* 90 */     friendlyByteBuf.method_34062(entry.blockStates, NetworkHelper::writeBlockState);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundCustomBlocks$CustomBlockEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */