/*     */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*     */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class MaskWidgetWithChildren
/*     */   extends MaskWidget
/*     */ {
/*  24 */   protected final List<MaskWidget> children = new ArrayList<>();
/*     */   private final int maxChildren;
/*  26 */   private final Set<MaskWidget> removeQueue = new HashSet<>();
/*     */   private final String name;
/*     */   private boolean iterating = false;
/*     */   private boolean hovered = false;
/*     */   private boolean clicked = false;
/*     */   
/*     */   public MaskWidgetWithChildren(String name, int maxChildren) {
/*  33 */     this.name = name;
/*  34 */     this.maxChildren = maxChildren;
/*     */   }
/*     */   
/*     */   public List<MaskWidget> getChildren() {
/*  38 */     return this.children;
/*     */   }
/*     */   
/*     */   public void addChild(int index, MaskWidget child) {
/*  42 */     if (index < 0) index = this.children.size() + index + 1;
/*     */     
/*  44 */     MaskWidgetWithChildren oldParent = child.parent();
/*  45 */     if (oldParent == this) {
/*  46 */       int currentIndex = this.children.indexOf(child);
/*  47 */       this.children.remove(currentIndex);
/*  48 */       if (index > currentIndex) index--; 
/*  49 */     } else if (oldParent != null) {
/*  50 */       oldParent.children.remove(child);
/*     */     } 
/*     */     
/*  53 */     child.parent(this);
/*  54 */     this.children.add(index, child);
/*     */     
/*  56 */     ToolMaskWindow.markDirty(this);
/*     */   }
/*     */   
/*     */   public void removeChild(MaskWidget widget) {
/*  60 */     if (!this.iterating) {
/*  61 */       this.children.remove(widget);
/*  62 */       widget.parent(null);
/*  63 */       ToolMaskWindow.markDirty(this);
/*     */     } else {
/*  65 */       this.removeQueue.add(widget);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderExtra() {}
/*     */ 
/*     */   
/*     */   protected void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/*  74 */     boolean newHovered = false;
/*  75 */     boolean newClicked = false;
/*     */     
/*  77 */     if (this.clicked) { ImGuiHelper.pushStyleColor(21, ImGui.getColorU32(23)); }
/*  78 */     else if (this.hovered) { ImGuiHelper.pushStyleColor(21, ImGui.getColorU32(22)); }
/*  79 */      ImGui.button(this.name, 80.0F, 0.0F);
/*  80 */     newHovered |= ImGui.isItemHovered();
/*  81 */     newClicked |= ImGui.isItemActive();
/*  82 */     if (this.clicked || this.hovered) ImGuiHelper.popStyleColor();
/*     */     
/*  84 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/*  85 */       ToolMaskWindow.setDragDroppingWidget(this);
/*  86 */       ImGui.endDragDropSource();
/*  87 */       allowDragDropSource = false;
/*     */     } 
/*     */     
/*  90 */     renderExtra();
/*     */     
/*  92 */     ImVec2 startPos = ImGui.getCursorScreenPos();
/*     */     
/*  94 */     int addIndex = -1;
/*  95 */     MaskWidget addWidget = null;
/*     */     
/*  97 */     ImGui.indent();
/*  98 */     int index = 0;
/*  99 */     float startDragDropY = startPos.y - 10.0F;
/* 100 */     this.iterating = true;
/* 101 */     for (MaskWidget child : this.children) {
/* 102 */       ImVec2 pos = ImGui.getCursorScreenPos();
/*     */       
/* 104 */       index++;
/* 105 */       child.render(allowDragDropSource, allowDragDropTarget);
/*     */       
/* 107 */       if (allowDragDropTarget.value) {
/* 108 */         ImVec2 afterPos = ImGui.getCursorScreenPos();
/*     */         
/* 110 */         float endDragDropY = (pos.y + afterPos.y - ImGui.getStyle().getItemSpacingY()) / 2.0F;
/* 111 */         ImGui.setCursorScreenPos(pos.x, startDragDropY);
/* 112 */         ImGui.dummy(ImGui.getContentRegionAvailX(), endDragDropY - startDragDropY);
/*     */         
/* 114 */         if (this.maxChildren <= 0 || this.children.size() < this.maxChildren) {
/* 115 */           CustomBlockState dragDropped = ImGuiHelper.blockStateDragDropTarget(() -> {
/*     */                 allowDragDropTarget.value = false;
/*     */                 
/*     */                 ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/*     */               });
/* 120 */           if (dragDropped != null) {
/* 121 */             allowDragDropTarget.value = false;
/* 122 */             addIndex = index - 1;
/* 123 */             addWidget = new BlockMaskWidget(dragDropped.getCustomBlock());
/*     */           } 
/*     */           
/* 126 */           if (allowDragDropTarget.value && ImGui.beginDragDropTarget()) {
/* 127 */             EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/*     */             
/* 129 */             if (droppedPalette != null) {
/* 130 */               allowDragDropTarget.value = false;
/* 131 */               ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + 
/* 132 */                   ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/*     */               
/* 134 */               if (ImGui.isMouseReleased(0)) {
/* 135 */                 List<CustomBlock> customBlocks = new ArrayList<>();
/* 136 */                 for (CustomBlockStateOrTombstone block : droppedPalette.getBlocks()) {
/* 137 */                   if (block instanceof CustomBlockState) { CustomBlockState customBlockState = (CustomBlockState)block;
/* 138 */                     customBlocks.add(customBlockState.getCustomBlock()); }
/*     */                 
/*     */                 } 
/*     */                 
/* 142 */                 if (!customBlocks.isEmpty()) {
/* 143 */                   if (customBlocks.size() == 1) {
/* 144 */                     addIndex = index - 1;
/* 145 */                     addWidget = new BlockMaskWidget(customBlocks.get(0));
/*     */                   } else {
/* 147 */                     MaskWidgetWithChildren orMask = new OrMaskWidget();
/* 148 */                     for (CustomBlock customBlock : customBlocks) {
/* 149 */                       orMask.addChild(-1, new BlockMaskWidget(customBlock));
/*     */                     }
/*     */                     
/* 152 */                     addIndex = index - 1;
/* 153 */                     addWidget = orMask;
/*     */                   } 
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/* 159 */             ImGui.endDragDropTarget();
/*     */           } 
/*     */         } 
/*     */         
/* 163 */         if (allowDragDropTarget.value && ImGui.beginDragDropTarget()) {
/* 164 */           MaskWidget widget = (MaskWidget)ImGui.acceptDragDropPayload("MaskWidget", 3072);
/* 165 */           if (widget != null && widget.isDragging() && (
/* 166 */             this.maxChildren <= 0 || widget.parent() == this || this.children.size() < this.maxChildren)) {
/* 167 */             allowDragDropTarget.value = false;
/* 168 */             ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + 
/* 169 */                 ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/* 170 */             if (ImGui.isMouseReleased(0)) {
/* 171 */               addIndex = index - 1;
/* 172 */               addWidget = widget;
/* 173 */               widget.setDragging(false);
/*     */             } 
/*     */           } 
/*     */           
/* 177 */           ImGui.endDragDropTarget();
/*     */         } 
/* 179 */         startDragDropY = endDragDropY;
/*     */         
/* 181 */         ImGui.setCursorScreenPos(afterPos.x, afterPos.y);
/*     */       } 
/*     */     } 
/* 184 */     this.iterating = false;
/*     */     
/* 186 */     if (allowDragDropTarget.value) {
/* 187 */       ImVec2 pos = ImGui.getCursorScreenPos();
/* 188 */       ImGui.setCursorScreenPos(pos.x, startDragDropY);
/* 189 */       ImGui.dummy(ImGui.getContentRegionAvailX(), pos.y + 10.0F - startDragDropY);
/*     */       
/* 191 */       if (this.maxChildren <= 0 || this.children.size() < this.maxChildren) {
/* 192 */         CustomBlockState dragDropped = ImGuiHelper.blockStateDragDropTarget(() -> {
/*     */               allowDragDropTarget.value = false;
/*     */               
/*     */               ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/*     */             });
/* 197 */         if (dragDropped != null) {
/* 198 */           allowDragDropTarget.value = false;
/* 199 */           addIndex = -1;
/* 200 */           addWidget = new BlockMaskWidget(dragDropped.getCustomBlock());
/*     */         } 
/*     */         
/* 203 */         if (allowDragDropTarget.value && ImGui.beginDragDropTarget()) {
/* 204 */           EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/*     */           
/* 206 */           if (droppedPalette != null) {
/* 207 */             allowDragDropTarget.value = false;
/* 208 */             ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + 
/* 209 */                 ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/*     */             
/* 211 */             if (ImGui.isMouseReleased(0)) {
/* 212 */               List<CustomBlock> customBlocks = new ArrayList<>();
/* 213 */               for (CustomBlockStateOrTombstone block : droppedPalette.getBlocks()) {
/* 214 */                 if (block instanceof CustomBlockState) { CustomBlockState customBlockState = (CustomBlockState)block;
/* 215 */                   customBlocks.add(customBlockState.getCustomBlock()); }
/*     */               
/*     */               } 
/*     */               
/* 219 */               if (!customBlocks.isEmpty()) {
/* 220 */                 if (customBlocks.size() == 1) {
/* 221 */                   addIndex = -1;
/* 222 */                   addWidget = new BlockMaskWidget(customBlocks.get(0));
/*     */                 } else {
/* 224 */                   MaskWidgetWithChildren orMask = new OrMaskWidget();
/* 225 */                   for (CustomBlock customBlock : customBlocks) {
/* 226 */                     orMask.addChild(-1, new BlockMaskWidget(customBlock));
/*     */                   }
/*     */                   
/* 229 */                   addIndex = -1;
/* 230 */                   addWidget = orMask;
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 236 */           ImGui.endDragDropTarget();
/*     */         } 
/*     */       } 
/*     */       
/* 240 */       if (allowDragDropTarget.value && ImGui.beginDragDropTarget()) {
/* 241 */         MaskWidget widget = (MaskWidget)ImGui.acceptDragDropPayload("MaskWidget", 3072);
/* 242 */         if (widget != null && widget.isDragging() && (
/* 243 */           this.maxChildren <= 0 || widget.parent() == this || this.children.size() < this.maxChildren)) {
/* 244 */           allowDragDropTarget.value = false;
/* 245 */           ImGui.getWindowDrawList().addRect(pos.x, pos.y - 2.0F, pos.x + 
/* 246 */               ImGui.getContentRegionAvailX(), pos.y - 1.0F, ImGui.getColorU32(50));
/* 247 */           if (ImGui.isMouseReleased(0)) {
/* 248 */             addIndex = -1;
/* 249 */             addWidget = widget;
/* 250 */             widget.setDragging(false);
/*     */           } 
/*     */         } 
/*     */         
/* 254 */         ImGui.endDragDropTarget();
/*     */       } 
/* 256 */       ImGui.setCursorScreenPos(pos.x, pos.y);
/*     */     } 
/*     */     
/* 259 */     if (addWidget != null) {
/* 260 */       addChild(addIndex, addWidget);
/*     */     }
/* 262 */     this.removeQueue.forEach(widget -> {
/*     */           this.children.remove(widget);
/*     */           widget.parent(null);
/*     */           ToolMaskWindow.markDirty(this);
/*     */         });
/* 267 */     this.removeQueue.clear();
/*     */     
/* 269 */     ImGui.unindent();
/*     */     
/* 271 */     ImVec2 endPos = ImGui.getCursorScreenPos();
/* 272 */     float itemSpacingY = ImGui.getStyle().getItemSpacingY();
/* 273 */     ImGui.setCursorScreenPos(startPos.x, startPos.y - itemSpacingY);
/*     */     
/* 275 */     if (this.clicked) { ImGuiHelper.pushStyleColor(21, ImGui.getColorU32(23)); }
/* 276 */     else if (this.hovered) { ImGuiHelper.pushStyleColor(21, ImGui.getColorU32(22)); }
/* 277 */      ImGui.button("##EmptyButton", ImGui.getStyle().getIndentSpacing() - itemSpacingY, endPos.y - startPos.y + itemSpacingY);
/* 278 */     newHovered |= ImGui.isItemHovered();
/* 279 */     newClicked |= ImGui.isItemActive();
/*     */     
/* 281 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 282 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 283 */       ImGui.endDragDropSource();
/* 284 */       allowDragDropSource = false;
/*     */     } 
/*     */     
/* 287 */     ImGui.setCursorScreenPos(endPos.x, endPos.y);
/* 288 */     ImGui.button("##EmptyButton", 80.0F, 0.0F);
/* 289 */     newHovered |= ImGui.isItemHovered();
/* 290 */     newClicked |= ImGui.isItemActive();
/* 291 */     if (this.clicked || this.hovered) ImGuiHelper.popStyleColor();
/*     */     
/* 293 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 294 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 295 */       ImGui.endDragDropSource();
/* 296 */       allowDragDropSource = false;
/*     */     } 
/*     */     
/* 299 */     this.hovered = newHovered;
/* 300 */     this.clicked = newClicked;
/*     */     
/* 302 */     if (this.hovered) ImGui.setMouseCursor(7); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\MaskWidgetWithChildren.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */