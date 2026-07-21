/*     */ package com.moulberry.axiom.mask;
/*     */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*     */ import com.moulberry.axiom.mask.elements.AngleMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.AnyMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.BothMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.CoordMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.EitherMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.GenericBlockConditionMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.NotMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.OffsetMaskElement;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import java.util.List;
/*     */ 
/*     */ public class MaskElementOptimizer {
/*     */   public static MaskElement optimizeStatic(MaskElement maskElement) {
/*     */     while (true) {
/*  18 */       MaskElement optimized = optimizeStaticInner(maskElement);
/*  19 */       if (optimized == null) return maskElement; 
/*  20 */       maskElement = optimized;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static MaskElement optimizeStaticInner(MaskElement maskElement) {
/*  25 */     if (maskElement instanceof BothMaskElement || maskElement instanceof AllMaskElement) {
/*  26 */       List<MaskElement> children = new ArrayList<>();
/*  27 */       if (maskElement instanceof BothMaskElement) { BothMaskElement bothMaskElement = (BothMaskElement)maskElement;
/*  28 */         children.add(bothMaskElement.getChild1());
/*  29 */         children.add(bothMaskElement.getChild2()); }
/*     */       else
/*  31 */       { MaskElement[] arrayOfMaskElement = ((AllMaskElement)maskElement).getChildren();
/*  32 */         children.addAll(Arrays.asList(arrayOfMaskElement)); }
/*     */ 
/*     */       
/*  35 */       boolean changed = false;
/*  36 */       for (int i = 0; i < children.size(); ) {
/*  37 */         MaskElement child = children.remove(i);
/*  38 */         if (child instanceof BothMaskElement) { BothMaskElement bothMaskElementChild = (BothMaskElement)child;
/*  39 */           changed = true;
/*  40 */           children.add(i, bothMaskElementChild.getChild1());
/*  41 */           children.add(i + 1, bothMaskElementChild.getChild2()); continue; }
/*  42 */          if (child instanceof AllMaskElement) { AllMaskElement allMaskElementChild = (AllMaskElement)child;
/*  43 */           changed = true;
/*  44 */           MaskElement[] childChildren = allMaskElementChild.getChildren();
/*  45 */           for (int j = 0; j < childChildren.length; j++)
/*  46 */             children.add(i + j, childChildren[j]);  continue; }
/*     */         
/*  48 */         if (child instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)child;
/*  49 */           if (!constantMaskElement.getConstant())
/*  50 */             return (MaskElement)constantMaskElement; 
/*     */           continue; }
/*     */         
/*  53 */         MaskElement optimized = optimizeStaticInner(child);
/*  54 */         if (optimized != null) {
/*  55 */           changed = true;
/*  56 */           children.add(i, optimized); continue;
/*     */         } 
/*  58 */         children.add(i, child);
/*  59 */         i++;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  64 */       if (children.size() == 0)
/*  65 */         return (MaskElement)new ConstantMaskElement(false); 
/*  66 */       if (children.size() == 1)
/*  67 */         return children.get(0); 
/*  68 */       if (children.size() == 2 && (changed || !(maskElement instanceof BothMaskElement))) {
/*  69 */         return (MaskElement)new BothMaskElement(children
/*  70 */             .get(0), children
/*  71 */             .get(1));
/*     */       }
/*  73 */       if (!changed) {
/*  74 */         return null;
/*     */       }
/*  76 */       MaskElement[] childArray = children.<MaskElement>toArray(new MaskElement[0]);
/*  77 */       return (MaskElement)new AllMaskElement(childArray);
/*     */     } 
/*  79 */     if (maskElement instanceof EitherMaskElement || maskElement instanceof AnyMaskElement) {
/*  80 */       List<MaskElement> children = new ArrayList<>();
/*  81 */       if (maskElement instanceof EitherMaskElement) { EitherMaskElement eitherMaskElement = (EitherMaskElement)maskElement;
/*  82 */         children.add(eitherMaskElement.getChild1());
/*  83 */         children.add(eitherMaskElement.getChild2()); }
/*     */       else
/*  85 */       { MaskElement[] arrayOfMaskElement = ((AnyMaskElement)maskElement).getChildren();
/*  86 */         children.addAll(Arrays.asList(arrayOfMaskElement)); }
/*     */ 
/*     */       
/*  89 */       boolean changed = false; int i;
/*  90 */       for (i = 0; i < children.size(); ) {
/*  91 */         MaskElement child = children.remove(i);
/*  92 */         if (child instanceof EitherMaskElement) { EitherMaskElement eitherMaskElementChild = (EitherMaskElement)child;
/*  93 */           changed = true;
/*  94 */           children.add(i, eitherMaskElementChild.getChild1());
/*  95 */           children.add(i + 1, eitherMaskElementChild.getChild2()); continue; }
/*  96 */          if (child instanceof AnyMaskElement) { AnyMaskElement anyMaskElementChild = (AnyMaskElement)child;
/*  97 */           changed = true;
/*  98 */           MaskElement[] childChildren = anyMaskElementChild.getChildren();
/*  99 */           for (int j = 0; j < childChildren.length; j++)
/* 100 */             children.add(i + j, childChildren[j]);  continue; }
/*     */         
/* 102 */         if (child instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)child;
/* 103 */           if (constantMaskElement.getConstant())
/* 104 */             return (MaskElement)constantMaskElement; 
/*     */           continue; }
/*     */         
/* 107 */         MaskElement optimized = optimizeStaticInner(child);
/* 108 */         if (optimized != null) {
/* 109 */           changed = true;
/* 110 */           children.add(i, optimized); continue;
/*     */         } 
/* 112 */         children.add(i, child);
/* 113 */         i++;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 118 */       for (i = 0; i < children.size(); i++) {
/* 119 */         MaskElement child = children.get(i);
/* 120 */         if (child instanceof GenericBlockConditionMaskElement) { GenericBlockConditionMaskElement blockConditionMaskElement = (GenericBlockConditionMaskElement)child;
/* 121 */           List<GenericBlockConditionMaskElement> combineAll = new ArrayList<>();
/* 122 */           combineAll.add(blockConditionMaskElement);
/*     */           
/* 124 */           for (int j = i + 1; j < children.size(); j++) {
/* 125 */             MaskElement other = children.get(j);
/* 126 */             if (other instanceof GenericBlockConditionMaskElement) { GenericBlockConditionMaskElement otherBlockConditionMaskElement = (GenericBlockConditionMaskElement)other;
/* 127 */               if (blockConditionMaskElement.canCombine(otherBlockConditionMaskElement)) {
/* 128 */                 combineAll.add(otherBlockConditionMaskElement);
/* 129 */                 children.remove(j);
/* 130 */                 j--;
/*     */               }  }
/*     */           
/*     */           } 
/*     */           
/* 135 */           if (combineAll.size() >= 2) {
/* 136 */             List<BlockCondition> blockConditions = new ArrayList<>();
/* 137 */             List<BlockConditionWidget.BlockConditionState> blockConditionStates = new ArrayList<>();
/*     */             
/* 139 */             for (GenericBlockConditionMaskElement combine : combineAll) {
/* 140 */               BlockCondition blockCondition = combine.getBlockCondition(); if (blockCondition instanceof BlockCondition.AnyCondition) { BlockCondition.AnyCondition anyCondition1 = (BlockCondition.AnyCondition)blockCondition;
/* 141 */                 blockConditions.addAll(anyCondition1.conditions()); }
/*     */               else
/* 143 */               { blockConditions.add(combine.getBlockCondition()); }
/*     */               
/* 145 */               blockConditionStates.addAll(combine.getConditionStates());
/*     */             } 
/*     */             
/* 148 */             BlockCondition.AnyCondition anyCondition = new BlockCondition.AnyCondition(blockConditions);
/*     */             
/* 150 */             if (child instanceof BlockConditionMaskElement)
/* 151 */             { children.set(i, new BlockConditionMaskElement((BlockCondition)anyCondition, blockConditionStates)); }
/* 152 */             else if (child instanceof BlockAboveConditionMaskElement)
/* 153 */             { children.set(i, new BlockAboveConditionMaskElement((BlockCondition)anyCondition, blockConditionStates)); }
/* 154 */             else if (child instanceof BlockBelowConditionMaskElement)
/* 155 */             { children.set(i, new BlockBelowConditionMaskElement((BlockCondition)anyCondition, blockConditionStates)); }
/* 156 */             else if (child instanceof BlockNearConditionMaskElement) { BlockNearConditionMaskElement near = (BlockNearConditionMaskElement)child;
/* 157 */               children.set(i, new BlockNearConditionMaskElement((BlockCondition)anyCondition, blockConditionStates, near.radius)); }
/* 158 */             else if (child instanceof BlockNeighborConditionMaskElement)
/* 159 */             { children.set(i, new BlockNeighborConditionMaskElement((BlockCondition)anyCondition, blockConditionStates)); }
/* 160 */             else if (child instanceof BlockAdjacentConditionMaskElement)
/* 161 */             { children.set(i, new BlockAdjacentConditionMaskElement((BlockCondition)anyCondition, blockConditionStates)); }
/*     */             else
/* 163 */             { throw new FaultyImplementationError("Unknown block condition: " + String.valueOf(child.getClass())); }
/*     */           
/*     */           }  }
/*     */       
/*     */       } 
/*     */       
/* 169 */       if (children.size() == 0)
/* 170 */         return (MaskElement)new ConstantMaskElement(false); 
/* 171 */       if (children.size() == 1)
/* 172 */         return children.get(0); 
/* 173 */       if (children.size() == 2 && (changed || !(maskElement instanceof EitherMaskElement))) {
/* 174 */         return (MaskElement)new EitherMaskElement(children
/* 175 */             .get(0), children
/* 176 */             .get(1));
/*     */       }
/* 178 */       if (!changed) {
/* 179 */         return null;
/*     */       }
/* 181 */       MaskElement[] childArray = children.<MaskElement>toArray(new MaskElement[0]);
/* 182 */       return (MaskElement)new AnyMaskElement(childArray);
/*     */     } 
/* 184 */     if (maskElement instanceof NotMaskElement) { NotMaskElement notMaskElement = (NotMaskElement)maskElement;
/* 185 */       MaskElement child = notMaskElement.getChild();
/*     */       
/* 187 */       if (child instanceof NotMaskElement) { NotMaskElement childNot = (NotMaskElement)child;
/*     */         
/* 189 */         return childNot.getChild(); }
/*     */       
/* 191 */       if (child instanceof AngleMaskElement) { AngleMaskElement angleMaskElement = (AngleMaskElement)child;
/* 192 */         return (MaskElement)new AngleMaskElement(angleMaskElement.getAngle(), MaskElement.invertComparison(angleMaskElement.getComparison())); }
/*     */       
/* 194 */       if (child instanceof CoordMaskElement) { CoordMaskElement coordMaskElement = (CoordMaskElement)child;
/* 195 */         return (MaskElement)new CoordMaskElement(coordMaskElement.getAxis(), coordMaskElement.getValue(), 
/* 196 */             MaskElement.invertComparison(coordMaskElement.getComparison())); }
/*     */ 
/*     */       
/* 199 */       MaskElement optimized = optimizeStaticInner(child);
/* 200 */       if (optimized != null) {
/* 201 */         return (MaskElement)new NotMaskElement(optimized);
/*     */       }
/* 203 */       return null; }
/*     */     
/* 205 */     if (maskElement instanceof OffsetMaskElement) { OffsetMaskElement offsetMaskElement = (OffsetMaskElement)maskElement;
/* 206 */       MaskElement child = offsetMaskElement.getChild();
/*     */       
/* 208 */       MaskElement optimized = optimizeStaticInner(child);
/* 209 */       if (optimized != null) {
/* 210 */         return (MaskElement)new OffsetMaskElement(optimized, offsetMaskElement.getOffsetX(), offsetMaskElement.getOffsetY(), offsetMaskElement
/* 211 */             .getOffsetZ());
/*     */       }
/* 213 */       return null; }
/*     */ 
/*     */     
/* 216 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\MaskElementOptimizer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */