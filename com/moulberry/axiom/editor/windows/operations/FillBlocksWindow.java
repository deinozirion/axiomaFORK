/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.editor.widgets.BlockStateWidget;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FillBlocksWindow
/*    */ {
/* 17 */   private static final BlockStateWidget blockStateWidget = new BlockStateWidget(class_2246.field_10340);
/* 18 */   private static int[] typeSelected = new int[] { 0 };
/* 19 */   private static int width = -1;
/* 20 */   private static float propertiesWidth = -1.0F;
/*    */   
/*    */   public static void setFillType(int fillType) {
/* 23 */     typeSelected[0] = fillType;
/*    */   }
/*    */   
/*    */   public static void render(BlockList blockList) {
/*    */     // Byte code:
/*    */     //   0: getstatic com/moulberry/axiom/editor/EditorWindowType.FILL : Lcom/moulberry/axiom/editor/EditorWindowType;
/*    */     //   3: invokevirtual isOpen : ()Z
/*    */     //   6: ifne -> 14
/*    */     //   9: iconst_m1
/*    */     //   10: putstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   13: return
/*    */     //   14: getstatic com/moulberry/axiom/editor/EditorWindowType.FILL : Lcom/moulberry/axiom/editor/EditorWindowType;
/*    */     //   17: ldc '###Fill'
/*    */     //   19: iconst_1
/*    */     //   20: invokevirtual begin : (Ljava/lang/String;Z)Z
/*    */     //   23: ifeq -> 414
/*    */     //   26: invokestatic isWindowDocked : ()Z
/*    */     //   29: istore_1
/*    */     //   30: bipush #6
/*    */     //   32: anewarray java/lang/String
/*    */     //   35: dup
/*    */     //   36: iconst_0
/*    */     //   37: ldc 'axiom.editorui.window.fill.all'
/*    */     //   39: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   42: aastore
/*    */     //   43: dup
/*    */     //   44: iconst_1
/*    */     //   45: ldc 'axiom.editorui.window.fill.inside'
/*    */     //   47: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   50: aastore
/*    */     //   51: dup
/*    */     //   52: iconst_2
/*    */     //   53: ldc 'axiom.editorui.window.fill.outline'
/*    */     //   55: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   58: aastore
/*    */     //   59: dup
/*    */     //   60: iconst_3
/*    */     //   61: ldc 'axiom.editorui.window.fill.walls'
/*    */     //   63: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   66: aastore
/*    */     //   67: dup
/*    */     //   68: iconst_4
/*    */     //   69: ldc 'axiom.editorui.window.fill.top'
/*    */     //   71: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   74: aastore
/*    */     //   75: dup
/*    */     //   76: iconst_5
/*    */     //   77: ldc 'axiom.editorui.window.fill.bottom'
/*    */     //   79: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   82: aastore
/*    */     //   83: astore_2
/*    */     //   84: ldc 52.0
/*    */     //   86: invokestatic getUiScale : ()F
/*    */     //   89: fmul
/*    */     //   90: f2i
/*    */     //   91: istore_3
/*    */     //   92: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   95: iconst_m1
/*    */     //   96: if_icmpne -> 181
/*    */     //   99: aload_2
/*    */     //   100: astore #4
/*    */     //   102: aload #4
/*    */     //   104: arraylength
/*    */     //   105: istore #5
/*    */     //   107: iconst_0
/*    */     //   108: istore #6
/*    */     //   110: iload #6
/*    */     //   112: iload #5
/*    */     //   114: if_icmpge -> 146
/*    */     //   117: aload #4
/*    */     //   119: iload #6
/*    */     //   121: aaload
/*    */     //   122: astore #7
/*    */     //   124: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   127: i2f
/*    */     //   128: aload #7
/*    */     //   130: invokestatic calcTextWidth : (Ljava/lang/String;)F
/*    */     //   133: invokestatic max : (FF)F
/*    */     //   136: f2i
/*    */     //   137: putstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   140: iinc #6, 1
/*    */     //   143: goto -> 110
/*    */     //   146: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   149: invokestatic getFrameHeight : ()F
/*    */     //   152: invokestatic getStyle : ()Limgui/ImGuiStyle;
/*    */     //   155: invokevirtual getFramePaddingX : ()F
/*    */     //   158: fconst_2
/*    */     //   159: fmul
/*    */     //   160: fadd
/*    */     //   161: f2d
/*    */     //   162: invokestatic ceil : (D)D
/*    */     //   165: d2i
/*    */     //   166: iadd
/*    */     //   167: putstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   170: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   173: iload_3
/*    */     //   174: if_icmpge -> 181
/*    */     //   177: iload_3
/*    */     //   178: putstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   181: iload_1
/*    */     //   182: ifeq -> 191
/*    */     //   185: invokestatic getContentRegionAvailX : ()F
/*    */     //   188: goto -> 201
/*    */     //   191: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.propertiesWidth : F
/*    */     //   194: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.width : I
/*    */     //   197: i2f
/*    */     //   198: invokestatic max : (FF)F
/*    */     //   201: fstore #4
/*    */     //   203: fload #4
/*    */     //   205: invokestatic setNextItemWidth : (F)V
/*    */     //   208: ldc '##SectionType'
/*    */     //   210: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.typeSelected : [I
/*    */     //   213: aload_2
/*    */     //   214: invokestatic combo : (Ljava/lang/String;[I[Ljava/lang/String;)Z
/*    */     //   217: pop
/*    */     //   218: invokestatic getCursorPosX : ()F
/*    */     //   221: fload #4
/*    */     //   223: iload_3
/*    */     //   224: i2f
/*    */     //   225: fsub
/*    */     //   226: fconst_2
/*    */     //   227: fdiv
/*    */     //   228: fadd
/*    */     //   229: invokestatic setCursorPosX : (F)V
/*    */     //   232: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.blockStateWidget : Lcom/moulberry/axiom/editor/widgets/BlockStateWidget;
/*    */     //   235: aload_0
/*    */     //   236: ldc 'Block'
/*    */     //   238: invokevirtual renderBlockSwitcher : (Lcom/moulberry/axiom/editor/BlockList;Ljava/lang/String;)V
/*    */     //   241: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.blockStateWidget : Lcom/moulberry/axiom/editor/widgets/BlockStateWidget;
/*    */     //   244: invokevirtual hasEditableProperties : ()Z
/*    */     //   247: ifeq -> 270
/*    */     //   250: ldc 'axiom.widget.block_properties'
/*    */     //   252: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   255: invokestatic textDisabled : (Ljava/lang/String;)V
/*    */     //   258: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.blockStateWidget : Lcom/moulberry/axiom/editor/widgets/BlockStateWidget;
/*    */     //   261: ldc 'Block'
/*    */     //   263: iload_1
/*    */     //   264: invokevirtual renderPropertySettings : (Ljava/lang/String;Z)F
/*    */     //   267: putstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.propertiesWidth : F
/*    */     //   270: invokestatic getSelectionBuffer : ()Lcom/moulberry/axiom/clipboard/SelectionBuffer;
/*    */     //   273: invokeinterface isEmpty : ()Z
/*    */     //   278: istore #5
/*    */     //   280: iload #5
/*    */     //   282: ifeq -> 288
/*    */     //   285: invokestatic beginDisabled : ()V
/*    */     //   288: ldc 'axiom.editorui.window.fill.do_fill'
/*    */     //   290: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   293: fload #4
/*    */     //   295: fconst_0
/*    */     //   296: invokestatic button : (Ljava/lang/String;FF)Z
/*    */     //   299: ifeq -> 406
/*    */     //   302: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.typeSelected : [I
/*    */     //   305: iconst_0
/*    */     //   306: iaload
/*    */     //   307: tableswitch default -> 380, 0 -> 344, 1 -> 350, 2 -> 356, 3 -> 362, 4 -> 368, 5 -> 374
/*    */     //   344: getstatic com/moulberry/axiom/operations/FillOperation.FILL_ALL : I
/*    */     //   347: goto -> 388
/*    */     //   350: getstatic com/moulberry/axiom/operations/FillOperation.FILL_INSIDE : I
/*    */     //   353: goto -> 388
/*    */     //   356: getstatic com/moulberry/axiom/operations/FillOperation.FILL_EXTERIOR : I
/*    */     //   359: goto -> 388
/*    */     //   362: getstatic com/moulberry/axiom/operations/FillOperation.FILL_WALLS : I
/*    */     //   365: goto -> 388
/*    */     //   368: getstatic com/moulberry/axiom/operations/FillOperation.FILL_CEILING : I
/*    */     //   371: goto -> 388
/*    */     //   374: getstatic com/moulberry/axiom/operations/FillOperation.FILL_FLOOR : I
/*    */     //   377: goto -> 388
/*    */     //   380: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*    */     //   383: dup
/*    */     //   384: invokespecial <init> : ()V
/*    */     //   387: athrow
/*    */     //   388: istore #6
/*    */     //   390: getstatic com/moulberry/axiom/editor/windows/operations/FillBlocksWindow.blockStateWidget : Lcom/moulberry/axiom/editor/widgets/BlockStateWidget;
/*    */     //   393: invokevirtual getBlockState : ()Lcom/moulberry/axiom/custom_blocks/CustomBlockState;
/*    */     //   396: invokeinterface getVanillaState : ()Lnet/minecraft/class_2680;
/*    */     //   401: iload #6
/*    */     //   403: invokestatic fill : (Lnet/minecraft/class_2680;I)V
/*    */     //   406: iload #5
/*    */     //   408: ifeq -> 414
/*    */     //   411: invokestatic endDisabled : ()V
/*    */     //   414: getstatic com/moulberry/axiom/editor/EditorWindowType.FILL : Lcom/moulberry/axiom/editor/EditorWindowType;
/*    */     //   417: invokevirtual end : ()V
/*    */     //   420: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #27	-> 0
/*    */     //   #28	-> 9
/*    */     //   #29	-> 13
/*    */     //   #32	-> 14
/*    */     //   #33	-> 26
/*    */     //   #35	-> 30
/*    */     //   #36	-> 39
/*    */     //   #37	-> 47
/*    */     //   #38	-> 55
/*    */     //   #39	-> 63
/*    */     //   #40	-> 71
/*    */     //   #41	-> 79
/*    */     //   #44	-> 84
/*    */     //   #46	-> 92
/*    */     //   #47	-> 99
/*    */     //   #48	-> 124
/*    */     //   #47	-> 140
/*    */     //   #50	-> 146
/*    */     //   #51	-> 170
/*    */     //   #54	-> 181
/*    */     //   #56	-> 203
/*    */     //   #57	-> 208
/*    */     //   #59	-> 218
/*    */     //   #60	-> 232
/*    */     //   #62	-> 241
/*    */     //   #63	-> 250
/*    */     //   #64	-> 258
/*    */     //   #67	-> 270
/*    */     //   #68	-> 280
/*    */     //   #69	-> 288
/*    */     //   #70	-> 302
/*    */     //   #71	-> 344
/*    */     //   #72	-> 350
/*    */     //   #73	-> 356
/*    */     //   #74	-> 362
/*    */     //   #75	-> 368
/*    */     //   #76	-> 374
/*    */     //   #77	-> 380
/*    */     //   #79	-> 390
/*    */     //   #81	-> 406
/*    */     //   #84	-> 414
/*    */     //   #85	-> 420
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   124	16	7	type	Ljava/lang/String;
/*    */     //   390	16	6	flags	I
/*    */     //   30	384	1	docked	Z
/*    */     //   84	330	2	typeStrings	[Ljava/lang/String;
/*    */     //   92	322	3	buttonWidth	I
/*    */     //   203	211	4	currWidth	F
/*    */     //   280	134	5	disable	Z
/*    */     //   0	421	0	blockList	Lcom/moulberry/axiom/editor/BlockList;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\FillBlocksWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */