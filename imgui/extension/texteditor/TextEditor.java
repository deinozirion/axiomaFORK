/*     */ package imgui.extension.texteditor;
/*     */ 
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class TextEditor
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*     */   public TextEditor() {}
/*     */   
/*     */   public TextEditor(long ptr) {
/*  18 */     super(ptr);
/*     */   }
/*     */ 
/*     */   
/*     */   protected long create() {
/*  23 */     return nCreate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLanguageDefinition(TextEditorLanguageDefinition definition) {
/*  31 */     nSetLanguageDefinition(definition.ptr);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPalette(int[] palette) {
/*  54 */     nSetPalette(palette, palette.length);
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
/*     */   public void setErrorMarkers(Map<Integer, String> errorMarkers) {
/*  68 */     int[] keys = errorMarkers.keySet().stream().mapToInt(i -> i.intValue()).toArray();
/*  69 */     String[] values = (String[])errorMarkers.values().toArray((Object[])new String[0]);
/*     */     
/*  71 */     nSetErrorMarkers(keys, keys.length, values, values.length);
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
/*     */   public void setBreakpoints(int[] breakpoints) {
/*  89 */     nSetBreakpoints(breakpoints, breakpoints.length);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextLines(String[] lines) {
/* 115 */     nSetTextLines(lines, lines.length);
/*     */   }
/*     */   
/*     */   private native long nCreate();
/*     */   
/*     */   public native void nSetLanguageDefinition(long paramLong);
/*     */   
/*     */   public native int[] getPalette();
/*     */   
/*     */   public native void nSetPalette(int[] paramArrayOfint, int paramInt);
/*     */   
/*     */   private native void nSetErrorMarkers(int[] paramArrayOfint, int paramInt1, String[] paramArrayOfString, int paramInt2);
/*     */   
/*     */   private native void nSetBreakpoints(int[] paramArrayOfint, int paramInt);
/*     */   
/*     */   public native void render(String paramString);
/*     */   
/*     */   public native void setText(String paramString);
/*     */   
/*     */   public native String getText();
/*     */   
/*     */   private native void nSetTextLines(String[] paramArrayOfString, int paramInt);
/*     */   
/*     */   public native String[] getTextLines();
/*     */   
/*     */   public native String getSelectedText();
/*     */   
/*     */   public native String getCurrentLineText();
/*     */   
/*     */   public native int getTotalLines();
/*     */   
/*     */   public native boolean isOverwrite();
/*     */   
/*     */   public native void setReadOnly(boolean paramBoolean);
/*     */   
/*     */   public native boolean isReadOnly();
/*     */   
/*     */   public native boolean isTextChanged();
/*     */   
/*     */   public native boolean isCursorPositionChanged();
/*     */   
/*     */   public native boolean isColorizerEnabled();
/*     */   
/*     */   public native void setColorizerEnable(boolean paramBoolean);
/*     */   
/*     */   public native int getCursorPositionLine();
/*     */   
/*     */   public native int getCursorPositionColumn();
/*     */   
/*     */   public native void setCursorPosition(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void setHandleMouseInputs(boolean paramBoolean);
/*     */   
/*     */   public native boolean isHandleMouseInputsEnabled();
/*     */   
/*     */   public native void setHandleKeyboardInputs(boolean paramBoolean);
/*     */   
/*     */   public native boolean isHandleKeyboardInputsEnabled();
/*     */   
/*     */   public native void setImGuiChildIgnored(boolean paramBoolean);
/*     */   
/*     */   public native boolean isImGuiChildIgnored();
/*     */   
/*     */   public native void setShowWhitespaces(boolean paramBoolean);
/*     */   
/*     */   public native boolean isShowingWhitespaces();
/*     */   
/*     */   public native void setTabSize(int paramInt);
/*     */   
/*     */   public native int getTabSize();
/*     */   
/*     */   public native void insertText(String paramString);
/*     */   
/*     */   public native void moveUp(int paramInt, boolean paramBoolean);
/*     */   
/*     */   public native void moveDown(int paramInt, boolean paramBoolean);
/*     */   
/*     */   public native void moveLeft(int paramInt, boolean paramBoolean1, boolean paramBoolean2);
/*     */   
/*     */   public native void moveRight(int paramInt, boolean paramBoolean1, boolean paramBoolean2);
/*     */   
/*     */   public native void moveTop(boolean paramBoolean);
/*     */   
/*     */   public native void moveBottom(boolean paramBoolean);
/*     */   
/*     */   public native void moveHome(boolean paramBoolean);
/*     */   
/*     */   public native void moveEnd(boolean paramBoolean);
/*     */   
/*     */   public native void setSelectionStart(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void setSelectionEnd(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void setSelection(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   public native void selectWordUnderCursor();
/*     */   
/*     */   public native void selectAll();
/*     */   
/*     */   public native boolean hasSelection();
/*     */   
/*     */   public native void copy();
/*     */   
/*     */   public native void cut();
/*     */   
/*     */   public native void paste();
/*     */   
/*     */   public native void delete();
/*     */   
/*     */   public native boolean canUndo();
/*     */   
/*     */   public native boolean canRedo();
/*     */   
/*     */   public native void undo(int paramInt);
/*     */   
/*     */   public native void redo(int paramInt);
/*     */   
/*     */   public native int[] getDarkPalette();
/*     */   
/*     */   public native int[] getLightPalette();
/*     */   
/*     */   public native int[] getRetroBluePalette();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\texteditor\TextEditor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */