/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Future;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MagicSelectTool
/*     */   implements Tool
/*     */ {
/*  35 */   private final ChunkedBooleanRegion booleanRegion = new ChunkedBooleanRegion();
/*     */   
/*  37 */   private class_2338 lastTargetBlock = null;
/*  38 */   private Future<MagicSelectionTask> livePreviewFuture = null;
/*     */ 
/*     */   
/*  41 */   private int[] compareMode = new int[] { 0 };
/*  42 */   private final float[] limit = new float[] { 100000.0F };
/*  43 */   private final int[] range = new int[] { 1 };
/*     */   
/*     */   private boolean maskSurface = false;
/*     */   
/*     */   private boolean propagateUp = true;
/*     */   private boolean propagateDown = true;
/*     */   private boolean propagateHorizontal = true;
/*     */   private boolean propagateCorners = true;
/*  51 */   private final int[] mode = new int[] { 1 };
/*     */   
/*     */   private static final int MODE_REPLACE = 0;
/*     */   private static final int MODE_ADD = 1;
/*     */   private static final int MODE_SUBTRACT = 2;
/*     */   private static final int MODE_INTERSECT = 3;
/*     */   
/*     */   public void reset() {
/*  59 */     this.booleanRegion.clear();
/*     */     
/*  61 */     this.lastTargetBlock = null;
/*  62 */     if (this.livePreviewFuture != null) {
/*  63 */       this.livePreviewFuture.cancel(true);
/*  64 */       this.livePreviewFuture = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  70 */     if (action != UserAction.RIGHT_MOUSE) return UserAction.ActionResult.NOT_HANDLED; 
/*  71 */     rightClick();
/*  72 */     return UserAction.ActionResult.USED_STOP;
/*     */   }
/*     */   
/*     */   private int getPropagationFlags() {
/*  76 */     int flags = 0;
/*  77 */     if (this.propagateUp) {
/*  78 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_UP;
/*     */     }
/*  80 */     if (this.propagateDown) {
/*  81 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_DOWN;
/*     */     }
/*  83 */     if (this.propagateHorizontal) {
/*  84 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_HORIZONTAL;
/*     */     }
/*  86 */     if (this.propagateCorners) {
/*  87 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_CORNERS;
/*     */     }
/*  89 */     return flags;
/*     */   }
/*     */   public void rightClick() {
/*     */     MagicSelectionTask task;
/*  93 */     RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  94 */     if (result == null)
/*     */       return; 
/*  96 */     class_2338 position = result.getBlockPos();
/*  97 */     this.lastTargetBlock = position;
/*  98 */     class_638 world = (class_310.method_1551()).field_1687;
/*     */     
/* 100 */     PositionSet positionSet = new PositionSet();
/*     */     
/* 102 */     MaskElement maskElement = MaskManager.getSelectionMask();
/*     */ 
/*     */     
/* 105 */     if (this.range[0] > 1) {
/* 106 */       task = new MagicSelectionRangedTask(positionSet, (class_1937)world, position, this.compareMode[0], maskElement, this.range[0], getPropagationFlags());
/* 107 */     } else if (this.maskSurface) {
/* 108 */       task = new MagicSelectionSurfaceTask(positionSet, (class_1937)world, position, this.compareMode[0], maskElement, getPropagationFlags());
/*     */     } else {
/* 110 */       task = new MagicSelectionTask(positionSet, (class_1937)world, position, this.compareMode[0], maskElement, getPropagationFlags());
/*     */     } 
/* 112 */     task.fill((int)this.limit[0]);
/*     */     
/* 114 */     if (positionSet.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 118 */     switch (this.mode[0]) { default:
/* 119 */         throw new FaultyImplementationError();
/*     */       case 0:
/* 121 */         Selection.clearSelection();
/* 122 */         Selection.addSet(positionSet); return;
/*     */       case 1:
/* 124 */         Selection.addSet(positionSet); return;
/* 125 */       case 2: Selection.subtractSet(positionSet); return;
/* 126 */       case 3: break; }  Selection.intersectSet(positionSet);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 132 */     if (Tool.getLookDirection() == null) {
/* 133 */       Selection.render(camera, time, matrices, projection, 7);
/*     */       return;
/*     */     } 
/* 136 */     Selection.render(camera, time, matrices, projection, 4);
/*     */ 
/*     */     
/* 139 */     if (this.livePreviewFuture != null && this.livePreviewFuture.isDone()) {
/*     */       try {
/* 141 */         MagicSelectionTask task = this.livePreviewFuture.get();
/*     */         
/* 143 */         if (Tool.isMouseDown(1) && Selection.getSelectionBuffer().size() + task.positionSet.count() < 1048576) {
/* 144 */           switch (this.mode[0]) { default:
/* 145 */               throw new FaultyImplementationError();
/*     */             case 0:
/* 147 */               Selection.clearSelection();
/* 148 */               Selection.setBuffer(Selection.getSelectionBuffer().addSet(task.positionSet, true)); break;
/*     */             case 1:
/* 150 */               Selection.setBuffer(Selection.getSelectionBuffer().addSet(task.positionSet, false)); break;
/* 151 */             case 2: Selection.setBuffer(Selection.getSelectionBuffer().subtractSet(task.positionSet, false)); break;
/* 152 */             case 3: Selection.setBuffer(Selection.getSelectionBuffer().intersectSet(task.positionSet, false));
/*     */               break; }
/*     */         
/*     */         }
/* 156 */         this.booleanRegion.clear();
/* 157 */         Objects.requireNonNull(this.booleanRegion); task.positionSet.forEach(this.booleanRegion::add);
/* 158 */         this.livePreviewFuture = null;
/* 159 */       } catch (InterruptedException|java.util.concurrent.ExecutionException e) {
/* 160 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */     
/* 164 */     if (this.livePreviewFuture == null) {
/* 165 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 166 */       if (result == null) {
/*     */         return;
/*     */       }
/*     */       
/* 170 */       if (!result.getBlockPos().equals(this.lastTargetBlock)) {
/* 171 */         MagicSelectionTask task; this.lastTargetBlock = result.getBlockPos();
/* 172 */         class_2338 position = result.getBlockPos();
/* 173 */         class_638 world = (class_310.method_1551()).field_1687;
/*     */         
/* 175 */         MaskElement maskElement = MaskManager.getSelectionMask();
/*     */ 
/*     */         
/* 178 */         if (this.range[0] > 1) {
/* 179 */           task = new MagicSelectionRangedTask(new PositionSet(), (class_1937)world, position, this.compareMode[0], maskElement, this.range[0], getPropagationFlags());
/* 180 */         } else if (this.maskSurface) {
/* 181 */           task = new MagicSelectionSurfaceTask(new PositionSet(), (class_1937)world, position, this.compareMode[0], maskElement, getPropagationFlags());
/*     */         } else {
/* 183 */           task = new MagicSelectionTask(new PositionSet(), (class_1937)world, position, this.compareMode[0], maskElement, getPropagationFlags());
/*     */         } 
/* 185 */         this.livePreviewFuture = Tool.sharedPoolThreadExecutor.submit(() -> {
/*     */               task.fill((int)this.limit[0]);
/*     */               
/*     */               return task;
/*     */             });
/*     */       } 
/*     */     } 
/* 192 */     this.booleanRegion.render(camera, class_243.field_1353, matrices, projection, time, 3);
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
/*     */   public void displayImguiOptions() {
/*     */     // Byte code:
/*     */     //   0: ldc_w 'axiom.tool.magic_select'
/*     */     //   3: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   6: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   9: ldc_w 'axiom.tool.magic_select.compare_mode'
/*     */     //   12: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   15: aload_0
/*     */     //   16: getfield compareMode : [I
/*     */     //   19: iconst_5
/*     */     //   20: anewarray java/lang/String
/*     */     //   23: dup
/*     */     //   24: iconst_0
/*     */     //   25: ldc_w 'axiom.tool.magic_select.compare_block'
/*     */     //   28: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   31: aastore
/*     */     //   32: dup
/*     */     //   33: iconst_1
/*     */     //   34: ldc_w 'axiom.tool.magic_select.compare_blockstate'
/*     */     //   37: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   40: aastore
/*     */     //   41: dup
/*     */     //   42: iconst_2
/*     */     //   43: ldc_w 'axiom.tool.magic_select.compare_solid'
/*     */     //   46: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   49: aastore
/*     */     //   50: dup
/*     */     //   51: iconst_3
/*     */     //   52: ldc_w 'axiom.tool.magic_select.compare_material'
/*     */     //   55: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   58: aastore
/*     */     //   59: dup
/*     */     //   60: iconst_4
/*     */     //   61: ldc_w 'axiom.tool.magic_select.compare_any'
/*     */     //   64: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   67: aastore
/*     */     //   68: invokestatic combo : (Ljava/lang/String;[I[Ljava/lang/String;)Z
/*     */     //   71: pop
/*     */     //   72: aload_0
/*     */     //   73: getfield compareMode : [I
/*     */     //   76: iconst_0
/*     */     //   77: iaload
/*     */     //   78: tableswitch default -> 142, 0 -> 112, 1 -> 118, 2 -> 124, 3 -> 130, 4 -> 136
/*     */     //   112: ldc_w 'Matches the same block, ignoring block properties'
/*     */     //   115: goto -> 150
/*     */     //   118: ldc_w 'Matches the same blockstate, checking block properties'
/*     */     //   121: goto -> 150
/*     */     //   124: ldc_w 'Matches all solid blocks'
/*     */     //   127: goto -> 150
/*     */     //   130: ldc_w 'Matches blocks that have the same material (eg. cobblestone includes Cobblestone, Cobblestone Stairs, Cobblestone Walls, etc.)'
/*     */     //   133: goto -> 150
/*     */     //   136: ldc_w 'Matches all non-air blocks'
/*     */     //   139: goto -> 150
/*     */     //   142: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   145: dup
/*     */     //   146: invokespecial <init> : ()V
/*     */     //   149: athrow
/*     */     //   150: astore_1
/*     */     //   151: aload_1
/*     */     //   152: invokestatic tooltip : (Ljava/lang/String;)V
/*     */     //   155: ldc_w 'axiom.tool.generic.limit'
/*     */     //   158: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   161: aload_0
/*     */     //   162: getfield limit : [F
/*     */     //   165: fconst_2
/*     */     //   166: ldc_w 1000000.0
/*     */     //   169: ldc_w '%'.0f'
/*     */     //   172: bipush #32
/*     */     //   174: invokestatic sliderFloat : (Ljava/lang/String;[FFFLjava/lang/String;I)Z
/*     */     //   177: pop
/*     */     //   178: ldc_w 'axiom.tool.magic_select.range'
/*     */     //   181: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   184: aload_0
/*     */     //   185: getfield range : [I
/*     */     //   188: iconst_1
/*     */     //   189: iconst_5
/*     */     //   190: invokestatic sliderInt : (Ljava/lang/String;[III)Z
/*     */     //   193: pop
/*     */     //   194: aload_0
/*     */     //   195: getfield range : [I
/*     */     //   198: iconst_0
/*     */     //   199: iaload
/*     */     //   200: iconst_1
/*     */     //   201: if_icmpgt -> 236
/*     */     //   204: ldc_w 'axiom.tool.generic.surface_only'
/*     */     //   207: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   210: aload_0
/*     */     //   211: getfield maskSurface : Z
/*     */     //   214: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   217: ifeq -> 236
/*     */     //   220: aload_0
/*     */     //   221: aload_0
/*     */     //   222: getfield maskSurface : Z
/*     */     //   225: ifne -> 232
/*     */     //   228: iconst_1
/*     */     //   229: goto -> 233
/*     */     //   232: iconst_0
/*     */     //   233: putfield maskSurface : Z
/*     */     //   236: ldc_w 'Up'
/*     */     //   239: aload_0
/*     */     //   240: getfield propagateUp : Z
/*     */     //   243: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   246: ifeq -> 265
/*     */     //   249: aload_0
/*     */     //   250: aload_0
/*     */     //   251: getfield propagateUp : Z
/*     */     //   254: ifne -> 261
/*     */     //   257: iconst_1
/*     */     //   258: goto -> 262
/*     */     //   261: iconst_0
/*     */     //   262: putfield propagateUp : Z
/*     */     //   265: invokestatic sameLine : ()V
/*     */     //   268: ldc_w 'Down'
/*     */     //   271: aload_0
/*     */     //   272: getfield propagateDown : Z
/*     */     //   275: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   278: ifeq -> 297
/*     */     //   281: aload_0
/*     */     //   282: aload_0
/*     */     //   283: getfield propagateDown : Z
/*     */     //   286: ifne -> 293
/*     */     //   289: iconst_1
/*     */     //   290: goto -> 294
/*     */     //   293: iconst_0
/*     */     //   294: putfield propagateDown : Z
/*     */     //   297: ldc_w 'Horizontal'
/*     */     //   300: aload_0
/*     */     //   301: getfield propagateHorizontal : Z
/*     */     //   304: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   307: ifeq -> 326
/*     */     //   310: aload_0
/*     */     //   311: aload_0
/*     */     //   312: getfield propagateHorizontal : Z
/*     */     //   315: ifne -> 322
/*     */     //   318: iconst_1
/*     */     //   319: goto -> 323
/*     */     //   322: iconst_0
/*     */     //   323: putfield propagateHorizontal : Z
/*     */     //   326: aload_0
/*     */     //   327: getfield range : [I
/*     */     //   330: iconst_0
/*     */     //   331: iaload
/*     */     //   332: iconst_1
/*     */     //   333: if_icmple -> 344
/*     */     //   336: aload_0
/*     */     //   337: iconst_1
/*     */     //   338: putfield propagateCorners : Z
/*     */     //   341: goto -> 391
/*     */     //   344: aload_0
/*     */     //   345: getfield propagateHorizontal : Z
/*     */     //   348: ifne -> 359
/*     */     //   351: aload_0
/*     */     //   352: iconst_0
/*     */     //   353: putfield propagateCorners : Z
/*     */     //   356: goto -> 391
/*     */     //   359: invokestatic sameLine : ()V
/*     */     //   362: ldc_w 'Corners'
/*     */     //   365: aload_0
/*     */     //   366: getfield propagateCorners : Z
/*     */     //   369: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   372: ifeq -> 391
/*     */     //   375: aload_0
/*     */     //   376: aload_0
/*     */     //   377: getfield propagateCorners : Z
/*     */     //   380: ifne -> 387
/*     */     //   383: iconst_1
/*     */     //   384: goto -> 388
/*     */     //   387: iconst_0
/*     */     //   388: putfield propagateCorners : Z
/*     */     //   391: ldc_w 'axiom.tool.selection'
/*     */     //   394: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   397: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   400: ldc_w 'axiom.tool.selection.mode'
/*     */     //   403: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   406: aload_0
/*     */     //   407: getfield mode : [I
/*     */     //   410: iconst_4
/*     */     //   411: anewarray java/lang/String
/*     */     //   414: dup
/*     */     //   415: iconst_0
/*     */     //   416: ldc_w 'axiom.tool.selection.replace'
/*     */     //   419: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   422: aastore
/*     */     //   423: dup
/*     */     //   424: iconst_1
/*     */     //   425: ldc_w 'axiom.tool.selection.add'
/*     */     //   428: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   431: aastore
/*     */     //   432: dup
/*     */     //   433: iconst_2
/*     */     //   434: ldc_w 'axiom.tool.selection.subtract'
/*     */     //   437: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   440: aastore
/*     */     //   441: dup
/*     */     //   442: iconst_3
/*     */     //   443: ldc_w 'axiom.tool.selection.intersect'
/*     */     //   446: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   449: aastore
/*     */     //   450: invokestatic combo : (Ljava/lang/String;[I[Ljava/lang/String;)Z
/*     */     //   453: pop
/*     */     //   454: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #197	-> 0
/*     */     //   #199	-> 9
/*     */     //   #200	-> 28
/*     */     //   #201	-> 37
/*     */     //   #202	-> 46
/*     */     //   #203	-> 55
/*     */     //   #204	-> 64
/*     */     //   #199	-> 68
/*     */     //   #207	-> 72
/*     */     //   #208	-> 112
/*     */     //   #209	-> 118
/*     */     //   #210	-> 124
/*     */     //   #211	-> 130
/*     */     //   #212	-> 136
/*     */     //   #213	-> 142
/*     */     //   #216	-> 151
/*     */     //   #218	-> 155
/*     */     //   #220	-> 178
/*     */     //   #222	-> 194
/*     */     //   #223	-> 204
/*     */     //   #224	-> 220
/*     */     //   #228	-> 236
/*     */     //   #229	-> 249
/*     */     //   #231	-> 265
/*     */     //   #232	-> 268
/*     */     //   #233	-> 281
/*     */     //   #236	-> 297
/*     */     //   #237	-> 310
/*     */     //   #239	-> 326
/*     */     //   #240	-> 336
/*     */     //   #241	-> 344
/*     */     //   #242	-> 351
/*     */     //   #244	-> 359
/*     */     //   #245	-> 362
/*     */     //   #246	-> 375
/*     */     //   #250	-> 391
/*     */     //   #251	-> 400
/*     */     //   #252	-> 419
/*     */     //   #253	-> 428
/*     */     //   #254	-> 437
/*     */     //   #255	-> 446
/*     */     //   #251	-> 450
/*     */     //   #257	-> 454
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	455	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectTool;
/*     */     //   151	304	1	tooltip	Ljava/lang/String;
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
/*     */   public String name() {
/* 261 */     return AxiomI18n.get("axiom.tool.magic_select");
/*     */   }
/*     */ 
/*     */   
/*     */   public Tutorial getTutorial() {
/* 266 */     return Tutorial.MAGIC_SELECT_TOOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 271 */     tag.method_10567("CompareMode", (byte)this.compareMode[0]);
/* 272 */     tag.method_10569("Limit", (int)this.limit[0]);
/* 273 */     tag.method_10569("Range", this.range[0]);
/* 274 */     tag.method_10556("SurfaceOnly", this.maskSurface);
/* 275 */     tag.method_10567("SelectionMode", (byte)this.mode[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 280 */     this.compareMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "CompareMode", 0);
/* 281 */     this.limit[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Limit", 100000);
/* 282 */     this.range[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Range", 1);
/* 283 */     this.maskSurface = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "SurfaceOnly", false);
/* 284 */     this.mode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "SelectionMode", 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 289 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 294 */     return "magic_select";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 299 */     return 77;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 304 */     return EnumSet.of(AxiomPermission.TOOL_MAGICSELECT);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */