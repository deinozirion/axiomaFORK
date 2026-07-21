/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_6885;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface BlockCondition
/*     */ {
/*     */   boolean matches(class_2680 paramclass_2680);
/*     */   
/*     */   @Nullable
/*     */   static BlockCondition fromMinecraftOrCustomTag(BlockList.MinecraftOrCustomTagSet tagSet) {
/*  24 */     if (tagSet == null) {
/*  25 */       return null;
/*     */     }
/*  27 */     if (tagSet.minecraft() != null) {
/*  28 */       if (tagSet.customSet() != null) {
/*  29 */         return new AnyCondition(List.of(new MatchesTag(tagSet.minecraft()), new MatchesCustomTag(tagSet.customSet())));
/*     */       }
/*  31 */       return new MatchesTag(tagSet.minecraft());
/*     */     } 
/*  33 */     if (tagSet.customSet() != null) {
/*  34 */       return new MatchesCustomTag(tagSet.customSet());
/*     */     }
/*  36 */     return null;
/*     */   }
/*     */   @Nullable
/*     */   static BlockCondition fromCustomBlock(CustomBlock customBlock) {
/*  40 */     return fromCustomBlocks(List.of(customBlock));
/*     */   }
/*     */   @Nullable
/*     */   static BlockCondition fromCustomBlocks(Collection<CustomBlock> customBlocks) {
/*  44 */     Set<class_2248> blocks = new HashSet<>();
/*  45 */     Set<class_2680> blockStates = new HashSet<>();
/*     */     
/*  47 */     for (CustomBlock fromBlock : customBlocks) {
/*  48 */       if (fromBlock instanceof class_2248) { class_2248 block = (class_2248)fromBlock;
/*  49 */         blocks.add(block); continue; }
/*     */       
/*  51 */       for (CustomBlockState possibleCustomState : fromBlock.axiom$getPossibleCustomStates()) {
/*  52 */         blockStates.add(possibleCustomState.getVanillaState());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  57 */     if (!blockStates.isEmpty()) {
/*  58 */       for (class_2248 block : blocks) {
/*  59 */         blockStates.addAll((Collection<? extends class_2680>)block.method_9595().method_11662());
/*     */       }
/*     */       
/*  62 */       if (blockStates.size() == 1) {
/*  63 */         return new SpecificState(blockStates.iterator().next());
/*     */       }
/*  65 */       return new StateSet(blockStates);
/*     */     } 
/*  67 */     if (!blocks.isEmpty()) {
/*  68 */       if (blocks.size() == 1) {
/*  69 */         return new AnyState(blocks.iterator().next());
/*     */       }
/*  71 */       return new BlockSet(blocks);
/*     */     } 
/*     */     
/*  74 */     return null;
/*     */   }
/*     */   public static final class MatchesTag extends Record implements BlockCondition { private final class_6885<class_2248> tag;
/*     */     
/*  78 */     public MatchesTag(class_6885<class_2248> tag) { this.tag = tag; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #78	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  78 */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag; } public class_6885<class_2248> tag() { return this.tag; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #78	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag; }
/*     */     public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #78	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesTag;
/*     */       //   0	8	1	o	Ljava/lang/Object; } public boolean matches(class_2680 blockState) {
/*  81 */       return this.tag.method_40241(blockState.method_41520());
/*     */     } }
/*     */   public static final class MatchesCustomTag extends Record implements BlockCondition { private final Set<class_2960> customTag;
/*     */     
/*  85 */     public MatchesCustomTag(Set<class_2960> customTag) { this.customTag = customTag; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #85	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #85	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #85	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$MatchesCustomTag;
/*  85 */       //   0	8	1	o	Ljava/lang/Object; } public Set<class_2960> customTag() { return this.customTag; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/*  88 */       return this.customTag.contains(blockState.method_26204().method_40142().method_40237().method_29177());
/*     */     } }
/*     */   public static final class AnyState extends Record implements BlockCondition { private final class_2248 block;
/*     */     
/*  92 */     public AnyState(class_2248 block) { this.block = block; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$AnyState;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #92	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyState; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$AnyState;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #92	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyState; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$AnyState;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #92	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyState;
/*  92 */       //   0	8	1	o	Ljava/lang/Object; } public class_2248 block() { return this.block; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/*  95 */       return (blockState.method_26204() == this.block);
/*     */     } }
/*     */   public static final class SpecificState extends Record implements BlockCondition { private final class_2680 blockState;
/*     */     
/*  99 */     public SpecificState(class_2680 blockState) { this.blockState = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$SpecificState;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #99	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$SpecificState; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$SpecificState;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #99	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$SpecificState; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$SpecificState;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #99	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$SpecificState;
/*  99 */       //   0	8	1	o	Ljava/lang/Object; } public class_2680 blockState() { return this.blockState; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/* 102 */       return (blockState == this.blockState);
/*     */     } }
/*     */   public static final class StateSet extends Record implements BlockCondition { private final Set<class_2680> set;
/*     */     
/* 106 */     public StateSet(Set<class_2680> set) { this.set = set; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$StateSet;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #106	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$StateSet; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$StateSet;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #106	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$StateSet; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$StateSet;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #106	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$StateSet;
/* 106 */       //   0	8	1	o	Ljava/lang/Object; } public Set<class_2680> set() { return this.set; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/* 109 */       return this.set.contains(blockState);
/*     */     } }
/*     */   public static final class BlockSet extends Record implements BlockCondition { private final Set<class_2248> set;
/*     */     
/* 113 */     public BlockSet(Set<class_2248> set) { this.set = set; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$BlockSet;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #113	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$BlockSet; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$BlockSet;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #113	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$BlockSet; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$BlockSet;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #113	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$BlockSet;
/* 113 */       //   0	8	1	o	Ljava/lang/Object; } public Set<class_2248> set() { return this.set; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/* 116 */       return this.set.contains(blockState.method_26204());
/*     */     } }
/*     */   public static final class AnyCondition extends Record implements BlockCondition { private final List<BlockCondition> conditions;
/*     */     
/* 120 */     public AnyCondition(List<BlockCondition> conditions) { this.conditions = conditions; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #120	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #120	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #120	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/BlockCondition$AnyCondition;
/* 120 */       //   0	8	1	o	Ljava/lang/Object; } public List<BlockCondition> conditions() { return this.conditions; }
/*     */     
/*     */     public boolean matches(class_2680 blockState) {
/* 123 */       for (BlockCondition condition : this.conditions) {
/* 124 */         if (condition.matches(blockState)) return true; 
/*     */       } 
/* 126 */       return false;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\BlockCondition.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */