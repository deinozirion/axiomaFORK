/*     */ package com.moulberry.axiom.custom_blocks;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.custom_blocks.update.CustomBlockPlacementLogic;
/*     */ import com.moulberry.axiom.custom_blocks.update.FacingOppositeCustomBlockPlacementLogic;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import java.util.EnumMap;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2259;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2689;
/*     */ import net.minecraft.class_2754;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ServerCustomBlocks {
/*  26 */   public static final Map<class_2960, CustomBlock> customBlockMap = new HashMap<>();
/*  27 */   private static final Map<class_2680, CustomBlockState> vanillaStateToCustomBlockState = new HashMap<>();
/*  28 */   private static final Map<class_2960, CustomBlockPlacementLogic> placementLogicMap = new HashMap<>();
/*     */   
/*     */   public static void clearRegisteredCustomBlocks() {
/*  31 */     if (!customBlockMap.isEmpty() || !vanillaStateToCustomBlockState.isEmpty()) {
/*  32 */       customBlockMap.clear();
/*  33 */       vanillaStateToCustomBlockState.clear();
/*  34 */       BlockHelper.customRotateY.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void registerCustomBlock(class_2960 resourceLocation, String translationKey, List<class_2769<?>> properties, List<class_2680> vanillaStates, @Nullable class_1799 pickBlockItemStack, boolean sendServerPickBlockIfPossible, boolean preventRightClickInteraction, boolean preventShapeUpdates, List<class_2960> placementLogicNames, boolean automaticRotationAndMirroring, Map<class_2680, class_2680> rotateYMappings, Map<class_2680, class_2680> flipXMappings, Map<class_2680, class_2680> flipYMappings, Map<class_2680, class_2680> flipZMappings) {
/*  54 */     List<CustomBlockPlacementLogic> placementLogics = new ArrayList<>(placementLogicNames.size());
/*  55 */     for (class_2960 updater : placementLogicNames) {
/*  56 */       CustomBlockPlacementLogic placementLogic = placementLogicMap.get(updater);
/*  57 */       if (placementLogic == null) {
/*  58 */         throw new RuntimeException(String.valueOf(resourceLocation) + " - unknown custom block updater: " + String.valueOf(resourceLocation));
/*     */       }
/*  60 */       placementLogics.add(placementLogic);
/*     */     } 
/*     */     
/*  63 */     if (customBlockMap.containsKey(resourceLocation)) {
/*  64 */       throw new RuntimeException(String.valueOf(resourceLocation) + " - duplicate custom block registered: " + String.valueOf(resourceLocation));
/*     */     }
/*     */     
/*  67 */     if (pickBlockItemStack != null && !pickBlockItemStack.method_7960()) {
/*  68 */       ItemStackDataHelper.setCustomBlockPlacer(pickBlockItemStack, resourceLocation.toString());
/*     */     }
/*     */     
/*  71 */     CustomBlock customBlock = new CustomBlockImplementation(resourceLocation, translationKey, properties, vanillaStates, pickBlockItemStack, sendServerPickBlockIfPossible, preventRightClickInteraction, preventShapeUpdates, placementLogics);
/*     */ 
/*     */     
/*  74 */     Set<class_2680> vanillaStatesSet = new HashSet<>(vanillaStates);
/*     */     
/*  76 */     checkMappingContainedInSet(rotateYMappings, vanillaStatesSet, "customRotateY");
/*  77 */     checkMappingContainedInSet(flipXMappings, vanillaStatesSet, "customFlipX");
/*  78 */     checkMappingContainedInSet(flipYMappings, vanillaStatesSet, "customFlipY");
/*  79 */     checkMappingContainedInSet(flipZMappings, vanillaStatesSet, "customFlipZ");
/*     */     
/*  81 */     for (CustomBlockState possibleCustomState : customBlock.axiom$getPossibleCustomStates()) {
/*  82 */       class_2680 vanillaState = possibleCustomState.getVanillaState();
/*  83 */       if (vanillaStateToCustomBlockState.containsKey(vanillaState)) {
/*  84 */         throw new RuntimeException(String.valueOf(resourceLocation) + " - duplicate vanilla state registered: " + String.valueOf(resourceLocation));
/*     */       }
/*     */     } 
/*     */     
/*  88 */     for (CustomBlockState possibleCustomState : customBlock.axiom$getPossibleCustomStates()) {
/*  89 */       class_2680 vanillaState = possibleCustomState.getVanillaState();
/*  90 */       vanillaStateToCustomBlockState.put(vanillaState, possibleCustomState);
/*     */       
/*  92 */       BlockHelper.customRotateY.put(vanillaState, vanillaState);
/*  93 */       BlockHelper.customFlipX.put(vanillaState, vanillaState);
/*  94 */       BlockHelper.customFlipY.put(vanillaState, vanillaState);
/*  95 */       BlockHelper.customFlipZ.put(vanillaState, vanillaState);
/*     */     } 
/*     */     
/*  98 */     if (automaticRotationAndMirroring) {
/*  99 */       applyAutomaticRotationAndMirroring(properties, customBlock);
/*     */     }
/*     */     
/* 102 */     BlockHelper.customRotateY.putAll(rotateYMappings);
/* 103 */     BlockHelper.customFlipX.putAll(flipXMappings);
/* 104 */     BlockHelper.customFlipY.putAll(flipYMappings);
/* 105 */     BlockHelper.customFlipZ.putAll(flipZMappings);
/*     */     
/* 107 */     customBlockMap.put(resourceLocation, customBlock);
/*     */     
/* 109 */     update();
/*     */   }
/*     */   
/*     */   private static void checkMappingContainedInSet(Map<class_2680, class_2680> mappings, Set<class_2680> vanillaStatesSet, String name) {
/* 113 */     for (Map.Entry<class_2680, class_2680> entry : mappings.entrySet()) {
/* 114 */       if (!vanillaStatesSet.contains(entry.getKey()) && !vanillaStatesSet.contains(entry.getValue())) {
/* 115 */         throw new RuntimeException(name + " mapping either key or value must be part of custom block");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/* 120 */   private static final List<class_2350> HORIZONTAL_DIRECTIONS = List.of(class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039);
/*     */   private static void applyAutomaticRotationAndMirroring(List<class_2769<?>> properties, CustomBlock customBlock) {
/* 122 */     class_2350[] directions = class_2350.values();
/*     */     
/* 124 */     class_2754<class_2350> facingProperty = CustomBlockPlacementLogic.findFacingProperty(properties);
/* 125 */     class_2754<class_2350.class_2351> axisProperty = CustomBlockPlacementLogic.findAxisProperty(properties);
/* 126 */     EnumMap<class_2350, class_2769<?>> directionalProperties = findSharedDirectionalProperties(properties, directions);
/*     */     
/* 128 */     Set<class_2350> facingValues = (facingProperty == null) ? Set.of() : Set.copyOf(facingProperty.method_11898());
/* 129 */     Set<class_2350.class_2351> axisValues = (axisProperty == null) ? Set.of() : Set.copyOf(axisProperty.method_11898());
/*     */     
/* 131 */     boolean doClockwiseFacingRotate = (facingProperty != null && facingValues.containsAll(HORIZONTAL_DIRECTIONS));
/* 132 */     boolean doClockwiseDirectionalRotate = (directionalProperties != null && directionalProperties.keySet().containsAll(HORIZONTAL_DIRECTIONS));
/* 133 */     boolean doDirectionalFlipX = (directionalProperties != null && directionalProperties.containsKey(class_2350.field_11034) && directionalProperties.containsKey(class_2350.field_11039));
/* 134 */     boolean doDirectionalFlipY = (directionalProperties != null && directionalProperties.containsKey(class_2350.field_11036) && directionalProperties.containsKey(class_2350.field_11033));
/* 135 */     boolean doDirectionalFlipZ = (directionalProperties != null && directionalProperties.containsKey(class_2350.field_11043) && directionalProperties.containsKey(class_2350.field_11035));
/*     */     
/* 137 */     for (CustomBlockState possibleCustomState : customBlock.axiom$getPossibleCustomStates()) {
/* 138 */       class_2680 vanillaState = possibleCustomState.getVanillaState();
/*     */       
/* 140 */       CustomBlockState rotated = possibleCustomState;
/* 141 */       CustomBlockState flippedX = possibleCustomState;
/* 142 */       CustomBlockState flippedY = possibleCustomState;
/* 143 */       CustomBlockState flippedZ = possibleCustomState;
/*     */       
/* 145 */       if (facingProperty != null) {
/* 146 */         class_2350 direction = possibleCustomState.<class_2350>getProperty((class_2769<class_2350>)facingProperty);
/* 147 */         if (doClockwiseFacingRotate && 
/* 148 */           direction.method_10166() != class_2350.class_2351.field_11052) {
/* 149 */           rotated = rotated.setPropertyUnsafe((class_2769<class_2350>)facingProperty, (Comparable<?>)direction.method_10170());
/*     */         }
/*     */         
/* 152 */         if (facingValues.contains(direction.method_10153()))
/* 153 */           switch (direction.method_10166()) { case field_11048:
/* 154 */               flippedX = flippedX.setPropertyUnsafe((class_2769<class_2350>)facingProperty, (Comparable<?>)direction.method_10153()); break;
/* 155 */             case field_11052: flippedY = flippedY.setPropertyUnsafe((class_2769<class_2350>)facingProperty, (Comparable<?>)direction.method_10153()); break;
/* 156 */             case field_11051: flippedZ = flippedZ.setPropertyUnsafe((class_2769<class_2350>)facingProperty, (Comparable<?>)direction.method_10153());
/*     */               break; }
/*     */            
/*     */       } 
/* 160 */       if (axisProperty != null) {
/* 161 */         class_2350.class_2351 axis = possibleCustomState.<class_2350.class_2351>getProperty((class_2769<class_2350.class_2351>)axisProperty);
/* 162 */         if (axis == class_2350.class_2351.field_11048) {
/* 163 */           if (axisValues.contains(class_2350.class_2351.field_11051)) {
/* 164 */             rotated = rotated.setPropertyUnsafe((class_2769<class_2350.class_2351>)axisProperty, (Comparable<?>)class_2350.class_2351.field_11051);
/*     */           }
/* 166 */         } else if (axis == class_2350.class_2351.field_11051 && 
/* 167 */           axisValues.contains(class_2350.class_2351.field_11048)) {
/* 168 */           rotated = rotated.setPropertyUnsafe((class_2769<class_2350.class_2351>)axisProperty, (Comparable<?>)class_2350.class_2351.field_11048);
/*     */         } 
/*     */       } 
/*     */       
/* 172 */       if (doClockwiseDirectionalRotate) {
/* 173 */         for (class_2350 direction : HORIZONTAL_DIRECTIONS) {
/* 174 */           Comparable<?> propertyValue = possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(direction));
/* 175 */           rotated = rotated.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(direction.method_10170()), propertyValue);
/*     */         } 
/*     */       }
/* 178 */       if (doDirectionalFlipX) {
/* 179 */         flippedX = flippedX.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11034), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11039)));
/* 180 */         flippedX = flippedX.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11039), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11034)));
/*     */       } 
/* 182 */       if (doDirectionalFlipY) {
/* 183 */         flippedY = flippedY.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11036), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11033)));
/* 184 */         flippedY = flippedY.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11033), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11036)));
/*     */       } 
/* 186 */       if (doDirectionalFlipZ) {
/* 187 */         flippedZ = flippedZ.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11043), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11035)));
/* 188 */         flippedZ = flippedZ.setPropertyUnsafe((class_2769<Comparable>)directionalProperties.get(class_2350.field_11035), possibleCustomState.getProperty((class_2769<Comparable<?>>)directionalProperties.get(class_2350.field_11043)));
/*     */       } 
/*     */       
/* 191 */       BlockHelper.customRotateY.put(vanillaState, rotated.getVanillaState());
/* 192 */       BlockHelper.customFlipX.put(vanillaState, flippedX.getVanillaState());
/* 193 */       BlockHelper.customFlipY.put(vanillaState, flippedY.getVanillaState());
/* 194 */       BlockHelper.customFlipZ.put(vanillaState, flippedZ.getVanillaState());
/*     */     } 
/*     */   }
/*     */   @Nullable
/*     */   private static EnumMap<class_2350, class_2769<?>> findSharedDirectionalProperties(List<class_2769<?>> properties, class_2350[] directions) {
/* 199 */     EnumMap<class_2350, class_2769<?>> directionalProperties = new EnumMap<>(class_2350.class);
/* 200 */     Class<?> valueClass = null;
/* 201 */     List possibleValues = null;
/*     */     
/* 203 */     label24: for (class_2769<?> property : properties) {
/* 204 */       for (class_2350 value : directions) {
/* 205 */         if (property.method_11899().equals(value.method_15434())) {
/* 206 */           directionalProperties.put(value, property);
/* 207 */           if (valueClass == null) {
/* 208 */             valueClass = property.method_11902();
/* 209 */             possibleValues = VersionUtils.helperGetPossibleValues(property); break;
/* 210 */           }  if (valueClass != property.method_11902() || !possibleValues.equals(VersionUtils.helperGetPossibleValues(property))) {
/* 211 */             directionalProperties = null;
/*     */             break label24;
/*     */           } 
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 218 */     if (directionalProperties != null && directionalProperties.size() < 2) {
/* 219 */       directionalProperties = null;
/*     */     }
/* 221 */     return directionalProperties;
/*     */   }
/*     */   
/*     */   public static void update() {
/* 225 */     EditorUI.getBlockList().markNeedsReload();
/* 226 */     if (Axiom.configuration.internal.rootEditorPalette != null) {
/* 227 */       Axiom.configuration.internal.rootEditorPalette.markNeedsReload();
/*     */     }
/* 229 */     BlockColourMap.invalidateCache();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static CustomBlock getCustomBlock(class_2960 resourceLocation) {
/* 234 */     return customBlockMap.get(resourceLocation);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static CustomBlockState getCustomStateFor(class_2680 blockState) {
/* 239 */     return vanillaStateToCustomBlockState.get(blockState);
/*     */   }
/*     */   
/*     */   public static CustomBlockState getCustomOrVanillaStateFor(class_2680 blockState) {
/* 243 */     CustomBlockState customBlockState = vanillaStateToCustomBlockState.get(blockState);
/* 244 */     if (customBlockState == null) {
/* 245 */       return (CustomBlockState)blockState;
/*     */     }
/* 247 */     return customBlockState;
/*     */   }
/*     */   
/*     */   public static CustomBlock getFromItemStack(class_1799 itemStack) {
/* 251 */     String customBlockPlacer = ItemStackDataHelper.getCustomBlockPlacer(itemStack);
/* 252 */     if (customBlockPlacer != null) {
/* 253 */       CustomBlock customBlock = getCustomBlock(class_2960.method_60654(customBlockPlacer));
/* 254 */       if (customBlock != null) {
/* 255 */         return customBlock;
/*     */       }
/*     */     } 
/* 258 */     return (CustomBlock)class_2248.method_9503(itemStack.method_7909());
/*     */   }
/*     */   
/*     */   public static void registerUpdater(class_2960 resourceLocation, CustomBlockPlacementLogic customBlockUpdater) {
/* 262 */     placementLogicMap.put(resourceLocation, customBlockUpdater);
/*     */   }
/*     */   
/*     */   public static String serialize(CustomBlockState customBlockState) {
/* 266 */     if (customBlockState instanceof class_2680) { class_2680 blockState = (class_2680)customBlockState;
/* 267 */       return class_2259.method_9685(blockState); }
/* 268 */      if (customBlockState instanceof CustomBlockStateImplementation) { CustomBlockStateImplementation state = (CustomBlockStateImplementation)customBlockState;
/* 269 */       StringBuilder stringBuilder = new StringBuilder(state.getCustomBlock().axiom$getResourceLocation().toString());
/* 270 */       if (!state.method_28501().isEmpty()) {
/* 271 */         stringBuilder.append('[');
/* 272 */         boolean addComma = false;
/* 273 */         for (Map.Entry<class_2769<?>, Comparable<?>> entry : (Iterable<Map.Entry<class_2769<?>, Comparable<?>>>)state.method_11656().entrySet()) {
/* 274 */           if (addComma) {
/* 275 */             stringBuilder.append(',');
/*     */           }
/* 277 */           appendProperty(stringBuilder, (class_2769<Comparable>)entry.getKey(), entry.getValue());
/* 278 */           addComma = true;
/*     */         } 
/* 280 */         stringBuilder.append(']');
/*     */       } 
/* 282 */       return stringBuilder.toString(); }
/*     */     
/* 284 */     throw new FaultyImplementationError();
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T extends Comparable<T>> void appendProperty(StringBuilder stringBuilder, class_2769<T> property, Comparable<?> comparable) {
/* 289 */     stringBuilder.append(property.method_11899());
/* 290 */     stringBuilder.append('=');
/* 291 */     stringBuilder.append(property.method_11901(comparable));
/*     */   }
/*     */   
/*     */   public static CustomBlockState deserialize(String input) {
/* 295 */     return deserialize(input, null);
/*     */   }
/*     */   
/*     */   public static CustomBlockState deserialize(String input, Set<String> nonDefaultProperties) {
/*     */     try {
/* 300 */       class_2259.class_7211 result = class_2259.method_41957(VersionUtils.createLookup((class_2378)class_7923.field_41175), input, false);
/* 301 */       if (nonDefaultProperties != null) {
/* 302 */         for (class_2769<?> property : (Iterable<class_2769<?>>)result.comp_623().keySet()) {
/* 303 */           nonDefaultProperties.add(property.method_11899());
/*     */         }
/*     */       }
/* 306 */       return (CustomBlockState)result.comp_622();
/* 307 */     } catch (Exception exception) {
/*     */ 
/*     */       
/*     */       try {
/* 311 */         StringReader reader = new StringReader(input);
/* 312 */         class_2960 resourceLocation = class_2960.method_12835(reader);
/* 313 */         CustomBlock customBlock = getCustomBlock(resourceLocation);
/* 314 */         if (customBlock == null) return null;
/*     */         
/* 316 */         CustomBlockImplementation customBlockImplementation = (CustomBlockImplementation)customBlock;
/* 317 */         class_2689<CustomBlock, CustomBlockStateImplementation> definition = customBlockImplementation.getStateDefinition();
/*     */         
/* 319 */         CustomBlockState customBlockState = customBlockImplementation.axiom$defaultCustomState();
/*     */         
/* 321 */         if (reader.canRead()) {
/* 322 */           if (reader.peek() == '[') {
/* 323 */             reader.skip();
/* 324 */             reader.skipWhitespace();
/* 325 */             while (reader.canRead() && reader.peek() != ']') {
/* 326 */               reader.skipWhitespace();
/* 327 */               String string = reader.readString();
/* 328 */               class_2769<?> property = definition.method_11663(string);
/* 329 */               if (property == null) {
/* 330 */                 return null;
/*     */               }
/* 332 */               reader.skipWhitespace();
/* 333 */               if (!reader.canRead() || reader.peek() != '=') {
/* 334 */                 return null;
/*     */               }
/* 336 */               reader.skip();
/* 337 */               reader.skipWhitespace();
/*     */               
/* 339 */               if (nonDefaultProperties != null) {
/* 340 */                 nonDefaultProperties.add(property.method_11899());
/*     */               }
/*     */               
/* 343 */               customBlockState = setValue(customBlockState, property, reader.readString());
/* 344 */               if (customBlockState == null) return null;
/*     */               
/* 346 */               reader.skipWhitespace();
/* 347 */               if (!reader.canRead())
/* 348 */                 continue;  if (reader.peek() == ',') {
/* 349 */                 reader.skip();
/*     */                 continue;
/*     */               } 
/* 352 */               if (reader.peek() == ']')
/* 353 */                 break;  return null;
/*     */             } 
/*     */           } else {
/* 356 */             return null;
/*     */           } 
/*     */         }
/*     */         
/* 360 */         return customBlockState;
/* 361 */       } catch (Exception exception1) {
/*     */ 
/*     */         
/* 364 */         return null;
/*     */       } 
/*     */     } 
/*     */   } private static <T extends Comparable<T>> CustomBlockState setValue(CustomBlockState customBlockState, class_2769<T> property, String string) {
/* 368 */     Optional<T> optional = property.method_11900(string);
/* 369 */     if (optional.isEmpty()) return null; 
/* 370 */     return customBlockState.setPropertyUnsafe(property, (Comparable)optional.get());
/*     */   }
/*     */   
/*     */   static {
/* 374 */     registerDefaultUpdaters();
/*     */   }
/*     */   
/*     */   private static void registerDefaultUpdaters() {
/* 378 */     registerUpdater(class_2960.method_60654("axiom:axis"), (CustomBlockPlacementLogic)new AxisCustomBlockPlacementLogic());
/* 379 */     registerUpdater(class_2960.method_60654("axiom:facing"), (CustomBlockPlacementLogic)new FacingCustomBlockPlacementLogic());
/* 380 */     registerUpdater(class_2960.method_60654("axiom:facing_opposite"), (CustomBlockPlacementLogic)new FacingOppositeCustomBlockPlacementLogic());
/* 381 */     registerUpdater(class_2960.method_60654("axiom:facing_clicked"), (CustomBlockPlacementLogic)new FacingClickedCustomBlockPlacementLogic());
/* 382 */     registerUpdater(class_2960.method_60654("axiom:facing_clicked_opposite"), (CustomBlockPlacementLogic)new FacingClickedOppositeCustomBlockPlacementLogic());
/* 383 */     registerUpdater(class_2960.method_60654("axiom:waterlogged"), (CustomBlockPlacementLogic)new WaterloggedCustomBlockPlacementLogic());
/* 384 */     registerUpdater(class_2960.method_60654("axiom:half"), (CustomBlockPlacementLogic)new HalfCustomBlockPlacementLogic());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_blocks\ServerCustomBlocks.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */