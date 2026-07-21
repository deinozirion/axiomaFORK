/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImString;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TagListWidget
/*     */ {
/*  20 */   private final List<String> tags = new ArrayList<>();
/*  21 */   private final ImString tagSearchField = new ImString(20);
/*  22 */   private String lastSearch = "";
/*  23 */   private String exactSearchMatch = null;
/*     */   
/*     */   private List<String> allTags;
/*     */   private List<String> searchedTags;
/*  27 */   private static final Splitter SPLITTER = Splitter.on(",").omitEmptyStrings().trimResults();
/*     */   
/*     */   public TagListWidget() {
/*  30 */     this.searchedTags = this.allTags = SPLITTER.splitToList(Axiom.configuration.blueprint.defaultTags);
/*     */   }
/*     */   
/*     */   public List<String> tags() {
/*  34 */     return this.tags;
/*     */   }
/*     */   
/*     */   public void render(int width) {
/*  38 */     ImGui.getWindowDrawList().addText(ImGui.getCursorScreenPosX() + width + ImGui.getStyle().getItemInnerSpacingX(), 
/*  39 */         ImGui.getCursorScreenPosY() + ImGui.getStyle().getFramePaddingY(), -1, AxiomI18n.get("axiom.widget.blueprint_tags"));
/*     */     
/*  41 */     List<String> tags = new ArrayList<>(this.tags);
/*  42 */     tags.add("+");
/*     */     
/*  44 */     boolean openTagPicker = false;
/*     */     
/*  46 */     int selected = ImGuiHelper.elementList(AxiomI18n.get("axiom.widget.blueprint_tags"), tags, width, 1, 3, true, null);
/*  47 */     if (selected == tags.size() - 1) {
/*  48 */       openTagPicker = true;
/*  49 */     } else if (selected >= 0) {
/*  50 */       this.tags.remove(selected);
/*     */     } 
/*     */     
/*  53 */     if (openTagPicker) {
/*  54 */       ImGui.openPopup("###TagPicker");
/*  55 */       this.tagSearchField.clear();
/*  56 */       search("");
/*     */     } 
/*     */     
/*  59 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/*  60 */     ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  61 */     if (ImGuiHelper.beginPopupModalCloseable(AxiomI18n.get("axiom.widget.add_blueprint_tag") + "###TagPicker", 64)) {
/*  62 */       if (openTagPicker) ImGui.setKeyboardFocusHere(); 
/*  63 */       if (ImGui.inputText("##TagSearch", this.tagSearchField, 8)) {
/*  64 */         search(ImGuiHelper.getString(this.tagSearchField));
/*     */       }
/*     */       
/*  67 */       String tagSearch = ImGuiHelper.getString(this.tagSearchField);
/*  68 */       ImGui.sameLine();
/*  69 */       boolean empty = tagSearch.isEmpty();
/*  70 */       if (empty) ImGui.beginDisabled(); 
/*  71 */       if (!empty && this.exactSearchMatch != null) {
/*  72 */         boolean useTag = ImGui.button(AxiomI18n.get("axiom.widget.use_blueprint_tag"));
/*  73 */         if (EditorUI.getIO().getNavInputs(2) != 0.0F) {
/*  74 */           useTag = true;
/*     */         }
/*  76 */         if (useTag) {
/*  77 */           if (!this.tags.contains(this.exactSearchMatch)) this.tags.add(this.exactSearchMatch); 
/*  78 */           ImGui.closeCurrentPopup();
/*     */         } 
/*  80 */       } else if (ImGui.button(AxiomI18n.get("axiom.widget.create_blueprint_tag"))) {
/*  81 */         String newTag = tagSearch.toLowerCase(Locale.ROOT).trim();
/*  82 */         String allTags = Axiom.configuration.blueprint.defaultTags;
/*  83 */         if (allTags.isEmpty()) {
/*  84 */           allTags = newTag;
/*     */         } else {
/*  86 */           allTags = allTags + "," + allTags;
/*     */         } 
/*  88 */         Axiom.configuration.blueprint.defaultTags = allTags;
/*     */         
/*  90 */         this.tagSearchField.clear();
/*  91 */         updateAllTags();
/*  92 */         search("");
/*     */         
/*  94 */         if (!this.tags.contains(newTag)) this.tags.add(newTag); 
/*  95 */         ImGui.closeCurrentPopup();
/*     */       } 
/*     */       
/*  98 */       if (empty) ImGui.endDisabled();
/*     */       
/* 100 */       selected = ImGuiHelper.elementList("TagList", this.searchedTags, 0.0F, 8, 8, false, index -> {
/*     */             if (ImGui.isItemClicked(1)) {
/*     */               ImGui.openPopup("##TagListButtonPopup" + index);
/*     */             }
/*     */             
/*     */             if (ImGuiHelper.beginPopup("##TagListButtonPopup" + index)) {
/*     */               if (ImGui.menuItem(AxiomI18n.get("axiom.widget.remove_blueprint_tag"))) {
/*     */                 String toRemove = this.searchedTags.get(index);
/*     */                 
/*     */                 StringBuilder allTags = new StringBuilder();
/*     */                 
/*     */                 boolean first = true;
/*     */                 
/*     */                 for (String tag : this.allTags) {
/*     */                   if (!tag.equals(toRemove)) {
/*     */                     if (first) {
/*     */                       first = false;
/*     */                     } else {
/*     */                       allTags.append(",");
/*     */                     } 
/*     */                     allTags.append(tag);
/*     */                   } 
/*     */                 } 
/*     */                 Axiom.configuration.blueprint.defaultTags = allTags.toString();
/*     */                 updateAllTags();
/*     */                 this.lastSearch = "";
/*     */                 search(this.lastSearch);
/*     */                 ImGui.closeCurrentPopup();
/*     */               } 
/*     */               ImGui.endPopup();
/*     */             } 
/*     */           });
/* 132 */       if (selected >= 0) {
/* 133 */         String tag = this.searchedTags.get(selected);
/* 134 */         if (!this.tags.contains(tag)) this.tags.add(tag); 
/* 135 */         ImGui.closeCurrentPopup();
/*     */       } 
/*     */       
/* 138 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateAllTags() {
/* 143 */     boolean searchedTagsToo = (this.searchedTags == this.allTags);
/* 144 */     this.allTags = List.of((Object[])Axiom.configuration.blueprint.defaultTags.split(","));
/* 145 */     if (searchedTagsToo) {
/* 146 */       this.searchedTags = this.allTags;
/*     */     }
/*     */   }
/*     */   
/*     */   public void search(String search) {
/* 151 */     search = search.toLowerCase(Locale.ROOT);
/* 152 */     if (search.equals(this.lastSearch))
/*     */       return; 
/* 154 */     this.exactSearchMatch = null;
/*     */     
/* 156 */     if (search.isBlank()) {
/* 157 */       this.searchedTags = this.allTags;
/* 158 */     } else if (this.searchedTags == this.allTags || !search.startsWith(this.lastSearch)) {
/* 159 */       this.searchedTags = new ArrayList<>();
/*     */       
/* 161 */       for (String tag : Axiom.configuration.blueprint.defaultTags.split(",")) {
/* 162 */         if (tag.contains(search)) {
/* 163 */           this.searchedTags.add(tag);
/* 164 */           if (tag.length() == search.length()) {
/* 165 */             this.exactSearchMatch = tag;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/* 170 */       String searchF = search;
/* 171 */       this.searchedTags.removeIf(str -> {
/*     */             if (!str.contains(searchF)) {
/*     */               return true;
/*     */             }
/*     */             if (str.length() == searchF.length())
/*     */               this.exactSearchMatch = str; 
/*     */             return false;
/*     */           });
/*     */     } 
/* 180 */     this.lastSearch = search;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\TagListWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */