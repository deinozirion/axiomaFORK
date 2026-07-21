/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.TextAnnotationData;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundTeleport;
/*     */ import com.moulberry.axiom.render.annotations.Annotations;
/*     */ import com.moulberry.axiom.render.annotations.TextAnnotation;
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import imgui.type.ImString;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Vector3f;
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
/*     */ class null
/*     */   extends ImListClipperCallback
/*     */ {
/*     */   public void accept(int index) {
/* 117 */     TextAnnotationListWindow.TextAnnotationEntry entry = textAnnotations.get(index);
/* 118 */     TextAnnotation textAnnotation = entry.textAnnotation();
/*     */     
/* 120 */     ImGui.pushID(entry.index);
/*     */     
/* 122 */     ImGuiHelper.separatorWithText("#" + entry.index + 1);
/*     */     
/* 124 */     TextAnnotationData textAnnotationData = (TextAnnotationData)textAnnotation.getData();
/*     */     
/* 126 */     Vector3f position = textAnnotationData.position();
/*     */     
/* 128 */     ImString textInput = new ImString(textAnnotationData.text());
/* 129 */     textInput.inputData.isResizable = true;
/* 130 */     ImGui.inputTextMultiline("##Text", textInput, -1.0F, 100.0F, 0);
/* 131 */     if (ImGui.isItemDeactivatedAfterEdit()) {
/* 132 */       String newText = ImGuiHelper.getString(textInput);
/*     */       
/* 134 */       if (!newText.isBlank() && !newText.equals(textAnnotationData.text())) {
/* 135 */         TextAnnotationData newData = textAnnotationData.withText(newText);
/* 136 */         Annotations.pushUpdateAnnotation(entry.uuid(), (AnnotationData)textAnnotationData, (AnnotationData)newData);
/*     */       } 
/*     */     } 
/*     */     
/* 140 */     StringBuilder teleport = new StringBuilder();
/* 141 */     teleport.append("Teleport (");
/* 142 */     teleport.append((int)Math.floor(position.x()));
/* 143 */     teleport.append(", ");
/* 144 */     teleport.append((int)Math.floor(position.y()));
/* 145 */     teleport.append(", ");
/* 146 */     teleport.append((int)Math.floor(position.z()));
/* 147 */     teleport.append(")");
/*     */     
/* 149 */     if (ImGui.smallButton(teleport.toString())) {
/* 150 */       class_746 player = (class_310.method_1551()).field_1724;
/* 151 */       (new AxiomServerboundTeleport(player.method_37908().method_27983(), position.x, position.y, position.z, player.method_36454(), player.method_36455())).send();
/*     */     } 
/* 153 */     ImGui.sameLine();
/* 154 */     if (ImGui.smallButton("Remove")) {
/* 155 */       Annotations.push(AnnotationHistoryElement.makeDeleteAnnotation(entry.uuid(), (AnnotationData)textAnnotationData));
/*     */     }
/*     */     
/* 158 */     ImGui.popID();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\TextAnnotationListWindow$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */