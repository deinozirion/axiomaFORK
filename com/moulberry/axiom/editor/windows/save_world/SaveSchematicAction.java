/*     */ package com.moulberry.axiom.editor.windows.save_world;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.BlockEntityMap;
/*     */ import com.moulberry.axiom.capabilities.ReplaceMode;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.downgrade.DowngradeVersion;
/*     */ import com.moulberry.axiom.downgrade.Downgrader;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.zip.GZIPOutputStream;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2259;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2479;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2495;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2591;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_7923;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SaveSchematicAction {
/*     */   private final Path path;
/*     */   private final ChunkedBlockRegion blockRegion;
/*     */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*     */   private final int minX;
/*     */   private final int minY;
/*     */   private final int minZ;
/*     */   private final int maxX;
/*     */   private final int maxY;
/*     */   private final int maxZ;
/*     */   private final String serializedAir;
/*     */   private final String name;
/*     */   private final String author;
/*     */   @Nullable
/*     */   private final class_2487 additionalSchematicData;
/*     */   private boolean finished = false;
/*     */   private int index;
/*     */   private final class_2540 blockData;
/*     */   private final Object2IntMap<String> paletteMap;
/*     */   private final List<String> paletteList;
/*     */   private final byte[] legacyBlockIds;
/*     */   private final byte[] legacyBlockData;
/*  71 */   private final Map<class_2680, String> serializedMap = new HashMap<>();
/*     */   
/*     */   private final Downgrader downgrader;
/*     */   
/*     */   private final DowngradeVersion downgradeVersion;
/*     */   private final boolean isLegacy;
/*  77 */   private final Map<class_2248, ConflictResolution> conflictResolutionForBlock = new HashMap<>();
/*  78 */   private final Map<class_2248, CustomBlock> otherBlockForBlock = new HashMap<>();
/*  79 */   private ConflictResolution doesntExistResolution = null;
/*  80 */   private ConflictResolution substituteResolution = null;
/*     */   
/*  82 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   private boolean doThisForAllConflicts = false;
/*  84 */   private class_2680 promptBlockState = null;
/*  85 */   private Set<class_2680> promptWriteSerialized = new HashSet<>();
/*  86 */   private String promptDowngrade = null;
/*  87 */   private int promptType = -1;
/*     */   private static final Map<String, String> REVERSE_BLOCK_ENTITY_ID_FIX_MAP;
/*     */   
/*     */   public SaveSchematicAction(Path path, ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, DowngradeVersion downgradeVersion, String name, String author, @Nullable class_2487 additionalSchematicData) {
/*  91 */     this.path = path;
/*  92 */     this.blockRegion = blockRegion;
/*  93 */     this.blockEntities = blockEntities;
/*  94 */     this.name = name;
/*  95 */     this.author = author;
/*  96 */     this.additionalSchematicData = additionalSchematicData;
/*     */     
/*  98 */     this.minX = this.blockRegion.min().method_10263();
/*  99 */     this.minY = this.blockRegion.min().method_10264();
/* 100 */     this.minZ = this.blockRegion.min().method_10260();
/* 101 */     this.maxX = this.blockRegion.max().method_10263();
/* 102 */     this.maxY = this.blockRegion.max().method_10264();
/* 103 */     this.maxZ = this.blockRegion.max().method_10260();
/*     */     
/* 105 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/* 106 */     if (downgradeVersion == null || (downgradeVersion.getMinDataVersion() <= currentDataVersion && currentDataVersion <= downgradeVersion.getMaxDataVersion())) {
/* 107 */       this.downgrader = null;
/* 108 */       this.downgradeVersion = null;
/* 109 */       this.serializedAir = class_2259.method_9685(class_2246.field_10124.method_9564());
/*     */     } else {
/* 111 */       this.downgrader = new Downgrader(downgradeVersion);
/* 112 */       this.downgradeVersion = downgradeVersion;
/* 113 */       String serializedAir = this.downgrader.downgrade(class_2259.method_9685(class_2246.field_10124.method_9564()));
/* 114 */       if (serializedAir != null && serializedAir.startsWith("?")) serializedAir = serializedAir.substring(1); 
/* 115 */       if (serializedAir == null || serializedAir.isEmpty()) {
/* 116 */         if (this.downgradeVersion.getMaxDataVersion() >= 1631) {
/* 117 */           serializedAir = class_2259.method_9685(class_2246.field_10124.method_9564());
/*     */         } else {
/* 119 */           serializedAir = "0";
/*     */         } 
/*     */       }
/* 122 */       this.serializedAir = serializedAir;
/*     */     } 
/*     */     
/* 125 */     if (this.downgradeVersion == null || this.downgradeVersion.getMaxDataVersion() >= 1631) {
/* 126 */       this.isLegacy = false;
/*     */       
/* 128 */       this.blockData = new class_2540(Unpooled.buffer());
/* 129 */       this.paletteMap = (Object2IntMap<String>)new Object2IntOpenHashMap();
/* 130 */       this.paletteList = new ArrayList<>();
/* 131 */       this.legacyBlockIds = null;
/* 132 */       this.legacyBlockData = null;
/*     */     } else {
/* 134 */       this.isLegacy = true;
/*     */       
/* 136 */       this.blockData = null;
/* 137 */       this.paletteMap = null;
/* 138 */       this.paletteList = null;
/*     */       
/* 140 */       int sizeX = this.maxX - this.minX + 1;
/* 141 */       int sizeY = this.maxY - this.minY + 1;
/* 142 */       int sizeZ = this.maxZ - this.minZ + 1;
/* 143 */       int count = sizeX * sizeY * sizeZ;
/*     */       
/* 145 */       this.legacyBlockIds = new byte[count];
/* 146 */       this.legacyBlockData = new byte[count];
/*     */     } 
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
/*     */   public boolean render() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield finished : Z
/*     */     //   4: ifeq -> 15
/*     */     //   7: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   10: dup
/*     */     //   11: invokespecial <init> : ()V
/*     */     //   14: athrow
/*     */     //   15: aload_0
/*     */     //   16: getfield promptType : I
/*     */     //   19: iflt -> 1025
/*     */     //   22: ldc_w '###ExportPrompt'
/*     */     //   25: invokestatic isPopupOpen : (Ljava/lang/String;)Z
/*     */     //   28: ifne -> 37
/*     */     //   31: ldc_w '###ExportPrompt'
/*     */     //   34: invokestatic openPopup : (Ljava/lang/String;)V
/*     */     //   37: aload_0
/*     */     //   38: getfield promptType : I
/*     */     //   41: iconst_1
/*     */     //   42: if_icmpne -> 60
/*     */     //   45: aload_0
/*     */     //   46: getfield downgradeVersion : Lcom/moulberry/axiom/downgrade/DowngradeVersion;
/*     */     //   49: invokevirtual getVersionString : ()Ljava/lang/String;
/*     */     //   52: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   57: goto -> 72
/*     */     //   60: aload_0
/*     */     //   61: getfield downgradeVersion : Lcom/moulberry/axiom/downgrade/DowngradeVersion;
/*     */     //   64: invokevirtual getVersionString : ()Ljava/lang/String;
/*     */     //   67: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   72: astore_1
/*     */     //   73: aload_1
/*     */     //   74: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   79: bipush #64
/*     */     //   81: invokestatic beginPopupModal : (Ljava/lang/String;I)Z
/*     */     //   84: ifeq -> 1022
/*     */     //   87: aconst_null
/*     */     //   88: astore_2
/*     */     //   89: aload_0
/*     */     //   90: getfield promptType : I
/*     */     //   93: ifeq -> 104
/*     */     //   96: aload_0
/*     */     //   97: getfield promptType : I
/*     */     //   100: iconst_2
/*     */     //   101: if_icmpne -> 649
/*     */     //   104: aload_0
/*     */     //   105: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   108: checkcast com/moulberry/axiom/custom_blocks/CustomBlockState
/*     */     //   111: iconst_0
/*     */     //   112: bipush #64
/*     */     //   114: invokestatic blockStateButton : (Lcom/moulberry/axiom/custom_blocks/CustomBlockState;II)Z
/*     */     //   117: pop
/*     */     //   118: aload_0
/*     */     //   119: getfield promptType : I
/*     */     //   122: iconst_2
/*     */     //   123: if_icmpne -> 139
/*     */     //   126: ldc_w 'Substitute'
/*     */     //   129: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   132: aload_0
/*     */     //   133: getfield promptDowngrade : Ljava/lang/String;
/*     */     //   136: invokestatic text : (Ljava/lang/String;)V
/*     */     //   139: ldc_w 'Actions'
/*     */     //   142: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   145: aload_0
/*     */     //   146: getfield promptType : I
/*     */     //   149: iconst_2
/*     */     //   150: if_icmpne -> 166
/*     */     //   153: ldc_w 'Replace with Substitute'
/*     */     //   156: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   159: ifeq -> 166
/*     */     //   162: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.REPLACE_WITH_SUBSTITUTE : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   165: astore_2
/*     */     //   166: ldc_w 'Replace with Air'
/*     */     //   169: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   172: ifeq -> 179
/*     */     //   175: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.REPLACE_WITH_AIR : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   178: astore_2
/*     */     //   179: aload_0
/*     */     //   180: getfield isLegacy : Z
/*     */     //   183: ifne -> 199
/*     */     //   186: ldc_w 'Force write anyways (dangerous!)'
/*     */     //   189: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   192: ifeq -> 199
/*     */     //   195: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.FORCE_WRITE_ANYWAYS : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   198: astore_2
/*     */     //   199: ldc_w 'Replace with other block'
/*     */     //   202: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   205: ifeq -> 215
/*     */     //   208: aload_0
/*     */     //   209: getfield selectBlockWidget : Lcom/moulberry/axiom/editor/widgets/SelectBlockWidget;
/*     */     //   212: invokevirtual open : ()V
/*     */     //   215: aload_0
/*     */     //   216: getfield selectBlockWidget : Lcom/moulberry/axiom/editor/widgets/SelectBlockWidget;
/*     */     //   219: ldc_w 'axiom.widget.select_block'
/*     */     //   222: invokestatic get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   225: invokestatic getBlockList : ()Lcom/moulberry/axiom/editor/BlockList;
/*     */     //   228: invokevirtual render : (Ljava/lang/String;Lcom/moulberry/axiom/editor/BlockList;)V
/*     */     //   231: aload_0
/*     */     //   232: getfield selectBlockWidget : Lcom/moulberry/axiom/editor/widgets/SelectBlockWidget;
/*     */     //   235: invokevirtual getResultState : ()Lcom/moulberry/axiom/custom_blocks/CustomBlockState;
/*     */     //   238: astore_3
/*     */     //   239: aload_3
/*     */     //   240: ifnull -> 614
/*     */     //   243: aload_0
/*     */     //   244: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   247: aload_0
/*     */     //   248: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   251: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   256: ifne -> 267
/*     */     //   259: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   262: dup
/*     */     //   263: invokespecial <init> : ()V
/*     */     //   266: athrow
/*     */     //   267: aload_0
/*     */     //   268: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   271: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   276: astore #4
/*     */     //   278: aload #4
/*     */     //   280: invokeinterface hasNext : ()Z
/*     */     //   285: ifeq -> 582
/*     */     //   288: aload #4
/*     */     //   290: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   295: checkcast net/minecraft/class_2680
/*     */     //   298: astore #5
/*     */     //   300: aload #5
/*     */     //   302: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   305: invokevirtual method_40142 : ()Lnet/minecraft/class_6880$class_6883;
/*     */     //   308: invokevirtual method_40237 : ()Lnet/minecraft/class_5321;
/*     */     //   311: invokevirtual method_29177 : ()Lnet/minecraft/class_2960;
/*     */     //   314: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   317: astore #6
/*     */     //   319: aload_3
/*     */     //   320: invokeinterface getVanillaState : ()Lnet/minecraft/class_2680;
/*     */     //   325: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   328: invokevirtual method_40142 : ()Lnet/minecraft/class_6880$class_6883;
/*     */     //   331: invokevirtual method_40237 : ()Lnet/minecraft/class_5321;
/*     */     //   334: invokevirtual method_29177 : ()Lnet/minecraft/class_2960;
/*     */     //   337: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   340: astore #7
/*     */     //   342: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */     //   345: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */     //   348: getfield customDowngradeSuggestions : Ljava/util/Map;
/*     */     //   351: aload #6
/*     */     //   353: aload #7
/*     */     //   355: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   360: pop
/*     */     //   361: aload_0
/*     */     //   362: getfield conflictResolutionForBlock : Ljava/util/Map;
/*     */     //   365: aload #5
/*     */     //   367: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   370: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.REPLACE_WITH_OTHER_BLOCK : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   373: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   378: pop
/*     */     //   379: aload_0
/*     */     //   380: getfield otherBlockForBlock : Ljava/util/Map;
/*     */     //   383: aload #5
/*     */     //   385: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   388: aload_3
/*     */     //   389: invokeinterface getCustomBlock : ()Lcom/moulberry/axiom/custom_blocks/CustomBlock;
/*     */     //   394: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   399: pop
/*     */     //   400: aload_3
/*     */     //   401: invokeinterface getVanillaState : ()Lnet/minecraft/class_2680;
/*     */     //   406: astore #8
/*     */     //   408: aload #5
/*     */     //   410: invokevirtual method_28501 : ()Ljava/util/Collection;
/*     */     //   413: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   418: astore #9
/*     */     //   420: aload #9
/*     */     //   422: invokeinterface hasNext : ()Z
/*     */     //   427: ifeq -> 472
/*     */     //   430: aload #9
/*     */     //   432: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   437: checkcast net/minecraft/class_2769
/*     */     //   440: astore #10
/*     */     //   442: aload #8
/*     */     //   444: aload #10
/*     */     //   446: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*     */     //   449: ifne -> 455
/*     */     //   452: goto -> 420
/*     */     //   455: aload #5
/*     */     //   457: checkcast com/moulberry/axiom/custom_blocks/CustomBlockState
/*     */     //   460: aload #8
/*     */     //   462: aload #10
/*     */     //   464: invokestatic copyProperty : (Lcom/moulberry/axiom/custom_blocks/CustomBlockState;Lnet/minecraft/class_2680;Lnet/minecraft/class_2769;)Lnet/minecraft/class_2680;
/*     */     //   467: astore #8
/*     */     //   469: goto -> 420
/*     */     //   472: aload_0
/*     */     //   473: getfield serializedMap : Ljava/util/Map;
/*     */     //   476: aload #8
/*     */     //   478: invokeinterface containsKey : (Ljava/lang/Object;)Z
/*     */     //   483: ifeq -> 526
/*     */     //   486: aload_0
/*     */     //   487: getfield serializedMap : Ljava/util/Map;
/*     */     //   490: aload #8
/*     */     //   492: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   497: checkcast java/lang/String
/*     */     //   500: astore #9
/*     */     //   502: aload #8
/*     */     //   504: aload #5
/*     */     //   506: if_acmpeq -> 579
/*     */     //   509: aload_0
/*     */     //   510: getfield serializedMap : Ljava/util/Map;
/*     */     //   513: aload #5
/*     */     //   515: aload #9
/*     */     //   517: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   522: pop
/*     */     //   523: goto -> 579
/*     */     //   526: aload_0
/*     */     //   527: aload #8
/*     */     //   529: invokevirtual tryDowngrade : (Lnet/minecraft/class_2680;)Ljava/lang/String;
/*     */     //   532: astore #9
/*     */     //   534: aload #9
/*     */     //   536: ifnonnull -> 544
/*     */     //   539: invokestatic endPopup : ()V
/*     */     //   542: iconst_0
/*     */     //   543: ireturn
/*     */     //   544: aload_0
/*     */     //   545: getfield serializedMap : Ljava/util/Map;
/*     */     //   548: aload #8
/*     */     //   550: aload #9
/*     */     //   552: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   557: pop
/*     */     //   558: aload #8
/*     */     //   560: aload #5
/*     */     //   562: if_acmpeq -> 579
/*     */     //   565: aload_0
/*     */     //   566: getfield serializedMap : Ljava/util/Map;
/*     */     //   569: aload #5
/*     */     //   571: aload #9
/*     */     //   573: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   578: pop
/*     */     //   579: goto -> 278
/*     */     //   582: aload_0
/*     */     //   583: iconst_m1
/*     */     //   584: putfield promptType : I
/*     */     //   587: aload_0
/*     */     //   588: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   591: invokeinterface clear : ()V
/*     */     //   596: aload_0
/*     */     //   597: aconst_null
/*     */     //   598: putfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   601: aload_0
/*     */     //   602: aconst_null
/*     */     //   603: putfield promptDowngrade : Ljava/lang/String;
/*     */     //   606: invokestatic endPopup : ()V
/*     */     //   609: aload_0
/*     */     //   610: invokevirtual run : ()Z
/*     */     //   613: ireturn
/*     */     //   614: ldc_w 'Do this for all conflicts'
/*     */     //   617: aload_0
/*     */     //   618: getfield doThisForAllConflicts : Z
/*     */     //   621: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   624: ifeq -> 643
/*     */     //   627: aload_0
/*     */     //   628: aload_0
/*     */     //   629: getfield doThisForAllConflicts : Z
/*     */     //   632: ifne -> 639
/*     */     //   635: iconst_1
/*     */     //   636: goto -> 640
/*     */     //   639: iconst_0
/*     */     //   640: putfield doThisForAllConflicts : Z
/*     */     //   643: invokestatic sameLine : ()V
/*     */     //   646: goto -> 790
/*     */     //   649: aload_0
/*     */     //   650: getfield promptType : I
/*     */     //   653: iconst_1
/*     */     //   654: if_icmpne -> 790
/*     */     //   657: aload_0
/*     */     //   658: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   661: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   664: invokevirtual method_40142 : ()Lnet/minecraft/class_6880$class_6883;
/*     */     //   667: invokevirtual method_40237 : ()Lnet/minecraft/class_5321;
/*     */     //   670: invokevirtual method_29177 : ()Lnet/minecraft/class_2960;
/*     */     //   673: invokevirtual method_12836 : ()Ljava/lang/String;
/*     */     //   676: astore_3
/*     */     //   677: aload_3
/*     */     //   678: ldc_w 'minecraft'
/*     */     //   681: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   684: ifne -> 699
/*     */     //   687: aload_3
/*     */     //   688: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   693: invokestatic text : (Ljava/lang/String;)V
/*     */     //   696: goto -> 705
/*     */     //   699: ldc_w 'This is likely an issue with Axiom.'
/*     */     //   702: invokestatic text : (Ljava/lang/String;)V
/*     */     //   705: aload_0
/*     */     //   706: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   709: checkcast com/moulberry/axiom/custom_blocks/CustomBlockState
/*     */     //   712: iconst_0
/*     */     //   713: bipush #64
/*     */     //   715: invokestatic blockStateButton : (Lcom/moulberry/axiom/custom_blocks/CustomBlockState;II)Z
/*     */     //   718: pop
/*     */     //   719: ldc_w 'Actions'
/*     */     //   722: invokestatic separatorWithText : (Ljava/lang/String;)V
/*     */     //   725: ldc_w 'Replace with Air'
/*     */     //   728: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   731: ifeq -> 738
/*     */     //   734: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.REPLACE_WITH_AIR : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   737: astore_2
/*     */     //   738: aload_0
/*     */     //   739: getfield isLegacy : Z
/*     */     //   742: ifne -> 758
/*     */     //   745: ldc_w 'Force write anyways (dangerous!)'
/*     */     //   748: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   751: ifeq -> 758
/*     */     //   754: getstatic com/moulberry/axiom/editor/windows/save_world/ConflictResolution.FORCE_WRITE_ANYWAYS : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   757: astore_2
/*     */     //   758: ldc_w 'Do this for all unknown blocks'
/*     */     //   761: aload_0
/*     */     //   762: getfield doThisForAllConflicts : Z
/*     */     //   765: invokestatic checkbox : (Ljava/lang/String;Z)Z
/*     */     //   768: ifeq -> 787
/*     */     //   771: aload_0
/*     */     //   772: aload_0
/*     */     //   773: getfield doThisForAllConflicts : Z
/*     */     //   776: ifne -> 783
/*     */     //   779: iconst_1
/*     */     //   780: goto -> 784
/*     */     //   783: iconst_0
/*     */     //   784: putfield doThisForAllConflicts : Z
/*     */     //   787: invokestatic sameLine : ()V
/*     */     //   790: ldc_w 'Cancel Export'
/*     */     //   793: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   796: ifeq -> 804
/*     */     //   799: invokestatic endPopup : ()V
/*     */     //   802: iconst_1
/*     */     //   803: ireturn
/*     */     //   804: invokestatic endPopup : ()V
/*     */     //   807: aload_2
/*     */     //   808: ifnonnull -> 813
/*     */     //   811: iconst_0
/*     */     //   812: ireturn
/*     */     //   813: getstatic com/moulberry/axiom/editor/windows/save_world/SaveSchematicAction$1.$SwitchMap$com$moulberry$axiom$editor$windows$save_world$ConflictResolution : [I
/*     */     //   816: aload_2
/*     */     //   817: invokevirtual ordinal : ()I
/*     */     //   820: iaload
/*     */     //   821: tableswitch default -> 852, 1 -> 860, 2 -> 867, 3 -> 874, 4 -> 884
/*     */     //   852: new java/lang/IncompatibleClassChangeError
/*     */     //   855: dup
/*     */     //   856: invokespecial <init> : ()V
/*     */     //   859: athrow
/*     */     //   860: aload_0
/*     */     //   861: getfield promptDowngrade : Ljava/lang/String;
/*     */     //   864: goto -> 892
/*     */     //   867: aload_0
/*     */     //   868: getfield serializedAir : Ljava/lang/String;
/*     */     //   871: goto -> 892
/*     */     //   874: aload_0
/*     */     //   875: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   878: invokestatic method_9685 : (Lnet/minecraft/class_2680;)Ljava/lang/String;
/*     */     //   881: goto -> 892
/*     */     //   884: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   887: dup
/*     */     //   888: invokespecial <init> : ()V
/*     */     //   891: athrow
/*     */     //   892: astore_3
/*     */     //   893: aload_0
/*     */     //   894: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   897: aload_0
/*     */     //   898: getfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   901: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   906: ifne -> 917
/*     */     //   909: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   912: dup
/*     */     //   913: invokespecial <init> : ()V
/*     */     //   916: athrow
/*     */     //   917: aload_0
/*     */     //   918: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   921: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   926: astore #4
/*     */     //   928: aload #4
/*     */     //   930: invokeinterface hasNext : ()Z
/*     */     //   935: ifeq -> 982
/*     */     //   938: aload #4
/*     */     //   940: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   945: checkcast net/minecraft/class_2680
/*     */     //   948: astore #5
/*     */     //   950: aload_0
/*     */     //   951: getfield serializedMap : Ljava/util/Map;
/*     */     //   954: aload #5
/*     */     //   956: aload_3
/*     */     //   957: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   962: pop
/*     */     //   963: aload_0
/*     */     //   964: getfield conflictResolutionForBlock : Ljava/util/Map;
/*     */     //   967: aload #5
/*     */     //   969: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*     */     //   972: aload_2
/*     */     //   973: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   978: pop
/*     */     //   979: goto -> 928
/*     */     //   982: aload_0
/*     */     //   983: getfield doThisForAllConflicts : Z
/*     */     //   986: ifeq -> 1022
/*     */     //   989: aload_0
/*     */     //   990: iconst_0
/*     */     //   991: putfield doThisForAllConflicts : Z
/*     */     //   994: aload_0
/*     */     //   995: getfield promptType : I
/*     */     //   998: ifeq -> 1009
/*     */     //   1001: aload_0
/*     */     //   1002: getfield promptType : I
/*     */     //   1005: iconst_1
/*     */     //   1006: if_icmpne -> 1017
/*     */     //   1009: aload_0
/*     */     //   1010: aload_2
/*     */     //   1011: putfield doesntExistResolution : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   1014: goto -> 1022
/*     */     //   1017: aload_0
/*     */     //   1018: aload_2
/*     */     //   1019: putfield substituteResolution : Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   1022: goto -> 1071
/*     */     //   1025: ldc_w '###ExportPrompt'
/*     */     //   1028: invokestatic isPopupOpen : (Ljava/lang/String;)Z
/*     */     //   1031: ifne -> 1040
/*     */     //   1034: ldc_w '###ExportPrompt'
/*     */     //   1037: invokestatic openPopup : (Ljava/lang/String;)V
/*     */     //   1040: ldc_w 'Exporting...###ExportPrompt'
/*     */     //   1043: bipush #64
/*     */     //   1045: invokestatic beginPopupModal : (Ljava/lang/String;I)Z
/*     */     //   1048: ifeq -> 1071
/*     */     //   1051: ldc_w 'Exporting...'
/*     */     //   1054: invokestatic text : (Ljava/lang/String;)V
/*     */     //   1057: ldc_w 'Cancel'
/*     */     //   1060: invokestatic button : (Ljava/lang/String;)Z
/*     */     //   1063: ifeq -> 1068
/*     */     //   1066: iconst_1
/*     */     //   1067: ireturn
/*     */     //   1068: invokestatic endPopup : ()V
/*     */     //   1071: aload_0
/*     */     //   1072: iconst_m1
/*     */     //   1073: putfield promptType : I
/*     */     //   1076: aload_0
/*     */     //   1077: getfield promptWriteSerialized : Ljava/util/Set;
/*     */     //   1080: invokeinterface clear : ()V
/*     */     //   1085: aload_0
/*     */     //   1086: aconst_null
/*     */     //   1087: putfield promptBlockState : Lnet/minecraft/class_2680;
/*     */     //   1090: aload_0
/*     */     //   1091: aconst_null
/*     */     //   1092: putfield promptDowngrade : Ljava/lang/String;
/*     */     //   1095: aload_0
/*     */     //   1096: invokevirtual run : ()Z
/*     */     //   1099: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #151	-> 0
/*     */     //   #153	-> 15
/*     */     //   #154	-> 22
/*     */     //   #156	-> 37
/*     */     //   #157	-> 60
/*     */     //   #159	-> 73
/*     */     //   #160	-> 87
/*     */     //   #162	-> 89
/*     */     //   #163	-> 104
/*     */     //   #165	-> 118
/*     */     //   #166	-> 126
/*     */     //   #167	-> 132
/*     */     //   #170	-> 139
/*     */     //   #172	-> 145
/*     */     //   #173	-> 153
/*     */     //   #174	-> 162
/*     */     //   #178	-> 166
/*     */     //   #179	-> 175
/*     */     //   #181	-> 179
/*     */     //   #182	-> 195
/*     */     //   #184	-> 199
/*     */     //   #185	-> 208
/*     */     //   #188	-> 215
/*     */     //   #190	-> 231
/*     */     //   #191	-> 239
/*     */     //   #192	-> 243
/*     */     //   #194	-> 267
/*     */     //   #195	-> 300
/*     */     //   #196	-> 319
/*     */     //   #197	-> 342
/*     */     //   #199	-> 361
/*     */     //   #200	-> 379
/*     */     //   #203	-> 400
/*     */     //   #204	-> 408
/*     */     //   #205	-> 442
/*     */     //   #206	-> 455
/*     */     //   #207	-> 469
/*     */     //   #210	-> 472
/*     */     //   #211	-> 486
/*     */     //   #212	-> 502
/*     */     //   #213	-> 509
/*     */     //   #216	-> 526
/*     */     //   #217	-> 534
/*     */     //   #218	-> 539
/*     */     //   #219	-> 542
/*     */     //   #221	-> 544
/*     */     //   #222	-> 558
/*     */     //   #223	-> 565
/*     */     //   #226	-> 579
/*     */     //   #228	-> 582
/*     */     //   #229	-> 587
/*     */     //   #230	-> 596
/*     */     //   #231	-> 601
/*     */     //   #233	-> 606
/*     */     //   #234	-> 609
/*     */     //   #237	-> 614
/*     */     //   #238	-> 627
/*     */     //   #240	-> 643
/*     */     //   #241	-> 646
/*     */     //   #242	-> 657
/*     */     //   #243	-> 677
/*     */     //   #244	-> 687
/*     */     //   #246	-> 699
/*     */     //   #249	-> 705
/*     */     //   #251	-> 719
/*     */     //   #253	-> 725
/*     */     //   #254	-> 734
/*     */     //   #256	-> 738
/*     */     //   #257	-> 754
/*     */     //   #260	-> 758
/*     */     //   #261	-> 771
/*     */     //   #263	-> 787
/*     */     //   #266	-> 790
/*     */     //   #267	-> 799
/*     */     //   #268	-> 802
/*     */     //   #271	-> 804
/*     */     //   #273	-> 807
/*     */     //   #274	-> 811
/*     */     //   #276	-> 813
/*     */     //   #277	-> 860
/*     */     //   #278	-> 867
/*     */     //   #279	-> 874
/*     */     //   #280	-> 884
/*     */     //   #283	-> 893
/*     */     //   #284	-> 917
/*     */     //   #285	-> 950
/*     */     //   #286	-> 963
/*     */     //   #287	-> 979
/*     */     //   #289	-> 982
/*     */     //   #290	-> 989
/*     */     //   #291	-> 994
/*     */     //   #292	-> 1009
/*     */     //   #294	-> 1017
/*     */     //   #299	-> 1022
/*     */     //   #300	-> 1025
/*     */     //   #301	-> 1040
/*     */     //   #302	-> 1051
/*     */     //   #303	-> 1057
/*     */     //   #304	-> 1066
/*     */     //   #306	-> 1068
/*     */     //   #310	-> 1071
/*     */     //   #311	-> 1076
/*     */     //   #312	-> 1085
/*     */     //   #313	-> 1090
/*     */     //   #315	-> 1095
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   442	27	10	property	Lnet/minecraft/class_2769;
/*     */     //   502	24	9	serialized	Ljava/lang/String;
/*     */     //   319	260	6	fromKey	Ljava/lang/String;
/*     */     //   342	237	7	toValue	Ljava/lang/String;
/*     */     //   408	171	8	newState	Lnet/minecraft/class_2680;
/*     */     //   534	45	9	serialized	Ljava/lang/String;
/*     */     //   300	279	5	write	Lnet/minecraft/class_2680;
/*     */     //   239	407	3	blockState	Lcom/moulberry/axiom/custom_blocks/CustomBlockState;
/*     */     //   677	113	3	namespace	Ljava/lang/String;
/*     */     //   950	29	5	write	Lnet/minecraft/class_2680;
/*     */     //   893	129	3	resolved	Ljava/lang/String;
/*     */     //   89	933	2	conflictResolution	Lcom/moulberry/axiom/editor/windows/save_world/ConflictResolution;
/*     */     //   73	949	1	text	Ljava/lang/String;
/*     */     //   0	1100	0	this	Lcom/moulberry/axiom/editor/windows/save_world/SaveSchematicAction;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   442	27	10	property	Lnet/minecraft/class_2769<*>;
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
/*     */   private String tryDowngrade(class_2680 blockState) {
/* 319 */     String originalSerialized = class_2259.method_9685(blockState);
/* 320 */     if (this.downgrader == null) return originalSerialized; 
/* 321 */     String downgraded = this.downgrader.downgrade(originalSerialized);
/*     */     
/* 323 */     if (downgraded == null || downgraded.isEmpty() || downgraded.startsWith("?")) {
/* 324 */       String fromKey = blockState.method_26204().method_40142().method_40237().method_29177().toString();
/* 325 */       String customSuggestion = (String)Axiom.configuration.internal.customDowngradeSuggestions.get(fromKey);
/* 326 */       if (customSuggestion != null) {
/*     */         try {
/* 328 */           class_2960 resourceLocation = class_2960.method_60654(customSuggestion);
/* 329 */           class_2248 block = class_7923.field_41175.method_17966(resourceLocation).orElse(null);
/* 330 */           if (block != null) {
/*     */             
/* 332 */             class_2680 newState = block.method_9564();
/* 333 */             for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/* 334 */               if (!newState.method_28498(property))
/* 335 */                 continue;  newState = ReplaceMode.copyProperty((CustomBlockState)blockState, newState, property);
/*     */             } 
/*     */             
/* 338 */             String newDowngraded = this.downgrader.downgrade(class_2259.method_9685(newState));
/* 339 */             if (newDowngraded != null && !newDowngraded.isEmpty()) {
/* 340 */               if (!newDowngraded.startsWith("?")) {
/* 341 */                 downgraded = "?" + newDowngraded;
/*     */               } else {
/* 343 */                 downgraded = newDowngraded;
/*     */               } 
/*     */             }
/*     */           } 
/* 347 */         } catch (Exception exception) {}
/*     */       }
/*     */     } 
/*     */     
/* 351 */     if (downgraded == null || downgraded.isEmpty()) {
/*     */       
/* 353 */       ConflictResolution conflictResolution = this.conflictResolutionForBlock.get(blockState.method_26204());
/* 354 */       if (conflictResolution == null) conflictResolution = this.doesntExistResolution;
/*     */       
/* 356 */       if (conflictResolution == ConflictResolution.REPLACE_WITH_OTHER_BLOCK && this.otherBlockForBlock.containsKey(blockState.method_26204())) {
/* 357 */         CustomBlock otherBlock = this.otherBlockForBlock.get(blockState.method_26204());
/*     */ 
/*     */         
/* 360 */         class_2680 newState = otherBlock.axiom$defaultCustomState().getVanillaState();
/* 361 */         for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/* 362 */           if (!newState.method_28498(property))
/* 363 */             continue;  newState = ReplaceMode.copyProperty((CustomBlockState)blockState, newState, property);
/*     */         } 
/*     */         
/* 366 */         if (this.serializedMap.containsKey(newState)) {
/* 367 */           String str = this.serializedMap.get(newState);
/* 368 */           if (newState != blockState) {
/* 369 */             this.serializedMap.put(blockState, str);
/*     */           }
/* 371 */           return str;
/*     */         } 
/* 373 */         String newDowngraded = tryDowngrade(newState);
/* 374 */         if (newDowngraded == null) return null;
/*     */         
/* 376 */         this.serializedMap.put(newState, newDowngraded);
/* 377 */         if (newState != blockState) {
/* 378 */           this.serializedMap.put(blockState, newDowngraded);
/*     */         }
/* 380 */         return newDowngraded;
/*     */       } 
/* 382 */       if (conflictResolution == ConflictResolution.REPLACE_WITH_AIR) {
/* 383 */         this.serializedMap.put(blockState, this.serializedAir);
/* 384 */         return this.serializedAir;
/* 385 */       }  if (conflictResolution == ConflictResolution.FORCE_WRITE_ANYWAYS) {
/* 386 */         this.serializedMap.put(blockState, originalSerialized);
/* 387 */         return originalSerialized;
/*     */       } 
/* 389 */       if (downgraded == null) {
/* 390 */         this.promptType = 0;
/*     */       } else {
/* 392 */         this.promptType = 1;
/*     */       } 
/* 394 */       this.promptBlockState = blockState;
/* 395 */       this.promptWriteSerialized.add(blockState);
/* 396 */       this.promptDowngrade = null;
/* 397 */       return null;
/*     */     } 
/* 399 */     if (downgraded.startsWith("?")) {
/*     */       
/* 401 */       String substitute = downgraded.substring(1);
/*     */       
/* 403 */       ConflictResolution conflictResolution = this.conflictResolutionForBlock.get(blockState.method_26204());
/* 404 */       if (conflictResolution == null) conflictResolution = this.substituteResolution;
/*     */       
/* 406 */       if (conflictResolution == ConflictResolution.REPLACE_WITH_OTHER_BLOCK && this.otherBlockForBlock.containsKey(blockState.method_26204())) {
/* 407 */         CustomBlock otherBlock = this.otherBlockForBlock.get(blockState.method_26204());
/*     */ 
/*     */         
/* 410 */         class_2680 newState = otherBlock.axiom$defaultCustomState().getVanillaState();
/* 411 */         for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/* 412 */           if (!newState.method_28498(property))
/* 413 */             continue;  newState = ReplaceMode.copyProperty((CustomBlockState)blockState, newState, property);
/*     */         } 
/*     */         
/* 416 */         if (this.serializedMap.containsKey(newState)) {
/* 417 */           String str = this.serializedMap.get(newState);
/* 418 */           if (newState != blockState) {
/* 419 */             this.serializedMap.put(blockState, str);
/*     */           }
/* 421 */           return str;
/*     */         } 
/* 423 */         String newDowngraded = tryDowngrade(newState);
/* 424 */         if (newDowngraded == null) return null;
/*     */         
/* 426 */         this.serializedMap.put(newState, newDowngraded);
/* 427 */         if (newState != blockState) {
/* 428 */           this.serializedMap.put(blockState, newDowngraded);
/*     */         }
/* 430 */         return newDowngraded;
/*     */       } 
/* 432 */       if (conflictResolution == ConflictResolution.REPLACE_WITH_SUBSTITUTE) {
/* 433 */         this.serializedMap.put(blockState, substitute);
/* 434 */         return substitute;
/* 435 */       }  if (conflictResolution == ConflictResolution.REPLACE_WITH_AIR) {
/* 436 */         this.serializedMap.put(blockState, this.serializedAir);
/* 437 */         return this.serializedAir;
/* 438 */       }  if (conflictResolution == ConflictResolution.FORCE_WRITE_ANYWAYS) {
/* 439 */         this.serializedMap.put(blockState, originalSerialized);
/* 440 */         return originalSerialized;
/*     */       } 
/* 442 */       this.promptType = 2;
/* 443 */       this.promptBlockState = blockState;
/* 444 */       this.promptWriteSerialized.add(blockState);
/* 445 */       this.promptDowngrade = substitute;
/* 446 */       return null;
/*     */     } 
/*     */     
/* 449 */     this.serializedMap.put(blockState, downgraded);
/* 450 */     return downgraded;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean run() {
/* 455 */     if (!this.isLegacy) {
/* 456 */       return runSpongeV2();
/*     */     }
/* 458 */     return runLegacy();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean runSpongeV2() {
/* 463 */     if (this.finished) throw new FaultyImplementationError();
/*     */     
/* 465 */     int width = this.maxX - this.minX + 1;
/* 466 */     int height = this.maxY - this.minY + 1;
/* 467 */     int length = this.maxZ - this.minZ + 1;
/*     */     
/* 469 */     int maxIndex = width * height * length;
/*     */     
/* 471 */     while (this.index < maxIndex) {
/* 472 */       String serialized; int entry, x = this.index % width + this.minX;
/* 473 */       int z = this.index % width * length / width + this.minZ;
/* 474 */       int y = this.index / width * length + this.minY;
/*     */       
/* 476 */       class_2680 blockState = this.blockRegion.getBlockStateOrAir(x, y, z);
/*     */       
/* 478 */       if (this.serializedMap.containsKey(blockState)) {
/* 479 */         serialized = this.serializedMap.get(blockState);
/*     */       } else {
/* 481 */         serialized = tryDowngrade(blockState);
/* 482 */         if (serialized == null) return false;
/*     */       
/*     */       } 
/*     */       
/* 486 */       if (this.paletteMap.containsKey(serialized)) {
/* 487 */         entry = this.paletteMap.getInt(serialized);
/*     */       } else {
/* 489 */         entry = this.paletteMap.size();
/* 490 */         this.paletteMap.put(serialized, entry);
/* 491 */         this.paletteList.add(serialized);
/*     */       } 
/*     */       
/* 494 */       this.blockData.method_10804(entry);
/* 495 */       this.index++;
/*     */     } 
/*     */     
/* 498 */     class_2487 schematic = new class_2487();
/* 499 */     schematic.method_10569("Version", 2);
/* 500 */     if (this.downgradeVersion == null) {
/* 501 */       schematic.method_10569("DataVersion", DFUHelper.DATA_VERSION);
/*     */     } else {
/* 503 */       schematic.method_10569("DataVersion", this.downgradeVersion.getMinDataVersion());
/*     */     } 
/*     */     
/* 506 */     schematic.method_10575("Width", (short)(width & 0xFFFF));
/* 507 */     schematic.method_10575("Height", (short)(height & 0xFFFF));
/* 508 */     schematic.method_10575("Length", (short)(length & 0xFFFF));
/*     */     
/* 510 */     class_2487 metadata = new class_2487();
/* 511 */     metadata.method_10582("Name", this.name);
/* 512 */     metadata.method_10582("Author", this.author);
/* 513 */     metadata.method_10582("CreatedBy", Authorization.getUserAgent());
/* 514 */     metadata.method_10544("Date", System.currentTimeMillis());
/* 515 */     schematic.method_10566("Metadata", (class_2520)metadata);
/*     */     
/* 517 */     schematic.method_10539("Offset", new int[] { 0, 0, 0 });
/*     */ 
/*     */     
/* 520 */     byte[] bytes = new byte[this.blockData.writerIndex()];
/* 521 */     this.blockData.method_52952(0, bytes);
/* 522 */     schematic.method_10566("BlockData", (class_2520)new class_2479(bytes));
/*     */ 
/*     */     
/* 525 */     class_2499 blockEntities = new class_2499();
/* 526 */     this.blockEntities.forEach((pos, compressedBlockEntity) -> {
/*     */           int x = class_2338.method_10061(pos.longValue());
/*     */           
/*     */           int y = class_2338.method_10071(pos.longValue());
/*     */           
/*     */           int z = class_2338.method_10083(pos.longValue());
/*     */           
/*     */           class_2680 blockState = this.blockRegion.getBlockStateOrAir(x, y, z);
/*     */           class_2591<?> type = BlockEntityMap.get(blockState.method_26204());
/*     */           class_2960 resourceLocation = class_2591.method_11033(type);
/*     */           if (resourceLocation != null) {
/*     */             class_2487 tag = compressedBlockEntity.decompress();
/*     */             tag.method_10539("Pos", new int[] { x - this.minX, y - this.minY, z - this.minZ });
/*     */             tag.method_10582("Id", resourceLocation.toString());
/*     */             blockEntities.add(tag);
/*     */           } 
/*     */         });
/* 543 */     schematic.method_10566("BlockEntities", (class_2520)blockEntities);
/*     */ 
/*     */     
/* 546 */     class_2487 palette = new class_2487();
/* 547 */     for (int i = 0; i < this.paletteList.size(); i++) {
/* 548 */       palette.method_10569(this.paletteList.get(i), i);
/*     */     }
/* 550 */     schematic.method_10566("Palette", (class_2520)palette);
/* 551 */     schematic.method_10569("PaletteMax", this.paletteList.size());
/*     */     
/* 553 */     putAdditional(schematic, false);
/*     */     
/* 555 */     try { OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(this.path, new java.nio.file.OpenOption[0])); 
/* 556 */       try { DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(outputStream))); 
/* 557 */         try { dataOutputStream.writeByte(schematic.method_10711());
/* 558 */           dataOutputStream.writeUTF("Schematic");
/* 559 */           schematic.method_10713(dataOutputStream);
/* 560 */           dataOutputStream.close(); } catch (Throwable throwable) { try { dataOutputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 561 */          outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/* 562 */     { e.printStackTrace(); }
/*     */ 
/*     */     
/* 565 */     this.finished = true;
/* 566 */     return true;
/*     */   }
/*     */   
/*     */   private void putAdditional(class_2487 schematic, boolean legacy) {
/* 570 */     if (this.additionalSchematicData == null)
/* 571 */       return;  for (String key : this.additionalSchematicData.method_10541()) {
/* 572 */       class_2520 tag = this.additionalSchematicData.method_10580(key);
/* 573 */       if (tag == null)
/*     */         continue; 
/* 575 */       if (legacy) {
/* 576 */         if (key.equals("Metadata") && tag instanceof class_2487) { class_2487 compound = (class_2487)tag;
/* 577 */           class_2520 worldEditOffsetX = compound.method_10580("WEOffsetX");
/* 578 */           if (worldEditOffsetX != null) {
/* 579 */             schematic.method_10566("WEOffsetX", worldEditOffsetX);
/* 580 */             compound.method_10551("WEOffsetX");
/*     */           } 
/* 582 */           class_2520 worldEditOffsetY = compound.method_10580("WEOffsetY");
/* 583 */           if (worldEditOffsetY != null) {
/* 584 */             schematic.method_10566("WEOffsetY", worldEditOffsetY);
/* 585 */             compound.method_10551("WEOffsetY");
/*     */           } 
/* 587 */           class_2520 worldEditOffsetZ = compound.method_10580("WEOffsetZ");
/* 588 */           if (worldEditOffsetZ != null) {
/* 589 */             schematic.method_10566("WEOffsetZ", worldEditOffsetZ);
/* 590 */             compound.method_10551("WEOffsetZ");
/*     */           }  }
/* 592 */         else { if (key.equals("Offset") && tag instanceof class_2495) { class_2495 intArrayTag = (class_2495)tag; if (intArrayTag.size() == 3) {
/* 593 */               schematic.method_10566("WEOriginX", (class_2520)intArrayTag.method_10589(0));
/* 594 */               schematic.method_10566("WEOriginY", (class_2520)intArrayTag.method_10589(1));
/* 595 */               schematic.method_10566("WEOriginZ", (class_2520)intArrayTag.method_10589(2)); continue;
/*     */             }  }
/* 597 */            if (key.equals("Version")) {
/*     */             continue;
/*     */           } }
/*     */       
/*     */       }
/* 602 */       if (tag instanceof class_2487) { class_2487 compoundTag = (class_2487)tag; if (compoundTag.method_33133())
/* 603 */           continue;  }  if (tag instanceof class_2499) { class_2499 listTag = (class_2499)tag; if (listTag.isEmpty())
/*     */           continue;  }
/* 605 */        merge(schematic, key, tag);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void merge(class_2487 into, String key, class_2520 tag) {
/* 610 */     if (!into.method_10545(key)) {
/* 611 */       into.method_10566(key, tag);
/*     */       
/*     */       return;
/*     */     } 
/* 615 */     Optional<class_2487> existingOptional = VersionUtilsNbt.helperCompoundTagGetCompound(into, key);
/* 616 */     if (existingOptional.isPresent() && tag instanceof class_2487) { class_2487 compoundTag = (class_2487)tag;
/* 617 */       class_2487 existing = existingOptional.get();
/*     */       
/* 619 */       for (String subkey : compoundTag.method_10541()) {
/* 620 */         class_2520 subtag = compoundTag.method_10580(subkey);
/* 621 */         if (subtag == null)
/*     */           continue; 
/* 623 */         merge(existing, subkey, subtag);
/*     */       }  }
/*     */   
/*     */   }
/*     */   static {
/* 628 */     REVERSE_BLOCK_ENTITY_ID_FIX_MAP = (Map<String, String>)DataFixUtils.make(Maps.newHashMap(), hashMap -> {
/*     */           hashMap.put("minecraft:end_portal", "Airportal");
/*     */           hashMap.put("minecraft:banner", "Banner");
/*     */           hashMap.put("minecraft:beacon", "Beacon");
/*     */           hashMap.put("minecraft:brewing_stand", "Cauldron");
/*     */           hashMap.put("minecraft:chest", "Chest");
/*     */           hashMap.put("minecraft:comparator", "Comparator");
/*     */           hashMap.put("minecraft:command_block", "Control");
/*     */           hashMap.put("minecraft:daylight_detector", "DLDetector");
/*     */           hashMap.put("minecraft:dropper", "Dropper");
/*     */           hashMap.put("minecraft:enchanting_table", "EnchantTable");
/*     */           hashMap.put("minecraft:end_gateway", "EndGateway");
/*     */           hashMap.put("minecraft:ender_chest", "EnderChest");
/*     */           hashMap.put("minecraft:flower_pot", "FlowerPot");
/*     */           hashMap.put("minecraft:furnace", "Furnace");
/*     */           hashMap.put("minecraft:hopper", "Hopper");
/*     */           hashMap.put("minecraft:mob_spawner", "MobSpawner");
/*     */           hashMap.put("minecraft:noteblock", "Music");
/*     */           hashMap.put("minecraft:piston", "Piston");
/*     */           hashMap.put("minecraft:jukebox", "RecordPlayer");
/*     */           hashMap.put("minecraft:sign", "Sign");
/*     */           hashMap.put("minecraft:skull", "Skull");
/*     */           hashMap.put("minecraft:structure_block", "Structure");
/*     */           hashMap.put("minecraft:dispenser", "Trap");
/*     */         });
/*     */   }
/*     */   private boolean runLegacy() {
/* 655 */     if (this.finished) throw new FaultyImplementationError();
/*     */     
/* 657 */     int width = this.maxX - this.minX + 1;
/* 658 */     int height = this.maxY - this.minY + 1;
/* 659 */     int length = this.maxZ - this.minZ + 1;
/*     */     
/* 661 */     int maxIndex = width * height * length;
/*     */     
/* 663 */     while (this.index < maxIndex) {
/* 664 */       String serialized; byte blockId, blockData; int x = this.index % width + this.minX;
/* 665 */       int z = this.index % width * length / width + this.minZ;
/* 666 */       int y = this.index / width * length + this.minY;
/*     */       
/* 668 */       class_2680 blockState = this.blockRegion.getBlockStateOrAir(x, y, z);
/*     */       
/* 670 */       if (this.serializedMap.containsKey(blockState)) {
/* 671 */         serialized = this.serializedMap.get(blockState);
/*     */       } else {
/* 673 */         serialized = tryDowngrade(blockState);
/* 674 */         if (serialized == null) {
/* 675 */           return false;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 682 */       if (serialized.contains(":")) {
/* 683 */         String[] split = serialized.split(":");
/* 684 */         blockId = (byte)Integer.parseInt(split[0]);
/* 685 */         blockData = Byte.parseByte(split[1]);
/*     */       } else {
/* 687 */         blockId = (byte)Integer.parseInt(serialized);
/* 688 */         blockData = 0;
/*     */       } 
/*     */       
/* 691 */       this.legacyBlockIds[this.index] = blockId;
/* 692 */       this.legacyBlockData[this.index] = blockData;
/*     */       
/* 694 */       this.index++;
/*     */     } 
/*     */     
/* 697 */     class_2487 schematic = new class_2487();
/*     */     
/* 699 */     schematic.method_10582("Materials", "Alpha");
/*     */     
/* 701 */     schematic.method_10575("Width", (short)(width & 0xFFFF));
/* 702 */     schematic.method_10575("Height", (short)(height & 0xFFFF));
/* 703 */     schematic.method_10575("Length", (short)(length & 0xFFFF));
/*     */ 
/*     */     
/* 706 */     schematic.method_10570("Blocks", this.legacyBlockIds);
/* 707 */     schematic.method_10570("Data", this.legacyBlockData);
/*     */ 
/*     */     
/* 710 */     class_2499 blockEntities = new class_2499();
/* 711 */     this.blockEntities.forEach((pos, compressedBlockEntity) -> {
/*     */           int x = class_2338.method_10061(pos.longValue());
/*     */           
/*     */           int y = class_2338.method_10071(pos.longValue());
/*     */           
/*     */           int z = class_2338.method_10083(pos.longValue());
/*     */           
/*     */           class_2680 blockState = this.blockRegion.getBlockStateOrAir(x, y, z);
/*     */           class_2591<?> type = BlockEntityMap.get(blockState.method_26204());
/*     */           class_2960 resourceLocation = class_2591.method_11033(type);
/*     */           if (resourceLocation != null) {
/*     */             class_2487 tag = compressedBlockEntity.decompress();
/*     */             String id = resourceLocation.toString();
/*     */             if (this.downgradeVersion.getMinDataVersion() <= 704) {
/*     */               id = REVERSE_BLOCK_ENTITY_ID_FIX_MAP.get(id);
/*     */               if (id == null) {
/*     */                 return;
/*     */               }
/*     */             } 
/*     */             tag.method_10582("id", id);
/*     */             tag.method_10569("x", x - this.minX);
/*     */             tag.method_10569("y", y - this.minY);
/*     */             tag.method_10569("z", z - this.minZ);
/*     */             blockEntities.add(tag);
/*     */           } 
/*     */         });
/* 737 */     schematic.method_10566("TileEntities", (class_2520)blockEntities);
/* 738 */     schematic.method_10566("Entities", (class_2520)new class_2499());
/*     */     
/* 740 */     putAdditional(schematic, true);
/*     */     
/* 742 */     try { OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(this.path, new java.nio.file.OpenOption[0])); 
/* 743 */       try { DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(outputStream))); 
/* 744 */         try { dataOutputStream.writeByte(schematic.method_10711());
/* 745 */           dataOutputStream.writeUTF("Schematic");
/* 746 */           schematic.method_10713(dataOutputStream);
/* 747 */           dataOutputStream.close(); } catch (Throwable throwable) { try { dataOutputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 748 */          outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/* 749 */     { e.printStackTrace(); }
/*     */ 
/*     */     
/* 752 */     this.finished = true;
/* 753 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\save_world\SaveSchematicAction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */