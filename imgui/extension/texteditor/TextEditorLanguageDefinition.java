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
/*     */ public final class TextEditorLanguageDefinition
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*     */   public TextEditorLanguageDefinition() {}
/*     */   
/*     */   public TextEditorLanguageDefinition(long ptr) {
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKeywords(String[] keywords) {
/*  35 */     nSetKeywords(keywords, keywords.length);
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
/*     */   public void setIdentifiers(Map<String, String> identifiers) {
/*  52 */     String[] keys = (String[])identifiers.keySet().toArray((Object[])new String[0]);
/*  53 */     String[] decl = (String[])identifiers.values().toArray((Object[])new String[0]);
/*     */     
/*  55 */     nSetIdentifiers(keys, keys.length, decl, decl.length);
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
/*     */   public void setPreprocIdentifiers(Map<String, String> identifiers) {
/*  78 */     String[] keys = (String[])identifiers.keySet().toArray((Object[])new String[0]);
/*  79 */     String[] decl = (String[])identifiers.values().toArray((Object[])new String[0]);
/*     */     
/*  81 */     nSetPreprocIdentifiers(keys, keys.length, decl, decl.length);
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
/*     */   public void setTokenRegexStrings(Map<String, Integer> tokenRegexStrings) {
/* 124 */     String[] keys = (String[])tokenRegexStrings.keySet().toArray((Object[])new String[0]);
/* 125 */     int[] paletteIndexes = tokenRegexStrings.values().stream().mapToInt(i -> i.intValue()).toArray();
/*     */     
/* 127 */     nSetTokenRegexStrings(keys, keys.length, paletteIndexes, paletteIndexes.length);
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
/*     */   public static TextEditorLanguageDefinition cPlusPlus() {
/* 151 */     return new TextEditorLanguageDefinition(nCPlusPlus());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition hlsl() {
/* 155 */     return new TextEditorLanguageDefinition(nHLSL());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition glsl() {
/* 159 */     return new TextEditorLanguageDefinition(nGLSL());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition c() {
/* 163 */     return new TextEditorLanguageDefinition(nC());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition sql() {
/* 167 */     return new TextEditorLanguageDefinition(nSQL());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition angelScript() {
/* 171 */     return new TextEditorLanguageDefinition(nAngelScript());
/*     */   }
/*     */   
/*     */   public static TextEditorLanguageDefinition lua() {
/* 175 */     return new TextEditorLanguageDefinition(nLua());
/*     */   }
/*     */   
/*     */   private native long nCreate();
/*     */   
/*     */   public native void setName(String paramString);
/*     */   
/*     */   private native void nSetKeywords(String[] paramArrayOfString, int paramInt);
/*     */   
/*     */   private native void nSetIdentifiers(String[] paramArrayOfString1, int paramInt1, String[] paramArrayOfString2, int paramInt2);
/*     */   
/*     */   private native void nSetPreprocIdentifiers(String[] paramArrayOfString1, int paramInt1, String[] paramArrayOfString2, int paramInt2);
/*     */   
/*     */   public native void setCommentStart(String paramString);
/*     */   
/*     */   public native void setCommentEnd(String paramString);
/*     */   
/*     */   public native void setSingleLineComment(String paramString);
/*     */   
/*     */   public native void setPreprocChar(char paramChar);
/*     */   
/*     */   public native void setAutoIdentation(boolean paramBoolean);
/*     */   
/*     */   private native void nSetTokenRegexStrings(String[] paramArrayOfString, int paramInt1, int[] paramArrayOfint, int paramInt2);
/*     */   
/*     */   private native void setCaseSensitive(boolean paramBoolean);
/*     */   
/*     */   private static native long nCPlusPlus();
/*     */   
/*     */   private static native long nHLSL();
/*     */   
/*     */   private static native long nGLSL();
/*     */   
/*     */   private static native long nC();
/*     */   
/*     */   private static native long nSQL();
/*     */   
/*     */   private static native long nAngelScript();
/*     */   
/*     */   private static native long nLua();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\texteditor\TextEditorLanguageDefinition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */