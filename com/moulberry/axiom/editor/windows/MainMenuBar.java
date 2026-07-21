/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Clipboard;
/*     */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.ImageReferenceWindows;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.editor.schematic.SchematicLoader;
/*     */ import com.moulberry.axiom.editor.windows.operations.FillBlocksWindow;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.operations.DrainOperation;
/*     */ import com.moulberry.axiom.operations.FillNearestOperation;
/*     */ import com.moulberry.axiom.operations.GenerateColourFieldOperation;
/*     */ import com.moulberry.axiom.operations.HollowOperation;
/*     */ import com.moulberry.axiom.operations.SimulateGravityOperation;
/*     */ import com.moulberry.axiom.operations.UpdateBlocksOperation;
/*     */ import com.moulberry.axiom.operations.WaterlogOperation;
/*     */ import com.moulberry.axiom.operations.smooth.SmoothSnow;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.net.URI;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.imageio.ImageIO;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_2259;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2505;
/*     */ import net.minecraft.class_2507;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MainMenuBar
/*     */ {
/*     */   public static void render() {
/*     */     // Byte code:
/*     */     //   0: invokestatic beginMainMenuBar : ()Z
/*     */     //   3: ifeq -> 2521
/*     */     //   6: invokestatic getInstance : ()Lcom/moulberry/axiom/Axiom;
/*     */     //   9: getfield serverConfig : Lcom/moulberry/axiom/ServerConfig;
/*     */     //   12: astore_0
/*     */     //   13: invokestatic getSelectionBuffer : ()Lcom/moulberry/axiom/clipboard/SelectionBuffer;
/*     */     //   16: invokeinterface isEmpty : ()Z
/*     */     //   21: ifne -> 28
/*     */     //   24: iconst_1
/*     */     //   25: goto -> 29
/*     */     //   28: iconst_0
/*     */     //   29: istore_1
/*     */     //   30: getstatic com/moulberry/axiom/clipboard/Clipboard.INSTANCE : Lcom/moulberry/axiom/clipboard/Clipboard;
/*     */     //   33: invokevirtual getClipboard : ()Lcom/moulberry/axiom/clipboard/ClipboardObject;
/*     */     //   36: ifnonnull -> 43
/*     */     //   39: iconst_1
/*     */     //   40: goto -> 44
/*     */     //   43: iconst_0
/*     */     //   44: istore_2
/*     */     //   45: iload_2
/*     */     //   46: ifne -> 53
/*     */     //   49: iconst_1
/*     */     //   50: goto -> 54
/*     */     //   53: iconst_0
/*     */     //   54: istore_3
/*     */     //   55: ldc 'axiom.editorui.mainmenu.file'
/*     */     //   57: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   60: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   63: ifeq -> 657
/*     */     //   66: getstatic com/moulberry/axiom/restrictions/AxiomPermission.CAN_IMPORT_BLOCKS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   69: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   72: ifne -> 88
/*     */     //   75: ldc 'axiom.editorui.mainmenu.file.import_schematic'
/*     */     //   77: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   80: ldc 'Server has disallowed importing'
/*     */     //   82: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   85: goto -> 185
/*     */     //   88: ldc 'axiom.editorui.mainmenu.file.import_schematic'
/*     */     //   90: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   93: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   96: ifeq -> 185
/*     */     //   99: invokestatic getDefaultSchematicDir : ()Ljava/nio/file/Path;
/*     */     //   102: astore #4
/*     */     //   104: aload #4
/*     */     //   106: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   111: astore #5
/*     */     //   113: aload #4
/*     */     //   115: invokeinterface getFileSystem : ()Ljava/nio/file/FileSystem;
/*     */     //   120: invokevirtual getSeparator : ()Ljava/lang/String;
/*     */     //   123: astore #6
/*     */     //   125: aload #5
/*     */     //   127: aload #6
/*     */     //   129: invokevirtual endsWith : (Ljava/lang/String;)Z
/*     */     //   132: ifne -> 146
/*     */     //   135: aload #5
/*     */     //   137: aload #6
/*     */     //   139: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   144: astore #5
/*     */     //   146: aload #5
/*     */     //   148: ldc 'Schematic Files'
/*     */     //   150: iconst_3
/*     */     //   151: anewarray java/lang/String
/*     */     //   154: dup
/*     */     //   155: iconst_0
/*     */     //   156: ldc 'schem'
/*     */     //   158: aastore
/*     */     //   159: dup
/*     */     //   160: iconst_1
/*     */     //   161: ldc 'schematic'
/*     */     //   163: aastore
/*     */     //   164: dup
/*     */     //   165: iconst_2
/*     */     //   166: ldc 'litematic'
/*     */     //   168: aastore
/*     */     //   169: invokestatic openFileDialog : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   172: astore #7
/*     */     //   174: aload #7
/*     */     //   176: <illegal opcode> accept : ()Ljava/util/function/Consumer;
/*     */     //   181: invokevirtual thenAccept : (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   184: pop
/*     */     //   185: getstatic com/moulberry/axiom/restrictions/AxiomPermission.CAN_EXPORT_BLOCKS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   188: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   191: ifne -> 207
/*     */     //   194: ldc 'axiom.editorui.mainmenu.export_schematic'
/*     */     //   196: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   199: ldc 'Server has disallowed exporting'
/*     */     //   201: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   204: goto -> 304
/*     */     //   207: iload_2
/*     */     //   208: ifeq -> 227
/*     */     //   211: ldc 'axiom.editorui.mainmenu.export_schematic'
/*     */     //   213: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   216: ldc 'axiom.tool.painter.clipboard_empty_warning'
/*     */     //   218: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   221: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   224: goto -> 304
/*     */     //   227: ldc 'axiom.editorui.mainmenu.export_schematic'
/*     */     //   229: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   232: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   235: ifeq -> 304
/*     */     //   238: getstatic com/moulberry/axiom/clipboard/Clipboard.INSTANCE : Lcom/moulberry/axiom/clipboard/Clipboard;
/*     */     //   241: invokevirtual getClipboard : ()Lcom/moulberry/axiom/clipboard/ClipboardObject;
/*     */     //   244: astore #4
/*     */     //   246: aload #4
/*     */     //   248: instanceof com/moulberry/axiom/clipboard/ClipboardObject$Anonymous
/*     */     //   251: ifeq -> 286
/*     */     //   254: aload #4
/*     */     //   256: checkcast com/moulberry/axiom/clipboard/ClipboardObject$Anonymous
/*     */     //   259: astore #5
/*     */     //   261: aload #4
/*     */     //   263: invokeinterface blockRegion : ()Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;
/*     */     //   268: aload #4
/*     */     //   270: invokeinterface blockEntities : ()Lit/unimi/dsi/fastutil/longs/Long2ObjectMap;
/*     */     //   275: aload #5
/*     */     //   277: invokevirtual additionalSchematicData : ()Lnet/minecraft/class_2487;
/*     */     //   280: invokestatic open : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;Lit/unimi/dsi/fastutil/longs/Long2ObjectMap;Lnet/minecraft/class_2487;)V
/*     */     //   283: goto -> 304
/*     */     //   286: aload #4
/*     */     //   288: invokeinterface blockRegion : ()Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;
/*     */     //   293: aload #4
/*     */     //   295: invokeinterface blockEntities : ()Lit/unimi/dsi/fastutil/longs/Long2ObjectMap;
/*     */     //   300: aconst_null
/*     */     //   301: invokestatic open : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;Lit/unimi/dsi/fastutil/longs/Long2ObjectMap;Lnet/minecraft/class_2487;)V
/*     */     //   304: getstatic com/moulberry/axiom/restrictions/AxiomPermission.CAN_EXPORT_BLOCKS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   307: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   310: ifne -> 323
/*     */     //   313: ldc 'Export Minecraft Structure NBT'
/*     */     //   315: ldc 'Server has disallowed exporting'
/*     */     //   317: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   320: goto -> 403
/*     */     //   323: iload_2
/*     */     //   324: ifeq -> 337
/*     */     //   327: ldc 'Export Minecraft Structure NBT'
/*     */     //   329: ldc 'Clipboard is empty'
/*     */     //   331: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   334: goto -> 403
/*     */     //   337: ldc 'Export Minecraft Structure NBT'
/*     */     //   339: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   342: ifeq -> 403
/*     */     //   345: getstatic com/moulberry/axiom/clipboard/Clipboard.INSTANCE : Lcom/moulberry/axiom/clipboard/Clipboard;
/*     */     //   348: invokevirtual getClipboard : ()Lcom/moulberry/axiom/clipboard/ClipboardObject;
/*     */     //   351: invokestatic toStructureNbt : (Lcom/moulberry/axiom/clipboard/ClipboardObject;)Lnet/minecraft/class_2487;
/*     */     //   354: astore #4
/*     */     //   356: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */     //   359: invokeinterface getGameDir : ()Ljava/nio/file/Path;
/*     */     //   364: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   369: ldc_w 'structure.nbt'
/*     */     //   372: ldc_w 'NBT'
/*     */     //   375: iconst_1
/*     */     //   376: anewarray java/lang/String
/*     */     //   379: dup
/*     */     //   380: iconst_0
/*     */     //   381: ldc_w 'nbt'
/*     */     //   384: aastore
/*     */     //   385: invokestatic saveFileDialog : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   388: astore #5
/*     */     //   390: aload #5
/*     */     //   392: aload #4
/*     */     //   394: <illegal opcode> accept : (Lnet/minecraft/class_2487;)Ljava/util/function/Consumer;
/*     */     //   399: invokevirtual thenAccept : (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   402: pop
/*     */     //   403: getstatic com/moulberry/axiom/restrictions/AxiomPermission.CAN_EXPORT_BLOCKS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   406: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   409: ifne -> 423
/*     */     //   412: ldc_w 'Save Selection as CSV'
/*     */     //   415: ldc 'Server has disallowed exporting'
/*     */     //   417: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   420: goto -> 547
/*     */     //   423: invokestatic getSelectionBuffer : ()Lcom/moulberry/axiom/clipboard/SelectionBuffer;
/*     */     //   426: invokeinterface isEmpty : ()Z
/*     */     //   431: ifeq -> 446
/*     */     //   434: ldc_w 'Save Selection as CSV'
/*     */     //   437: ldc_w 'Selection is empty'
/*     */     //   440: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   443: goto -> 547
/*     */     //   446: ldc_w 'Save Selection as CSV'
/*     */     //   449: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   452: ifeq -> 547
/*     */     //   455: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   458: getfield field_1687 : Lnet/minecraft/class_638;
/*     */     //   461: astore #4
/*     */     //   463: new net/minecraft/class_2338$class_2339
/*     */     //   466: dup
/*     */     //   467: invokespecial <init> : ()V
/*     */     //   470: astore #5
/*     */     //   472: new java/lang/StringBuilder
/*     */     //   475: dup
/*     */     //   476: invokespecial <init> : ()V
/*     */     //   479: astore #6
/*     */     //   481: invokestatic getSelectionBuffer : ()Lcom/moulberry/axiom/clipboard/SelectionBuffer;
/*     */     //   484: aload #4
/*     */     //   486: aload #5
/*     */     //   488: aload #6
/*     */     //   490: <illegal opcode> accept : (Lnet/minecraft/class_638;Lnet/minecraft/class_2338$class_2339;Ljava/lang/StringBuilder;)Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;
/*     */     //   495: invokeinterface forEach : (Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;)V
/*     */     //   500: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */     //   503: invokeinterface getGameDir : ()Ljava/nio/file/Path;
/*     */     //   508: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   513: ldc_w 'blocks.csv'
/*     */     //   516: ldc_w 'Comma Separated Values'
/*     */     //   519: iconst_1
/*     */     //   520: anewarray java/lang/String
/*     */     //   523: dup
/*     */     //   524: iconst_0
/*     */     //   525: ldc_w 'csv'
/*     */     //   528: aastore
/*     */     //   529: invokestatic saveFileDialog : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   532: astore #7
/*     */     //   534: aload #7
/*     */     //   536: aload #6
/*     */     //   538: <illegal opcode> accept : (Ljava/lang/StringBuilder;)Ljava/util/function/Consumer;
/*     */     //   543: invokevirtual thenAccept : (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   546: pop
/*     */     //   547: ldc_w 'axiom.editorui.mainmenu.open_reference_image'
/*     */     //   550: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   553: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   556: ifeq -> 654
/*     */     //   559: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */     //   562: invokeinterface getGameDir : ()Ljava/nio/file/Path;
/*     */     //   567: astore #4
/*     */     //   569: aload #4
/*     */     //   571: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   576: astore #5
/*     */     //   578: aload #4
/*     */     //   580: invokeinterface getFileSystem : ()Ljava/nio/file/FileSystem;
/*     */     //   585: invokevirtual getSeparator : ()Ljava/lang/String;
/*     */     //   588: astore #6
/*     */     //   590: aload #5
/*     */     //   592: aload #6
/*     */     //   594: invokevirtual endsWith : (Ljava/lang/String;)Z
/*     */     //   597: ifne -> 611
/*     */     //   600: aload #5
/*     */     //   602: aload #6
/*     */     //   604: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   609: astore #5
/*     */     //   611: aload #5
/*     */     //   613: ldc_w 'Image Files'
/*     */     //   616: iconst_3
/*     */     //   617: anewarray java/lang/String
/*     */     //   620: dup
/*     */     //   621: iconst_0
/*     */     //   622: ldc_w 'png'
/*     */     //   625: aastore
/*     */     //   626: dup
/*     */     //   627: iconst_1
/*     */     //   628: ldc_w 'jpeg'
/*     */     //   631: aastore
/*     */     //   632: dup
/*     */     //   633: iconst_2
/*     */     //   634: ldc_w 'jpg'
/*     */     //   637: aastore
/*     */     //   638: invokestatic openFileDialog : (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   641: astore #7
/*     */     //   643: aload #7
/*     */     //   645: <illegal opcode> accept : ()Ljava/util/function/Consumer;
/*     */     //   650: invokevirtual thenAccept : (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
/*     */     //   653: pop
/*     */     //   654: invokestatic endMenu : ()V
/*     */     //   657: ldc_w 'axiom.editorui.mainmenu.edit'
/*     */     //   660: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   663: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   666: ifeq -> 962
/*     */     //   669: invokestatic getHistoryPosition : ()I
/*     */     //   672: istore #4
/*     */     //   674: iload #4
/*     */     //   676: ifge -> 704
/*     */     //   679: invokestatic beginDisabled : ()V
/*     */     //   682: ldc_w 'axiom.editorui.mainmenu.edit.undo'
/*     */     //   685: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   688: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.UNDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   691: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   694: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   697: pop
/*     */     //   698: invokestatic endDisabled : ()V
/*     */     //   701: goto -> 756
/*     */     //   704: iload #4
/*     */     //   706: invokestatic getHistoryData : (I)Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;
/*     */     //   709: astore #5
/*     */     //   711: ldc_w 'axiom.editorui.mainmenu.edit.undo_named'
/*     */     //   714: iconst_1
/*     */     //   715: anewarray java/lang/Object
/*     */     //   718: dup
/*     */     //   719: iconst_0
/*     */     //   720: aload #5
/*     */     //   722: invokevirtual entry : ()Lcom/moulberry/axiom/world_modification/HistoryEntry;
/*     */     //   725: invokevirtual description : ()Ljava/lang/String;
/*     */     //   728: aastore
/*     */     //   729: invokestatic get : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   732: astore #6
/*     */     //   734: aload #6
/*     */     //   736: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.UNDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   739: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   742: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   745: ifeq -> 756
/*     */     //   748: getstatic com/moulberry/axiom/UserAction.UNDO : Lcom/moulberry/axiom/UserAction;
/*     */     //   751: aconst_null
/*     */     //   752: invokestatic callAction : (Lcom/moulberry/axiom/UserAction;Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */     //   755: pop
/*     */     //   756: iload #4
/*     */     //   758: iconst_1
/*     */     //   759: iadd
/*     */     //   760: invokestatic getHistoryDataCount : ()I
/*     */     //   763: if_icmplt -> 791
/*     */     //   766: invokestatic beginDisabled : ()V
/*     */     //   769: ldc_w 'axiom.editorui.mainmenu.edit.redo'
/*     */     //   772: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   775: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.REDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   778: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   781: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   784: pop
/*     */     //   785: invokestatic endDisabled : ()V
/*     */     //   788: goto -> 845
/*     */     //   791: iload #4
/*     */     //   793: iconst_1
/*     */     //   794: iadd
/*     */     //   795: invokestatic getHistoryData : (I)Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;
/*     */     //   798: astore #5
/*     */     //   800: ldc_w 'axiom.editorui.mainmenu.edit.redo_named'
/*     */     //   803: iconst_1
/*     */     //   804: anewarray java/lang/Object
/*     */     //   807: dup
/*     */     //   808: iconst_0
/*     */     //   809: aload #5
/*     */     //   811: invokevirtual entry : ()Lcom/moulberry/axiom/world_modification/HistoryEntry;
/*     */     //   814: invokevirtual description : ()Ljava/lang/String;
/*     */     //   817: aastore
/*     */     //   818: invokestatic get : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   821: astore #6
/*     */     //   823: aload #6
/*     */     //   825: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.REDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   828: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   831: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   834: ifeq -> 845
/*     */     //   837: getstatic com/moulberry/axiom/UserAction.REDO : Lcom/moulberry/axiom/UserAction;
/*     */     //   840: aconst_null
/*     */     //   841: invokestatic callAction : (Lcom/moulberry/axiom/UserAction;Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */     //   844: pop
/*     */     //   845: invokestatic separator : ()V
/*     */     //   848: ldc_w 'axiom.editorui.mainmenu.edit.cut'
/*     */     //   851: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   854: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.CUT : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   857: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   860: iconst_0
/*     */     //   861: iload_1
/*     */     //   862: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;ZZ)Z
/*     */     //   865: ifeq -> 876
/*     */     //   868: getstatic com/moulberry/axiom/UserAction.CUT : Lcom/moulberry/axiom/UserAction;
/*     */     //   871: aconst_null
/*     */     //   872: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */     //   875: pop
/*     */     //   876: ldc_w 'axiom.editorui.mainmenu.edit.copy'
/*     */     //   879: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   882: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.COPY : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   885: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   888: iconst_0
/*     */     //   889: iload_1
/*     */     //   890: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;ZZ)Z
/*     */     //   893: ifeq -> 904
/*     */     //   896: getstatic com/moulberry/axiom/UserAction.COPY : Lcom/moulberry/axiom/UserAction;
/*     */     //   899: aconst_null
/*     */     //   900: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */     //   903: pop
/*     */     //   904: invokestatic separator : ()V
/*     */     //   907: getstatic com/moulberry/axiom/restrictions/AxiomPermission.CAN_EXPORT_BLOCKS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   910: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   913: ifne -> 931
/*     */     //   916: ldc_w 'axiom.editorui.mainmenu.edit.save_blueprint'
/*     */     //   919: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   922: ldc_w 'Server has disallowed saving blueprints'
/*     */     //   925: invokestatic disabledMenuItem : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   928: goto -> 959
/*     */     //   931: ldc_w 'axiom.editorui.mainmenu.edit.save_blueprint'
/*     */     //   934: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   937: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SAVE_BLUEPRINT : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   940: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   943: iconst_0
/*     */     //   944: iload_3
/*     */     //   945: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;ZZ)Z
/*     */     //   948: ifeq -> 959
/*     */     //   951: getstatic com/moulberry/axiom/UserAction.SAVE : Lcom/moulberry/axiom/UserAction;
/*     */     //   954: aconst_null
/*     */     //   955: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */     //   958: pop
/*     */     //   959: invokestatic endMenu : ()V
/*     */     //   962: ldc_w 'axiom.editorui.mainmenu.select'
/*     */     //   965: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   968: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   971: ifeq -> 1298
/*     */     //   974: ldc_w 'axiom.editorui.mainmenu.select.clear'
/*     */     //   977: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   980: ldc_w 'key.keyboard.enter'
/*     */     //   983: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   986: iconst_0
/*     */     //   987: iload_1
/*     */     //   988: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;ZZ)Z
/*     */     //   991: ifeq -> 997
/*     */     //   994: invokestatic clearSelection : ()V
/*     */     //   997: iload_1
/*     */     //   998: ifne -> 1004
/*     */     //   1001: invokestatic beginDisabled : ()V
/*     */     //   1004: ldc_w 'Move Selection'
/*     */     //   1007: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1010: ifeq -> 1016
/*     */     //   1013: invokestatic start : ()V
/*     */     //   1016: iload_1
/*     */     //   1017: ifne -> 1023
/*     */     //   1020: invokestatic endDisabled : ()V
/*     */     //   1023: ldc_w 'axiom.editorui.mainmenu.select.filter'
/*     */     //   1026: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1029: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1032: ifeq -> 1042
/*     */     //   1035: getstatic com/moulberry/axiom/editor/EditorWindowType.FILTER_SELECTION : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1038: iconst_1
/*     */     //   1039: invokevirtual setOpen : (Z)V
/*     */     //   1042: ldc_w 'axiom.editorui.mainmenu.select.expand'
/*     */     //   1045: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1048: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1051: ifeq -> 1061
/*     */     //   1054: getstatic com/moulberry/axiom/editor/EditorWindowType.EXPAND_SELECTION : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1057: iconst_1
/*     */     //   1058: invokevirtual setOpen : (Z)V
/*     */     //   1061: ldc_w 'axiom.editorui.mainmenu.select.shrink'
/*     */     //   1064: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1067: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1070: ifeq -> 1080
/*     */     //   1073: getstatic com/moulberry/axiom/editor/EditorWindowType.SHRINK_SELECTION : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1076: iconst_1
/*     */     //   1077: invokevirtual setOpen : (Z)V
/*     */     //   1080: ldc_w 'axiom.editorui.mainmenu.select.distort'
/*     */     //   1083: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1086: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1089: ifeq -> 1099
/*     */     //   1092: getstatic com/moulberry/axiom/editor/EditorWindowType.DISTORT_SELECTION : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1095: iconst_1
/*     */     //   1096: invokevirtual setOpen : (Z)V
/*     */     //   1099: ldc_w 'axiom.editorui.mainmenu.select.smooth'
/*     */     //   1102: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1105: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1108: ifeq -> 1118
/*     */     //   1111: getstatic com/moulberry/axiom/editor/EditorWindowType.SMOOTH_SELECTION : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1114: iconst_1
/*     */     //   1115: invokevirtual setOpen : (Z)V
/*     */     //   1118: invokestatic getSelectionBuffer : ()Lcom/moulberry/axiom/clipboard/SelectionBuffer;
/*     */     //   1121: astore #5
/*     */     //   1123: aload #5
/*     */     //   1125: instanceof com/moulberry/axiom/clipboard/SelectionBuffer$Set
/*     */     //   1128: ifeq -> 1266
/*     */     //   1131: aload #5
/*     */     //   1133: checkcast com/moulberry/axiom/clipboard/SelectionBuffer$Set
/*     */     //   1136: astore #4
/*     */     //   1138: aload #4
/*     */     //   1140: getfield selectionRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   1143: invokevirtual count : ()I
/*     */     //   1146: ifle -> 1266
/*     */     //   1149: ldc_w 'axiom.editorui.mainmenu.select.bounding_box'
/*     */     //   1152: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1155: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1158: ifeq -> 1174
/*     */     //   1161: aload #4
/*     */     //   1163: invokevirtual min : ()Lnet/minecraft/class_2338;
/*     */     //   1166: aload #4
/*     */     //   1168: invokevirtual max : ()Lnet/minecraft/class_2338;
/*     */     //   1171: invokestatic addAABB : (Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V
/*     */     //   1174: ldc_w 'Convex Hull'
/*     */     //   1177: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1180: ifeq -> 1295
/*     */     //   1183: new it/unimi/dsi/fastutil/doubles/DoubleArrayList
/*     */     //   1186: dup
/*     */     //   1187: aload #4
/*     */     //   1189: getfield selectionRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   1192: invokevirtual count : ()I
/*     */     //   1195: iconst_3
/*     */     //   1196: imul
/*     */     //   1197: invokespecial <init> : (I)V
/*     */     //   1200: astore #5
/*     */     //   1202: aload #4
/*     */     //   1204: getfield selectionRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   1207: aload #5
/*     */     //   1209: <illegal opcode> accept : (Lit/unimi/dsi/fastutil/doubles/DoubleArrayList;)Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;
/*     */     //   1214: invokevirtual forEach : (Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;)V
/*     */     //   1217: new com/moulberry/axiom/collections/PositionSet
/*     */     //   1220: dup
/*     */     //   1221: invokespecial <init> : ()V
/*     */     //   1224: astore #6
/*     */     //   1226: aload #5
/*     */     //   1228: invokevirtual elements : ()[D
/*     */     //   1231: astore #7
/*     */     //   1233: aload #7
/*     */     //   1235: arraylength
/*     */     //   1236: aload #5
/*     */     //   1238: invokevirtual size : ()I
/*     */     //   1241: if_icmpeq -> 1251
/*     */     //   1244: aload #5
/*     */     //   1246: invokevirtual toDoubleArray : ()[D
/*     */     //   1249: astore #7
/*     */     //   1251: aload #6
/*     */     //   1253: aload #7
/*     */     //   1255: invokestatic quickHullPositionSet : (Lcom/moulberry/axiom/collections/PositionSet;[D)V
/*     */     //   1258: aload #6
/*     */     //   1260: invokestatic addSet : (Lcom/moulberry/axiom/collections/PositionSet;)V
/*     */     //   1263: goto -> 1295
/*     */     //   1266: invokestatic beginDisabled : ()V
/*     */     //   1269: ldc_w 'axiom.editorui.mainmenu.select.bounding_box'
/*     */     //   1272: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1275: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1278: pop
/*     */     //   1279: invokestatic endDisabled : ()V
/*     */     //   1282: invokestatic beginDisabled : ()V
/*     */     //   1285: ldc_w 'Convex Hull'
/*     */     //   1288: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1291: pop
/*     */     //   1292: invokestatic endDisabled : ()V
/*     */     //   1295: invokestatic endMenu : ()V
/*     */     //   1298: ldc_w 'axiom.editorui.mainmenu.view'
/*     */     //   1301: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1304: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   1307: ifeq -> 1905
/*     */     //   1310: invokestatic getViews : ()Ljava/util/List;
/*     */     //   1313: invokeinterface size : ()I
/*     */     //   1318: bipush #16
/*     */     //   1320: if_icmpge -> 1336
/*     */     //   1323: getstatic com/moulberry/axiom/restrictions/AxiomPermission.EDITOR_VIEWS : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */     //   1326: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */     //   1329: ifeq -> 1336
/*     */     //   1332: iconst_1
/*     */     //   1333: goto -> 1337
/*     */     //   1336: iconst_0
/*     */     //   1337: istore #4
/*     */     //   1339: iload #4
/*     */     //   1341: ifne -> 1347
/*     */     //   1344: invokestatic beginDisabled : ()V
/*     */     //   1347: ldc_w 'axiom.editorui.view.create_new'
/*     */     //   1350: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1353: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1356: ifeq -> 1362
/*     */     //   1359: invokestatic addNewView : ()V
/*     */     //   1362: iload #4
/*     */     //   1364: ifne -> 1370
/*     */     //   1367: invokestatic endDisabled : ()V
/*     */     //   1370: invokestatic separator : ()V
/*     */     //   1373: ldc_w 'axiom.editorui.mainmenu.view.show_selection'
/*     */     //   1376: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1379: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_SELECTION : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   1382: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   1385: invokestatic shouldRenderSelection : ()Z
/*     */     //   1388: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;Z)Z
/*     */     //   1391: ifeq -> 1408
/*     */     //   1394: invokestatic shouldRenderSelection : ()Z
/*     */     //   1397: ifne -> 1404
/*     */     //   1400: iconst_1
/*     */     //   1401: goto -> 1405
/*     */     //   1404: iconst_0
/*     */     //   1405: invokestatic setShouldRenderSelection : (Z)V
/*     */     //   1408: ldc_w 'axiom.editorui.mainmenu.view.show_biomes'
/*     */     //   1411: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1414: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_BIOMES : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   1417: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   1420: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1423: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1426: getfield showBiomes : Z
/*     */     //   1429: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;Z)Z
/*     */     //   1432: ifeq -> 1461
/*     */     //   1435: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1438: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1441: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1444: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1447: getfield showBiomes : Z
/*     */     //   1450: ifne -> 1457
/*     */     //   1453: iconst_1
/*     */     //   1454: goto -> 1458
/*     */     //   1457: iconst_0
/*     */     //   1458: putfield showBiomes : Z
/*     */     //   1461: ldc_w 'axiom.editorui.mainmenu.view.show_annotations'
/*     */     //   1464: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1467: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_ANNOTATIONS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */     //   1470: invokevirtual longKeyIdentifier : ()Ljava/lang/String;
/*     */     //   1473: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1476: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1479: getfield showAnnotations : Z
/*     */     //   1482: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;Z)Z
/*     */     //   1485: ifeq -> 1514
/*     */     //   1488: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1491: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1494: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1497: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1500: getfield showAnnotations : Z
/*     */     //   1503: ifne -> 1510
/*     */     //   1506: iconst_1
/*     */     //   1507: goto -> 1511
/*     */     //   1510: iconst_0
/*     */     //   1511: putfield showAnnotations : Z
/*     */     //   1514: ldc_w 'axiom.editorui.mainmenu.view.show_ruler'
/*     */     //   1517: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1520: ldc_w ''
/*     */     //   1523: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1526: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1529: getfield showRuler : Z
/*     */     //   1532: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;Z)Z
/*     */     //   1535: ifeq -> 1564
/*     */     //   1538: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1541: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1544: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1547: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1550: getfield showRuler : Z
/*     */     //   1553: ifne -> 1560
/*     */     //   1556: iconst_1
/*     */     //   1557: goto -> 1561
/*     */     //   1560: iconst_0
/*     */     //   1561: putfield showRuler : Z
/*     */     //   1564: ldc_w 'axiom.editorui.mainmenu.view.show_key_presses'
/*     */     //   1567: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1570: ldc_w ''
/*     */     //   1573: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1576: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1579: getfield keypressOverlay : Z
/*     */     //   1582: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;Z)Z
/*     */     //   1585: ifeq -> 1614
/*     */     //   1588: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1591: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1594: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1597: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1600: getfield keypressOverlay : Z
/*     */     //   1603: ifne -> 1610
/*     */     //   1606: iconst_1
/*     */     //   1607: goto -> 1611
/*     */     //   1610: iconst_0
/*     */     //   1611: putfield keypressOverlay : Z
/*     */     //   1614: iconst_1
/*     */     //   1615: newarray float
/*     */     //   1617: dup
/*     */     //   1618: iconst_0
/*     */     //   1619: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1622: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   1625: getfield globalScale : F
/*     */     //   1628: fastore
/*     */     //   1629: astore #5
/*     */     //   1631: ldc_w 100.0
/*     */     //   1634: invokestatic getUiScale : ()F
/*     */     //   1637: fmul
/*     */     //   1638: invokestatic setNextItemWidth : (F)V
/*     */     //   1641: ldc_w 'axiom.editorui.mainmenu.view.ui_scale'
/*     */     //   1644: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1647: aload #5
/*     */     //   1649: ldc_w 0.5
/*     */     //   1652: fconst_2
/*     */     //   1653: invokestatic sliderFloat : (Ljava/lang/String;[FFF)Z
/*     */     //   1656: ifeq -> 1672
/*     */     //   1659: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1662: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   1665: aload #5
/*     */     //   1667: iconst_0
/*     */     //   1668: faload
/*     */     //   1669: putfield globalScale : F
/*     */     //   1672: iconst_1
/*     */     //   1673: newarray float
/*     */     //   1675: dup
/*     */     //   1676: iconst_0
/*     */     //   1677: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1680: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1683: getfield minBrightness : I
/*     */     //   1686: i2f
/*     */     //   1687: ldc_w 100.0
/*     */     //   1690: fdiv
/*     */     //   1691: fastore
/*     */     //   1692: astore #6
/*     */     //   1694: ldc_w 100.0
/*     */     //   1697: invokestatic getUiScale : ()F
/*     */     //   1700: fmul
/*     */     //   1701: invokestatic setNextItemWidth : (F)V
/*     */     //   1704: ldc_w 'axiom.editorui.mainmenu.view.min_brightness'
/*     */     //   1707: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1710: aload #6
/*     */     //   1712: fconst_0
/*     */     //   1713: fconst_1
/*     */     //   1714: invokestatic sliderFloat : (Ljava/lang/String;[FFF)Z
/*     */     //   1717: ifeq -> 1738
/*     */     //   1720: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1723: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1726: aload #6
/*     */     //   1728: iconst_0
/*     */     //   1729: faload
/*     */     //   1730: ldc_w 100.0
/*     */     //   1733: fmul
/*     */     //   1734: f2i
/*     */     //   1735: putfield minBrightness : I
/*     */     //   1738: iconst_1
/*     */     //   1739: newarray float
/*     */     //   1741: dup
/*     */     //   1742: iconst_0
/*     */     //   1743: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1746: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1749: getfield liquidOpacity : I
/*     */     //   1752: i2f
/*     */     //   1753: ldc_w 100.0
/*     */     //   1756: fdiv
/*     */     //   1757: fastore
/*     */     //   1758: astore #7
/*     */     //   1760: ldc_w 100.0
/*     */     //   1763: invokestatic getUiScale : ()F
/*     */     //   1766: fmul
/*     */     //   1767: invokestatic setNextItemWidth : (F)V
/*     */     //   1770: ldc_w 'axiom.editorui.mainmenu.view.liquid_opacity'
/*     */     //   1773: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1776: aload #7
/*     */     //   1778: fconst_0
/*     */     //   1779: fconst_1
/*     */     //   1780: invokestatic sliderFloat : (Ljava/lang/String;[FFF)Z
/*     */     //   1783: ifeq -> 1804
/*     */     //   1786: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1789: getfield visuals : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryVisuals;
/*     */     //   1792: aload #7
/*     */     //   1794: iconst_0
/*     */     //   1795: faload
/*     */     //   1796: ldc_w 100.0
/*     */     //   1799: fmul
/*     */     //   1800: f2i
/*     */     //   1801: putfield liquidOpacity : I
/*     */     //   1804: invokestatic getCompatibilityLevel : ()Lcom/moulberry/axiom/downgrade/DowngradeVersion;
/*     */     //   1807: astore #8
/*     */     //   1809: aload #8
/*     */     //   1811: ifnull -> 1902
/*     */     //   1814: invokestatic getVersionStrings : ()[Ljava/lang/String;
/*     */     //   1817: astore #9
/*     */     //   1819: aload #9
/*     */     //   1821: ifnull -> 1902
/*     */     //   1824: invokestatic getVersions : ()Ljava/util/List;
/*     */     //   1827: aload #8
/*     */     //   1829: invokeinterface indexOf : (Ljava/lang/Object;)I
/*     */     //   1834: istore #10
/*     */     //   1836: iconst_1
/*     */     //   1837: newarray int
/*     */     //   1839: dup
/*     */     //   1840: iconst_0
/*     */     //   1841: iload #10
/*     */     //   1843: iastore
/*     */     //   1844: astore #11
/*     */     //   1846: ldc_w 100.0
/*     */     //   1849: invokestatic getUiScale : ()F
/*     */     //   1852: fmul
/*     */     //   1853: invokestatic setNextItemWidth : (F)V
/*     */     //   1856: ldc_w 'Block Version'
/*     */     //   1859: aload #11
/*     */     //   1861: aload #9
/*     */     //   1863: invokestatic combo : (Ljava/lang/String;[I[Ljava/lang/String;)Z
/*     */     //   1866: ifeq -> 1896
/*     */     //   1869: aload #11
/*     */     //   1871: iconst_0
/*     */     //   1872: iaload
/*     */     //   1873: iload #10
/*     */     //   1875: if_icmpeq -> 1896
/*     */     //   1878: invokestatic getVersions : ()Ljava/util/List;
/*     */     //   1881: aload #11
/*     */     //   1883: iconst_0
/*     */     //   1884: iaload
/*     */     //   1885: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1890: checkcast com/moulberry/axiom/downgrade/DowngradeVersion
/*     */     //   1893: invokestatic setCompatibilityLevel : (Lcom/moulberry/axiom/downgrade/DowngradeVersion;)V
/*     */     //   1896: ldc_w 'Set the compatibility version for Blocks. Incompatible newer blocks will be highlighted with a red background'
/*     */     //   1899: invokestatic tooltip : (Ljava/lang/String;)V
/*     */     //   1902: invokestatic endMenu : ()V
/*     */     //   1905: iconst_1
/*     */     //   1906: invokestatic renderOperationsImgui : (Z)V
/*     */     //   1909: ldc_w 'axiom.editorui.mainmenu.toolmasks'
/*     */     //   1912: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1915: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   1918: ifeq -> 1970
/*     */     //   1921: invokestatic hasConfiguredMask : ()Z
/*     */     //   1924: istore #4
/*     */     //   1926: ldc_w 'axiom.editorui.mainmenu.toolmasks.clear'
/*     */     //   1929: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1932: aconst_null
/*     */     //   1933: iconst_0
/*     */     //   1934: iload #4
/*     */     //   1936: invokestatic menuItem : (Ljava/lang/String;Ljava/lang/String;ZZ)Z
/*     */     //   1939: ifeq -> 1948
/*     */     //   1942: aconst_null
/*     */     //   1943: iconst_1
/*     */     //   1944: iconst_1
/*     */     //   1945: invokestatic setConfiguredMask : (Lcom/moulberry/axiom/mask/MaskElement;ZZ)V
/*     */     //   1948: ldc_w 'axiom.editorui.mainmenu.toolmasks.edit'
/*     */     //   1951: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1954: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1957: ifeq -> 1967
/*     */     //   1960: getstatic com/moulberry/axiom/editor/EditorWindowType.TOOL_MASKS : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   1963: iconst_1
/*     */     //   1964: invokevirtual setOpen : (Z)V
/*     */     //   1967: invokestatic endMenu : ()V
/*     */     //   1970: ldc_w 'axiom.editorui.mainmenu.window'
/*     */     //   1973: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1976: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   1979: ifeq -> 2245
/*     */     //   1982: ldc_w 'Store Current Layout as Default'
/*     */     //   1985: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   1988: ifeq -> 2003
/*     */     //   1991: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   1994: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   1997: invokestatic storeLayout : ()Ljava/lang/String;
/*     */     //   2000: putfield defaultLayout : Ljava/lang/String;
/*     */     //   2003: ldc_w 'Restore Default Layout'
/*     */     //   2006: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2009: ifeq -> 2024
/*     */     //   2012: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   2015: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   2018: getfield defaultLayout : Ljava/lang/String;
/*     */     //   2021: invokestatic restoreLayout : (Ljava/lang/String;)V
/*     */     //   2024: invokestatic separator : ()V
/*     */     //   2027: ldc_w 'Copy Current Layout to Clipboard'
/*     */     //   2030: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2033: ifeq -> 2048
/*     */     //   2036: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   2039: getfield field_1774 : Lnet/minecraft/class_309;
/*     */     //   2042: invokestatic storeLayout : ()Ljava/lang/String;
/*     */     //   2045: invokevirtual method_1455 : (Ljava/lang/String;)V
/*     */     //   2048: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   2051: getfield field_1774 : Lnet/minecraft/class_309;
/*     */     //   2054: invokevirtual method_1460 : ()Ljava/lang/String;
/*     */     //   2057: astore #4
/*     */     //   2059: aload #4
/*     */     //   2061: ldc_w '[Docking][Data]'
/*     */     //   2064: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*     */     //   2067: istore #5
/*     */     //   2069: iload #5
/*     */     //   2071: ifne -> 2077
/*     */     //   2074: invokestatic beginDisabled : ()V
/*     */     //   2077: ldc_w 'Load Layout from Clipboard'
/*     */     //   2080: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2083: ifeq -> 2091
/*     */     //   2086: aload #4
/*     */     //   2088: invokestatic restoreLayout : (Ljava/lang/String;)V
/*     */     //   2091: iload #5
/*     */     //   2093: ifne -> 2099
/*     */     //   2096: invokestatic endDisabled : ()V
/*     */     //   2099: invokestatic separator : ()V
/*     */     //   2102: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   2105: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   2108: astore #6
/*     */     //   2110: ldc_w 'axiom.editorui.mainmenu.window.show_close_window_button'
/*     */     //   2113: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2116: aload #6
/*     */     //   2118: getfield showCloseWindowButton : Z
/*     */     //   2121: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   2124: ifeq -> 2145
/*     */     //   2127: aload #6
/*     */     //   2129: aload #6
/*     */     //   2131: getfield showCloseWindowButton : Z
/*     */     //   2134: ifne -> 2141
/*     */     //   2137: iconst_1
/*     */     //   2138: goto -> 2142
/*     */     //   2141: iconst_0
/*     */     //   2142: putfield showCloseWindowButton : Z
/*     */     //   2145: invokestatic separator : ()V
/*     */     //   2148: ldc_w 'axiom.editorui.mainmenu.window.windows'
/*     */     //   2151: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2154: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   2157: ifeq -> 2242
/*     */     //   2160: invokestatic values : ()[Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   2163: astore #7
/*     */     //   2165: aload #7
/*     */     //   2167: arraylength
/*     */     //   2168: istore #8
/*     */     //   2170: iconst_0
/*     */     //   2171: istore #9
/*     */     //   2173: iload #9
/*     */     //   2175: iload #8
/*     */     //   2177: if_icmpge -> 2239
/*     */     //   2180: aload #7
/*     */     //   2182: iload #9
/*     */     //   2184: aaload
/*     */     //   2185: astore #10
/*     */     //   2187: aload #10
/*     */     //   2189: invokevirtual isImportant : ()Z
/*     */     //   2192: ifne -> 2198
/*     */     //   2195: goto -> 2233
/*     */     //   2198: new imgui/type/ImBoolean
/*     */     //   2201: dup
/*     */     //   2202: aload #10
/*     */     //   2204: invokevirtual isOpen : ()Z
/*     */     //   2207: invokespecial <init> : (Z)V
/*     */     //   2210: astore #11
/*     */     //   2212: aload #10
/*     */     //   2214: invokevirtual getName : ()Ljava/lang/String;
/*     */     //   2217: aload #11
/*     */     //   2219: invokestatic checkbox : (Ljava/lang/String;Limgui/type/ImBoolean;)Z
/*     */     //   2222: pop
/*     */     //   2223: aload #10
/*     */     //   2225: aload #11
/*     */     //   2227: invokevirtual get : ()Z
/*     */     //   2230: invokevirtual setOpen : (Z)V
/*     */     //   2233: iinc #9, 1
/*     */     //   2236: goto -> 2173
/*     */     //   2239: invokestatic endMenu : ()V
/*     */     //   2242: invokestatic endMenu : ()V
/*     */     //   2245: ldc_w 'axiom.editorui.mainmenu.help.keybinds'
/*     */     //   2248: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2251: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2254: ifeq -> 2264
/*     */     //   2257: getstatic com/moulberry/axiom/editor/EditorWindowType.KEYBINDS : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   2260: iconst_1
/*     */     //   2261: invokevirtual setOpen : (Z)V
/*     */     //   2264: ldc_w 'axiom.editorui.mainmenu.help'
/*     */     //   2267: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2270: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   2273: ifeq -> 2518
/*     */     //   2276: ldc_w 'axiom.editorui.mainmenu.help.discord_server'
/*     */     //   2279: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2282: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2285: ifeq -> 2316
/*     */     //   2288: ldc_w 'https://discord.gg/axiomtool/'
/*     */     //   2291: astore #4
/*     */     //   2293: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   2296: new net/minecraft/class_407
/*     */     //   2299: dup
/*     */     //   2300: aload #4
/*     */     //   2302: <illegal opcode> accept : (Ljava/lang/String;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;
/*     */     //   2307: aload #4
/*     */     //   2309: iconst_0
/*     */     //   2310: invokespecial <init> : (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Ljava/lang/String;Z)V
/*     */     //   2313: invokevirtual method_1507 : (Lnet/minecraft/class_437;)V
/*     */     //   2316: ldc_w 'axiom.editorui.mainmenu.help.documentation'
/*     */     //   2319: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2322: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2325: ifeq -> 2356
/*     */     //   2328: ldc_w 'https://axiomdocs.moulberry.com/'
/*     */     //   2331: astore #4
/*     */     //   2333: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   2336: new net/minecraft/class_407
/*     */     //   2339: dup
/*     */     //   2340: aload #4
/*     */     //   2342: <illegal opcode> accept : (Ljava/lang/String;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;
/*     */     //   2347: aload #4
/*     */     //   2349: iconst_0
/*     */     //   2350: invokespecial <init> : (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Ljava/lang/String;Z)V
/*     */     //   2353: invokevirtual method_1507 : (Lnet/minecraft/class_437;)V
/*     */     //   2356: ldc_w 'axiom.editorui.mainmenu.help.style_editor'
/*     */     //   2359: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2362: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2365: ifeq -> 2375
/*     */     //   2368: getstatic com/moulberry/axiom/editor/EditorWindowType.STYLE_EDITOR : Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   2371: iconst_1
/*     */     //   2372: invokevirtual setOpen : (Z)V
/*     */     //   2375: ldc_w 'Skip Tutorial'
/*     */     //   2378: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2381: ifeq -> 2387
/*     */     //   2384: invokestatic skip : ()V
/*     */     //   2387: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */     //   2390: invokeinterface isDevelopmentEnvironment : ()Z
/*     */     //   2395: ifeq -> 2515
/*     */     //   2398: ldc_w 'axiom.editorui.mainmenu.help.reset_tutorial'
/*     */     //   2401: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2404: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   2407: ifeq -> 2515
/*     */     //   2410: ldc_w 'Introduction'
/*     */     //   2413: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2416: ifeq -> 2425
/*     */     //   2419: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.INTRODUCTION : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2422: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2425: ldc_w 'Selection'
/*     */     //   2428: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2431: ifeq -> 2440
/*     */     //   2434: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.SELECTION : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2437: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2440: ldc_w 'Tools'
/*     */     //   2443: invokestatic beginMenu : (Ljava/lang/String;)Z
/*     */     //   2446: ifeq -> 2512
/*     */     //   2449: ldc_w 'Magic Select'
/*     */     //   2452: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2455: ifeq -> 2464
/*     */     //   2458: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.MAGIC_SELECT_TOOL : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2461: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2464: ldc_w 'Box Select'
/*     */     //   2467: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2470: ifeq -> 2479
/*     */     //   2473: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.BOX_SELECT_TOOL : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2476: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2479: ldc_w 'Slope'
/*     */     //   2482: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2485: ifeq -> 2494
/*     */     //   2488: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.SLOPE_TOOL : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2491: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2494: ldc_w 'Sculpt Draw'
/*     */     //   2497: invokestatic menuItem : (Ljava/lang/String;)Z
/*     */     //   2500: ifeq -> 2509
/*     */     //   2503: getstatic com/moulberry/axiom/editor/tutorial/Tutorial.SCULPT_DRAW_TOOL : Lcom/moulberry/axiom/editor/tutorial/Tutorial;
/*     */     //   2506: invokestatic reset : (Lcom/moulberry/axiom/editor/tutorial/Tutorial;)V
/*     */     //   2509: invokestatic endMenu : ()V
/*     */     //   2512: invokestatic endMenu : ()V
/*     */     //   2515: invokestatic endMenu : ()V
/*     */     //   2518: invokestatic endMainMenuBar : ()V
/*     */     //   2521: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #68	-> 0
/*     */     //   #69	-> 6
/*     */     //   #70	-> 13
/*     */     //   #71	-> 30
/*     */     //   #72	-> 45
/*     */     //   #74	-> 55
/*     */     //   #75	-> 66
/*     */     //   #76	-> 75
/*     */     //   #77	-> 88
/*     */     //   #78	-> 99
/*     */     //   #79	-> 104
/*     */     //   #80	-> 113
/*     */     //   #81	-> 125
/*     */     //   #82	-> 146
/*     */     //   #83	-> 174
/*     */     //   #141	-> 185
/*     */     //   #142	-> 194
/*     */     //   #143	-> 207
/*     */     //   #144	-> 211
/*     */     //   #145	-> 218
/*     */     //   #144	-> 221
/*     */     //   #146	-> 227
/*     */     //   #147	-> 238
/*     */     //   #148	-> 246
/*     */     //   #149	-> 261
/*     */     //   #151	-> 286
/*     */     //   #155	-> 304
/*     */     //   #156	-> 313
/*     */     //   #157	-> 323
/*     */     //   #158	-> 327
/*     */     //   #159	-> 337
/*     */     //   #160	-> 345
/*     */     //   #162	-> 356
/*     */     //   #164	-> 390
/*     */     //   #185	-> 403
/*     */     //   #186	-> 412
/*     */     //   #187	-> 423
/*     */     //   #188	-> 434
/*     */     //   #189	-> 446
/*     */     //   #190	-> 455
/*     */     //   #191	-> 463
/*     */     //   #193	-> 472
/*     */     //   #194	-> 481
/*     */     //   #209	-> 500
/*     */     //   #211	-> 534
/*     */     //   #232	-> 547
/*     */     //   #233	-> 559
/*     */     //   #234	-> 569
/*     */     //   #235	-> 578
/*     */     //   #236	-> 590
/*     */     //   #237	-> 611
/*     */     //   #238	-> 643
/*     */     //   #277	-> 654
/*     */     //   #280	-> 657
/*     */     //   #281	-> 669
/*     */     //   #283	-> 674
/*     */     //   #284	-> 679
/*     */     //   #285	-> 682
/*     */     //   #286	-> 698
/*     */     //   #288	-> 704
/*     */     //   #289	-> 711
/*     */     //   #290	-> 734
/*     */     //   #291	-> 748
/*     */     //   #295	-> 756
/*     */     //   #296	-> 766
/*     */     //   #297	-> 769
/*     */     //   #298	-> 785
/*     */     //   #300	-> 791
/*     */     //   #301	-> 800
/*     */     //   #302	-> 823
/*     */     //   #303	-> 837
/*     */     //   #307	-> 845
/*     */     //   #309	-> 848
/*     */     //   #310	-> 868
/*     */     //   #312	-> 876
/*     */     //   #313	-> 896
/*     */     //   #316	-> 904
/*     */     //   #318	-> 907
/*     */     //   #319	-> 916
/*     */     //   #320	-> 931
/*     */     //   #321	-> 951
/*     */     //   #324	-> 959
/*     */     //   #327	-> 962
/*     */     //   #328	-> 974
/*     */     //   #329	-> 983
/*     */     //   #328	-> 988
/*     */     //   #330	-> 994
/*     */     //   #333	-> 997
/*     */     //   #334	-> 1004
/*     */     //   #335	-> 1013
/*     */     //   #337	-> 1016
/*     */     //   #339	-> 1023
/*     */     //   #340	-> 1035
/*     */     //   #342	-> 1042
/*     */     //   #343	-> 1054
/*     */     //   #345	-> 1061
/*     */     //   #346	-> 1073
/*     */     //   #348	-> 1080
/*     */     //   #349	-> 1092
/*     */     //   #351	-> 1099
/*     */     //   #352	-> 1111
/*     */     //   #355	-> 1118
/*     */     //   #356	-> 1149
/*     */     //   #357	-> 1161
/*     */     //   #360	-> 1174
/*     */     //   #361	-> 1183
/*     */     //   #363	-> 1202
/*     */     //   #369	-> 1217
/*     */     //   #370	-> 1226
/*     */     //   #371	-> 1233
/*     */     //   #372	-> 1244
/*     */     //   #375	-> 1251
/*     */     //   #376	-> 1258
/*     */     //   #377	-> 1263
/*     */     //   #379	-> 1266
/*     */     //   #380	-> 1269
/*     */     //   #381	-> 1279
/*     */     //   #383	-> 1282
/*     */     //   #384	-> 1285
/*     */     //   #385	-> 1292
/*     */     //   #388	-> 1295
/*     */     //   #390	-> 1298
/*     */     //   #391	-> 1310
/*     */     //   #393	-> 1339
/*     */     //   #394	-> 1347
/*     */     //   #395	-> 1359
/*     */     //   #397	-> 1362
/*     */     //   #399	-> 1370
/*     */     //   #401	-> 1373
/*     */     //   #402	-> 1394
/*     */     //   #405	-> 1408
/*     */     //   #406	-> 1435
/*     */     //   #409	-> 1461
/*     */     //   #410	-> 1488
/*     */     //   #413	-> 1514
/*     */     //   #414	-> 1538
/*     */     //   #417	-> 1564
/*     */     //   #418	-> 1588
/*     */     //   #421	-> 1614
/*     */     //   #422	-> 1631
/*     */     //   #423	-> 1641
/*     */     //   #424	-> 1659
/*     */     //   #427	-> 1672
/*     */     //   #428	-> 1694
/*     */     //   #429	-> 1704
/*     */     //   #430	-> 1720
/*     */     //   #433	-> 1738
/*     */     //   #434	-> 1760
/*     */     //   #435	-> 1770
/*     */     //   #436	-> 1786
/*     */     //   #439	-> 1804
/*     */     //   #440	-> 1809
/*     */     //   #441	-> 1814
/*     */     //   #442	-> 1819
/*     */     //   #443	-> 1824
/*     */     //   #444	-> 1836
/*     */     //   #445	-> 1846
/*     */     //   #446	-> 1856
/*     */     //   #447	-> 1878
/*     */     //   #449	-> 1896
/*     */     //   #453	-> 1902
/*     */     //   #456	-> 1905
/*     */     //   #461	-> 1909
/*     */     //   #462	-> 1921
/*     */     //   #463	-> 1926
/*     */     //   #464	-> 1942
/*     */     //   #467	-> 1948
/*     */     //   #468	-> 1960
/*     */     //   #470	-> 1967
/*     */     //   #473	-> 1970
/*     */     //   #474	-> 1982
/*     */     //   #475	-> 1991
/*     */     //   #478	-> 2003
/*     */     //   #479	-> 2012
/*     */     //   #482	-> 2024
/*     */     //   #484	-> 2027
/*     */     //   #485	-> 2036
/*     */     //   #488	-> 2048
/*     */     //   #489	-> 2059
/*     */     //   #490	-> 2069
/*     */     //   #491	-> 2077
/*     */     //   #492	-> 2086
/*     */     //   #494	-> 2091
/*     */     //   #496	-> 2099
/*     */     //   #498	-> 2102
/*     */     //   #499	-> 2110
/*     */     //   #500	-> 2127
/*     */     //   #503	-> 2145
/*     */     //   #505	-> 2148
/*     */     //   #506	-> 2160
/*     */     //   #507	-> 2187
/*     */     //   #509	-> 2198
/*     */     //   #510	-> 2212
/*     */     //   #511	-> 2223
/*     */     //   #506	-> 2233
/*     */     //   #513	-> 2239
/*     */     //   #515	-> 2242
/*     */     //   #518	-> 2245
/*     */     //   #519	-> 2257
/*     */     //   #522	-> 2264
/*     */     //   #523	-> 2276
/*     */     //   #524	-> 2288
/*     */     //   #525	-> 2293
/*     */     //   #534	-> 2316
/*     */     //   #535	-> 2328
/*     */     //   #536	-> 2333
/*     */     //   #545	-> 2356
/*     */     //   #546	-> 2368
/*     */     //   #549	-> 2375
/*     */     //   #550	-> 2384
/*     */     //   #553	-> 2387
/*     */     //   #554	-> 2410
/*     */     //   #555	-> 2425
/*     */     //   #556	-> 2440
/*     */     //   #557	-> 2449
/*     */     //   #558	-> 2464
/*     */     //   #559	-> 2479
/*     */     //   #560	-> 2494
/*     */     //   #561	-> 2509
/*     */     //   #563	-> 2512
/*     */     //   #568	-> 2515
/*     */     //   #571	-> 2518
/*     */     //   #573	-> 2521
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   104	81	4	schematicDir	Ljava/nio/file/Path;
/*     */     //   113	72	5	schematicDirStr	Ljava/lang/String;
/*     */     //   125	60	6	separator	Ljava/lang/String;
/*     */     //   174	11	7	future	Ljava/util/concurrent/CompletableFuture;
/*     */     //   261	25	5	anonymous	Lcom/moulberry/axiom/clipboard/ClipboardObject$Anonymous;
/*     */     //   246	58	4	clipboardObject	Lcom/moulberry/axiom/clipboard/ClipboardObject;
/*     */     //   356	47	4	structureNbt	Lnet/minecraft/class_2487;
/*     */     //   390	13	5	future	Ljava/util/concurrent/CompletableFuture;
/*     */     //   463	84	4	level	Lnet/minecraft/class_638;
/*     */     //   472	75	5	mutableBlockPos	Lnet/minecraft/class_2338$class_2339;
/*     */     //   481	66	6	stringBuilder	Ljava/lang/StringBuilder;
/*     */     //   534	13	7	future	Ljava/util/concurrent/CompletableFuture;
/*     */     //   569	85	4	path	Ljava/nio/file/Path;
/*     */     //   578	76	5	dirStr	Ljava/lang/String;
/*     */     //   590	64	6	separator	Ljava/lang/String;
/*     */     //   643	11	7	future	Ljava/util/concurrent/CompletableFuture;
/*     */     //   711	45	5	data	Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;
/*     */     //   734	22	6	undoMessage	Ljava/lang/String;
/*     */     //   800	45	5	data	Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;
/*     */     //   823	22	6	redoMessage	Ljava/lang/String;
/*     */     //   674	288	4	historyPosition	I
/*     */     //   1202	61	5	doubleArrayList	Lit/unimi/dsi/fastutil/doubles/DoubleArrayList;
/*     */     //   1226	37	6	newSet	Lcom/moulberry/axiom/collections/PositionSet;
/*     */     //   1233	30	7	positions	[D
/*     */     //   1138	128	4	set	Lcom/moulberry/axiom/clipboard/SelectionBuffer$Set;
/*     */     //   1836	66	10	currentIndex	I
/*     */     //   1846	56	11	indexArray	[I
/*     */     //   1819	83	9	versionStrings	[Ljava/lang/String;
/*     */     //   1339	566	4	canAddView	Z
/*     */     //   1631	274	5	uiScale	[F
/*     */     //   1694	211	6	minBrightness	[F
/*     */     //   1760	145	7	liquidOpacity	[F
/*     */     //   1809	96	8	compatibilityLevel	Lcom/moulberry/axiom/downgrade/DowngradeVersion;
/*     */     //   1926	44	4	canClear	Z
/*     */     //   2212	21	11	open	Limgui/type/ImBoolean;
/*     */     //   2187	46	10	windowType	Lcom/moulberry/axiom/editor/EditorWindowType;
/*     */     //   2059	186	4	clipboard	Ljava/lang/String;
/*     */     //   2069	176	5	allowLoadingLayout	Z
/*     */     //   2110	135	6	internal	Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   2293	23	4	discord	Ljava/lang/String;
/*     */     //   2333	23	4	docs	Ljava/lang/String;
/*     */     //   13	2508	0	config	Lcom/moulberry/axiom/ServerConfig;
/*     */     //   30	2491	1	selectionActive	Z
/*     */     //   45	2476	2	clipboardEmpty	Z
/*     */     //   55	2466	3	clipboardNonEmpty	Z
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   174	11	7	future	Ljava/util/concurrent/CompletableFuture<Ljava/lang/String;>;
/*     */     //   390	13	5	future	Ljava/util/concurrent/CompletableFuture<Ljava/lang/String;>;
/*     */     //   534	13	7	future	Ljava/util/concurrent/CompletableFuture<Ljava/lang/String;>;
/*     */     //   643	11	7	future	Ljava/util/concurrent/CompletableFuture<Ljava/lang/String;>;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   private static String storeLayout() {
/* 576 */     String iniSettingsStr = ImGui.saveIniSettingsToMemory();
/* 577 */     boolean addNewline = !iniSettingsStr.endsWith("\n");
/*     */     
/* 579 */     StringBuilder iniSettings = new StringBuilder(iniSettingsStr);
/*     */     
/* 581 */     if (addNewline) {
/* 582 */       iniSettings.append("\n");
/*     */     }
/*     */     
/* 585 */     iniSettings.append("[AxiomWindows]\n");
/* 586 */     for (String openWindow : EditorWindowType.getOpenByName()) {
/* 587 */       iniSettings.append(openWindow).append("\n");
/*     */     }
/* 589 */     return iniSettings.toString();
/*     */   }
/*     */   
/*     */   private static void restoreLayout(String layout) {
/* 593 */     if (!layout.contains("[Docking][Data]")) {
/*     */       return;
/*     */     }
/*     */     
/* 597 */     String[] split = layout.split("\\[AxiomWindows\\]");
/*     */     
/* 599 */     String imgui = split[0].trim();
/*     */     
/* 601 */     ImGui.loadIniSettingsFromMemory(imgui);
/*     */     
/* 603 */     if (split.length >= 2) {
/* 604 */       String axiom = split[1].trim();
/* 605 */       String[] windows = axiom.split("\n");
/*     */       
/* 607 */       List<String> openByName = new ArrayList<>();
/* 608 */       for (String window : windows) {
/* 609 */         openByName.add(window.trim());
/*     */       }
/*     */       
/* 612 */       EditorWindowType.setOpenByName(openByName);
/*     */     } else {
/* 614 */       EditorWindowType.setOpenToDefault();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderOperationsImgui(boolean menu) {
/* 619 */     if (menu) {
/* 620 */       if (!ImGui.beginMenu(AxiomI18n.get("axiom.editorui.mainmenu.operations"))) {
/*     */         return;
/*     */       }
/*     */     } else {
/* 624 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.mainmenu.operations") + "...")) {
/* 625 */         ImGui.openPopup("OperationsPopup");
/*     */       }
/* 627 */       if (!ImGuiHelper.beginPopup("OperationsPopup")) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 633 */     if (ImGui.beginMenu(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_category"))) {
/* 634 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill"), Keybinds.QUICK_FILL.longKeyIdentifier())) {
/* 635 */         FillBlocksWindow.setFillType(0);
/* 636 */         EditorWindowType.FILL.setOpen(true);
/*     */       } 
/* 638 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_description"));
/*     */       
/* 640 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_outline"))) {
/* 641 */         FillBlocksWindow.setFillType(2);
/* 642 */         EditorWindowType.FILL.setOpen(true);
/*     */       } 
/* 644 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_outline_description"));
/*     */       
/* 646 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_walls"))) {
/* 647 */         FillBlocksWindow.setFillType(3);
/* 648 */         EditorWindowType.FILL.setOpen(true);
/*     */       } 
/* 650 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_walls_description"));
/*     */       
/* 652 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_top"))) {
/* 653 */         FillBlocksWindow.setFillType(4);
/* 654 */         EditorWindowType.FILL.setOpen(true);
/*     */       } 
/* 656 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_top_description"));
/*     */       
/* 658 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_bottom"))) {
/* 659 */         FillBlocksWindow.setFillType(5);
/* 660 */         EditorWindowType.FILL.setOpen(true);
/*     */       } 
/* 662 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_bottom_description"));
/*     */       
/* 664 */       ImGui.endMenu();
/*     */     } 
/*     */     
/* 667 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_nearest"))) {
/* 668 */       FillNearestOperation.fillNearest();
/*     */     }
/*     */     
/* 671 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_nearest_description"));
/*     */     
/* 673 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.replace"), Keybinds.QUICK_REPLACE.longKeyIdentifier())) {
/* 674 */       EditorWindowType.REPLACE.setOpen(true);
/*     */     }
/*     */     
/* 677 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.type_replace"))) {
/* 678 */       EditorWindowType.TYPE_REPLACE.setOpen(true);
/*     */     }
/*     */     
/* 681 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.set_biome"))) {
/* 682 */       EditorWindowType.SET_BIOME.setOpen(true);
/*     */     }
/*     */     
/* 685 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.autoshade"))) {
/* 686 */       EditorWindowType.AUTOSHADE.setOpen(true);
/*     */     }
/*     */     
/* 689 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.drain"))) {
/* 690 */       DrainOperation.drain();
/*     */     }
/*     */     
/* 693 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.waterlog"))) {
/* 694 */       WaterlogOperation.waterlog();
/*     */     }
/*     */     
/* 697 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.smoothsnow"))) {
/* 698 */       SmoothSnow.smoothSnow();
/*     */     }
/*     */     
/* 701 */     ImGui.separator();
/*     */     
/* 703 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.simulate_gravity"))) {
/* 704 */       SimulateGravityOperation.gravity();
/*     */     }
/* 706 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.trigger_updates"))) {
/* 707 */       UpdateBlocksOperation.updateBlocks();
/*     */     }
/*     */     
/* 710 */     ImGui.separator();
/*     */     
/* 712 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.hollow"))) {
/* 713 */       HollowOperation.hollow();
/*     */     }
/* 715 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.fill_gaps"))) {
/* 716 */       HollowOperation.fillGaps();
/*     */     }
/*     */     
/* 719 */     ImGui.separator();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 725 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.generate_colour_field"))) {
/* 726 */       GenerateColourFieldOperation.generateColourField();
/*     */     }
/*     */     
/* 729 */     ImGui.separator();
/*     */ 
/*     */     
/* 732 */     if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.mainmenu.operations.analyze"))) {
/* 733 */       EditorWindowType.ANALYZE.setOpen(true);
/*     */     }
/*     */ 
/*     */     
/* 737 */     if (ImGui.menuItem("Animated Rebuild...")) {
/* 738 */       EditorWindowType.ANIMATED_REBUILD.setOpen(true);
/*     */     }
/* 740 */     ImGuiHelper.tooltip("Gradually rebuilds a selection block-by-block. This feature is intended for content creators making video showcases of a build");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 746 */     if (menu) {
/* 747 */       ImGui.endMenu();
/*     */     } else {
/* 749 */       ImGui.endPopup();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\MainMenuBar.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */