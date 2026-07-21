/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.block_maps.LegacyBlocks;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SelectBlockWidget
/*     */ {
/*     */   private final boolean allowTags;
/*  24 */   private final int randomId = ThreadLocalRandom.current().nextInt();
/*     */   private boolean justOpened = false;
/*  26 */   private CustomBlockState resultState = null;
/*  27 */   private BlockList.MinecraftOrCustomTagSet resultTag = null;
/*     */   
/*  29 */   private Predicate<CustomBlockState> filter = null;
/*     */   
/*  31 */   private List<BlockList.Entry> searchedBlocks = null;
/*     */   
/*     */   private boolean showingTags = false;
/*     */   
/*  35 */   public Runnable extraRender = null;
/*     */   
/*     */   public SelectBlockWidget(boolean allowTags) {
/*  38 */     this.allowTags = allowTags;
/*     */   }
/*     */   
/*     */   public void open() {
/*  42 */     open(0);
/*     */   }
/*     */   
/*     */   public void open(int id) {
/*  46 */     ImGui.openPopup("###SelectBlockModal" + this.randomId + id);
/*  47 */     this.resultState = null;
/*  48 */     this.resultTag = null;
/*  49 */     this.justOpened = true;
/*  50 */     this.showingTags = false;
/*     */   }
/*     */   
/*     */   public void render(String label, BlockList blockList) {
/*  54 */     render(label, blockList, 0);
/*     */   }
/*     */   
/*     */   public void render(String label, BlockList blockList, int id) {
/*  58 */     boolean justOpened = this.justOpened;
/*  59 */     this.justOpened = false;
/*  60 */     if (justOpened) {
/*  61 */       blockList.search("", this.filter);
/*  62 */       this.searchedBlocks = blockList.getBlocks();
/*     */     } 
/*     */     
/*  65 */     if (ImGuiHelper.beginPopupModalCloseable(label + "###SelectBlockModal" + label + this.randomId, 320)) {
/*  66 */       ImString searchInput = new ImString(blockList.getLastSearchRaw(), 64);
/*  67 */       if (justOpened) ImGui.setKeyboardFocusHere(); 
/*  68 */       if (ImGui.inputText(AxiomI18n.get("axiom.widget.search_block"), searchInput)) {
/*  69 */         String search = ImGuiHelper.getString(searchInput);
/*  70 */         blockList.search(search, this.filter);
/*  71 */         this.searchedBlocks = blockList.getBlocks();
/*     */         
/*  73 */         String[] split = search.split(":");
/*  74 */         if (split.length >= 1) {
/*     */           try {
/*  76 */             int blockId = Integer.parseInt(split[0]);
/*  77 */             int blockData = 0;
/*  78 */             if (split.length >= 2) {
/*  79 */               blockData = Integer.parseInt(split[1]);
/*     */             }
/*     */             
/*  82 */             if (blockId <= 255 && blockData <= 15) {
/*  83 */               class_2680 blockState = LegacyBlocks.getLegacyBlocks()[blockId * 16 + blockData];
/*  84 */               if (blockState != null) {
/*  85 */                 this.searchedBlocks = new ArrayList<>(this.searchedBlocks);
/*  86 */                 this.searchedBlocks.add(0, BlockList.createEntry(blockState));
/*     */               } 
/*     */             } 
/*  89 */           } catch (NumberFormatException numberFormatException) {}
/*     */         }
/*     */       } 
/*     */       
/*  93 */       boolean effectiveShowingTags = false;
/*     */       
/*  95 */       if (this.allowTags) {
/*  96 */         ImGui.sameLine();
/*     */         
/*  98 */         boolean showTagsBecauseOfPrefix = blockList.getLastSearchRaw().startsWith("#");
/*  99 */         effectiveShowingTags = (this.showingTags || showTagsBecauseOfPrefix);
/*     */         
/* 101 */         boolean down = effectiveShowingTags;
/* 102 */         if (down) ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha()); 
/* 103 */         if (ImGui.button(AxiomI18n.get("axiom.widget.block_tags"))) {
/* 104 */           this.showingTags = !effectiveShowingTags;
/* 105 */           if (!this.showingTags && showTagsBecauseOfPrefix) {
/* 106 */             blockList.search(blockList.getLastSearchRaw().substring(1), this.filter);
/*     */           }
/*     */         } 
/* 109 */         if (down) ImGuiHelper.popStyleVar();
/*     */       
/*     */       } 
/* 112 */       if (effectiveShowingTags) {
/* 113 */         List<BlockList.TagEntry> tags = blockList.getTags();
/*     */         
/* 115 */         if (!justOpened && ImGui.isKeyPressed(257) && !tags.isEmpty()) {
/* 116 */           BlockList.MinecraftOrCustomTagSet clickedTag = ((BlockList.TagEntry)tags.get(0)).tag();
/* 117 */           ImGui.closeCurrentPopup();
/* 118 */           ImGui.endPopup();
/* 119 */           this.resultTag = clickedTag;
/*     */           return;
/*     */         } 
/* 122 */         BlockList.MinecraftOrCustomTagSet selectedTag = ImGuiHelper.tagScrollList(tags, 384, 256, justOpened);
/* 123 */         if (selectedTag != null) {
/* 124 */           ImGui.closeCurrentPopup();
/* 125 */           ImGui.endPopup();
/* 126 */           this.resultTag = selectedTag;
/*     */           
/*     */           return;
/*     */         } 
/*     */       } else {
/* 131 */         if (this.searchedBlocks == null) {
/* 132 */           this.searchedBlocks = blockList.getBlocks();
/*     */         }
/*     */         
/* 135 */         if (!justOpened && ImGui.isKeyPressed(257) && !this.searchedBlocks.isEmpty()) {
/* 136 */           CustomBlockState clickedBlock = ((BlockList.Entry)this.searchedBlocks.get(0)).state();
/* 137 */           ImGui.closeCurrentPopup();
/* 138 */           ImGui.endPopup();
/* 139 */           this.resultState = clickedBlock;
/*     */           return;
/*     */         } 
/* 142 */         CustomBlockState selectedBlock = ImGuiHelper.blockScrollList(this.searchedBlocks, (int)(384.0F * EditorUI.getUiScale()), 
/* 143 */             (int)(256.0F * EditorUI.getUiScale()), justOpened);
/* 144 */         if (selectedBlock != null) {
/* 145 */           ImGui.closeCurrentPopup();
/* 146 */           ImGui.endPopup();
/* 147 */           this.resultState = selectedBlock;
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 153 */       if (this.extraRender != null) {
/* 154 */         this.extraRender.run();
/*     */       }
/*     */       
/* 157 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), ImGui.getContentRegionAvailX(), 0.0F)) ImGui.closeCurrentPopup(); 
/* 158 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setFilter(Predicate<CustomBlockState> filter) {
/* 163 */     this.filter = filter;
/*     */   }
/*     */   
/*     */   public CustomBlockState getResultState() {
/* 167 */     CustomBlockState result = this.resultState;
/* 168 */     this.resultState = null;
/* 169 */     return result;
/*     */   }
/*     */   
/*     */   public BlockList.MinecraftOrCustomTagSet getResultTag() {
/* 173 */     BlockList.MinecraftOrCustomTagSet result = this.resultTag;
/* 174 */     this.resultTag = null;
/* 175 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\SelectBlockWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */