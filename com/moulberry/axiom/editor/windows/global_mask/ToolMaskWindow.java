/*     */ package com.moulberry.axiom.editor.windows.global_mask;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*     */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.BlockMaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.MaskWidget;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.MaskWidgetWithChildren;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.OrMaskWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.CmdStringConverter;
/*     */ import com.moulberry.axiom.mask.LuaHelper;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.extension.texteditor.TextEditorLanguageDefinition;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.class_2487;
/*     */ import org.luaj.vm2.LuaError;
/*     */ 
/*     */ public class ToolMaskWindow {
/*     */   private static final class FloatingWidget extends Record {
/*     */     private final float x;
/*     */     
/*  35 */     private FloatingWidget(float x, float y, MaskWidget widget) { this.x = x; this.y = y; this.widget = widget; } private final float y; private final MaskWidget widget; public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #35	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;
/*  35 */       //   0	8	1	o	Ljava/lang/Object; } public float x() { return this.x; } public float y() { return this.y; } public MaskWidget widget() { return this.widget; }
/*     */      }
/*  37 */   private static final ImString stringMask = ImGuiHelper.createResizableString(256);
/*  38 */   private static CmdStringConverter.CmdStringParseException lastParseException = null;
/*     */   
/*  40 */   private static MaskWidget widget = null;
/*  41 */   private static final List<FloatingWidget> floatingWidgets = new ArrayList<>();
/*  42 */   private static final Set<MaskWidget> removeFloating = new HashSet<>();
/*  43 */   private static MaskWidget dragDroppingWidget = null;
/*     */   private static boolean visualCodeDirty = false;
/*  45 */   private static int switchMaskTab = 0;
/*     */   
/*     */   private static boolean maskChangedForPresetWidget = false;
/*  48 */   private static final PresetWidget presetWidgetMask = new PresetWidget(ToolMaskWindow::loadSettings, ToolMaskWindow::writeSettings, "tool_masks");
/*     */   
/*     */   private static boolean scriptChangedForPresetWidget = false;
/*     */   
/*  52 */   private static final PresetWidget presetWidgetScript = new PresetWidget(ToolMaskWindow::loadSettingsScript, ToolMaskWindow::writeSettingsScript, "tool_masks_lua");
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
/*     */   public static void render() {
/*     */     // Byte code:
/*     */     //   0: getstatic com/moulberry/axiom/editor/EditorWindowType.TOOL_MASKS : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   3: invokevirtual isOpen : ()Z
/*     */     //   6: ifne -> 10
/*     */     //   9: return
/*     */     //   10: bipush #12
/*     */     //   12: fconst_0
/*     */     //   13: invokestatic pushStyleVar : (IF)V
/*     */     //   16: ldc 510.0
/*     */     //   18: ldc 350.0
/*     */     //   20: ldc 5000.0
/*     */     //   22: ldc 3000.0
/*     */     //   24: invokestatic setNextWindowSizeConstraints : (FFFF)V
/*     */     //   27: getstatic com/moulberry/axiom/editor/EditorWindowType.TOOL_MASKS : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   30: ldc '###ToolMasks'
/*     */     //   32: iconst_0
/*     */     //   33: invokevirtual begin : (Ljava/lang/String;Z)Z
/*     */     //   36: ifeq -> 733
/*     */     //   39: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   42: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   45: getfield showToolMaskOpenWarning : Z
/*     */     //   48: ifeq -> 90
/*     */     //   51: ldc -11184641
/*     */     //   53: ldc 'Warning: '
/*     */     //   55: invokestatic textColored : (ILjava/lang/String;)V
/*     */     //   58: invokestatic sameLine : ()V
/*     */     //   61: ldc 'Masks only apply to tools while this window is open, docked or minimised. Closing this window will result in the mask deactivating'
/*     */     //   63: invokestatic textWrapped : (Ljava/lang/String;)V
/*     */     //   66: ldc 'axiom.editorui.warning_confirmation'
/*     */     //   68: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   71: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   74: ifeq -> 87
/*     */     //   77: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   80: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   83: iconst_0
/*     */     //   84: putfield showToolMaskOpenWarning : Z
/*     */     //   87: invokestatic separator : ()V
/*     */     //   90: ldc '##TabBar'
/*     */     //   92: invokestatic beginTabBar : (Ljava/lang/String;)Z
/*     */     //   95: ifeq -> 733
/*     */     //   98: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   101: istore_0
/*     */     //   102: iconst_0
/*     */     //   103: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   106: ldc 'Mask'
/*     */     //   108: iload_0
/*     */     //   109: iconst_1
/*     */     //   110: if_icmpne -> 117
/*     */     //   113: iconst_2
/*     */     //   114: goto -> 118
/*     */     //   117: iconst_0
/*     */     //   118: invokestatic beginTabItem : (Ljava/lang/String;I)Z
/*     */     //   121: ifeq -> 155
/*     */     //   124: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.presetWidgetMask : Lcom/moulberry/axiom/editor/widgets/PresetWidget;
/*     */     //   127: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.maskChangedForPresetWidget : Z
/*     */     //   130: invokevirtual displayImgui : (Z)V
/*     */     //   133: iconst_0
/*     */     //   134: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.maskChangedForPresetWidget : Z
/*     */     //   137: invokestatic sameLine : ()V
/*     */     //   140: ldc 'Presets'
/*     */     //   142: invokestatic text : (Ljava/lang/String;)V
/*     */     //   145: iconst_0
/*     */     //   146: putstatic com/moulberry/axiom/mask/MaskManager.useLuaScript : Z
/*     */     //   149: invokestatic renderMaskSection : ()V
/*     */     //   152: invokestatic endTabItem : ()V
/*     */     //   155: ldc 'Scripting'
/*     */     //   157: iload_0
/*     */     //   158: iconst_2
/*     */     //   159: if_icmpne -> 166
/*     */     //   162: iconst_2
/*     */     //   163: goto -> 167
/*     */     //   166: iconst_0
/*     */     //   167: invokestatic beginTabItem : (Ljava/lang/String;I)Z
/*     */     //   170: ifeq -> 204
/*     */     //   173: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.presetWidgetScript : Lcom/moulberry/axiom/editor/widgets/PresetWidget;
/*     */     //   176: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.scriptChangedForPresetWidget : Z
/*     */     //   179: invokevirtual displayImgui : (Z)V
/*     */     //   182: iconst_0
/*     */     //   183: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.scriptChangedForPresetWidget : Z
/*     */     //   186: invokestatic sameLine : ()V
/*     */     //   189: ldc 'Presets'
/*     */     //   191: invokestatic text : (Ljava/lang/String;)V
/*     */     //   194: iconst_1
/*     */     //   195: putstatic com/moulberry/axiom/mask/MaskManager.useLuaScript : Z
/*     */     //   198: invokestatic renderScriptingSection : ()V
/*     */     //   201: invokestatic endTabItem : ()V
/*     */     //   204: ldc 'Examples'
/*     */     //   206: invokestatic beginTabItem : (Ljava/lang/String;)Z
/*     */     //   209: ifeq -> 730
/*     */     //   212: ldc 'Mask'
/*     */     //   214: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   217: ldc 'Single block##SingleBlockMask'
/*     */     //   219: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   222: ifeq -> 241
/*     */     //   225: ldc 'block = stone'
/*     */     //   227: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   230: astore_1
/*     */     //   231: aload_1
/*     */     //   232: iconst_1
/*     */     //   233: iconst_1
/*     */     //   234: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   237: iconst_1
/*     */     //   238: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   241: ldc 'Multiple blocks'
/*     */     //   243: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   246: ifeq -> 265
/*     */     //   249: ldc 'block = [stone,granite]'
/*     */     //   251: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   254: astore_1
/*     */     //   255: aload_1
/*     */     //   256: iconst_1
/*     */     //   257: iconst_1
/*     */     //   258: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   261: iconst_1
/*     */     //   262: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   265: ldc 'Grass surface'
/*     */     //   267: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   270: ifeq -> 289
/*     */     //   273: ldc 'sky & block = air & below = grass_block & angle >= 70'
/*     */     //   275: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   278: astore_1
/*     */     //   279: aload_1
/*     */     //   280: iconst_1
/*     */     //   281: iconst_1
/*     */     //   282: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   285: iconst_1
/*     */     //   286: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   289: ldc 'Lower edge'
/*     */     //   291: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   294: ifeq -> 313
/*     */     //   297: ldc 'offset(0,1,0){ adjacent = #axiom:solid & block = air }'
/*     */     //   299: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   302: astore_1
/*     */     //   303: aload_1
/*     */     //   304: iconst_1
/*     */     //   305: iconst_1
/*     */     //   306: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   309: iconst_1
/*     */     //   310: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   313: ldc 'Upper edge'
/*     */     //   315: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   318: ifeq -> 337
/*     */     //   321: ldc 'adjacent = air & above = air'
/*     */     //   323: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   326: astore_1
/*     */     //   327: aload_1
/*     */     //   328: iconst_1
/*     */     //   329: iconst_1
/*     */     //   330: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   333: iconst_1
/*     */     //   334: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   337: ldc 'Shoreline'
/*     */     //   339: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   342: ifeq -> 361
/*     */     //   345: ldc 'near(4) = water & above = air'
/*     */     //   347: invokestatic fromCmdString : (Ljava/lang/String;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   350: astore_1
/*     */     //   351: aload_1
/*     */     //   352: iconst_1
/*     */     //   353: iconst_1
/*     */     //   354: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   357: iconst_1
/*     */     //   358: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   361: ldc 'Scripting'
/*     */     //   363: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   366: ldc 'Single block##SingleBlockScript'
/*     */     //   368: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   371: ifeq -> 397
/*     */     //   374: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.LUA_EDITOR : Limgui/extension/texteditor/TextEditor;
/*     */     //   377: iconst_1
/*     */     //   378: anewarray java/lang/String
/*     */     //   381: dup
/*     */     //   382: iconst_0
/*     */     //   383: ldc 'return getBlock(x, y, z) == blocks.stone'
/*     */     //   385: aastore
/*     */     //   386: invokevirtual setTextLines : ([Ljava/lang/String;)V
/*     */     //   389: iconst_1
/*     */     //   390: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.luaDirty : Z
/*     */     //   393: iconst_2
/*     */     //   394: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   397: ldc 'Top 3-4 blocks'
/*     */     //   399: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   402: ifeq -> 460
/*     */     //   405: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.LUA_EDITOR : Limgui/extension/texteditor/TextEditor;
/*     */     //   408: bipush #7
/*     */     //   410: anewarray java/lang/String
/*     */     //   413: dup
/*     */     //   414: iconst_0
/*     */     //   415: ldc 'local depth = getHighestBlockYAt(x, z) - y'
/*     */     //   417: aastore
/*     */     //   418: dup
/*     */     //   419: iconst_1
/*     */     //   420: ldc ''
/*     */     //   422: aastore
/*     */     //   423: dup
/*     */     //   424: iconst_2
/*     */     //   425: ldc 'if depth == 3 then'
/*     */     //   427: aastore
/*     */     //   428: dup
/*     */     //   429: iconst_3
/*     */     //   430: ldc '    return math.random() < 0.25'
/*     */     //   432: aastore
/*     */     //   433: dup
/*     */     //   434: iconst_4
/*     */     //   435: ldc 'end'
/*     */     //   437: aastore
/*     */     //   438: dup
/*     */     //   439: iconst_5
/*     */     //   440: ldc ''
/*     */     //   442: aastore
/*     */     //   443: dup
/*     */     //   444: bipush #6
/*     */     //   446: ldc 'return depth >= 0 and depth < 3'
/*     */     //   448: aastore
/*     */     //   449: invokevirtual setTextLines : ([Ljava/lang/String;)V
/*     */     //   452: iconst_1
/*     */     //   453: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.luaDirty : Z
/*     */     //   456: iconst_2
/*     */     //   457: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   460: ldc 'Simplex noise'
/*     */     //   462: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   465: ifeq -> 510
/*     */     //   468: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.LUA_EDITOR : Limgui/extension/texteditor/TextEditor;
/*     */     //   471: iconst_4
/*     */     //   472: anewarray java/lang/String
/*     */     //   475: dup
/*     */     //   476: iconst_0
/*     */     //   477: ldc_w 'local scale = 8'
/*     */     //   480: aastore
/*     */     //   481: dup
/*     */     //   482: iconst_1
/*     */     //   483: ldc_w 'local threshold = 0.5'
/*     */     //   486: aastore
/*     */     //   487: dup
/*     */     //   488: iconst_2
/*     */     //   489: ldc_w 'local noise = getSimplexNoise(x/scale, y/scale, z/scale)'
/*     */     //   492: aastore
/*     */     //   493: dup
/*     */     //   494: iconst_3
/*     */     //   495: ldc_w 'return noise < threshold'
/*     */     //   498: aastore
/*     */     //   499: invokevirtual setTextLines : ([Ljava/lang/String;)V
/*     */     //   502: iconst_1
/*     */     //   503: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.luaDirty : Z
/*     */     //   506: iconst_2
/*     */     //   507: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   510: ldc_w 'Voronoi edges noise'
/*     */     //   513: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   516: ifeq -> 555
/*     */     //   519: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.LUA_EDITOR : Limgui/extension/texteditor/TextEditor;
/*     */     //   522: iconst_3
/*     */     //   523: anewarray java/lang/String
/*     */     //   526: dup
/*     */     //   527: iconst_0
/*     */     //   528: ldc_w 'local scale = 8'
/*     */     //   531: aastore
/*     */     //   532: dup
/*     */     //   533: iconst_1
/*     */     //   534: ldc_w 'local noise = getVoronoiEdgeNoise(x/scale, y/scale, z/scale)'
/*     */     //   537: aastore
/*     */     //   538: dup
/*     */     //   539: iconst_2
/*     */     //   540: ldc_w 'return noise < 0.5/scale'
/*     */     //   543: aastore
/*     */     //   544: invokevirtual setTextLines : ([Ljava/lang/String;)V
/*     */     //   547: iconst_1
/*     */     //   548: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.luaDirty : Z
/*     */     //   551: iconst_2
/*     */     //   552: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   555: ldc_w 'Invalid soil blocks'
/*     */     //   558: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   561: ifeq -> 727
/*     */     //   564: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.LUA_EDITOR : Limgui/extension/texteditor/TextEditor;
/*     */     //   567: bipush #22
/*     */     //   569: anewarray java/lang/String
/*     */     //   572: dup
/*     */     //   573: iconst_0
/*     */     //   574: ldc_w 'local soil = {'
/*     */     //   577: aastore
/*     */     //   578: dup
/*     */     //   579: iconst_1
/*     */     //   580: ldc_w '    [blocks.grass_block] = true,'
/*     */     //   583: aastore
/*     */     //   584: dup
/*     */     //   585: iconst_2
/*     */     //   586: ldc_w '    [blocks.dirt] = true'
/*     */     //   589: aastore
/*     */     //   590: dup
/*     */     //   591: iconst_3
/*     */     //   592: ldc_w '}'
/*     */     //   595: aastore
/*     */     //   596: dup
/*     */     //   597: iconst_4
/*     */     //   598: ldc ''
/*     */     //   600: aastore
/*     */     //   601: dup
/*     */     //   602: iconst_5
/*     */     //   603: ldc_w 'local block = getBlock(x, y, z)'
/*     */     //   606: aastore
/*     */     //   607: dup
/*     */     //   608: bipush #6
/*     */     //   610: ldc_w 'if not soil[block] then'
/*     */     //   613: aastore
/*     */     //   614: dup
/*     */     //   615: bipush #7
/*     */     //   617: ldc_w '    return false'
/*     */     //   620: aastore
/*     */     //   621: dup
/*     */     //   622: bipush #8
/*     */     //   624: ldc 'end'
/*     */     //   626: aastore
/*     */     //   627: dup
/*     */     //   628: bipush #9
/*     */     //   630: ldc ''
/*     */     //   632: aastore
/*     */     //   633: dup
/*     */     //   634: bipush #10
/*     */     //   636: ldc_w 'local i = y+1'
/*     */     //   639: aastore
/*     */     //   640: dup
/*     */     //   641: bipush #11
/*     */     //   643: ldc_w 'while true do'
/*     */     //   646: aastore
/*     */     //   647: dup
/*     */     //   648: bipush #12
/*     */     //   650: ldc_w '    local above = getBlock(x, i, z)'
/*     */     //   653: aastore
/*     */     //   654: dup
/*     */     //   655: bipush #13
/*     */     //   657: ldc_w '    if not isSolid(above) then'
/*     */     //   660: aastore
/*     */     //   661: dup
/*     */     //   662: bipush #14
/*     */     //   664: ldc_w '       return false'
/*     */     //   667: aastore
/*     */     //   668: dup
/*     */     //   669: bipush #15
/*     */     //   671: ldc_w '    end'
/*     */     //   674: aastore
/*     */     //   675: dup
/*     */     //   676: bipush #16
/*     */     //   678: ldc_w '    if soil[above] then'
/*     */     //   681: aastore
/*     */     //   682: dup
/*     */     //   683: bipush #17
/*     */     //   685: ldc_w '        i = i + 1'
/*     */     //   688: aastore
/*     */     //   689: dup
/*     */     //   690: bipush #18
/*     */     //   692: ldc_w '    else'
/*     */     //   695: aastore
/*     */     //   696: dup
/*     */     //   697: bipush #19
/*     */     //   699: ldc_w '        return true'
/*     */     //   702: aastore
/*     */     //   703: dup
/*     */     //   704: bipush #20
/*     */     //   706: ldc_w '    end'
/*     */     //   709: aastore
/*     */     //   710: dup
/*     */     //   711: bipush #21
/*     */     //   713: ldc 'end'
/*     */     //   715: aastore
/*     */     //   716: invokevirtual setTextLines : ([Ljava/lang/String;)V
/*     */     //   719: iconst_1
/*     */     //   720: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.luaDirty : Z
/*     */     //   723: iconst_2
/*     */     //   724: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.switchMaskTab : I
/*     */     //   727: invokestatic endTabItem : ()V
/*     */     //   730: invokestatic endTabBar : ()V
/*     */     //   733: getstatic com/moulberry/axiom/editor/EditorWindowType.TOOL_MASKS : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   736: invokevirtual end : ()V
/*     */     //   739: ldc_w 'MaskWidget'
/*     */     //   742: invokestatic getDragDropPayload : (Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   745: astore_1
/*     */     //   746: aload_1
/*     */     //   747: instanceof com/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget
/*     */     //   750: ifeq -> 792
/*     */     //   753: aload_1
/*     */     //   754: checkcast com/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget
/*     */     //   757: astore_0
/*     */     //   758: aload_0
/*     */     //   759: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.dragDroppingWidget : Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;
/*     */     //   762: if_acmpne -> 792
/*     */     //   765: bipush #16
/*     */     //   767: invokestatic beginDragDropSource : (I)Z
/*     */     //   770: ifeq -> 796
/*     */     //   773: aload_0
/*     */     //   774: iconst_0
/*     */     //   775: new com/moulberry/axiom/utils/BooleanWrapper
/*     */     //   778: dup
/*     */     //   779: iconst_0
/*     */     //   780: invokespecial <init> : (Z)V
/*     */     //   783: invokevirtual render : (ZLcom/moulberry/axiom/utils/BooleanWrapper;)V
/*     */     //   786: invokestatic endDragDropSource : ()V
/*     */     //   789: goto -> 796
/*     */     //   792: aconst_null
/*     */     //   793: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.dragDroppingWidget : Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;
/*     */     //   796: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.visualCodeDirty : Z
/*     */     //   799: ifeq -> 834
/*     */     //   802: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.widget : Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;
/*     */     //   805: ifnull -> 824
/*     */     //   808: getstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.widget : Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;
/*     */     //   811: invokestatic fromVisualCode : (Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;)Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   814: astore_0
/*     */     //   815: aload_0
/*     */     //   816: iconst_1
/*     */     //   817: iconst_0
/*     */     //   818: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   821: goto -> 830
/*     */     //   824: aconst_null
/*     */     //   825: iconst_1
/*     */     //   826: iconst_0
/*     */     //   827: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   830: iconst_0
/*     */     //   831: putstatic com/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow.visualCodeDirty : Z
/*     */     //   834: invokestatic popStyleVar : ()V
/*     */     //   837: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #56	-> 0
/*     */     //   #58	-> 10
/*     */     //   #60	-> 16
/*     */     //   #61	-> 27
/*     */     //   #62	-> 39
/*     */     //   #63	-> 51
/*     */     //   #64	-> 58
/*     */     //   #65	-> 61
/*     */     //   #66	-> 66
/*     */     //   #67	-> 77
/*     */     //   #70	-> 87
/*     */     //   #79	-> 90
/*     */     //   #80	-> 98
/*     */     //   #81	-> 102
/*     */     //   #82	-> 106
/*     */     //   #83	-> 124
/*     */     //   #84	-> 133
/*     */     //   #85	-> 137
/*     */     //   #86	-> 140
/*     */     //   #88	-> 145
/*     */     //   #89	-> 149
/*     */     //   #90	-> 152
/*     */     //   #92	-> 155
/*     */     //   #93	-> 173
/*     */     //   #94	-> 182
/*     */     //   #95	-> 186
/*     */     //   #96	-> 189
/*     */     //   #98	-> 194
/*     */     //   #99	-> 198
/*     */     //   #100	-> 201
/*     */     //   #103	-> 204
/*     */     //   #104	-> 212
/*     */     //   #105	-> 217
/*     */     //   #106	-> 225
/*     */     //   #107	-> 231
/*     */     //   #108	-> 237
/*     */     //   #110	-> 241
/*     */     //   #111	-> 249
/*     */     //   #112	-> 255
/*     */     //   #113	-> 261
/*     */     //   #115	-> 265
/*     */     //   #116	-> 273
/*     */     //   #117	-> 279
/*     */     //   #118	-> 285
/*     */     //   #120	-> 289
/*     */     //   #121	-> 297
/*     */     //   #122	-> 303
/*     */     //   #123	-> 309
/*     */     //   #125	-> 313
/*     */     //   #126	-> 321
/*     */     //   #127	-> 327
/*     */     //   #128	-> 333
/*     */     //   #130	-> 337
/*     */     //   #131	-> 345
/*     */     //   #132	-> 351
/*     */     //   #133	-> 357
/*     */     //   #135	-> 361
/*     */     //   #136	-> 366
/*     */     //   #137	-> 374
/*     */     //   #140	-> 389
/*     */     //   #141	-> 393
/*     */     //   #143	-> 397
/*     */     //   #144	-> 405
/*     */     //   #153	-> 452
/*     */     //   #154	-> 456
/*     */     //   #156	-> 460
/*     */     //   #157	-> 468
/*     */     //   #163	-> 502
/*     */     //   #164	-> 506
/*     */     //   #166	-> 510
/*     */     //   #167	-> 519
/*     */     //   #172	-> 547
/*     */     //   #173	-> 551
/*     */     //   #175	-> 555
/*     */     //   #176	-> 564
/*     */     //   #200	-> 719
/*     */     //   #201	-> 723
/*     */     //   #203	-> 727
/*     */     //   #205	-> 730
/*     */     //   #208	-> 733
/*     */     //   #210	-> 739
/*     */     //   #211	-> 765
/*     */     //   #212	-> 773
/*     */     //   #213	-> 786
/*     */     //   #216	-> 792
/*     */     //   #219	-> 796
/*     */     //   #220	-> 802
/*     */     //   #221	-> 808
/*     */     //   #222	-> 815
/*     */     //   #223	-> 821
/*     */     //   #224	-> 824
/*     */     //   #226	-> 830
/*     */     //   #229	-> 834
/*     */     //   #230	-> 837
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   231	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   255	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   279	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   303	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   327	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   351	10	1	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
/*     */     //   102	631	0	switchMaskTabTo	I
/*     */     //   758	34	0	maskWidget	Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/MaskWidget;
/*     */     //   815	6	0	maskElement	Lcom/moulberry/axiom/mask/MaskElement;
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
/*     */   private static void renderMaskSection() {
/* 233 */     String clearText = AxiomI18n.get("axiom.editorui.mainmenu.toolmasks.clear");
/* 234 */     float clearWidth = ImGuiHelper.calcTextWidth(clearText);
/*     */     
/* 236 */     ImGui.setNextItemWidth(-clearWidth - ImGui.getStyle().getFramePaddingX() * 2.0F - ImGui.getStyle().getItemSpacingX());
/*     */     
/* 238 */     if (ImGui.inputText("##StringMask", stringMask)) {
/* 239 */       String string = ImGuiHelper.getString(stringMask).trim();
/* 240 */       if (string.isEmpty()) {
/* 241 */         MaskManager.setConfiguredMask(null, false, true);
/*     */       } else {
/*     */         try {
/* 244 */           MaskElement maskElement = CmdStringConverter.fromCmdString(string);
/* 245 */           MaskManager.setConfiguredMask(maskElement, false, true);
/* 246 */           lastParseException = null;
/* 247 */         } catch (com.moulberry.axiom.mask.CmdStringConverter.CmdStringParseException e) {
/* 248 */           lastParseException = e;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 253 */     ImGui.sameLine();
/* 254 */     if (ImGui.button(clearText)) {
/* 255 */       MaskManager.setConfiguredMask(null, true, true);
/* 256 */       maskChangedForPresetWidget = false;
/* 257 */       presetWidgetMask.setDefault();
/*     */     } 
/*     */     
/* 260 */     if (lastParseException != null) {
/* 261 */       renderParseException();
/*     */     }
/*     */     
/* 264 */     ImGui.separator();
/*     */     
/* 266 */     BooleanWrapper allowDragDropTarget = new BooleanWrapper(true);
/*     */     
/* 268 */     if (ImGui.beginTable("##Table", 2, 33554944)) {
/* 269 */       ImGui.tableSetupColumn("##MaskColumn", 8);
/* 270 */       ImGui.tableSetupColumn("##ToolboxColumn", 16);
/*     */       
/* 272 */       ImVec2 startPos = ImGui.getCursorScreenPos();
/*     */       
/* 274 */       ImGui.tableNextColumn();
/* 275 */       if (ImGui.beginChild("##MaskChild", -1.0F, -2.0F)) {
/* 276 */         if (widget != null) {
/* 277 */           widget.render(true, allowDragDropTarget);
/*     */         }
/*     */         
/* 280 */         ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/* 281 */         for (FloatingWidget floatingWidget : floatingWidgets) {
/* 282 */           ImGui.setCursorPos(floatingWidget.x, floatingWidget.y);
/* 283 */           ImGui.beginGroup();
/* 284 */           floatingWidget.widget.render(true, allowDragDropTarget);
/* 285 */           ImGui.endGroup();
/*     */         } 
/* 287 */         ImGuiHelper.popStyleVar();
/*     */         
/* 289 */         floatingWidgets.removeIf(floatingWidget -> removeFloating.contains(floatingWidget.widget));
/* 290 */         removeFloating.clear();
/*     */       } 
/* 292 */       ImGui.endChild();
/*     */       
/* 294 */       ImVec2 mousePos = ImGui.getMousePos();
/*     */       
/* 296 */       CustomBlockState dragDropped = ImGuiHelper.blockStateDragDropTarget();
/* 297 */       if (dragDropped != null) {
/* 298 */         widget = (MaskWidget)new BlockMaskWidget(dragDropped.getCustomBlock());
/* 299 */         markDirty(widget);
/*     */       } 
/*     */       
/* 302 */       if (ImGui.beginDragDropTarget()) {
/* 303 */         EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class);
/*     */         
/* 305 */         List<CustomBlock> customBlocks = new ArrayList<>();
/* 306 */         if (droppedPalette != null) {
/* 307 */           for (CustomBlockStateOrTombstone block : droppedPalette.getBlocks()) {
/* 308 */             if (block instanceof CustomBlockState) { CustomBlockState customBlockState = (CustomBlockState)block;
/* 309 */               customBlocks.add(customBlockState.getCustomBlock()); }
/*     */           
/*     */           } 
/*     */         }
/*     */         
/* 314 */         if (!customBlocks.isEmpty()) {
/* 315 */           if (customBlocks.size() == 1) {
/* 316 */             widget = (MaskWidget)new BlockMaskWidget(customBlocks.get(0));
/* 317 */             markDirty(widget);
/*     */           } else {
/* 319 */             OrMaskWidget orMaskWidget = new OrMaskWidget();
/* 320 */             for (CustomBlock customBlock : customBlocks) {
/* 321 */               orMaskWidget.addChild(-1, (MaskWidget)new BlockMaskWidget(customBlock));
/*     */             }
/*     */             
/* 324 */             widget = (MaskWidget)orMaskWidget;
/* 325 */             markDirty(widget);
/*     */           } 
/*     */         }
/*     */         
/* 329 */         ImGui.endDragDropTarget();
/*     */       } 
/*     */       
/* 332 */       if (ImGui.beginDragDropTarget()) {
/* 333 */         MaskWidget maskWidget = (MaskWidget)ImGui.acceptDragDropPayload("MaskWidget", 3072);
/* 334 */         if (maskWidget != null && maskWidget.isDragging()) {
/* 335 */           boolean snap = (widget == null && mousePos.y < startPos.y + 100.0F);
/*     */           
/* 337 */           if (snap) {
/* 338 */             ImGui.getWindowDrawList().addRect(startPos.x, startPos.y + 2.0F, startPos.x + 
/* 339 */                 ImGui.getContentRegionAvailX(), startPos.y + 3.0F, ImGui.getColorU32(50));
/*     */           }
/* 341 */           if (ImGui.isMouseReleased(0)) {
/* 342 */             if (snap) {
/* 343 */               widget = maskWidget;
/* 344 */               markDirty(widget);
/*     */             } else {
/* 346 */               FloatingWidget floatingWidget = new FloatingWidget(mousePos.x - startPos.x, mousePos.y - startPos.y, maskWidget);
/*     */               
/* 348 */               floatingWidgets.add(floatingWidget);
/*     */             } 
/* 350 */             maskWidget.setDragging(false);
/*     */           } 
/*     */         } 
/* 353 */         ImGui.endDragDropTarget();
/*     */       } 
/*     */       
/* 356 */       ImGui.tableNextColumn();
/*     */       
/* 358 */       renderDefaultMaskWidgets();
/*     */       
/* 360 */       ImGui.endTable();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderDefaultMaskWidgets() {
/* 365 */     boolean canDragDrop = (ImGui.getDragDropPayload("MaskWidget") == null);
/*     */     
/* 367 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.tool_masks.logic"));
/* 368 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_or") + " (|)");
/* 369 */     ImGuiHelper.tooltip("If any input is true, then the output is true");
/* 370 */     if (ImGui.isItemHovered()) {
/* 371 */       ImGui.setMouseCursor(7);
/*     */     }
/* 373 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 374 */       setDragDroppingWidget((MaskWidget)new OrMaskWidget());
/* 375 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 378 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_and") + " (&)");
/* 379 */     ImGuiHelper.tooltip("All inputs must be true for the output to be true");
/* 380 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 381 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 382 */       setDragDroppingWidget((MaskWidget)new AndMaskWidget());
/* 383 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 386 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_not") + " (!)");
/* 387 */     ImGuiHelper.tooltip("Inverts the input; the input must be false for the output to be true");
/* 388 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 389 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 390 */       setDragDroppingWidget((MaskWidget)new NotMaskWidget());
/* 391 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 394 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_offset"));
/* 395 */     ImGuiHelper.tooltip("Offsets the target position, affecting all masks inside");
/* 396 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 397 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 398 */       setDragDroppingWidget((MaskWidget)new OffsetMaskWidget(0, 0, 0));
/* 399 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 402 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.tool_masks.masks"));
/* 403 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_block") + " =");
/* 404 */     ImGuiHelper.tooltip("Matches the block at the target position");
/* 405 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 406 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 407 */       setDragDroppingWidget((MaskWidget)new BlockMaskWidget());
/* 408 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 411 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_above") + " =");
/* 412 */     ImGuiHelper.tooltip("Matches the block above the target position");
/* 413 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 414 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 415 */       setDragDroppingWidget((MaskWidget)new BlockAboveMaskWidget());
/* 416 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 419 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_below") + " =");
/* 420 */     ImGuiHelper.tooltip("Matches the block below the target position");
/* 421 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 422 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 423 */       setDragDroppingWidget((MaskWidget)new BlockBelowMaskWidget());
/* 424 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 427 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_near") + " =");
/* 428 */     ImGuiHelper.tooltip("Checks if any block in a radius from the target position matches");
/* 429 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 430 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 431 */       setDragDroppingWidget((MaskWidget)new BlockNearMaskWidget());
/* 432 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 435 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_neighbor") + " =");
/* 436 */     ImGuiHelper.tooltip("Checks if any block touching the target position matches");
/* 437 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 438 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 439 */       setDragDroppingWidget((MaskWidget)new BlockNeighborMaskWidget());
/* 440 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 443 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_adjacent") + " =");
/* 444 */     ImGuiHelper.tooltip("Checks if any block horizontally touching the target position matches");
/* 445 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 446 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 447 */       setDragDroppingWidget((MaskWidget)new BlockAdjacentMaskWidget());
/* 448 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 451 */     ImGui.separator();
/*     */     
/* 453 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_biome") + " =");
/* 454 */     ImGuiHelper.tooltip("Matches the biome at the target position");
/* 455 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 456 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 457 */       setDragDroppingWidget((MaskWidget)new BiomeMaskWidget());
/* 458 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 461 */     ImGui.separator();
/*     */     
/* 463 */     ImGui.button("Y =");
/* 464 */     ImGuiHelper.tooltip("Compares a constant value to the target y position");
/* 465 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 466 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 467 */       setDragDroppingWidget((MaskWidget)new CoordMaskWidget());
/* 468 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 471 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_angle") + " =");
/* 472 */     ImGuiHelper.tooltip("Compares a constant value to the vertical angle of the surface");
/* 473 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 474 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 475 */       setDragDroppingWidget((MaskWidget)new AngleMaskWidget());
/* 476 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 479 */     ImGui.separator();
/*     */     
/* 481 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_inselection"));
/* 482 */     ImGuiHelper.tooltip("Checks if the target position is inside the selection");
/* 483 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 484 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 485 */       setDragDroppingWidget((MaskWidget)new InSelectionMaskWidget());
/* 486 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 489 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_can_see_sky"));
/* 490 */     ImGuiHelper.tooltip("Checks if the target position has direct access to the sky");
/* 491 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 492 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 493 */       setDragDroppingWidget((MaskWidget)new CanSeeSkyMaskWidget());
/* 494 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 497 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_surface"));
/* 498 */     ImGuiHelper.tooltip("Checks if the target position is on the surface");
/* 499 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 500 */     if (canDragDrop && ImGui.beginDragDropSource()) {
/* 501 */       setDragDroppingWidget((MaskWidget)new SurfaceMaskWidget());
/* 502 */       ImGui.endDragDropSource();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderParseException() {
/* 507 */     float framePaddingX = ImGui.getStyle().getFramePaddingX();
/*     */     
/* 509 */     String string = ImGuiHelper.getString(stringMask);
/* 510 */     if (string.isBlank())
/* 511 */       return;  if (ImGuiHelper.calcTextWidth(string) > ImGui.getContentRegionAvailX() - framePaddingX * 2.0F) {
/* 512 */       ImGui.textWrapped(lastParseException.message);
/*     */       
/*     */       return;
/*     */     } 
/* 516 */     int startIndex = lastParseException.start - 1;
/* 517 */     int endIndex = lastParseException.end - 1;
/*     */     
/* 519 */     boolean trimming = true;
/*     */     
/* 521 */     int i = 0; while (true) { if (i < string.length())
/* 522 */       { char c = string.charAt(i);
/* 523 */         if (trimming)
/* 524 */         { if (c <= ' ')
/* 525 */           { startIndex++;
/* 526 */             endIndex++; }
/*     */           else
/*     */           
/* 529 */           { trimming = false;
/*     */             
/* 531 */             if (endIndex <= i) break;  }  continue; }  } else { break; }  if (endIndex <= i) {
/*     */         break;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       i++; }
/*     */ 
/*     */ 
/*     */     
/* 541 */     if (startIndex < 0) startIndex = 0; 
/* 542 */     if (startIndex == endIndex) endIndex++; 
/* 543 */     if (endIndex > string.length()) endIndex = string.length(); 
/* 544 */     if (startIndex > 0 && startIndex == endIndex) startIndex--;
/*     */     
/* 546 */     String startString = string.substring(0, startIndex);
/* 547 */     String endString = string.substring(0, endIndex);
/*     */     
/* 549 */     float startWidth = ImGuiHelper.calcTextWidth(startString);
/* 550 */     float endWidth = ImGuiHelper.calcTextWidth(endString);
/*     */     
/* 552 */     StringBuilder current = new StringBuilder();
/* 553 */     float lastWidth = 0.0F;
/*     */     while (true) {
/* 555 */       current.append(' ');
/* 556 */       float width = ImGuiHelper.calcTextWidth(current.toString());
/* 557 */       if (width > startWidth) {
/* 558 */         float factor = (startWidth - lastWidth) / (width - lastWidth);
/* 559 */         if (factor < 0.75D) {
/* 560 */           current.setLength(current.length() - 1); break;
/*     */         } 
/* 562 */         lastWidth = width;
/*     */         
/*     */         break;
/*     */       } 
/* 566 */       lastWidth = width;
/*     */     } 
/*     */     while (true) {
/* 569 */       current.append('^');
/* 570 */       float width = ImGuiHelper.calcTextWidth(current.toString());
/* 571 */       if (width > endWidth) {
/* 572 */         float factor = (endWidth - lastWidth) / (width - lastWidth);
/* 573 */         if (factor < 0.25D && current.length() > 0) {
/* 574 */           current.setLength(current.length() - 1);
/*     */         }
/*     */         break;
/*     */       } 
/* 578 */       lastWidth = width;
/*     */     } 
/*     */     
/* 581 */     ImGui.setCursorPosX(ImGui.getCursorPosX() + framePaddingX);
/* 582 */     ImGui.text(current.toString());
/* 583 */     ImGui.textWrapped(lastParseException.message);
/*     */   }
/*     */   
/* 586 */   private static final TextEditor LUA_EDITOR = new TextEditor();
/*     */   static {
/* 588 */     TextEditorLanguageDefinition lang = TextEditorLanguageDefinition.lua();
/*     */     
/* 590 */     lang.setIdentifiers(Map.of("getBlock", "get the id of the block at position x, y, z", "getHighestBlockYAt", "get the y coordinate of the highest solid block at x, z", "getSimplexNoise", "sample simplex noise at position x, y, z", "getVoronoiEdgeNoise", "sample voronoi edge noise at position x, y, z", "isSolid", "get if the block argument is solid"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 598 */     LUA_EDITOR.setLanguageDefinition(lang);
/* 599 */     LUA_EDITOR.setShowWhitespaces(false);
/*     */   }
/*     */   
/* 602 */   private static long lastLuaCompile = 0L;
/*     */   private static boolean luaDirty = false;
/* 604 */   public static String luaExecutionError = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 610 */   private static final String LUA_DESCRIPTION = "Create a mask using a Lua script\nFunction must return true/false\n\n" + LuaHelper.getAvailableLuaFunctions(false);
/*     */   
/*     */   private static void renderScriptingSection() {
/* 613 */     if (luaExecutionError != null) {
/* 614 */       ImGui.textColored(-16776961, "An error occurred while executing the script");
/* 615 */       ImGui.textWrapped(luaExecutionError);
/* 616 */       if (ImGui.button(AxiomI18n.get("axiom.generic.close"))) {
/* 617 */         luaExecutionError = null;
/*     */       }
/* 619 */       ImGui.separator();
/*     */     } 
/*     */     
/* 622 */     ImGuiHelper.separatorWithText("Lua Script Mask (Hover for help)");
/* 623 */     ImGuiHelper.tooltip(LUA_DESCRIPTION);
/*     */     
/* 625 */     EditorUI.imguiGlfw.enableTabInput();
/* 626 */     LUA_EDITOR.render("TextEditor");
/* 627 */     EditorUI.imguiGlfw.disableTabInput();
/*     */     
/* 629 */     if (LUA_EDITOR.isTextChanged()) {
/* 630 */       luaDirty = true;
/*     */     }
/*     */     
/* 633 */     if (luaDirty) {
/* 634 */       long time = System.currentTimeMillis();
/* 635 */       if (time > lastLuaCompile + 250L) {
/* 636 */         lastLuaCompile = time;
/* 637 */         luaDirty = false;
/*     */         
/* 639 */         Globals globals = LuaHelper.createSandboxed();
/*     */         
/*     */         try {
/* 642 */           String script = LUA_EDITOR.getText();
/* 643 */           LuaValue luaValue = globals.load(script);
/* 644 */           if (!luaValue.isfunction()) {
/* 645 */             LUA_EDITOR.setErrorMarkers(Map.of(Integer.valueOf(1), "not a function"));
/* 646 */             MaskManager.luaScript = null;
/*     */           } else {
/* 648 */             LUA_EDITOR.setErrorMarkers(Map.of());
/* 649 */             MaskManager.luaScript = script;
/* 650 */             scriptChangedForPresetWidget = true;
/*     */           } 
/* 652 */         } catch (LuaError luaError) {
/* 653 */           String message = luaError.getMessage();
/*     */           
/* 655 */           Pattern pattern = Pattern.compile(":(\\d+):");
/* 656 */           Matcher matcher = pattern.matcher(message);
/*     */           
/* 658 */           int line = 1;
/* 659 */           if (matcher.find()) {
/* 660 */             line = Integer.parseInt(matcher.group(1));
/*     */           }
/*     */           
/* 663 */           int totalLines = LUA_EDITOR.getTotalLines();
/* 664 */           if (line > totalLines) {
/* 665 */             line = totalLines;
/*     */           }
/*     */           
/* 668 */           String[] splitMessage = message.split(":");
/* 669 */           message = splitMessage[splitMessage.length - 1];
/*     */           
/* 671 */           LUA_EDITOR.setErrorMarkers(Map.of(Integer.valueOf(line), message));
/* 672 */           MaskManager.luaScript = null;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void loadSettings(class_2487 compoundTag) {
/* 679 */     String mask = VersionUtilsNbt.helperCompoundTagGetStringOr(compoundTag, "mask", "").trim();
/* 680 */     if (mask.isEmpty()) {
/* 681 */       MaskManager.setConfiguredMask(null, true, true);
/*     */     } else {
/*     */       try {
/* 684 */         MaskElement maskElement = CmdStringConverter.fromCmdString(mask);
/* 685 */         MaskManager.setConfiguredMask(maskElement, true, true);
/* 686 */         lastParseException = null;
/* 687 */       } catch (com.moulberry.axiom.mask.CmdStringConverter.CmdStringParseException e) {
/* 688 */         lastParseException = e;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void writeSettings(class_2487 compoundTag) {
/* 694 */     compoundTag.method_10566("mask", (class_2520)class_2519.method_23256(ImGuiHelper.getString(stringMask)));
/*     */   }
/*     */   
/*     */   public static void loadSettingsScript(class_2487 compoundTag) {
/* 698 */     String lua = VersionUtilsNbt.helperCompoundTagGetStringOr(compoundTag, "lua", "");
/* 699 */     MaskManager.luaScript = lua;
/* 700 */     LUA_EDITOR.setText(lua);
/*     */   }
/*     */   
/*     */   public static void writeSettingsScript(class_2487 compoundTag) {
/* 704 */     if (MaskManager.luaScript != null) {
/* 705 */       compoundTag.method_10566("lua", (class_2520)class_2519.method_23256(MaskManager.luaScript));
/*     */     }
/*     */   }
/*     */   
/*     */   public static void setDragDroppingWidget(MaskWidget maskWidget) {
/* 710 */     if (dragDroppingWidget != null && dragDroppingWidget.isDragging()) {
/*     */       return;
/*     */     }
/*     */     
/* 714 */     if (EditorUI.isCtrlOrCmdDown()) {
/* 715 */       maskWidget = maskWidget.copy();
/*     */     } else {
/* 717 */       markDirty(maskWidget);
/*     */     } 
/*     */     
/* 720 */     ImGui.setDragDropPayload("MaskWidget", maskWidget);
/* 721 */     maskWidget.setDragging(true);
/* 722 */     dragDroppingWidget = maskWidget;
/*     */     
/* 724 */     if (maskWidget.parent() != null) {
/* 725 */       maskWidget.parent().removeChild(maskWidget);
/* 726 */     } else if (widget == maskWidget) {
/* 727 */       widget = null;
/*     */     } else {
/* 729 */       removeFloating.add(maskWidget);
/*     */     } 
/*     */   }
/*     */   public static void markDirty(MaskWidget maskWidget) {
/*     */     MaskWidgetWithChildren maskWidgetWithChildren;
/* 734 */     while (maskWidget.parent() != null) {
/* 735 */       maskWidgetWithChildren = maskWidget.parent();
/*     */     }
/* 737 */     if (maskWidgetWithChildren == widget) {
/* 738 */       visualCodeDirty = true;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void onMaskUpdated(MaskElement maskElement, boolean updateCmdString, boolean updateVisualCode) {
/* 743 */     maskChangedForPresetWidget = true;
/* 744 */     if (maskElement == null) {
/* 745 */       if (updateCmdString) {
/* 746 */         stringMask.set("");
/*     */       }
/* 748 */       if (updateVisualCode) {
/* 749 */         widget = null;
/*     */       }
/*     */     } else {
/* 752 */       if (updateCmdString) {
/* 753 */         stringMask.set(CmdStringConverter.toCmdString(maskElement));
/* 754 */         lastParseException = null;
/*     */       } 
/* 756 */       if (updateVisualCode)
/* 757 */         widget = VisualCodeConverter.toVisualCode(maskElement); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\ToolMaskWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */