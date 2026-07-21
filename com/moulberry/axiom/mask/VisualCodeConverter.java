/*     */ package com.moulberry.axiom.mask;
/*     */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.AndMaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.AngleMaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.MaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.NotMaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.OffsetMaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.OrMaskWidget;
/*     */ import com.moulberry.axiom.mask.elements.AngleMaskElement;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ 
/*     */ public class VisualCodeConverter {
/*     */   public static MaskElement fromVisualCode(MaskWidget maskWidget) {
/*  15 */     if (maskWidget instanceof AndMaskWidget) { AndMaskWidget andMaskWidget = (AndMaskWidget)maskWidget;
/*  16 */       List<MaskWidget> children = andMaskWidget.getChildren();
/*  17 */       List<MaskElement> maskElements = new ArrayList<>();
/*     */       
/*  19 */       for (MaskWidget child : children) {
/*  20 */         MaskElement childElement = fromVisualCode(child);
/*  21 */         if (childElement != null) maskElements.add(childElement);
/*     */       
/*     */       } 
/*  24 */       if (maskElements.size() == 0) {
/*  25 */         return null;
/*     */       }
/*  27 */       return (MaskElement)new AllMaskElement(maskElements.<MaskElement>toArray(new MaskElement[0])); }
/*     */     
/*  29 */     if (maskWidget instanceof OrMaskWidget) { OrMaskWidget orMaskWidget = (OrMaskWidget)maskWidget;
/*  30 */       List<MaskWidget> children = orMaskWidget.getChildren();
/*  31 */       List<MaskElement> maskElements = new ArrayList<>();
/*     */       
/*  33 */       for (MaskWidget child : children) {
/*  34 */         MaskElement childElement = fromVisualCode(child);
/*  35 */         if (childElement != null) maskElements.add(childElement);
/*     */       
/*     */       } 
/*  38 */       if (maskElements.size() == 0) {
/*  39 */         return null;
/*     */       }
/*  41 */       return (MaskElement)new AnyMaskElement(maskElements.<MaskElement>toArray(new MaskElement[0])); }
/*     */     
/*  43 */     if (maskWidget instanceof NotMaskWidget) { NotMaskWidget notMaskWidget = (NotMaskWidget)maskWidget;
/*  44 */       if (notMaskWidget.getChildren().size() != 1) {
/*  45 */         return null;
/*     */       }
/*  47 */       MaskElement childElement = fromVisualCode(notMaskWidget.getChildren().get(0));
/*  48 */       if (childElement == null) return null; 
/*  49 */       return (MaskElement)new NotMaskElement(childElement); }
/*  50 */      if (maskWidget instanceof OffsetMaskWidget) { OffsetMaskWidget offsetMaskWidget = (OffsetMaskWidget)maskWidget;
/*  51 */       if (offsetMaskWidget.getChildren().size() != 1) {
/*  52 */         return null;
/*     */       }
/*  54 */       MaskElement childElement = fromVisualCode(offsetMaskWidget.getChildren().get(0));
/*  55 */       if (childElement == null) return null; 
/*  56 */       return (MaskElement)new OffsetMaskElement(childElement, offsetMaskWidget.getOffsetX(), offsetMaskWidget
/*  57 */           .getOffsetY(), offsetMaskWidget.getOffsetZ()); }
/*  58 */      if (maskWidget instanceof BiomeMaskWidget) { BiomeMaskWidget biomeMaskWidget = (BiomeMaskWidget)maskWidget;
/*  59 */       return (MaskElement)new BiomeConditionMaskElement(biomeMaskWidget.getBiome()); }
/*  60 */      if (maskWidget instanceof BlockMaskWidget) { BlockMaskWidget blockMaskWidget = (BlockMaskWidget)maskWidget;
/*  61 */       return (MaskElement)new BlockConditionMaskElement(blockMaskWidget.createCondition(), List.of(blockMaskWidget.createState())); }
/*  62 */      if (maskWidget instanceof BlockAboveMaskWidget) { BlockAboveMaskWidget blockAboveMaskWidget = (BlockAboveMaskWidget)maskWidget;
/*  63 */       return (MaskElement)new BlockAboveConditionMaskElement(blockAboveMaskWidget.createCondition(), List.of(blockAboveMaskWidget.createState())); }
/*  64 */      if (maskWidget instanceof BlockBelowMaskWidget) { BlockBelowMaskWidget blockBelowMaskWidget = (BlockBelowMaskWidget)maskWidget;
/*  65 */       return (MaskElement)new BlockBelowConditionMaskElement(blockBelowMaskWidget.createCondition(), List.of(blockBelowMaskWidget.createState())); }
/*  66 */      if (maskWidget instanceof BlockNearMaskWidget) { BlockNearMaskWidget blockNearMaskWidget = (BlockNearMaskWidget)maskWidget;
/*  67 */       return (MaskElement)new BlockNearConditionMaskElement(blockNearMaskWidget.createCondition(), List.of(blockNearMaskWidget.createState()), blockNearMaskWidget
/*  68 */           .getRadius()); }
/*  69 */      if (maskWidget instanceof BlockNeighborMaskWidget) { BlockNeighborMaskWidget blockNeighborMaskWidget = (BlockNeighborMaskWidget)maskWidget;
/*  70 */       return (MaskElement)new BlockNeighborConditionMaskElement(blockNeighborMaskWidget.createCondition(), List.of(blockNeighborMaskWidget.createState())); }
/*  71 */      if (maskWidget instanceof BlockAdjacentMaskWidget) { BlockAdjacentMaskWidget blockAdjacentMaskWidget = (BlockAdjacentMaskWidget)maskWidget;
/*  72 */       return (MaskElement)new BlockAdjacentConditionMaskElement(blockAdjacentMaskWidget.createCondition(), List.of(blockAdjacentMaskWidget.createState())); }
/*  73 */      if (maskWidget instanceof CoordMaskWidget) { CoordMaskWidget coordMaskWidget = (CoordMaskWidget)maskWidget;
/*  74 */       return (MaskElement)new CoordMaskElement(coordMaskWidget.getAxis(), coordMaskWidget.getYValue(), coordMaskWidget.getComparisonType()); }
/*  75 */      if (maskWidget instanceof AngleMaskWidget) { AngleMaskWidget angleMaskWidget = (AngleMaskWidget)maskWidget;
/*  76 */       int angle = angleMaskWidget.getAngle();
/*  77 */       int range = angleMaskWidget.getRange();
/*     */       
/*  79 */       if (range == 0) {
/*  80 */         return (MaskElement)new AngleMaskElement(angle, 0);
/*     */       }
/*     */       
/*  83 */       int minAngle = angle - range;
/*  84 */       int maxAngle = angle + range;
/*     */       
/*  86 */       if (minAngle < -90) minAngle = -90; 
/*  87 */       if (maxAngle > 90) maxAngle = 90;
/*     */       
/*  89 */       if (minAngle > maxAngle) return null;
/*     */       
/*  91 */       if (minAngle == -90) {
/*  92 */         if (maxAngle == 90) {
/*  93 */           return null;
/*     */         }
/*  95 */         return (MaskElement)new AngleMaskElement(maxAngle, 4);
/*     */       } 
/*  97 */       if (maxAngle == 90) {
/*  98 */         return (MaskElement)new AngleMaskElement(minAngle, 5);
/*     */       }
/*     */       
/* 101 */       return (MaskElement)new BothMaskElement((MaskElement)new AngleMaskElement(minAngle, 5), (MaskElement)new AngleMaskElement(maxAngle, 4)); }
/*     */ 
/*     */ 
/*     */     
/* 105 */     if (maskWidget instanceof InSelectionMaskWidget)
/* 106 */       return (MaskElement)new SelectedMaskElement(); 
/* 107 */     if (maskWidget instanceof CanSeeSkyMaskWidget)
/* 108 */       return (MaskElement)new CanSeeSkyMaskElement(); 
/* 109 */     if (maskWidget instanceof SurfaceMaskWidget) {
/* 110 */       return (MaskElement)new SurfaceMaskElement();
/*     */     }
/* 112 */     throw new UnsupportedOperationException("Don't know how to convert " + String.valueOf(maskWidget.getClass()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MaskWidget toVisualCode(MaskElement maskElement) {
/* 117 */     if (maskElement instanceof BothMaskElement) { BothMaskElement bothMaskElement = (BothMaskElement)maskElement;
/* 118 */       MaskElement maskElement1 = bothMaskElement.getChild1(); if (maskElement1 instanceof AngleMaskElement) { AngleMaskElement angle1 = (AngleMaskElement)maskElement1;
/* 119 */         maskElement1 = bothMaskElement.getChild2(); if (maskElement1 instanceof AngleMaskElement) { AngleMaskElement angle2 = (AngleMaskElement)maskElement1;
/* 120 */           if (angle1.getComparison() != 1 && angle2.getComparison() != 1) {
/* 121 */             return combineAngles(List.of(angle1, angle2));
/*     */           } }
/*     */          }
/*     */       
/* 125 */       MaskWidget left = toVisualCode(bothMaskElement.getChild1());
/* 126 */       MaskWidget right = toVisualCode(bothMaskElement.getChild2());
/*     */       
/* 128 */       if (left == null) return right; 
/* 129 */       if (right == null) return left;
/*     */       
/* 131 */       AndMaskWidget maskWidget = new AndMaskWidget();
/* 132 */       maskWidget.addChild(-1, left);
/* 133 */       maskWidget.addChild(-1, right);
/* 134 */       return (MaskWidget)maskWidget; }
/* 135 */      if (maskElement instanceof AllMaskElement) { AllMaskElement allMaskElement = (AllMaskElement)maskElement;
/* 136 */       List<AngleMaskElement> angleMaskElements = new ArrayList<>();
/*     */       
/* 138 */       AndMaskWidget maskWidget = new AndMaskWidget();
/* 139 */       for (MaskElement child : allMaskElement.getChildren()) {
/* 140 */         if (child instanceof AngleMaskElement) { AngleMaskElement angle = (AngleMaskElement)child; if (angle.getComparison() != 1) {
/* 141 */             angleMaskElements.add(angle);
/*     */             continue;
/*     */           }  }
/*     */         
/* 145 */         MaskWidget childWidget = toVisualCode(child);
/* 146 */         if (childWidget != null) {
/* 147 */           maskWidget.addChild(-1, childWidget);
/*     */         }
/*     */         continue;
/*     */       } 
/* 151 */       if (!angleMaskElements.isEmpty()) {
/* 152 */         MaskWidget combinedAngleMask = combineAngles(angleMaskElements);
/* 153 */         if (combinedAngleMask != null) {
/* 154 */           maskWidget.addChild(-1, combinedAngleMask);
/*     */         }
/*     */       } 
/*     */       
/* 158 */       return (MaskWidget)maskWidget; }
/* 159 */      if (maskElement instanceof EitherMaskElement) { EitherMaskElement eitherMaskElement = (EitherMaskElement)maskElement;
/* 160 */       MaskWidget left = toVisualCode(eitherMaskElement.getChild1());
/* 161 */       MaskWidget right = toVisualCode(eitherMaskElement.getChild2());
/*     */       
/* 163 */       if (left == null) return right; 
/* 164 */       if (right == null) return left;
/*     */       
/* 166 */       OrMaskWidget maskWidget = new OrMaskWidget();
/* 167 */       maskWidget.addChild(-1, left);
/* 168 */       maskWidget.addChild(-1, right);
/* 169 */       return (MaskWidget)maskWidget; }
/* 170 */      if (maskElement instanceof AnyMaskElement) { AnyMaskElement anyMaskElement = (AnyMaskElement)maskElement;
/* 171 */       OrMaskWidget maskWidget = new OrMaskWidget();
/* 172 */       for (MaskElement child : anyMaskElement.getChildren()) {
/* 173 */         MaskWidget childWidget = toVisualCode(child);
/* 174 */         if (childWidget != null) {
/* 175 */           maskWidget.addChild(-1, toVisualCode(child));
/*     */         }
/*     */       } 
/* 178 */       return (MaskWidget)maskWidget; }
/* 179 */      if (maskElement instanceof NotMaskElement) { NotMaskElement notMaskElement = (NotMaskElement)maskElement;
/* 180 */       MaskWidget child = toVisualCode(notMaskElement.getChild());
/* 181 */       if (child == null) return null;
/*     */       
/* 183 */       NotMaskWidget maskWidget = new NotMaskWidget();
/* 184 */       maskWidget.addChild(0, child);
/* 185 */       return (MaskWidget)maskWidget; }
/* 186 */      if (maskElement instanceof OffsetMaskElement) { OffsetMaskElement offsetMaskElement = (OffsetMaskElement)maskElement;
/* 187 */       MaskWidget child = toVisualCode(offsetMaskElement.getChild());
/* 188 */       if (child == null) return null;
/*     */ 
/*     */       
/* 191 */       OffsetMaskWidget maskWidget = new OffsetMaskWidget(offsetMaskElement.getOffsetX(), offsetMaskElement.getOffsetY(), offsetMaskElement.getOffsetZ());
/* 192 */       maskWidget.addChild(0, child);
/* 193 */       return (MaskWidget)maskWidget; }
/* 194 */      if (maskElement instanceof BiomeConditionMaskElement) { BiomeConditionMaskElement biomeConditionMaskElement = (BiomeConditionMaskElement)maskElement;
/* 195 */       return (MaskWidget)new BiomeMaskWidget(biomeConditionMaskElement.getMatchBiome()); }
/* 196 */      if (maskElement instanceof BlockConditionMaskElement) { BlockConditionMaskElement blockConditionMaskElement = (BlockConditionMaskElement)maskElement;
/* 197 */       return toVisualCodeBlockCondition(blockConditionMaskElement.getConditionStates(), BlockMaskWidget::new); }
/* 198 */      if (maskElement instanceof BlockAboveConditionMaskElement) { BlockAboveConditionMaskElement blockAboveConditionMaskElement = (BlockAboveConditionMaskElement)maskElement;
/* 199 */       return toVisualCodeBlockCondition(blockAboveConditionMaskElement.getConditionStates(), BlockAboveMaskWidget::new); }
/* 200 */      if (maskElement instanceof BlockBelowConditionMaskElement) { BlockBelowConditionMaskElement blockBelowConditionMaskElement = (BlockBelowConditionMaskElement)maskElement;
/* 201 */       return toVisualCodeBlockCondition(blockBelowConditionMaskElement.getConditionStates(), BlockBelowMaskWidget::new); }
/* 202 */      if (maskElement instanceof BlockNearConditionMaskElement) { BlockNearConditionMaskElement blockNearConditionMaskElement = (BlockNearConditionMaskElement)maskElement;
/* 203 */       return toVisualCodeBlockCondition(blockNearConditionMaskElement.getConditionStates(), condition -> new BlockNearMaskWidget(condition, blockNearConditionMaskElement.radius)); }
/*     */     
/* 205 */     if (maskElement instanceof BlockNeighborConditionMaskElement) { BlockNeighborConditionMaskElement blockNeighborConditionMaskElement = (BlockNeighborConditionMaskElement)maskElement;
/* 206 */       return toVisualCodeBlockCondition(blockNeighborConditionMaskElement.getConditionStates(), BlockNeighborMaskWidget::new); }
/* 207 */      if (maskElement instanceof BlockAdjacentConditionMaskElement) { BlockAdjacentConditionMaskElement blockAdjacentConditionMaskElement = (BlockAdjacentConditionMaskElement)maskElement;
/* 208 */       return toVisualCodeBlockCondition(blockAdjacentConditionMaskElement.getConditionStates(), BlockAdjacentMaskWidget::new); }
/* 209 */      if (maskElement instanceof CoordMaskElement) { CoordMaskElement coordMaskElement = (CoordMaskElement)maskElement;
/* 210 */       return (MaskWidget)new CoordMaskWidget(coordMaskElement.getAxis(), coordMaskElement.getValue(), coordMaskElement.getComparison()); }
/* 211 */      if (maskElement instanceof AngleMaskElement) { NotMaskWidget not; int diff; AngleMaskElement angleMaskElement = (AngleMaskElement)maskElement;
/* 212 */       int angle = angleMaskElement.getAngle();
/* 213 */       switch (angleMaskElement.getComparison()) {
/*     */         case 0:
/* 215 */           return (MaskWidget)new AngleMaskWidget(angle, 0);
/*     */         
/*     */         case 1:
/* 218 */           not = new NotMaskWidget();
/* 219 */           not.addChild(-1, (MaskWidget)new AngleMaskWidget(angle, 0));
/* 220 */           return (MaskWidget)not;
/*     */         case 2:
/*     */         case 4:
/* 223 */           if (angle < -90) {
/* 224 */             return null;
/*     */           }
/* 226 */           diff = angle + 90;
/* 227 */           return (MaskWidget)new AngleMaskWidget(angle - diff / 2, diff / 2);
/*     */         case 3:
/*     */         case 5:
/* 230 */           if (angle > 90) {
/* 231 */             return null;
/*     */           }
/* 233 */           diff = 90 - angle;
/* 234 */           return (MaskWidget)new AngleMaskWidget(angle + diff / 2, diff / 2);
/*     */       } 
/* 236 */       throw new FaultyImplementationError(); }
/*     */     
/* 238 */     if (maskElement instanceof SelectedMaskElement)
/* 239 */       return (MaskWidget)new InSelectionMaskWidget(); 
/* 240 */     if (maskElement instanceof CanSeeSkyMaskElement)
/* 241 */       return (MaskWidget)new CanSeeSkyMaskWidget(); 
/* 242 */     if (maskElement instanceof SurfaceMaskElement)
/* 243 */       return (MaskWidget)new SurfaceMaskWidget(); 
/* 244 */     if (maskElement instanceof com.moulberry.axiom.mask.elements.ConstantMaskElement) {
/* 245 */       return null;
/*     */     }
/* 247 */     throw new UnsupportedOperationException("Don't know how to convert " + String.valueOf(maskElement.getClass()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static MaskWidget toVisualCodeBlockCondition(List<BlockConditionWidget.BlockConditionState> conditions, Function<BlockConditionWidget.BlockConditionState, MaskWidget> provider) {
/* 253 */     if (conditions.size() == 1) {
/* 254 */       return provider.apply(conditions.get(0));
/*     */     }
/* 256 */     OrMaskWidget maskWidget = new OrMaskWidget();
/* 257 */     for (BlockConditionWidget.BlockConditionState condition : conditions) {
/* 258 */       maskWidget.addChild(-1, provider.apply(condition));
/*     */     }
/* 260 */     return (MaskWidget)maskWidget;
/*     */   }
/*     */ 
/*     */   
/*     */   private static MaskWidget combineAngles(List<AngleMaskElement> elements) {
/* 265 */     int minAngle = -90;
/* 266 */     int maxAngle = 90;
/*     */     
/* 268 */     for (AngleMaskElement element : elements) {
/* 269 */       int angle = element.getAngle();
/* 270 */       switch (element.getComparison()) {
/*     */         case 0:
/* 272 */           if (angle < minAngle || angle > maxAngle) return null; 
/* 273 */           minAngle = angle;
/* 274 */           maxAngle = angle; continue;
/*     */         case 2:
/*     */         case 4:
/* 277 */           if (minAngle > angle) return null; 
/* 278 */           maxAngle = angle; continue;
/*     */         case 3:
/*     */         case 5:
/* 281 */           if (maxAngle < angle) return null; 
/* 282 */           minAngle = angle; continue;
/*     */       } 
/* 284 */       throw new FaultyImplementationError();
/*     */     } 
/*     */ 
/*     */     
/* 288 */     int range = maxAngle - minAngle;
/* 289 */     if (range < 0) return null;
/*     */     
/* 291 */     return (MaskWidget)new AngleMaskWidget(minAngle + range / 2, range / 2);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\VisualCodeConverter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */