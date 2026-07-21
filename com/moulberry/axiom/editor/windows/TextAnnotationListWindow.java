/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.TextAnnotationData;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundTeleport;
/*     */ import com.moulberry.axiom.render.annotations.Annotation;
/*     */ import com.moulberry.axiom.render.annotations.Annotations;
/*     */ import com.moulberry.axiom.render.annotations.TextAnnotation;
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import imgui.type.ImString;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class TextAnnotationListWindow {
/*     */   private static final class TextAnnotationEntry extends Record {
/*     */     private final UUID uuid;
/*     */     private final TextAnnotation textAnnotation;
/*     */     private final int index;
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #42	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #42	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #42	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/TextAnnotationListWindow$TextAnnotationEntry;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     }
/*     */     
/*  42 */     private TextAnnotationEntry(UUID uuid, TextAnnotation textAnnotation, int index) { this.uuid = uuid; this.textAnnotation = textAnnotation; this.index = index; } public UUID uuid() { return this.uuid; } public TextAnnotation textAnnotation() { return this.textAnnotation; } public int index() { return this.index; }
/*  43 */      } private static List<TextAnnotationEntry> textAnnotations = null;
/*  44 */   private static final ImString searchString = ImGuiHelper.createResizableString(32);
/*  45 */   private static String lastSearch = null;
/*     */   
/*     */   public static void invalidateTextAnnotations() {
/*  48 */     textAnnotations = null;
/*     */   }
/*     */   
/*     */   private static List<TextAnnotationEntry> getTextAnnotations() {
/*  52 */     String search = ImGuiHelper.getString(searchString).toLowerCase(Locale.ROOT);
/*     */     
/*  54 */     if (textAnnotations == null || lastSearch == null || !Objects.equals(lastSearch, search)) {
/*  55 */       if (textAnnotations == null) {
/*  56 */         textAnnotations = new ArrayList<>();
/*     */       } else {
/*  58 */         textAnnotations.clear();
/*     */       } 
/*  60 */       lastSearch = search;
/*     */       
/*  62 */       if (!search.isEmpty()) {
/*  63 */         List<TextAnnotationEntry> textAnnotationContains = new ArrayList<>();
/*     */         
/*  65 */         int index = 0;
/*  66 */         for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.allAnnotations()) {
/*  67 */           TextAnnotation textAnnotation = (TextAnnotation)entry.getValue(); if (textAnnotation instanceof TextAnnotation) { TextAnnotation textAnnotation1 = textAnnotation;
/*  68 */             String text = ((TextAnnotationData)textAnnotation1.getData()).text();
/*  69 */             String textLower = text.toLowerCase(Locale.ROOT);
/*     */             
/*  71 */             if (textLower.startsWith(search)) {
/*  72 */               textAnnotations.add(new TextAnnotationEntry(entry.getKey(), textAnnotation1, index));
/*  73 */             } else if (textLower.contains(search)) {
/*  74 */               textAnnotationContains.add(new TextAnnotationEntry(entry.getKey(), textAnnotation1, index));
/*     */             } 
/*     */             
/*  77 */             index++; }
/*     */         
/*     */         } 
/*     */         
/*  81 */         textAnnotations.addAll(textAnnotationContains);
/*     */       } else {
/*  83 */         int index = 0;
/*  84 */         for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.allAnnotations()) {
/*  85 */           TextAnnotation textAnnotation = (TextAnnotation)entry.getValue(); if (textAnnotation instanceof TextAnnotation) { TextAnnotation textAnnotation1 = textAnnotation;
/*  86 */             textAnnotations.add(new TextAnnotationEntry(entry.getKey(), textAnnotation1, index));
/*  87 */             index++; }
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  93 */     return textAnnotations;
/*     */   }
/*     */   
/*     */   public static void render() {
/*  97 */     if (!EditorWindowType.TEXT_ANNOTATIONS.isOpen())
/*     */       return; 
/*  99 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 100 */     if (class_638 == null)
/*     */       return; 
/* 102 */     class_1297 entity = class_310.method_1551().method_1560();
/* 103 */     if (entity == null)
/*     */       return; 
/* 105 */     if (EditorWindowType.TEXT_ANNOTATIONS.begin("###TextAnnotationList", true)) {
/* 106 */       ImGui.inputText("Search", searchString);
/*     */       
/* 108 */       if (ImGui.beginChild("##TextAnnotations", 0.0F, 0.0F, true)) {
/* 109 */         final List<TextAnnotationEntry> textAnnotations = getTextAnnotations();
/*     */         
/* 111 */         if (textAnnotations.isEmpty()) {
/* 112 */           ImGui.text("No text annotations found :(");
/*     */         } else {
/* 114 */           ImGuiListClipper.forEach(textAnnotations.size(), new ImListClipperCallback()
/*     */               {
/*     */                 public void accept(int index) {
/* 117 */                   TextAnnotationListWindow.TextAnnotationEntry entry = textAnnotations.get(index);
/* 118 */                   TextAnnotation textAnnotation = entry.textAnnotation();
/*     */                   
/* 120 */                   ImGui.pushID(entry.index);
/*     */                   
/* 122 */                   ImGuiHelper.separatorWithText("#" + entry.index + 1);
/*     */                   
/* 124 */                   TextAnnotationData textAnnotationData = (TextAnnotationData)textAnnotation.getData();
/*     */                   
/* 126 */                   Vector3f position = textAnnotationData.position();
/*     */                   
/* 128 */                   ImString textInput = new ImString(textAnnotationData.text());
/* 129 */                   textInput.inputData.isResizable = true;
/* 130 */                   ImGui.inputTextMultiline("##Text", textInput, -1.0F, 100.0F, 0);
/* 131 */                   if (ImGui.isItemDeactivatedAfterEdit()) {
/* 132 */                     String newText = ImGuiHelper.getString(textInput);
/*     */                     
/* 134 */                     if (!newText.isBlank() && !newText.equals(textAnnotationData.text())) {
/* 135 */                       TextAnnotationData newData = textAnnotationData.withText(newText);
/* 136 */                       Annotations.pushUpdateAnnotation(entry.uuid(), (AnnotationData)textAnnotationData, (AnnotationData)newData);
/*     */                     } 
/*     */                   } 
/*     */                   
/* 140 */                   StringBuilder teleport = new StringBuilder();
/* 141 */                   teleport.append("Teleport (");
/* 142 */                   teleport.append((int)Math.floor(position.x()));
/* 143 */                   teleport.append(", ");
/* 144 */                   teleport.append((int)Math.floor(position.y()));
/* 145 */                   teleport.append(", ");
/* 146 */                   teleport.append((int)Math.floor(position.z()));
/* 147 */                   teleport.append(")");
/*     */                   
/* 149 */                   if (ImGui.smallButton(teleport.toString())) {
/* 150 */                     class_746 player = (class_310.method_1551()).field_1724;
/* 151 */                     (new AxiomServerboundTeleport(player.method_37908().method_27983(), position.x, position.y, position.z, player.method_36454(), player.method_36455())).send();
/*     */                   } 
/* 153 */                   ImGui.sameLine();
/* 154 */                   if (ImGui.smallButton("Remove")) {
/* 155 */                     Annotations.push(AnnotationHistoryElement.makeDeleteAnnotation(entry.uuid(), (AnnotationData)textAnnotationData));
/*     */                   }
/*     */                   
/* 158 */                   ImGui.popID();
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } 
/* 163 */       ImGui.endChild();
/*     */     } 
/* 165 */     EditorWindowType.TEXT_ANNOTATIONS.end();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\TextAnnotationListWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */