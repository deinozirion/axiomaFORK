/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.StringProperty;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiViewport;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2754;
/*     */ import net.minecraft.class_2758;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_3542;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockStateWidget
/*     */ {
/*     */   private CustomBlock block;
/*     */   private CustomBlockState blockState;
/*  38 */   private final Map<class_2769<?>, Comparable<?>> selectedProperties = new LinkedHashMap<>();
/*  39 */   private final Set<class_2769<?>> randomProperties = new HashSet<>();
/*  40 */   private float maxLabelWidth = 0.0F;
/*  41 */   private float maxControlWidth = 0.0F;
/*     */   
/*  43 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*     */   public boolean allowRandomProperties = false;
/*     */   
/*     */   public BlockStateWidget(class_2248 block) {
/*  48 */     switchBlock((CustomBlock)block);
/*     */   }
/*     */   
/*     */   public BlockStateWidget(CustomBlockState customBlockState) {
/*  52 */     setBlockState(customBlockState);
/*     */   }
/*     */   @Nullable
/*     */   public Set<class_2769<?>> getRandomProperties() {
/*  56 */     return this.randomProperties.isEmpty() ? null : Collections.<class_2769<?>>unmodifiableSet(this.randomProperties);
/*     */   }
/*     */   
/*     */   public void setFilter(Predicate<CustomBlockState> filter) {
/*  60 */     this.selectBlockWidget.setFilter(filter);
/*     */   }
/*     */   
/*     */   public void renderBlockSwitcher(BlockList blockList, String id) {
/*  64 */     boolean clicked = ImGuiHelper.blockStateButton(this.blockState, ImGui.getID(id), (int)(52.0F * EditorUI.getUiScale()));
/*  65 */     CustomBlockState dragDropped = ImGuiHelper.blockStateDragDrop(this.blockState);
/*  66 */     if (dragDropped != null) {
/*  67 */       setBlockState(dragDropped);
/*     */     }
/*     */     
/*  70 */     if (clicked) {
/*  71 */       this.selectBlockWidget.open();
/*     */     }
/*     */     
/*  74 */     ImGuiViewport viewport = ImGui.getMainViewport();
/*  75 */     ImGui.setNextWindowPos(viewport.getCenterX(), viewport.getCenterY(), 8, 0.5F, 0.5F);
/*  76 */     this.selectBlockWidget.render(AxiomI18n.get("axiom.widget.select_block"), blockList);
/*  77 */     CustomBlockState selectedBlock = this.selectBlockWidget.getResultState();
/*  78 */     if (selectedBlock != null) {
/*  79 */       switchBlock(selectedBlock.getCustomBlock());
/*  80 */       setBlockState(selectedBlock);
/*     */     } 
/*     */   }
/*     */   
/*     */   public float renderPropertySettings(String id, boolean compressed) {
/*  85 */     boolean propertiesChanged = false;
/*  86 */     float maxX = 0.0F;
/*  87 */     float start = ImGui.getCursorPosX();
/*     */     
/*  89 */     if (compressed && this.maxLabelWidth + ImGui.getStyle().getCellPaddingX() + this.maxControlWidth + 8.0F <= ImGui.getContentRegionAvailX()) {
/*  90 */       compressed = false;
/*     */     }
/*     */     
/*  93 */     this.maxLabelWidth = 0.0F;
/*  94 */     this.maxControlWidth = 0.0F;
/*     */     
/*  96 */     if (!compressed) ImGui.setCursorPosY(ImGui.getCursorPosY() - ImGui.getStyle().getCellPaddingY()); 
/*  97 */     if (compressed || ImGui.beginTable("##PropertyTable" + id, 2, 73728)) {
/*  98 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/*  99 */         class_2769<?> property = entry.getKey();
/* 100 */         Comparable<?> value = entry.getValue();
/*     */         
/* 102 */         String prettyName = StringUtils.convertSnakeToWords(property.method_11899());
/* 103 */         float offset = ImGui.getStyle().getFramePaddingY();
/* 104 */         if (!compressed) ImGui.tableNextColumn();
/*     */         
/* 106 */         ImGui.setCursorPosY(ImGui.getCursorPosY() + offset);
/* 107 */         ImGui.text(prettyName);
/*     */ 
/*     */         
/* 110 */         ImGui.sameLine(0.0F, 0.0F);
/* 111 */         this.maxLabelWidth = Math.max(ImGui.getCursorPosX() - start, this.maxLabelWidth);
/* 112 */         ImGui.dummy(0.0F, 0.0F);
/*     */         
/* 114 */         if (compressed) {
/* 115 */           ImGui.sameLine();
/* 116 */           ImGui.setCursorPosY(ImGui.getCursorPosY() - offset);
/*     */         } else {
/* 118 */           ImGui.tableNextColumn();
/*     */         } 
/*     */         
/* 121 */         float controlStart = ImGui.getCursorPosX();
/*     */         
/* 123 */         if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property;
/* 124 */           String[] values = new String[enumProperty.method_11898().size() + (this.allowRandomProperties ? 1 : 0)];
/*     */           
/* 126 */           int currentIndex = -1;
/* 127 */           Iterator<?> iterator = enumProperty.method_11898().iterator();
/* 128 */           for (int i = 0; i < values.length; i++) {
/* 129 */             if (this.allowRandomProperties && i == values.length - 1) {
/* 130 */               values[i] = AxiomI18n.get("axiom.random");
/*     */             } else {
/* 132 */               Enum<?> enumVal = (Enum)iterator.next();
/* 133 */               values[i] = StringUtils.convertSnakeToWords(((class_3542)enumVal).method_15434());
/* 134 */               if (enumVal == value) {
/* 135 */                 currentIndex = i;
/*     */               }
/*     */             } 
/*     */           } 
/* 139 */           if (this.allowRandomProperties && this.randomProperties.contains(property)) {
/* 140 */             currentIndex = values.length - 1;
/*     */           }
/*     */ 
/*     */           
/* 144 */           ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/*     */           
/* 146 */           int[] array = { currentIndex };
/* 147 */           ImGuiHelper.combo("##Combo" + prettyName, array, values);
/* 148 */           if (array[0] != currentIndex) {
/* 149 */             propertiesChanged = true;
/* 150 */             if (this.allowRandomProperties && array[0] == values.length - 1) {
/* 151 */               this.randomProperties.add(property);
/*     */             } else {
/* 153 */               iterator = enumProperty.method_11898().iterator();
/* 154 */               Enum<?> enumVal = null;
/* 155 */               for (int j = 0; j <= array[0]; j++) {
/* 156 */                 enumVal = (Enum)iterator.next();
/*     */               }
/* 158 */               this.selectedProperties.put(property, enumVal);
/* 159 */               this.randomProperties.remove(property);
/*     */             } 
/*     */           }  }
/* 162 */         else if (property instanceof StringProperty) { StringProperty stringProperty = (StringProperty)property;
/* 163 */           String[] values = new String[stringProperty.method_11898().size() + (this.allowRandomProperties ? 1 : 0)];
/*     */           
/* 165 */           int currentIndex = -1;
/*     */           
/* 167 */           int index = 0;
/* 168 */           for (String stringValue : stringProperty.method_11898()) {
/* 169 */             if (this.allowRandomProperties && index == values.length - 1) {
/* 170 */               values[index] = AxiomI18n.get("axiom.random");
/*     */             } else {
/* 172 */               values[index] = StringUtils.convertSnakeToWords(stringValue);
/* 173 */               if (stringValue == value) {
/* 174 */                 currentIndex = index;
/*     */               }
/*     */             } 
/* 177 */             index++;
/*     */           } 
/* 179 */           if (this.allowRandomProperties && this.randomProperties.contains(property)) {
/* 180 */             currentIndex = values.length - 1;
/*     */           }
/*     */ 
/*     */           
/* 184 */           ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/*     */           
/* 186 */           int[] array = { currentIndex };
/* 187 */           ImGuiHelper.combo("##Combo" + prettyName, array, values);
/* 188 */           if (array[0] != currentIndex) {
/* 189 */             propertiesChanged = true;
/* 190 */             if (this.allowRandomProperties && array[0] == values.length - 1) {
/* 191 */               this.randomProperties.add(property);
/*     */             } else {
/* 193 */               Iterator<String> iterator = stringProperty.method_11898().iterator();
/* 194 */               String stringVal = null;
/* 195 */               for (int i = 0; i <= array[0]; i++) {
/* 196 */                 stringVal = iterator.next();
/*     */               }
/* 198 */               this.selectedProperties.put(property, stringVal);
/* 199 */               this.randomProperties.remove(property);
/*     */             } 
/*     */           }  }
/* 202 */         else if (property instanceof net.minecraft.class_2746)
/* 203 */         { if (!this.allowRandomProperties && (!compressed || ImGui.getContentRegionAvailX() >= 80.0F + ImGui.getStyle().getItemSpacingX())) {
/* 204 */             if (((Boolean)value).booleanValue()) ImGui.beginDisabled(); 
/* 205 */             if (ImGui.button(AxiomI18n.get("axiom.widget.true_block_property") + "##Bool" + AxiomI18n.get("axiom.widget.true_block_property"))) {
/* 206 */               propertiesChanged = true;
/* 207 */               this.selectedProperties.put(property, Boolean.valueOf(true));
/*     */             } 
/* 209 */             if (((Boolean)value).booleanValue()) ImGui.endDisabled();
/*     */             
/* 211 */             ImGui.sameLine();
/* 212 */             if (!((Boolean)value).booleanValue()) ImGui.beginDisabled(); 
/* 213 */             if (ImGui.button(AxiomI18n.get("axiom.widget.false_block_property") + "##Bool" + AxiomI18n.get("axiom.widget.false_block_property"))) {
/* 214 */               propertiesChanged = true;
/* 215 */               this.selectedProperties.put(property, Boolean.valueOf(false));
/*     */             } 
/* 217 */             if (!((Boolean)value).booleanValue()) ImGui.endDisabled(); 
/*     */           } else {
/* 219 */             String[] values; ImGui.setNextItemWidth(ImGui.getContentRegionAvailX());
/* 220 */             int currentValue = ((Boolean)value).booleanValue() ? 0 : 1;
/* 221 */             if (this.allowRandomProperties && this.randomProperties.contains(property)) {
/* 222 */               currentValue = 2;
/*     */             }
/*     */             
/* 225 */             if (this.allowRandomProperties) {
/*     */ 
/*     */ 
/*     */               
/* 229 */               values = new String[] { AxiomI18n.get("axiom.widget.true_block_property"), AxiomI18n.get("axiom.widget.false_block_property"), AxiomI18n.get("axiom.random") };
/*     */             
/*     */             }
/*     */             else {
/*     */               
/* 234 */               values = new String[] { AxiomI18n.get("axiom.widget.true_block_property"), AxiomI18n.get("axiom.widget.false_block_property") };
/*     */             } 
/*     */             
/* 237 */             int[] array = { currentValue };
/* 238 */             ImGuiHelper.combo("##BoolCombo" + prettyName, array, values);
/* 239 */             if (array[0] != currentValue) {
/* 240 */               propertiesChanged = true;
/* 241 */               if (this.allowRandomProperties && array[0] == 2) {
/* 242 */                 this.randomProperties.add(property);
/* 243 */               } else if (array[0] == 0) {
/* 244 */                 this.selectedProperties.put(property, Boolean.valueOf(true));
/* 245 */                 this.randomProperties.remove(property);
/*     */               } else {
/* 247 */                 this.selectedProperties.put(property, Boolean.valueOf(false));
/* 248 */                 this.randomProperties.remove(property);
/*     */               } 
/*     */             } 
/*     */           }  }
/* 252 */         else if (property instanceof class_2758) { class_2758 integerProperty = (class_2758)property;
/* 253 */           int currentValue = ((Integer)value).intValue();
/* 254 */           if (this.allowRandomProperties && this.randomProperties.contains(property)) {
/* 255 */             currentValue = integerProperty.field_37656 + 1;
/*     */           }
/* 257 */           int[] array = { currentValue };
/* 258 */           ImGui.setNextItemWidth(!compressed ? 128.0F : Math.min(ImGui.getContentRegionAvailX(), 128.0F));
/* 259 */           if (this.allowRandomProperties && this.randomProperties.contains(property)) {
/* 260 */             ImGui.sliderInt("##Slider" + prettyName, array, integerProperty.field_37655, integerProperty.field_37656 + 1, AxiomI18n.get("axiom.random"));
/*     */           } else {
/* 262 */             ImGui.sliderInt("##Slider" + prettyName, array, integerProperty.field_37655, integerProperty.field_37656 + (this.allowRandomProperties ? 1 : 0));
/*     */           } 
/* 264 */           if (array[0] != currentValue) {
/* 265 */             propertiesChanged = true;
/* 266 */             if (this.allowRandomProperties && array[0] > integerProperty.field_37656) {
/* 267 */               this.randomProperties.add(property);
/*     */             } else {
/* 269 */               this.selectedProperties.put(property, Integer.valueOf(Math.max(integerProperty.field_37655, Math.min(integerProperty.field_37656, array[0]))));
/* 270 */               this.randomProperties.remove(property);
/*     */             } 
/*     */           }  }
/*     */         else
/* 274 */         { ImGui.text(String.valueOf(property.getClass())); }
/*     */ 
/*     */         
/* 277 */         ImGui.sameLine(0.0F, 0.0F);
/* 278 */         maxX = Math.max(ImGui.getCursorPosX(), maxX);
/* 279 */         this.maxControlWidth = Math.max(ImGui.getCursorPosX() - controlStart, this.maxControlWidth);
/* 280 */         ImGui.dummy(0.0F, 0.0F);
/*     */       } 
/*     */       
/* 283 */       if (!compressed) ImGui.endTable();
/*     */     
/*     */     } 
/* 286 */     if (propertiesChanged) {
/* 287 */       this.blockState = this.block.axiom$defaultCustomState();
/* 288 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/* 289 */         this.blockState = this.blockState.setPropertyUnsafe(entry.getKey(), entry.getValue());
/*     */       }
/*     */     } 
/*     */     
/* 293 */     return maxX - start;
/*     */   }
/*     */   
/*     */   public boolean hasEditableProperties() {
/* 297 */     return !this.selectedProperties.isEmpty();
/*     */   }
/*     */   
/*     */   public CustomBlockState getBlockState() {
/* 301 */     return this.blockState;
/*     */   }
/*     */   
/*     */   public void setBlockState(CustomBlockState blockState) {
/* 305 */     if (this.blockState == blockState)
/* 306 */       return;  this.blockState = blockState;
/* 307 */     this.block = this.blockState.getCustomBlock();
/*     */     
/* 309 */     this.selectedProperties.clear();
/* 310 */     for (class_2769<?> property : (Iterable<class_2769<?>>)this.blockState.getProperties()) {
/* 311 */       this.selectedProperties.put(property, this.blockState.getProperty(property));
/*     */     }
/* 313 */     this.randomProperties.retainAll(this.selectedProperties.keySet());
/*     */   }
/*     */   
/*     */   private void switchBlock(CustomBlock block) {
/* 317 */     this.blockState = block.axiom$defaultCustomState();
/*     */     
/* 319 */     if (this.block == null || this.block == block) {
/* 320 */       this.selectedProperties.clear();
/* 321 */       for (class_2769<?> property : (Iterable<class_2769<?>>)this.blockState.getProperties()) {
/* 322 */         this.selectedProperties.put(property, this.blockState.getProperty(property));
/*     */       }
/* 324 */       this.randomProperties.retainAll(this.selectedProperties.keySet());
/*     */     } else {
/* 326 */       this.selectedProperties.keySet().retainAll(this.blockState.getProperties());
/* 327 */       for (class_2769<?> property : (Iterable<class_2769<?>>)this.blockState.getProperties()) {
/* 328 */         if (!this.selectedProperties.containsKey(property)) {
/* 329 */           this.selectedProperties.put(property, this.blockState.getProperty(property));
/*     */         }
/*     */       } 
/* 332 */       this.randomProperties.retainAll(this.selectedProperties.keySet());
/*     */       
/* 334 */       for (Map.Entry<class_2769<?>, Comparable<?>> entry : this.selectedProperties.entrySet()) {
/* 335 */         this.blockState = this.blockState.setPropertyUnsafe(entry.getKey(), entry.getValue());
/*     */       }
/*     */     } 
/*     */     
/* 339 */     this.block = block;
/*     */   }
/*     */   
/*     */   public void setRandomizedProperties(@Nullable Set<class_2769<?>> randomProperties) {
/* 343 */     this.randomProperties.clear();
/* 344 */     if (randomProperties != null) {
/* 345 */       this.randomProperties.addAll(randomProperties);
/* 346 */       this.randomProperties.retainAll(this.selectedProperties.keySet());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\BlockStateWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */