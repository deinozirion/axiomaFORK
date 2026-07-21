/*     */ package com.moulberry.axiom.custom_blocks;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.moulberry.axiom.custom_blocks.update.CustomBlockPlacementLogic;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2689;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CustomBlockImplementation
/*     */   implements CustomBlock
/*     */ {
/*     */   private final class_2960 resourceLocation;
/*     */   private final String translationKey;
/*     */   private final class_1799 pickBlockItemStack;
/*     */   private final boolean sendServerPickBlockIfPossible;
/*     */   private final boolean preventRightClickInteraction;
/*     */   private final boolean preventShapeUpdates;
/*     */   private final CustomBlockState defaultBlockState;
/*     */   private final class_2689<CustomBlock, CustomBlockStateImplementation> stateDefinition;
/*     */   private final List<CustomBlockPlacementLogic> placementLogics;
/*     */   
/*     */   public CustomBlockImplementation(class_2960 resourceLocation, String translationKey, List<class_2769<?>> properties, List<class_2680> vanillaStates, @Nullable class_1799 pickBlockItemStack, boolean sendServerPickBlockIfPossible, boolean preventRightClickInteraction, boolean preventShapeUpdates, List<CustomBlockPlacementLogic> placementLogics) {
/*  39 */     IntWrapper index = new IntWrapper();
/*     */     
/*  41 */     class_2689.class_2690<CustomBlock, CustomBlockStateImplementation> builder = new class_2689.class_2690(this);
/*  42 */     Objects.requireNonNull(builder); properties.forEach(xva$0 -> rec$.method_11667(new class_2769[] { xva$0 }));
/*  43 */     class_2689<CustomBlock, CustomBlockStateImplementation> stateDefinition = builder.method_11668(customBlock -> (CustomBlockStateImplementation)customBlock.axiom$defaultCustomState(), (block, immutableMap, mapCodec) -> {
/*     */           if (index.value >= vanillaStates.size()) {
/*     */             throw new RuntimeException(String.valueOf(resourceLocation) + " - faulty definition: not enough vanilla states");
/*     */           }
/*     */           
/*     */           class_2680 vanillaState = vanillaStates.get(index.value);
/*     */           index.value++;
/*     */           return new CustomBlockStateImplementation(block, vanillaState, immutableMap, mapCodec);
/*     */         });
/*  52 */     if (index.value < vanillaStates.size()) {
/*  53 */       throw new RuntimeException(String.valueOf(resourceLocation) + " - faulty definition: too many vanilla states");
/*     */     }
/*     */     
/*  56 */     this.resourceLocation = resourceLocation;
/*  57 */     this.translationKey = translationKey;
/*  58 */     this.pickBlockItemStack = pickBlockItemStack;
/*  59 */     this.sendServerPickBlockIfPossible = sendServerPickBlockIfPossible;
/*  60 */     this.preventRightClickInteraction = preventRightClickInteraction;
/*  61 */     this.preventShapeUpdates = preventShapeUpdates;
/*  62 */     this.stateDefinition = stateDefinition;
/*  63 */     this.defaultBlockState = (CustomBlockState)stateDefinition.method_11664();
/*  64 */     this.placementLogics = placementLogics;
/*     */     
/*  66 */     for (CustomBlockPlacementLogic placementLogic : this.placementLogics) {
/*  67 */       if (!placementLogic.hasRequiredProperties(this.stateDefinition.method_11659())) {
/*  68 */         throw new RuntimeException(String.valueOf(resourceLocation) + " - state definition doesn't contain required property for " + String.valueOf(resourceLocation));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public class_2960 axiom$getResourceLocation() {
/*  74 */     return this.resourceLocation;
/*     */   }
/*     */   
/*     */   public String axiom$translationKey() {
/*  78 */     return this.translationKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_1799 axiom$customPickBlockStack() {
/*  83 */     return (this.pickBlockItemStack == null) ? null : this.pickBlockItemStack.method_7972();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_1799 axiom$asItemStack() {
/*  88 */     class_1799 customPickBlockStack = axiom$customPickBlockStack();
/*  89 */     if (customPickBlockStack != null && !customPickBlockStack.method_7960()) {
/*  90 */       return customPickBlockStack;
/*     */     }
/*  92 */     return new class_1799((class_1935)this.defaultBlockState.getVanillaState().method_26204().method_8389());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean sendServerPickBlockIfPossible() {
/*  98 */     return this.sendServerPickBlockIfPossible;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean preventRightClickInteraction() {
/* 103 */     return this.preventRightClickInteraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean preventShapeUpdates() {
/* 108 */     return this.preventShapeUpdates;
/*     */   }
/*     */   
/*     */   public class_2689<CustomBlock, CustomBlockStateImplementation> getStateDefinition() {
/* 112 */     return this.stateDefinition;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<class_2769<?>> axiom$getProperties() {
/* 117 */     return this.stateDefinition.method_11659();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CustomBlockState> axiom$getPossibleCustomStates() {
/* 123 */     return (List<CustomBlockState>)this.stateDefinition.method_11662();
/*     */   }
/*     */ 
/*     */   
/*     */   public CustomBlockState axiom$defaultCustomState() {
/* 128 */     return this.defaultBlockState;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CustomBlockState getCustomStateForPlacement(class_1750 blockPlaceContext, boolean force) {
/* 133 */     CustomBlockState blockState = this.defaultBlockState;
/* 134 */     for (CustomBlockPlacementLogic updater : this.placementLogics) {
/* 135 */       CustomBlockState newBlockState = updater.getStateForPlacement(blockState, blockPlaceContext);
/* 136 */       if (newBlockState == null) {
/* 137 */         if (force) {
/*     */           continue;
/*     */         }
/*     */         
/*     */         break;
/*     */       } 
/* 143 */       blockState = newBlockState;
/*     */     } 
/* 145 */     return blockState;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_blocks\CustomBlockImplementation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */