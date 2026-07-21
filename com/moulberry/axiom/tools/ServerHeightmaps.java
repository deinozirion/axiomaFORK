/*     */ package com.moulberry.axiom.tools;
/*     */ 
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiListClipper;
/*     */ import imgui.ImVec2;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import imgui.type.ImString;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.minecraft.class_1011;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerHeightmaps
/*     */ {
/*  23 */   private static String lastSearch = "";
/*  24 */   private static final ImString search = ImGuiHelper.createResizableString(32);
/*  25 */   private static final List<NamedImage> allHeightmaps = new ArrayList<>();
/*  26 */   private static List<NamedImage> filteredHeightmaps = new ArrayList<>(); private static boolean addedNewHeightmap = false; private static final int ICON_SIZE = 100;
/*     */   private static final class NamedImage extends Record { private final String name; private final BufferedImage bufferedImage; private final AutoCleaningDynamicTexture texture;
/*     */     
/*  29 */     private NamedImage(String name, BufferedImage bufferedImage, AutoCleaningDynamicTexture texture) { this.name = name; this.bufferedImage = bufferedImage; this.texture = texture; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #29	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  29 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #29	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #29	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;
/*  29 */       //   0	8	1	o	Ljava/lang/Object; } public BufferedImage bufferedImage() { return this.bufferedImage; } public AutoCleaningDynamicTexture texture() { return this.texture; }
/*     */      public NamedImage(String name, BufferedImage bufferedImage) {
/*  31 */       this(name, bufferedImage, createFromBufferedImage(bufferedImage));
/*     */     }
/*     */     
/*     */     private static AutoCleaningDynamicTexture createFromBufferedImage(BufferedImage bufferedImage) {
/*  35 */       int width = bufferedImage.getWidth();
/*  36 */       int height = bufferedImage.getHeight();
/*     */       
/*  38 */       class_1011 nativeImage = new class_1011(width, height, true);
/*     */       
/*  40 */       for (int x = 0; x < width; x++) {
/*  41 */         for (int y = 0; y < height; y++) {
/*  42 */           int argb = bufferedImage.getRGB(x, y);
/*  43 */           nativeImage.method_61941(x, y, argb);
/*     */         } 
/*     */       } 
/*     */       
/*  47 */       return new AutoCleaningDynamicTexture(nativeImage);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static void clear() {
/*  52 */     allHeightmaps.clear();
/*  53 */     filteredHeightmaps.clear();
/*  54 */     search.clear();
/*  55 */     lastSearch = "";
/*     */   }
/*     */   
/*     */   public static boolean hasHeightmaps() {
/*  59 */     return !allHeightmaps.isEmpty();
/*     */   }
/*     */   
/*     */   public static void add(String name, BufferedImage image) {
/*  63 */     name = name.trim();
/*  64 */     if (name.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/*  68 */     String lowerName = name.toLowerCase(Locale.ROOT);
/*     */     
/*  70 */     allHeightmaps.removeIf(namedImage -> namedImage.name.toLowerCase(Locale.ROOT).equals(lowerName));
/*  71 */     allHeightmaps.add(new NamedImage(name, image));
/*     */     
/*  73 */     addedNewHeightmap = true;
/*     */   }
/*     */   
/*     */   public static void openHeightmapModal() {
/*  77 */     ImGui.openPopup("Server Heightmaps##ChooseServerHeightmap");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BufferedImage showHeightmapModalIfOpen() {
/*  84 */     final AtomicReference<BufferedImage> result = new AtomicReference<>();
/*     */     
/*  86 */     ImGui.setNextWindowSizeConstraints(510.0F, 350.0F, 5000.0F, 3000.0F);
/*  87 */     if (ImGuiHelper.beginPopupModalCloseable("Server Heightmaps##ChooseServerHeightmap")) {
/*  88 */       ImGui.inputText("Search", search);
/*     */       
/*  90 */       String newSearch = ImGuiHelper.getString(search).toLowerCase(Locale.ROOT);
/*  91 */       if (newSearch.isBlank()) {
/*  92 */         lastSearch = newSearch;
/*  93 */         filteredHeightmaps = allHeightmaps;
/*  94 */       } else if (!newSearch.equals(lastSearch) || addedNewHeightmap) {
/*  95 */         lastSearch = newSearch;
/*     */         
/*  97 */         filteredHeightmaps = new ArrayList<>();
/*  98 */         List<NamedImage> contains = new ArrayList<>();
/*  99 */         for (NamedImage namedImage : allHeightmaps) {
/* 100 */           String lowerName = namedImage.name.toLowerCase(Locale.ROOT);
/* 101 */           if (lowerName.startsWith(newSearch)) {
/* 102 */             filteredHeightmaps.add(namedImage); continue;
/* 103 */           }  if (lowerName.contains(newSearch)) {
/* 104 */             contains.add(namedImage);
/*     */           }
/*     */         } 
/* 107 */         filteredHeightmaps.addAll(contains);
/*     */       } 
/* 109 */       addedNewHeightmap = false;
/*     */       
/* 111 */       if (ImGui.beginChild("Browser")) {
/* 112 */         final int countPerRow = Math.max(1, (int)Math.floor(((ImGui.getContentRegionAvailX() + ImGui.getStyle().getItemSpacingX() + 2.0F) / (100.0F + ImGui.getStyle().getItemSpacingX()))));
/* 113 */         float itemHeightWithSpacing = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F + ImGui.getStyle().getItemSpacingY();
/* 114 */         int vcount = (int)Math.ceil((filteredHeightmaps.size() / countPerRow));
/*     */         
/* 116 */         ImGuiListClipper.forEach(vcount, (int)itemHeightWithSpacing, new ImListClipperCallback()
/*     */             {
/*     */               public void accept(int index) {
/* 119 */                 int from = index * countPerRow;
/* 120 */                 int to = Math.min(from + countPerRow, ServerHeightmaps.filteredHeightmaps.size());
/*     */                 
/* 122 */                 for (int i = from; i < to; i++) {
/* 123 */                   ServerHeightmaps.NamedImage namedImage = ServerHeightmaps.filteredHeightmaps.get(i);
/*     */                   
/* 125 */                   ImGui.pushID(i);
/* 126 */                   if (ServerHeightmaps.renderItem(namedImage, (i == to - 1))) {
/* 127 */                     result.set(namedImage.bufferedImage);
/*     */                   }
/* 129 */                   ImGui.popID();
/*     */                   
/* 131 */                   if (i < to - 1) {
/* 132 */                     ImGui.sameLine();
/*     */                   }
/*     */                 } 
/*     */               }
/*     */             });
/*     */       } 
/* 138 */       ImGui.endChild();
/*     */       
/* 140 */       if (result.get() != null) {
/* 141 */         ImGui.closeCurrentPopup();
/*     */       }
/*     */       
/* 144 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */     
/* 147 */     return result.get();
/*     */   }
/*     */   
/*     */   private static boolean renderItem(NamedImage namedImage, boolean last) {
/* 151 */     String textToRender = namedImage.name.trim();
/* 152 */     if (textToRender.isBlank()) {
/* 153 */       textToRender = "Unnamed Heightmap";
/*     */     }
/* 155 */     ImVec2 textSize = new ImVec2();
/* 156 */     ImGui.calcTextSize(textSize, textToRender, 100.0F);
/* 157 */     float childHeight = 100.0F + ImGui.getTextLineHeightWithSpacing() * 2.0F + 7.0F;
/*     */     
/* 159 */     boolean opened = false;
/*     */     
/* 161 */     if (ImGui.beginChild("", 100.0F, childHeight, false, 59)) {
/* 162 */       ImGuiHelper.pushStyleVar(11, 0.0F, 0.0F);
/*     */       
/* 164 */       opened = ImGui.imageButton(namedImage.texture.method_4624(), 96.0F, 96.0F, 0.0F, 0.0F, 1.0F, 1.0F, 2);
/*     */       
/* 166 */       ImVec2 cursorPos = ImGui.getCursorPos();
/* 167 */       ImGui.setCursorPos(cursorPos.x + (100.0F - textSize.x) / 2.0F, cursorPos.y);
/* 168 */       ImGui.pushTextWrapPos(100.0F);
/* 169 */       ImGui.text(textToRender);
/* 170 */       ImGui.popTextWrapPos();
/*     */       
/* 172 */       if (textSize.y > ImGui.getTextLineHeight() + ImGui.getTextLineHeightWithSpacing() && ImGui.isItemHovered()) {
/* 173 */         ImGui.beginTooltip();
/* 174 */         ImGui.pushTextWrapPos(ImGui.getFontSize() * 20.0F);
/* 175 */         ImGui.textUnformatted(textToRender);
/* 176 */         ImGui.popTextWrapPos();
/* 177 */         ImGui.endTooltip();
/*     */       } 
/*     */       
/* 180 */       ImGuiHelper.popStyleVar();
/*     */     } 
/* 182 */     ImGui.endChild();
/*     */     
/* 184 */     return opened;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ServerHeightmaps.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */