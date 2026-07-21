/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.StringProperty;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiViewport;
/*     */ import imgui.ImVec2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2754;
/*     */ import net.minecraft.class_2758;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_3542;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockConditionWidget
/*     */ {
/*  38 */   private CustomBlock block = null;
/*  39 */   private CustomBlockState visualBlockState = null;
/*  40 */   private final Map<class_2769<?>, Comparable<?>> selectedProperties = new LinkedHashMap<>();
/*  41 */   private BlockList.MinecraftOrCustomTagSet tag = null;
/*     */   public static final class BlockConditionState extends Record { private final CustomBlock block; private final Map<class_2769<?>, Comparable<?>> selectedProperties; private final BlockList.MinecraftOrCustomTagSet tag;
/*  43 */     public BlockConditionState(CustomBlock block, Map<class_2769<?>, Comparable<?>> selectedProperties, BlockList.MinecraftOrCustomTagSet tag) { this.block = block; this.selectedProperties = selectedProperties; this.tag = tag; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  43 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState; } public CustomBlock block() { return this.block; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #43	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$BlockConditionState;
/*  43 */       //   0	8	1	o	Ljava/lang/Object; } public Map<class_2769<?>, Comparable<?>> selectedProperties() { return this.selectedProperties; } public BlockList.MinecraftOrCustomTagSet tag() { return this.tag; }
/*     */      public BlockCondition createCondition() {
/*  45 */       return BlockConditionWidget.createCondition(this.block, this.selectedProperties, this.tag);
/*     */     } }
/*     */ 
/*     */   
/*  49 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(true);
/*     */   
/*     */   public BlockConditionWidget(CustomBlock block) {
/*  52 */     switchBlock(block);
/*     */   }
/*     */   
/*     */   public BlockConditionWidget(class_2248 block) {
/*  56 */     switchBlock((CustomBlock)block);
/*     */   }
/*     */   
/*     */   public void setFilter(Predicate<CustomBlockState> filter) {
/*  60 */     this.selectBlockWidget.setFilter(filter);
/*     */   }
/*     */   
/*     */   public boolean renderBlockSwitcher(BlockList blockList, String id) {
/*  64 */     return renderBlockSwitcher(blockList, id, null);
/*     */   }
/*     */   
/*     */   public boolean renderBlockSwitcher(BlockList blockList, String id, BooleanWrapper allowDragDropTarget) {
/*  68 */     boolean changed = false;
/*     */     
/*  70 */     if (this.block != null) {
/*  71 */       int buttonSize = (int)(52.0F * EditorUI.getUiScale());
/*     */       
/*  73 */       ImVec2 pos = ImGui.getCursorScreenPos();
/*  74 */       boolean clicked = ImGuiHelper.blockStateButton(this.visualBlockState, ImGui.getID(id), buttonSize);
/*  75 */       ImGuiHelper.blockStateDragDropSource(this.visualBlockState);
/*     */       
/*  77 */       if (allowDragDropTarget == null || allowDragDropTarget.value) {
/*     */         CustomBlockState dragDropped;
/*  79 */         if (allowDragDropTarget != null) {
/*  80 */           dragDropped = ImGuiHelper.blockStateDragDropTarget(() -> {
/*     */                 allowDragDropTarget.value = false;
/*     */ 
/*     */                 
/*     */                 ImGui.getWindowDrawList().addRect(pos.x - 3.0F, pos.y - 3.0F, pos.x + buttonSize + 3.0F, pos.y + buttonSize + 3.0F, ImGui.getColorU32(50), 0.0F, 0, 2.0F);
/*     */               });
/*     */         } else {
/*  87 */           dragDropped = ImGuiHelper.blockStateDragDropTarget();
/*     */         } 
/*     */         
/*  90 */         if (dragDropped != null) {
/*  91 */           if (allowDragDropTarget != null) {
/*  92 */             allowDragDropTarget.value = false;
/*     */           }
/*  94 */           if (dragDropped.getCustomBlock() != this.block) {
/*  95 */             switchBlock(dragDropped.getCustomBlock());
/*  96 */             changed = true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 101 */       if (clicked) {
/* 102 */         this.selectBlockWidget.open();
/*     */       }
/* 104 */     } else if (this.tag != null && 
/* 105 */       ImGui.button("#" + String.valueOf(this.tag.name()) + "###TagButton" + id, 0.0F, 52.0F)) {
/* 106 */       this.selectBlockWidget.open();
/*     */     } 
/*     */ 
/*     */     
/* 110 */     ImGuiViewport viewport = ImGui.getMainViewport();
/* 111 */     ImGui.setNextWindowPos(viewport.getCenterX(), viewport.getCenterY(), 8, 0.5F, 0.5F);
/* 112 */     this.selectBlockWidget.render(AxiomI18n.get("axiom.widget.select_block"), blockList);
/* 113 */     CustomBlockState selectedBlock = this.selectBlockWidget.getResultState();
/* 114 */     if (selectedBlock != null) {
/* 115 */       switchBlock(selectedBlock.getCustomBlock());
/* 116 */       changed = true;
/*     */     } 
/* 118 */     BlockList.MinecraftOrCustomTagSet selectedTag = this.selectBlockWidget.getResultTag();
/* 119 */     if (selectedTag != null) {
/* 120 */       this.block = null;
/* 121 */       this.visualBlockState = null;
/* 122 */       this.selectedProperties.clear();
/* 123 */       this.tag = selectedTag;
/* 124 */       changed = true;
/*     */     } 
/* 126 */     return changed;
/*     */   }
/*     */   public static final class PropertySettingsResult extends Record { private final float width; private final boolean changed;
/* 129 */     public PropertySettingsResult(float width, boolean changed) { this.width = width; this.changed = changed; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #129	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 129 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult; } public float width() { return this.width; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #129	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #129	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/BlockConditionWidget$PropertySettingsResult;
/* 129 */       //   0	8	1	o	Ljava/lang/Object; } public boolean changed() { return this.changed; }
/*     */      } public PropertySettingsResult renderPropertySettings(String id, boolean compressed) {
/* 131 */     boolean propertiesChanged = false;
/* 132 */     float maxX = 0.0F;
/* 133 */     float start = ImGui.getCursorPosX();
/*     */     
/* 135 */     if (compressed || ImGui.beginTable("##PropertyTable" + id, 2, 65536)) {
/* 136 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/* 137 */         class_2769<?> property = entry.getKey();
/* 138 */         Comparable<?> value = entry.getValue();
/*     */         
/* 140 */         String prettyName = StringUtils.convertSnakeToWords(property.method_11899());
/* 141 */         if (!compressed) ImGui.tableNextColumn(); 
/* 142 */         ImGui.setCursorPosY(ImGui.getCursorPosY() + ImGui.getStyle().getFramePaddingY());
/* 143 */         ImGui.text(prettyName);
/* 144 */         if (compressed) {
/* 145 */           ImGui.sameLine();
/*     */         } else {
/* 147 */           ImGui.tableNextColumn();
/*     */         } 
/*     */         
/* 150 */         if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property;
/* 151 */           String[] values = new String[enumProperty.method_11898().size() + 1];
/* 152 */           values[0] = AxiomI18n.get("axiom.widget.any_block_property");
/*     */           
/* 154 */           int currentIndex = 0;
/*     */           
/* 156 */           Iterator<?> iterator = enumProperty.method_11898().iterator();
/* 157 */           for (int i = 1; i < values.length; i++) {
/* 158 */             Enum<?> enumVal = (Enum)iterator.next();
/* 159 */             values[i] = StringUtils.convertSnakeToWords(((class_3542)enumVal).method_15434());
/* 160 */             if (enumVal == value) {
/* 161 */               currentIndex = i;
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 166 */           ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/*     */           
/* 168 */           int[] array = { currentIndex };
/* 169 */           ImGuiHelper.combo("##Combo" + prettyName, array, values);
/* 170 */           if (array[0] != currentIndex) {
/* 171 */             propertiesChanged = true;
/* 172 */             if (array[0] == 0) {
/* 173 */               this.selectedProperties.put(property, null);
/*     */             } else {
/* 175 */               iterator = enumProperty.method_11898().iterator();
/* 176 */               Enum<?> enumVal = null;
/* 177 */               for (int j = 0; j < array[0]; j++) {
/* 178 */                 enumVal = (Enum)iterator.next();
/*     */               }
/* 180 */               this.selectedProperties.put(property, enumVal);
/*     */             } 
/*     */           }  }
/* 183 */         else if (property instanceof StringProperty) { StringProperty stringProperty = (StringProperty)property;
/* 184 */           String[] values = new String[stringProperty.method_11898().size() + 1];
/* 185 */           values[0] = AxiomI18n.get("axiom.widget.any_block_property");
/*     */           
/* 187 */           int currentIndex = 0;
/*     */           
/* 189 */           int index = 1;
/* 190 */           for (String stringValue : stringProperty.method_11898()) {
/* 191 */             values[index] = StringUtils.convertSnakeToWords(stringValue);
/* 192 */             if (stringValue.equals(value)) {
/* 193 */               currentIndex = index;
/*     */             }
/* 195 */             index++;
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 200 */           ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/*     */           
/* 202 */           int[] array = { currentIndex };
/* 203 */           ImGuiHelper.combo("##Combo" + prettyName, array, values);
/* 204 */           if (array[0] != currentIndex) {
/* 205 */             propertiesChanged = true;
/* 206 */             if (array[0] == 0) {
/* 207 */               this.selectedProperties.put(property, null);
/*     */             } else {
/* 209 */               Iterator<String> iterator = stringProperty.method_11898().iterator();
/* 210 */               String newValue = null;
/* 211 */               for (int i = 0; i < array[0]; i++) {
/* 212 */                 newValue = iterator.next();
/*     */               }
/* 214 */               this.selectedProperties.put(property, newValue);
/*     */             } 
/*     */           }  }
/* 217 */         else if (property instanceof net.minecraft.class_2746)
/* 218 */         { if (!compressed || ImGui.getContentRegionAvailX() >= 128.0F) {
/* 219 */             if (value != null && ((Boolean)value).booleanValue()) ImGui.beginDisabled(); 
/* 220 */             if (ImGui.button(AxiomI18n.get("axiom.widget.true_block_property") + "##Bool" + AxiomI18n.get("axiom.widget.true_block_property"))) {
/* 221 */               propertiesChanged = true;
/* 222 */               this.selectedProperties.put(property, Boolean.valueOf(true));
/*     */             } 
/* 224 */             if (value != null && ((Boolean)value).booleanValue()) ImGui.endDisabled();
/*     */             
/* 226 */             ImGui.sameLine();
/* 227 */             if (value != null && !((Boolean)value).booleanValue()) ImGui.beginDisabled(); 
/* 228 */             if (ImGui.button(AxiomI18n.get("axiom.widget.false_block_property") + "##Bool" + AxiomI18n.get("axiom.widget.false_block_property"))) {
/* 229 */               propertiesChanged = true;
/* 230 */               this.selectedProperties.put(property, Boolean.valueOf(false));
/*     */             } 
/* 232 */             if (value != null && !((Boolean)value).booleanValue()) ImGui.endDisabled();
/*     */             
/* 234 */             ImGui.sameLine();
/* 235 */             if (value == null) ImGui.beginDisabled(); 
/* 236 */             if (ImGui.button(AxiomI18n.get("axiom.widget.any_block_property") + "##Bool" + AxiomI18n.get("axiom.widget.any_block_property"))) {
/* 237 */               propertiesChanged = true;
/* 238 */               this.selectedProperties.put(property, null);
/*     */             } 
/* 240 */             if (value == null) ImGui.endDisabled(); 
/*     */           } else {
/* 242 */             ImGui.setNextItemWidth(ImGui.getContentRegionAvailX());
/* 243 */             int currentValue = (value == null) ? 0 : (((Boolean)value).booleanValue() ? 1 : 2);
/* 244 */             int[] array = { currentValue };
/* 245 */             ImGuiHelper.combo("##BoolCombo" + prettyName, new int[] { 0 }, new String[] {
/* 246 */                   AxiomI18n.get("axiom.widget.any_block_property"), 
/* 247 */                   AxiomI18n.get("axiom.widget.true_block_property"), 
/* 248 */                   AxiomI18n.get("axiom.widget.false_block_property")
/*     */                 });
/* 250 */             if (array[0] != currentValue) {
/* 251 */               propertiesChanged = true;
/* 252 */               if (array[0] == 1) {
/* 253 */                 this.selectedProperties.put(property, Boolean.valueOf(true));
/* 254 */               } else if (array[0] == 2) {
/* 255 */                 this.selectedProperties.put(property, Boolean.valueOf(false));
/*     */               } else {
/* 257 */                 this.selectedProperties.put(property, null);
/*     */               } 
/*     */             } 
/*     */           }  }
/* 261 */         else if (property instanceof class_2758) { class_2758 integerProperty = (class_2758)property;
/* 262 */           if (value == null) {
/* 263 */             int[] array = { integerProperty.field_37655 - 1 };
/* 264 */             ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/* 265 */             ImGui.sliderInt("##Slider" + prettyName, array, integerProperty.field_37655 - 1, integerProperty.field_37656, 
/* 266 */                 AxiomI18n.get("axiom.widget.any_block_property"));
/*     */             
/* 268 */             if (array[0] >= integerProperty.field_37655 && array[0] <= integerProperty.field_37656) {
/* 269 */               propertiesChanged = true;
/* 270 */               this.selectedProperties.put(property, Integer.valueOf(array[0]));
/*     */             } 
/*     */           } else {
/* 273 */             int[] array = { ((Integer)value).intValue() };
/* 274 */             ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/* 275 */             ImGui.sliderInt("##Slider" + prettyName, array, integerProperty.field_37655 - 1, integerProperty.field_37656);
/* 276 */             if (array[0] != ((Integer)value).intValue()) {
/* 277 */               propertiesChanged = true;
/* 278 */               if (array[0] >= integerProperty.field_37655 && array[0] <= integerProperty.field_37656) {
/* 279 */                 this.selectedProperties.put(property, Integer.valueOf(array[0]));
/*     */               } else {
/* 281 */                 this.selectedProperties.put(property, null);
/*     */               } 
/*     */             } 
/*     */           }  }
/*     */         else
/* 286 */         { ImGui.text(String.valueOf(property.getClass())); }
/*     */ 
/*     */         
/* 289 */         ImGui.sameLine(0.0F, 0.0F);
/* 290 */         maxX = Math.max(ImGui.getCursorPosX(), maxX);
/* 291 */         ImGui.dummy(0.0F, 0.0F);
/*     */       } 
/*     */       
/* 294 */       if (!compressed) ImGui.endTable();
/*     */     
/*     */     } 
/* 297 */     if (propertiesChanged) {
/* 298 */       this.visualBlockState = this.block.axiom$defaultCustomState();
/* 299 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/* 300 */         Comparable<?> value = entry.getValue();
/* 301 */         if (value != null) {
/* 302 */           this.visualBlockState = this.visualBlockState.setPropertyUnsafe(entry.getKey(), value);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 307 */     return new PropertySettingsResult(maxX - start, propertiesChanged);
/*     */   }
/*     */   
/*     */   public boolean hasEditableProperties() {
/* 311 */     return !this.selectedProperties.isEmpty();
/*     */   }
/*     */   
/*     */   public BlockCondition createCondition() {
/* 315 */     return createCondition(this.block, this.selectedProperties, this.tag);
/*     */   }
/*     */   
/*     */   private static BlockCondition createCondition(CustomBlock customBlock, Map<class_2769<?>, Comparable<?>> selectedProperties, BlockList.MinecraftOrCustomTagSet tag) {
/* 319 */     BlockCondition fromTag = BlockCondition.fromMinecraftOrCustomTag(tag);
/* 320 */     if (fromTag != null) {
/* 321 */       return fromTag;
/*     */     }
/*     */     
/* 324 */     List<CustomBlockState> possibleStates = customBlock.axiom$getPossibleCustomStates();
/* 325 */     if (possibleStates.size() == 1) {
/* 326 */       return (BlockCondition)new BlockCondition.SpecificState(((CustomBlockState)possibleStates.get(0)).getVanillaState());
/*     */     }
/* 328 */     possibleStates = new ArrayList<>(possibleStates);
/*     */     
/* 330 */     for (Map.Entry<class_2769<?>, Comparable<?>> entry : selectedProperties.entrySet()) {
/* 331 */       class_2769<?> property = entry.getKey();
/* 332 */       Comparable<?> value = entry.getValue();
/* 333 */       if (value != null) {
/* 334 */         possibleStates.removeIf(state -> (state.getProperty(property) != value));
/*     */       }
/*     */     } 
/*     */     
/* 338 */     if (possibleStates.size() == 0) {
/* 339 */       throw new FaultyImplementationError("No possible states");
/*     */     }
/* 341 */     if (possibleStates.size() == 1) {
/* 342 */       return (BlockCondition)new BlockCondition.SpecificState(((CustomBlockState)possibleStates.get(0)).getVanillaState());
/*     */     }
/*     */     
/* 345 */     Set<class_2680> vanillaStateSet = new HashSet<>();
/* 346 */     for (CustomBlockState possibleState : possibleStates) {
/* 347 */       vanillaStateSet.add(possibleState.getVanillaState());
/*     */     }
/*     */     
/* 350 */     class_2248 block = null;
/* 351 */     for (class_2680 blockState : vanillaStateSet) {
/* 352 */       if (block == null) {
/* 353 */         block = blockState.method_26204(); continue;
/* 354 */       }  if (block != blockState.method_26204()) {
/* 355 */         block = null;
/*     */         break;
/*     */       } 
/*     */     } 
/* 359 */     if (block != null && block.method_9595().method_11662().size() == vanillaStateSet.size()) {
/* 360 */       return (BlockCondition)new BlockCondition.AnyState(block);
/*     */     }
/* 362 */     return (BlockCondition)new BlockCondition.StateSet(vanillaStateSet);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockConditionState createState() {
/* 368 */     if (this.tag != null) {
/* 369 */       return new BlockConditionState(null, null, this.tag);
/*     */     }
/* 371 */     return new BlockConditionState(this.block, new HashMap<>(this.selectedProperties), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void revertState(BlockConditionState blockConditionState) {
/* 376 */     if (blockConditionState.tag != null) {
/* 377 */       this.tag = blockConditionState.tag;
/* 378 */       this.block = null;
/* 379 */       this.visualBlockState = null;
/* 380 */       this.selectedProperties.clear();
/*     */     } else {
/* 382 */       this.tag = null;
/* 383 */       this.block = blockConditionState.block;
/* 384 */       this.visualBlockState = this.block.axiom$defaultCustomState();
/*     */       
/* 386 */       this.selectedProperties.clear();
/* 387 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : blockConditionState.selectedProperties.entrySet()) {
/* 388 */         Comparable<?> value = entry.getValue();
/* 389 */         this.selectedProperties.put(entry.getKey(), value);
/* 390 */         if (value != null)
/* 391 */           this.visualBlockState = this.visualBlockState.setPropertyUnsafe(entry.getKey(), value); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CustomBlock getBlock() {
/* 398 */     return this.block;
/*     */   }
/*     */   @Nullable
/*     */   public BlockList.MinecraftOrCustomTagSet getTag() {
/* 402 */     return this.tag;
/*     */   }
/*     */   
/*     */   private void switchBlock(CustomBlock block) {
/* 406 */     this.tag = null;
/* 407 */     this.visualBlockState = block.axiom$defaultCustomState();
/*     */     
/* 409 */     if (this.block == null || this.block == block) {
/* 410 */       this.selectedProperties.clear();
/* 411 */       for (class_2769<?> property : (Iterable<class_2769<?>>)this.visualBlockState.getProperties()) {
/* 412 */         this.selectedProperties.put(property, null);
/*     */       }
/*     */     } else {
/* 415 */       this.selectedProperties.keySet().retainAll(this.visualBlockState.getProperties());
/* 416 */       for (class_2769<?> property : (Iterable<class_2769<?>>)this.visualBlockState.getProperties()) {
/* 417 */         if (!this.selectedProperties.containsKey(property)) {
/* 418 */           this.selectedProperties.put(property, null);
/*     */         }
/*     */       } 
/*     */       
/* 422 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/* 423 */         Comparable<?> value = entry.getValue();
/* 424 */         if (value != null) {
/* 425 */           this.visualBlockState = this.visualBlockState.setPropertyUnsafe(entry.getKey(), value);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 430 */     this.block = block;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\BlockConditionWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */