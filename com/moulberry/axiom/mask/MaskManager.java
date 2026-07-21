/*     */ package com.moulberry.axiom.mask;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.mask.elements.AllMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.AnyMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.BothMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.EitherMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.LuaMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.NotMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.SelectedMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.SolidMaskElement;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.elevation.ElevationTool;
/*     */ import com.moulberry.axiom.tools.modelling.ModellingTool;
/*     */ import com.moulberry.axiom.tools.shape.ShapeTool;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class MaskManager {
/*  27 */   private static MaskElement configuredMask = null;
/*  28 */   public static int[] mode = new int[] { 0 };
/*     */   
/*     */   public static boolean useLuaScript = false;
/*  31 */   public static String luaScript = null;
/*     */   
/*  33 */   private static final Set<class_2680> SOLID_BLOCKS = new HashSet<>();
/*     */   private static boolean calculatedSolidBlocks = false;
/*     */   
/*     */   private static void calculateSolidBlockSet() {
/*  37 */     if (calculatedSolidBlocks)
/*  38 */       return;  calculatedSolidBlocks = true;
/*     */     
/*  40 */     SOLID_BLOCKS.clear();
/*  41 */     for (class_2248 block : class_7923.field_41175) {
/*  42 */       for (UnmodifiableIterator<class_2680> unmodifiableIterator = block.method_9595().method_11662().iterator(); unmodifiableIterator.hasNext(); ) { class_2680 possibleState = unmodifiableIterator.next();
/*  43 */         if (possibleState.method_51366()) {
/*  44 */           SOLID_BLOCKS.add(possibleState);
/*     */         } }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public static MaskElement createSolidSourceMask() {
/*  51 */     return createSolidMask(2);
/*     */   }
/*     */   
/*     */   public static MaskElement createSolidDestMask() {
/*  55 */     return createSolidMask(1);
/*     */   }
/*     */   
/*     */   public static MaskElement getSourceMask() {
/*  59 */     return getMask(2, true);
/*     */   }
/*     */   
/*     */   public static MaskElement getDestMask() {
/*  63 */     return getMask(1, true);
/*     */   }
/*     */   
/*     */   public static MaskElement getDestMaskWithoutDefaultSelection() {
/*  67 */     return getMask(1, false);
/*     */   }
/*     */   private static MaskElement createSolidMask(int exclude) {
/*     */     boolean addSolid;
/*  71 */     if (!EditorUI.isActive()) return (MaskElement)new SolidMaskElement(); 
/*  72 */     if (mode[0] == exclude || !EditorWindowType.TOOL_MASKS.isOpen()) {
/*  73 */       if (Selection.getSelectionBuffer().isEmpty()) {
/*  74 */         return (MaskElement)new SolidMaskElement();
/*     */       }
/*  76 */       return (MaskElement)new BothMaskElement((MaskElement)new SelectedMaskElement(), (MaskElement)new SolidMaskElement());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  81 */     if (useLuaScript && luaScript != null) {
/*  82 */       return getLuaMask(true);
/*     */     }
/*     */     
/*  85 */     if (configuredMask == null) {
/*  86 */       return (MaskElement)new BothMaskElement((MaskElement)new SelectedMaskElement(), (MaskElement)new SolidMaskElement());
/*     */     }
/*  88 */     boolean addSelection = (!Selection.getSelectionBuffer().isEmpty() && !doesMaskContainSelection(configuredMask));
/*  89 */     MaybeNegatedSet possibleStates = possibleBlocks(configuredMask);
/*     */ 
/*     */     
/*  92 */     if (possibleStates == null) {
/*  93 */       addSolid = true;
/*  94 */     } else if (possibleStates.negated) {
/*  95 */       calculateSolidBlockSet();
/*  96 */       addSolid = !possibleStates.set.containsAll(SOLID_BLOCKS);
/*     */     } else {
/*  98 */       addSolid = false;
/*     */ 
/*     */       
/* 101 */       for (class_2680 blockState : possibleStates.set) {
/* 102 */         if (blockState.method_51366()) {
/* 103 */           addSolid = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 109 */     if (addSolid && addSelection) {
/* 110 */       return (MaskElement)new AllMaskElement(new MaskElement[] { (MaskElement)new SelectedMaskElement(), (MaskElement)new SolidMaskElement(), configuredMask });
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 115 */     if (addSelection) {
/* 116 */       return (MaskElement)new BothMaskElement((MaskElement)new SelectedMaskElement(), configuredMask);
/*     */     }
/*     */ 
/*     */     
/* 120 */     if (addSolid) {
/* 121 */       return (MaskElement)new BothMaskElement((MaskElement)new SolidMaskElement(), configuredMask);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 126 */     return configuredMask;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static MaskElement getSelectionMask() {
/* 132 */     if (!EditorUI.isActive()) return (MaskElement)new ConstantMaskElement(true); 
/* 133 */     if (!EditorWindowType.TOOL_MASKS.isOpen()) {
/* 134 */       return (MaskElement)new ConstantMaskElement(true);
/*     */     }
/*     */     
/* 137 */     if (useLuaScript && luaScript != null) {
/* 138 */       return getLuaMask(false);
/*     */     }
/*     */     
/* 141 */     if (configuredMask == null) {
/* 142 */       return (MaskElement)new ConstantMaskElement(true);
/*     */     }
/* 144 */     return configuredMask;
/*     */   }
/*     */ 
/*     */   
/*     */   private static MaskElement getMask(int exclude, boolean addDefaultSelection) {
/* 149 */     if (!EditorUI.isActive()) return (MaskElement)new ConstantMaskElement(true); 
/* 150 */     if (mode[0] == exclude || !EditorWindowType.TOOL_MASKS.isOpen()) {
/* 151 */       if (!addDefaultSelection || Selection.getSelectionBuffer().isEmpty()) {
/* 152 */         return (MaskElement)new ConstantMaskElement(true);
/*     */       }
/* 154 */       return (MaskElement)new SelectedMaskElement();
/*     */     } 
/*     */ 
/*     */     
/* 158 */     if (useLuaScript && luaScript != null) {
/* 159 */       return getLuaMask(false);
/*     */     }
/*     */     
/* 162 */     if (configuredMask == null) {
/* 163 */       if (!addDefaultSelection || Selection.getSelectionBuffer().isEmpty()) {
/* 164 */         return (MaskElement)new ConstantMaskElement(true);
/*     */       }
/* 166 */       return (MaskElement)new SelectedMaskElement();
/*     */     } 
/*     */     
/* 169 */     if (!addDefaultSelection || Selection.getSelectionBuffer().isEmpty() || doesMaskContainSelection(configuredMask)) {
/* 170 */       return configuredMask;
/*     */     }
/* 172 */     return (MaskElement)new BothMaskElement((MaskElement)new SelectedMaskElement(), configuredMask);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static MaskElement getLuaMask(boolean solid) {
/* 181 */     LuaMaskElement luaMaskElement = new LuaMaskElement(luaScript);
/* 182 */     if (Selection.getSelectionBuffer().isEmpty()) {
/* 183 */       if (solid) {
/* 184 */         return (MaskElement)new BothMaskElement((MaskElement)new SolidMaskElement(), (MaskElement)luaMaskElement);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 189 */       return (MaskElement)luaMaskElement;
/*     */     } 
/* 191 */     if (solid) {
/* 192 */       return (MaskElement)new AllMaskElement(new MaskElement[] { (MaskElement)new SelectedMaskElement(), (MaskElement)new SolidMaskElement(), (MaskElement)luaMaskElement });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 198 */     return (MaskElement)new BothMaskElement((MaskElement)new SelectedMaskElement(), (MaskElement)luaMaskElement);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasConfiguredMask() {
/* 206 */     return (configuredMask != null);
/*     */   }
/*     */   
/*     */   public static void setConfiguredMask(MaskElement maskElement, boolean updateCmdString, boolean updateVisualCode) {
/* 210 */     if (maskElement != null) {
/* 211 */       maskElement = MaskElementOptimizer.optimizeStatic(maskElement);
/*     */     }
/* 213 */     configuredMask = maskElement;
/* 214 */     if (updateCmdString || updateVisualCode) {
/* 215 */       ToolMaskWindow.onMaskUpdated(maskElement, updateCmdString, updateVisualCode);
/*     */     }
/* 217 */     Tool tool = ToolManager.getCurrentTool(); if (tool instanceof PathTool) { PathTool pathTool = (PathTool)tool;
/* 218 */       pathTool.markDirty(); }
/*     */     
/* 220 */     tool = ToolManager.getCurrentTool(); if (tool instanceof ShapeTool) { ShapeTool shapeTool = (ShapeTool)tool;
/* 221 */       shapeTool.markDirty(); }
/*     */     
/* 223 */     tool = ToolManager.getCurrentTool(); if (tool instanceof ModellingTool) { ModellingTool modellingTool = (ModellingTool)tool;
/* 224 */       modellingTool.markDirty(); }
/*     */     
/* 226 */     tool = ToolManager.getCurrentTool(); if (tool instanceof ElevationTool) { ElevationTool elevationTool = (ElevationTool)tool;
/* 227 */       elevationTool.cachedSourceMask = null; }
/*     */   
/*     */   }
/*     */   
/*     */   private static boolean doesMaskContainSelection(MaskElement maskElement) {
/* 232 */     if (maskElement instanceof SelectedMaskElement)
/* 233 */       return true; 
/* 234 */     if (maskElement instanceof NotMaskElement) { NotMaskElement notMaskElement = (NotMaskElement)maskElement;
/* 235 */       return doesMaskContainSelection(notMaskElement.getChild()); }
/* 236 */      if (maskElement instanceof BothMaskElement) { BothMaskElement bothMaskElement = (BothMaskElement)maskElement;
/* 237 */       return (doesMaskContainSelection(bothMaskElement.getChild1()) || 
/* 238 */         doesMaskContainSelection(bothMaskElement.getChild2())); }
/* 239 */      if (maskElement instanceof AllMaskElement) { AllMaskElement allMaskElement = (AllMaskElement)maskElement;
/* 240 */       for (MaskElement child : allMaskElement.getChildren()) {
/* 241 */         if (doesMaskContainSelection(child)) return true; 
/*     */       }  }
/* 243 */     else { if (maskElement instanceof EitherMaskElement) { EitherMaskElement eitherMaskElement = (EitherMaskElement)maskElement;
/* 244 */         return (doesMaskContainSelection(eitherMaskElement.getChild1()) || 
/* 245 */           doesMaskContainSelection(eitherMaskElement.getChild2())); }
/* 246 */        if (maskElement instanceof AnyMaskElement) { AnyMaskElement anyMaskElement = (AnyMaskElement)maskElement;
/* 247 */         for (MaskElement child : anyMaskElement.getChildren()) {
/* 248 */           if (doesMaskContainSelection(child)) return true; 
/*     */         }  }
/*     */        }
/* 251 */      return false;
/*     */   }
/*     */   private static final class MaybeNegatedSet extends Record { private final Set<class_2680> set; private final boolean negated;
/* 254 */     private MaybeNegatedSet(Set<class_2680> set, boolean negated) { this.set = set; this.negated = negated; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #254	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 254 */       //   0	7	0	this	Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet; } public Set<class_2680> set() { return this.set; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #254	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 254 */       //   0	7	0	this	Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet; } public boolean negated() { return this.negated; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #254	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/mask/MaskManager$MaybeNegatedSet;
/*     */       //   0	8	1	o	Ljava/lang/Object; } }
/*     */    @Nullable
/*     */   private static MaybeNegatedSet possibleBlocks(MaskElement maskElement) {
/* 257 */     if (maskElement instanceof BothMaskElement) { BothMaskElement bothMaskElement = (BothMaskElement)maskElement;
/* 258 */       MaybeNegatedSet set1 = possibleBlocks(bothMaskElement.getChild1());
/* 259 */       MaybeNegatedSet set2 = possibleBlocks(bothMaskElement.getChild2());
/*     */       
/* 261 */       if (set1 == null) return set2; 
/* 262 */       if (set2 == null) return set1;
/*     */       
/* 264 */       if (!set1.negated) {
/* 265 */         if (!set2.negated) {
/*     */           
/* 267 */           set1.set.retainAll(set2.set);
/* 268 */           return set1;
/*     */         } 
/*     */         
/* 271 */         set1.set.removeAll(set2.set);
/* 272 */         return set1;
/*     */       } 
/*     */       
/* 275 */       if (!set2.negated) {
/*     */         
/* 277 */         set2.set.removeAll(set1.set);
/* 278 */         return set2;
/*     */       } 
/*     */       
/* 281 */       set1.set.addAll(set2.set);
/* 282 */       return set1; }
/*     */ 
/*     */     
/* 285 */     if (maskElement instanceof AllMaskElement) { AllMaskElement allMaskElement = (AllMaskElement)maskElement;
/* 286 */       MaybeNegatedSet set1 = null;
/*     */       
/* 288 */       for (MaskElement child : allMaskElement.getChildren()) {
/* 289 */         MaybeNegatedSet set2 = possibleBlocks(child);
/* 290 */         if (set2 != null) {
/* 291 */           if (set1 == null) {
/* 292 */             set1 = set2;
/*     */ 
/*     */           
/*     */           }
/* 296 */           else if (!set1.negated) {
/* 297 */             if (!set2.negated) {
/*     */               
/* 299 */               set1.set.retainAll(set2.set);
/*     */             } else {
/*     */               
/* 302 */               set1.set.removeAll(set2.set);
/*     */             }
/*     */           
/* 305 */           } else if (!set2.negated) {
/*     */             
/* 307 */             set2.set.removeAll(set1.set);
/* 308 */             set1 = set2;
/*     */           } else {
/*     */             
/* 311 */             set1.set.addAll(set2.set);
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 316 */       return set1; }
/* 317 */      if (maskElement instanceof EitherMaskElement) { EitherMaskElement eitherMaskElement = (EitherMaskElement)maskElement;
/* 318 */       MaybeNegatedSet set1 = possibleBlocks(eitherMaskElement.getChild1());
/* 319 */       MaybeNegatedSet set2 = possibleBlocks(eitherMaskElement.getChild2());
/*     */       
/* 321 */       if (set1 == null) return set2; 
/* 322 */       if (set2 == null) return set1;
/*     */       
/* 324 */       if (!set1.negated) {
/* 325 */         if (!set2.negated) {
/*     */           
/* 327 */           set1.set.addAll(set2.set);
/* 328 */           return set1;
/*     */         } 
/*     */         
/* 331 */         set2.set.removeAll(set1.set);
/* 332 */         return set2;
/*     */       } 
/*     */       
/* 335 */       if (!set2.negated) {
/*     */         
/* 337 */         set1.set.removeAll(set2.set);
/* 338 */         return set1;
/*     */       } 
/*     */       
/* 341 */       set1.set.retainAll(set2.set);
/* 342 */       return set1; }
/*     */ 
/*     */     
/* 345 */     if (maskElement instanceof AnyMaskElement) { AnyMaskElement anyMaskElement = (AnyMaskElement)maskElement;
/* 346 */       MaybeNegatedSet set1 = null;
/*     */       
/* 348 */       for (MaskElement child : anyMaskElement.getChildren()) {
/* 349 */         set1 = union(set1, possibleBlocks(child));
/*     */       }
/*     */       
/* 352 */       return set1; }
/* 353 */      if (maskElement instanceof NotMaskElement) { NotMaskElement notMaskElement = (NotMaskElement)maskElement;
/* 354 */       MaybeNegatedSet set = possibleBlocks(notMaskElement.getChild());
/*     */       
/* 356 */       if (set != null) {
/* 357 */         set = new MaybeNegatedSet(set.set, !set.negated);
/*     */       }
/*     */       
/* 360 */       return set; }
/* 361 */      if (maskElement instanceof BlockConditionMaskElement) { BlockConditionMaskElement blockConditionMaskElement = (BlockConditionMaskElement)maskElement;
/* 362 */       return createSet(blockConditionMaskElement.getBlockCondition()); }
/*     */     
/* 364 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static MaybeNegatedSet createSet(BlockCondition blockCondition) {
/* 369 */     if (blockCondition instanceof BlockCondition.MatchesTag) { BlockCondition.MatchesTag matchesTag = (BlockCondition.MatchesTag)blockCondition;
/* 370 */       Set<class_2680> possibleStates = new HashSet<>();
/* 371 */       for (class_6880<class_2248> blockHolder : (Iterable<class_6880<class_2248>>)matchesTag.tag()) {
/* 372 */         possibleStates.addAll((Collection<? extends class_2680>)((class_2248)blockHolder.comp_349()).method_9595().method_11662());
/*     */       }
/* 374 */       return new MaybeNegatedSet(possibleStates, false); }
/* 375 */      if (blockCondition instanceof BlockCondition.MatchesCustomTag) { BlockCondition.MatchesCustomTag customTag = (BlockCondition.MatchesCustomTag)blockCondition;
/* 376 */       Set<class_2680> possibleStates = new HashSet<>();
/* 377 */       for (class_2960 resourceLocation : customTag.customTag()) {
/* 378 */         Optional<class_2248> optional = class_7923.field_41175.method_17966(resourceLocation);
/* 379 */         if (optional.isPresent()) {
/* 380 */           possibleStates.addAll((Collection<? extends class_2680>)((class_2248)optional.get()).method_9595().method_11662());
/*     */         }
/*     */       } 
/* 383 */       return new MaybeNegatedSet(possibleStates, false); }
/* 384 */      if (blockCondition instanceof BlockCondition.AnyState) { BlockCondition.AnyState anyState = (BlockCondition.AnyState)blockCondition;
/* 385 */       Set<class_2680> possibleStates = new HashSet<>((Collection<? extends class_2680>)anyState.block().method_9595().method_11662());
/* 386 */       return new MaybeNegatedSet(possibleStates, false); }
/* 387 */      if (blockCondition instanceof BlockCondition.SpecificState) { BlockCondition.SpecificState specificState = (BlockCondition.SpecificState)blockCondition;
/* 388 */       Set<class_2680> possibleStates = new HashSet<>();
/* 389 */       possibleStates.add(specificState.blockState());
/* 390 */       return new MaybeNegatedSet(possibleStates, false); }
/* 391 */      if (blockCondition instanceof BlockCondition.BlockSet) { BlockCondition.BlockSet blockSet = (BlockCondition.BlockSet)blockCondition;
/* 392 */       Set<class_2680> possibleStates = new HashSet<>();
/* 393 */       for (class_2248 block : blockSet.set()) {
/* 394 */         possibleStates.addAll((Collection<? extends class_2680>)block.method_9595().method_11662());
/*     */       }
/* 396 */       return new MaybeNegatedSet(possibleStates, false); }
/* 397 */      if (blockCondition instanceof BlockCondition.StateSet) { BlockCondition.StateSet stateSet = (BlockCondition.StateSet)blockCondition;
/* 398 */       return new MaybeNegatedSet(new HashSet<>(stateSet.set()), false); }
/* 399 */      if (blockCondition instanceof BlockCondition.AnyCondition) { BlockCondition.AnyCondition anyCondition = (BlockCondition.AnyCondition)blockCondition;
/* 400 */       MaybeNegatedSet set1 = null;
/*     */       
/* 402 */       for (BlockCondition condition : anyCondition.conditions()) {
/* 403 */         set1 = union(set1, createSet(condition));
/*     */       }
/*     */       
/* 406 */       return set1; }
/*     */     
/* 408 */     throw new FaultyImplementationError("Don't know how to convert: " + String.valueOf(blockCondition.getClass()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static MaybeNegatedSet union(MaybeNegatedSet set1, MaybeNegatedSet set2) {
/* 413 */     if (set2 == null) return set1; 
/* 414 */     if (set1 == null) return set2;
/*     */     
/* 416 */     if (!set1.negated) {
/* 417 */       if (!set2.negated) {
/*     */         
/* 419 */         set1.set.addAll(set2.set);
/* 420 */         return set1;
/*     */       } 
/*     */       
/* 423 */       set2.set.removeAll(set1.set);
/* 424 */       return set2;
/*     */     } 
/*     */     
/* 427 */     if (!set2.negated) {
/*     */       
/* 429 */       set1.set.removeAll(set2.set);
/* 430 */       return set1;
/*     */     } 
/*     */     
/* 433 */     set1.set.retainAll(set2.set);
/* 434 */     return set1;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\MaskManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */