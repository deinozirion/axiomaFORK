/*     */ package com.moulberry.axiom.editor.windows.operations;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.block_maps.LegacyBlocks;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.operations.ReplaceCopyPropertiesOperation;
/*     */ import com.moulberry.axiom.operations.ReplaceOperation;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImString;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class QuickReplaceWindow
/*     */ {
/*  47 */   private static final List<CustomBlock> fromBlocks = new ArrayList<>();
/*     */   
/*     */   private static boolean fromBlocksHasProperties = false;
/*     */   private static BlockList.MinecraftOrCustomTagSet fromTag;
/*  51 */   private static final SelectBlockWidget toBlockWidget = new SelectBlockWidget(false);
/*     */   
/*     */   public static boolean openQuickReplaceWindow = false;
/*  54 */   private static Set<class_2248> selectedBlocks = null;
/*     */   private static boolean filterSelectedBlocks = true;
/*     */   private static boolean copyProperties = true;
/*     */   
/*     */   static {
/*  59 */     toBlockWidget.extraRender = (() -> {
/*     */         if (fromHasProperties() && ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), copyProperties)) {
/*     */           copyProperties = !copyProperties;
/*     */         }
/*     */       });
/*     */   }
/*     */   
/*     */   public static boolean fromHasProperties() {
/*  67 */     return (fromBlocksHasProperties || fromTag != null);
/*     */   }
/*     */   
/*     */   public static void render(BlockList blockList) {
/*  71 */     if (Placement.INSTANCE.isPlacing())
/*     */       return; 
/*  73 */     boolean openFrom = (EditorUI.canProcessKeybinds && Keybinds.QUICK_REPLACE.isPressed(false) && !Selection.getSelectionBuffer().isEmpty());
/*  74 */     if (openFrom || openQuickReplaceWindow) {
/*  75 */       if (ToolManager.isToolActive()) ToolManager.getCurrentTool().reset(); 
/*  76 */       if (Selection.getSelectionBuffer().isEmpty())
/*     */         return; 
/*  78 */       ImGui.openPopup("###SelectBlockModalFrom");
/*  79 */       selectedBlocks = null;
/*  80 */       fromBlocks.clear();
/*  81 */       fromBlocksHasProperties = false;
/*  82 */       fromTag = null;
/*  83 */       fromJustOpened = true;
/*  84 */       fromShowingTags = false;
/*  85 */       openQuickReplaceWindow = false;
/*  86 */     } else if (Selection.getSelectionBuffer().isEmpty()) {
/*     */       return;
/*     */     } 
/*     */     
/*  90 */     if (renderFromSelector(AxiomI18n.get("axiom.keybinds.quick_replace.replace_from"), blockList)) {
/*  91 */       toBlockWidget.open();
/*     */     }
/*     */     
/*  94 */     if (!fromBlocks.isEmpty() || fromTag != null) {
/*  95 */       toBlockWidget.render(AxiomI18n.get("axiom.keybinds.quick_replace.replace_to"), blockList);
/*  96 */       CustomBlockState blockState = toBlockWidget.getResultState();
/*  97 */       if (blockState != null) {
/*  98 */         BlockCondition blockCondition = null;
/*  99 */         if (fromTag != null) {
/* 100 */           blockCondition = BlockCondition.fromMinecraftOrCustomTag(fromTag);
/* 101 */         } else if (!fromBlocks.isEmpty()) {
/* 102 */           blockCondition = BlockCondition.fromCustomBlocks(fromBlocks);
/*     */         } 
/* 104 */         if (blockCondition != null) {
/* 105 */           if (copyProperties && fromHasProperties()) {
/* 106 */             ReplaceCopyPropertiesOperation.replace(blockCondition, blockState);
/*     */           } else {
/* 108 */             ReplaceOperation.replace(blockCondition, blockState.getVanillaState());
/*     */           } 
/*     */         }
/*     */         
/* 112 */         fromBlocks.clear();
/* 113 */         fromBlocksHasProperties = false;
/* 114 */         fromTag = null;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean fromJustOpened = false;
/*     */   private static boolean fromShowingTags = false;
/* 122 */   private static List<BlockList.Entry> fromSearchedBlocks = null;
/*     */   
/*     */   public static boolean renderFromSelector(String label, BlockList blockList) {
/* 125 */     boolean justOpened = fromJustOpened;
/* 126 */     fromJustOpened = false;
/* 127 */     if (justOpened) {
/* 128 */       blockList.search("", getFromFilter(), true);
/* 129 */       fromSearchedBlocks = blockList.getBlocks();
/*     */     } 
/*     */     
/* 132 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/* 133 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 134 */     if (ImGuiHelper.beginPopupModalCloseable(label + "###SelectBlockModalFrom", 320)) {
/* 135 */       ImString searchInput = new ImString(blockList.getLastSearchRaw(), 64);
/* 136 */       if (justOpened) ImGui.setKeyboardFocusHere(); 
/* 137 */       if (ImGui.inputText(AxiomI18n.get("axiom.widget.search_block"), searchInput)) {
/* 138 */         String search = ImGuiHelper.getString(searchInput);
/* 139 */         blockList.search(search, getFromFilter());
/* 140 */         fromSearchedBlocks = blockList.getBlocks();
/*     */         
/* 142 */         String[] split = search.split(":");
/* 143 */         if (split.length >= 1) {
/*     */           try {
/* 145 */             int blockId = Integer.parseInt(split[0]);
/* 146 */             int blockData = 0;
/* 147 */             if (split.length >= 2) {
/* 148 */               blockData = Integer.parseInt(split[1]);
/*     */             }
/*     */             
/* 151 */             if (blockId <= 255 && blockData <= 15) {
/* 152 */               class_2680 blockState = LegacyBlocks.getLegacyBlocks()[blockId * 16 + blockData];
/* 153 */               if (blockState != null) {
/* 154 */                 fromSearchedBlocks = new ArrayList<>(fromSearchedBlocks);
/* 155 */                 fromSearchedBlocks.add(0, BlockList.createEntry(blockState));
/*     */               } 
/*     */             } 
/* 158 */           } catch (NumberFormatException numberFormatException) {}
/*     */         }
/*     */       } 
/*     */       
/* 162 */       ImGui.sameLine();
/*     */       
/* 164 */       boolean showTagsBecauseOfPrefix = blockList.getLastSearchRaw().startsWith("#");
/* 165 */       boolean effectiveShowingTags = (fromShowingTags || showTagsBecauseOfPrefix);
/*     */       
/* 167 */       boolean down = effectiveShowingTags;
/* 168 */       if (down) ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha()); 
/* 169 */       if (ImGui.button(AxiomI18n.get("axiom.widget.block_tags"))) {
/* 170 */         fromShowingTags = !effectiveShowingTags;
/* 171 */         if (!fromShowingTags && showTagsBecauseOfPrefix) {
/* 172 */           blockList.search(blockList.getLastSearchRaw().substring(1), getFromFilter());
/*     */         }
/*     */       } 
/* 175 */       if (down) ImGuiHelper.popStyleVar();
/*     */       
/* 177 */       if (effectiveShowingTags) {
/* 178 */         List<BlockList.TagEntry> tags = blockList.getTags();
/*     */         
/* 180 */         if (!justOpened && ImGui.isKeyPressed(257) && !tags.isEmpty()) {
/* 181 */           BlockList.MinecraftOrCustomTagSet clickedTag = ((BlockList.TagEntry)tags.get(0)).tag();
/* 182 */           ImGui.closeCurrentPopup();
/* 183 */           ImGui.endPopup();
/* 184 */           fromTag = clickedTag;
/* 185 */           return true;
/*     */         } 
/* 187 */         BlockList.MinecraftOrCustomTagSet selectedTag = ImGuiHelper.tagScrollList(tags, 384, 256, justOpened);
/* 188 */         if (selectedTag != null) {
/* 189 */           ImGui.closeCurrentPopup();
/* 190 */           ImGui.endPopup();
/* 191 */           fromTag = selectedTag;
/* 192 */           return true;
/*     */         } 
/*     */       } else {
/*     */         
/* 196 */         if (fromSearchedBlocks == null) {
/* 197 */           fromSearchedBlocks = blockList.getBlocks();
/*     */         }
/*     */         
/* 200 */         if (!justOpened && ImGui.isKeyPressed(257) && !fromSearchedBlocks.isEmpty()) {
/* 201 */           ImGui.closeCurrentPopup();
/* 202 */           ImGui.endPopup();
/* 203 */           CustomBlock customBlock = ((BlockList.Entry)fromSearchedBlocks.get(0)).state().getCustomBlock();
/* 204 */           if (!fromBlocks.contains(customBlock)) {
/* 205 */             fromBlocks.add(customBlock);
/* 206 */             fromBlocksHasProperties |= !customBlock.axiom$getProperties().isEmpty() ? 1 : 0;
/*     */           } 
/* 208 */           return true;
/*     */         } 
/* 210 */         CustomBlockState selectedBlock = ImGuiHelper.blockScrollList(fromSearchedBlocks, (int)(384.0F * EditorUI.getUiScale()), 
/* 211 */             (int)(256.0F * EditorUI.getUiScale()), justOpened);
/* 212 */         if (selectedBlock != null) {
/* 213 */           CustomBlock customBlock = selectedBlock.getCustomBlock();
/* 214 */           if (!fromBlocks.contains(customBlock)) {
/* 215 */             fromBlocks.add(customBlock);
/* 216 */             fromBlocksHasProperties |= !customBlock.axiom$getProperties().isEmpty() ? 1 : 0;
/*     */           } 
/*     */           
/* 219 */           if (!EditorUI.isCtrlOrCmdDown()) {
/* 220 */             ImGui.closeCurrentPopup();
/* 221 */             ImGui.endPopup();
/* 222 */             return true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 228 */       if (!fromShowingTags) {
/* 229 */         if (ImGui.checkbox("Filter Selected Blocks", filterSelectedBlocks)) {
/* 230 */           filterSelectedBlocks = !filterSelectedBlocks;
/* 231 */           blockList.search(blockList.getLastSearchRaw(), getFromFilter(), true);
/* 232 */           fromSearchedBlocks = blockList.getBlocks();
/*     */         } 
/*     */         
/* 235 */         if (Axiom.configuration.internal.showQuickReplaceCtrlClickTip) {
/* 236 */           ImGui.separator();
/* 237 */           ImGui.pushTextWrapPos(380.0F);
/* 238 */           ImGui.text("Tip: You can use Ctrl+Click to select multiple blocks for replacement");
/* 239 */           ImGui.popTextWrapPos();
/* 240 */           if (ImGui.smallButton("Don't show this tip again")) {
/* 241 */             Axiom.configuration.internal.showQuickReplaceCtrlClickTip = false;
/*     */           }
/*     */           
/* 244 */           if (fromBlocks.isEmpty()) {
/* 245 */             ImGui.separator();
/*     */           }
/*     */         } 
/*     */         
/* 249 */         if (!fromBlocks.isEmpty()) {
/* 250 */           ImGuiHelper.separatorWithText("Replace List");
/*     */           
/* 252 */           float available = ImGui.getContentRegionAvailX() + ImGui.getStyle().getItemSpacingX();
/* 253 */           float itemWidth = (int)(32.0F * EditorUI.getUiScale()) + ImGui.getStyle().getItemSpacingX();
/* 254 */           int count = (int)Math.max(1.0D, Math.floor((available / itemWidth)));
/*     */           
/* 256 */           int removeBlock = -1;
/*     */           
/* 258 */           for (int i = 0; i < fromBlocks.size(); i++) {
/* 259 */             CustomBlock entry = fromBlocks.get(i);
/* 260 */             if (i != 0 && i % count != 0) {
/* 261 */               ImGui.sameLine();
/*     */             }
/* 263 */             if (ImGuiHelper.blockStateButton(entry.axiom$defaultCustomState(), i, (int)(32.0F * EditorUI.getUiScale()))) {
/* 264 */               removeBlock = i;
/*     */             }
/* 266 */             if (ImGui.isItemHovered()) {
/* 267 */               ImGui.beginTooltip();
/* 268 */               ImGui.text(AxiomI18n.get(entry.axiom$translationKey()));
/* 269 */               ImGui.textDisabled(entry.axiom$getResourceLocation().toString());
/* 270 */               ImGui.endTooltip();
/*     */             } 
/*     */           } 
/*     */           
/* 274 */           if (removeBlock >= 0) {
/* 275 */             fromBlocks.remove(removeBlock);
/*     */             
/* 277 */             fromBlocksHasProperties = false;
/* 278 */             for (CustomBlock fromBlock : fromBlocks) {
/* 279 */               fromBlocksHasProperties |= !fromBlock.axiom$getProperties().isEmpty() ? 1 : 0;
/*     */             }
/*     */           } 
/*     */           
/* 283 */           if (ImGui.button(AxiomI18n.get("axiom.keybinds.quick_replace.replace_all"), ImGui.getContentRegionAvailX(), 0.0F)) {
/* 284 */             ImGui.closeCurrentPopup();
/* 285 */             ImGui.endPopup();
/* 286 */             return true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 292 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), ImGui.getContentRegionAvailX(), 0.0F)) {
/* 293 */         ImGui.closeCurrentPopup();
/*     */       }
/* 295 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */     
/* 298 */     return false;
/*     */   }
/*     */   
/*     */   public static Predicate<CustomBlockState> getFromFilter() {
/* 302 */     if (!filterSelectedBlocks) {
/* 303 */       return null;
/*     */     }
/*     */     
/* 306 */     if (selectedBlocks == null) {
/* 307 */       selectedBlocks = new HashSet<>();
/* 308 */       SelectionBuffer buffer = Selection.getSelectionBuffer();
/*     */       
/* 310 */       class_638 level = (class_310.method_1551()).field_1687;
/*     */       
/* 312 */       if (buffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)buffer;
/* 313 */         class_2338 min = aabb.min();
/* 314 */         class_2338 max = aabb.max();
/* 315 */         int minX = min.method_10263();
/* 316 */         int minY = min.method_10264();
/* 317 */         int minZ = min.method_10260();
/* 318 */         int maxX = max.method_10263();
/* 319 */         int maxY = max.method_10264();
/* 320 */         int maxZ = max.method_10260();
/*     */         
/* 322 */         int minChunkX = minX >> 4;
/* 323 */         int minChunkY = minY >> 4;
/* 324 */         int minChunkZ = minZ >> 4;
/* 325 */         int maxChunkX = maxX >> 4;
/* 326 */         int maxChunkY = maxY >> 4;
/* 327 */         int maxChunkZ = maxZ >> 4;
/*     */         
/* 329 */         for (int cx = minChunkX; cx <= maxChunkX; cx++) {
/* 330 */           for (int cy = minChunkY; cy <= maxChunkY; cy++) {
/* 331 */             for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
/* 332 */               int sectionIndex = level.method_31603(cy);
/* 333 */               if (sectionIndex >= 0 && sectionIndex < level.method_32890()) {
/*     */ 
/*     */ 
/*     */                 
/* 337 */                 class_2818 levelChunk = (class_2818)level.method_8402(cx, cz, class_2806.field_12803, false);
/* 338 */                 if (levelChunk != null) {
/*     */ 
/*     */ 
/*     */                   
/* 342 */                   class_2826 section = levelChunk.method_38259(sectionIndex);
/* 343 */                   if (section.method_38292()) {
/* 344 */                     selectedBlocks.add(class_2246.field_10124);
/*     */                   }
/*     */                   else {
/*     */                     
/* 348 */                     class_2841<class_2680> states = section.method_12265();
/*     */                     
/* 350 */                     boolean maybeHasUnseenValue = states.method_19526(blockState -> !selectedBlocks.contains(blockState.method_26204()));
/* 351 */                     if (maybeHasUnseenValue) {
/*     */ 
/*     */ 
/*     */                       
/* 355 */                       int minRelativeX = Math.max(0, minX - (cx << 4));
/* 356 */                       int minRelativeY = Math.max(0, minY - (cy << 4));
/* 357 */                       int minRelativeZ = Math.max(0, minZ - (cz << 4));
/* 358 */                       int maxRelativeX = Math.min(15, maxX - (cx << 4));
/* 359 */                       int maxRelativeY = Math.min(15, maxY - (cy << 4));
/* 360 */                       int maxRelativeZ = Math.min(15, maxZ - (cz << 4));
/*     */                       
/* 362 */                       if (minRelativeX == 0 && minRelativeY == 0 && minRelativeZ == 0 && maxRelativeX == 15 && maxRelativeY == 15 && maxRelativeZ == 15) {
/*     */                         
/* 364 */                         states.method_39793(blockState -> selectedBlocks.add(blockState.method_26204()));
/*     */                       } else {
/* 366 */                         for (int y = minRelativeY; y <= maxRelativeY; y++)
/* 367 */                         { for (int z = minRelativeZ; z <= maxRelativeZ; z++)
/* 368 */                           { for (int x = minRelativeX; x <= maxRelativeX; x++)
/* 369 */                               selectedBlocks.add(((class_2680)states.method_12321(x, y, z)).method_26204());  }  } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }  }
/* 378 */       else if (buffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)buffer;
/* 379 */         set.selectionRegion.forEachChunk((cx, cy, cz, chunk) -> {
/*     */               int sectionIndex = level.method_31603(cy);
/*     */               
/*     */               if (sectionIndex < 0 || sectionIndex >= level.method_32890()) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               class_2818 levelChunk = (class_2818)level.method_8402(cx, cz, class_2806.field_12803, false);
/*     */               
/*     */               if (levelChunk == null) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               class_2826 section = levelChunk.method_38259(sectionIndex);
/*     */               
/*     */               if (section.method_38292()) {
/*     */                 selectedBlocks.add(class_2246.field_10124);
/*     */                 
/*     */                 return;
/*     */               } 
/*     */               
/*     */               class_2841<class_2680> states = section.method_12265();
/*     */               boolean maybeHasUnseenValue = states.method_19526(());
/*     */               if (!maybeHasUnseenValue) {
/*     */                 return;
/*     */               }
/*     */               int index = 0;
/*     */               for (int z = 0; z < 16; z++) {
/*     */                 for (int y = 0; y < 16; y++) {
/*     */                   short v = chunk[index++];
/*     */                   if (v == -1) {
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(0, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(1, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(2, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(3, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(4, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(5, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(6, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(7, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(8, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(9, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(10, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(11, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(12, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(13, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(14, y, z)).method_26204());
/*     */                     selectedBlocks.add(((class_2680)states.method_12321(15, y, z)).method_26204());
/*     */                   } else {
/*     */                     for (int x = 0; x < 16; x++) {
/*     */                       if ((v & 1 << x) != 0) {
/*     */                         selectedBlocks.add(((class_2680)states.method_12321(x, y, z)).method_26204());
/*     */                       }
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             }); }
/*     */       else
/* 437 */       { class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 438 */         buffer.forEach((x, y, z) -> {
/*     */               class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               selectedBlocks.add(blockState.method_26204());
/*     */             }); }
/*     */     
/*     */     } 
/* 444 */     if (selectedBlocks.isEmpty()) {
/* 445 */       return null;
/*     */     }
/* 447 */     Set<class_2248> selectedBlocksCopy = selectedBlocks;
/* 448 */     return block -> selectedBlocksCopy.contains(block.getVanillaState().method_26204());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\QuickReplaceWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */