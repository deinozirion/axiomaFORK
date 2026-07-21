/*      */ package com.moulberry.axiom.capabilities;
/*      */ 
/*      */ import com.moulberry.axiom.AxiomClient;
/*      */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.packets.AxiomServerboundSetBlock;
/*      */ import java.util.HashMap;
/*      */ import java.util.Map;
/*      */ import net.minecraft.class_1268;
/*      */ import net.minecraft.class_1269;
/*      */ import net.minecraft.class_1297;
/*      */ import net.minecraft.class_1743;
/*      */ import net.minecraft.class_1922;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2248;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2482;
/*      */ import net.minecraft.class_2498;
/*      */ import net.minecraft.class_265;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2741;
/*      */ import net.minecraft.class_2760;
/*      */ import net.minecraft.class_2768;
/*      */ import net.minecraft.class_2769;
/*      */ import net.minecraft.class_2771;
/*      */ import net.minecraft.class_2778;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3419;
/*      */ import net.minecraft.class_3532;
/*      */ import net.minecraft.class_3726;
/*      */ import net.minecraft.class_3965;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_4588;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_7202;
/*      */ import net.minecraft.class_746;
/*      */ 
/*      */ public class Tinker
/*      */ {
/*   42 */   private static final Map<class_2248, class_2248> BI_STRIPPABLE_MAP = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class_1269 performUseItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult) {
/*      */     // Byte code:
/*      */     //   0: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*      */     //   3: getfield field_1687 : Lnet/minecraft/class_638;
/*      */     //   6: astore_3
/*      */     //   7: aload_3
/*      */     //   8: ifnonnull -> 15
/*      */     //   11: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   14: areturn
/*      */     //   15: invokestatic isAxiomActive : ()Z
/*      */     //   18: ifne -> 25
/*      */     //   21: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   24: areturn
/*      */     //   25: getstatic com/moulberry/axiom/capabilities/Capability.TINKER : Lcom/moulberry/axiom/capabilities/Capability;
/*      */     //   28: invokevirtual isEnabled : ()Z
/*      */     //   31: ifne -> 38
/*      */     //   34: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   37: areturn
/*      */     //   38: aload_0
/*      */     //   39: invokevirtual method_5715 : ()Z
/*      */     //   42: ifeq -> 49
/*      */     //   45: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   48: areturn
/*      */     //   49: aload_0
/*      */     //   50: aload_1
/*      */     //   51: invokevirtual method_5998 : (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
/*      */     //   54: astore #4
/*      */     //   56: aload_2
/*      */     //   57: invokevirtual method_17777 : ()Lnet/minecraft/class_2338;
/*      */     //   60: astore #5
/*      */     //   62: aload_3
/*      */     //   63: aload #5
/*      */     //   65: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   68: astore #6
/*      */     //   70: aload #6
/*      */     //   72: astore #7
/*      */     //   74: aload #6
/*      */     //   76: invokestatic getCustomStateFor : (Lnet/minecraft/class_2680;)Lcom/moulberry/axiom/custom_blocks/CustomBlockState;
/*      */     //   79: astore #8
/*      */     //   81: aload #8
/*      */     //   83: ifnull -> 105
/*      */     //   86: aload #8
/*      */     //   88: invokeinterface getProperties : ()Ljava/util/Collection;
/*      */     //   93: invokeinterface isEmpty : ()Z
/*      */     //   98: ifeq -> 105
/*      */     //   101: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   104: areturn
/*      */     //   105: aload #6
/*      */     //   107: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   110: astore #9
/*      */     //   112: new java/util/HashMap
/*      */     //   115: dup
/*      */     //   116: invokespecial <init> : ()V
/*      */     //   119: astore #10
/*      */     //   121: aload #4
/*      */     //   123: invokevirtual method_7960 : ()Z
/*      */     //   126: ifeq -> 7280
/*      */     //   129: aload_1
/*      */     //   130: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
/*      */     //   133: if_acmpne -> 7280
/*      */     //   136: aload_2
/*      */     //   137: invokevirtual method_17780 : ()Lnet/minecraft/class_2350;
/*      */     //   140: astore #13
/*      */     //   142: aload #9
/*      */     //   144: instanceof net/minecraft/class_2665
/*      */     //   147: ifeq -> 383
/*      */     //   150: aload #6
/*      */     //   152: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   155: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   158: checkcast net/minecraft/class_2350
/*      */     //   161: astore #16
/*      */     //   163: aload #9
/*      */     //   165: getstatic net/minecraft/class_2246.field_10615 : Lnet/minecraft/class_2248;
/*      */     //   168: if_acmpne -> 177
/*      */     //   171: getstatic net/minecraft/class_2764.field_12634 : Lnet/minecraft/class_2764;
/*      */     //   174: goto -> 180
/*      */     //   177: getstatic net/minecraft/class_2764.field_12637 : Lnet/minecraft/class_2764;
/*      */     //   180: astore #17
/*      */     //   182: aload #5
/*      */     //   184: aload #16
/*      */     //   186: invokevirtual method_10093 : (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
/*      */     //   189: astore #18
/*      */     //   191: aload #6
/*      */     //   193: getstatic net/minecraft/class_2665.field_12191 : Lnet/minecraft/class_2746;
/*      */     //   196: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   199: checkcast java/lang/Boolean
/*      */     //   202: invokevirtual booleanValue : ()Z
/*      */     //   205: istore #19
/*      */     //   207: aload #16
/*      */     //   209: aload #13
/*      */     //   211: if_acmpne -> 277
/*      */     //   214: iload #19
/*      */     //   216: ifne -> 380
/*      */     //   219: aload #6
/*      */     //   221: getstatic net/minecraft/class_2665.field_12191 : Lnet/minecraft/class_2746;
/*      */     //   224: iconst_1
/*      */     //   225: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   228: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   231: checkcast net/minecraft/class_2680
/*      */     //   234: astore #6
/*      */     //   236: aload #10
/*      */     //   238: aload #18
/*      */     //   240: getstatic net/minecraft/class_2246.field_10379 : Lnet/minecraft/class_2248;
/*      */     //   243: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   246: getstatic net/minecraft/class_2741.field_12492 : Lnet/minecraft/class_2754;
/*      */     //   249: aload #17
/*      */     //   251: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   254: checkcast net/minecraft/class_2680
/*      */     //   257: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   260: aload #13
/*      */     //   262: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   265: checkcast net/minecraft/class_2680
/*      */     //   268: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   273: pop
/*      */     //   274: goto -> 380
/*      */     //   277: aload_3
/*      */     //   278: aload #5
/*      */     //   280: aload #16
/*      */     //   282: invokevirtual method_10093 : (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
/*      */     //   285: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   288: astore #20
/*      */     //   290: iload #19
/*      */     //   292: ifeq -> 365
/*      */     //   295: aload #20
/*      */     //   297: getstatic net/minecraft/class_2246.field_10379 : Lnet/minecraft/class_2248;
/*      */     //   300: invokevirtual method_27852 : (Lnet/minecraft/class_2248;)Z
/*      */     //   303: ifeq -> 348
/*      */     //   306: aload #20
/*      */     //   308: getstatic net/minecraft/class_2741.field_12492 : Lnet/minecraft/class_2754;
/*      */     //   311: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   314: aload #17
/*      */     //   316: if_acmpne -> 348
/*      */     //   319: aload #20
/*      */     //   321: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   324: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   327: aload #16
/*      */     //   329: if_acmpne -> 348
/*      */     //   332: aload #10
/*      */     //   334: aload #18
/*      */     //   336: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   339: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   342: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   347: pop
/*      */     //   348: aload #6
/*      */     //   350: getstatic net/minecraft/class_2741.field_12552 : Lnet/minecraft/class_2746;
/*      */     //   353: iconst_0
/*      */     //   354: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   357: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   360: checkcast net/minecraft/class_2680
/*      */     //   363: astore #6
/*      */     //   365: aload #6
/*      */     //   367: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   370: aload #13
/*      */     //   372: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   375: checkcast net/minecraft/class_2680
/*      */     //   378: astore #6
/*      */     //   380: goto -> 7277
/*      */     //   383: aload #9
/*      */     //   385: instanceof net/minecraft/class_2404
/*      */     //   388: ifeq -> 452
/*      */     //   391: aload #6
/*      */     //   393: getstatic net/minecraft/class_2741.field_12538 : Lnet/minecraft/class_2758;
/*      */     //   396: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   399: ifeq -> 452
/*      */     //   402: aload #6
/*      */     //   404: getstatic net/minecraft/class_2741.field_12538 : Lnet/minecraft/class_2758;
/*      */     //   407: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   410: checkcast java/lang/Integer
/*      */     //   413: invokevirtual intValue : ()I
/*      */     //   416: istore #16
/*      */     //   418: iinc #16, 1
/*      */     //   421: iload #16
/*      */     //   423: bipush #8
/*      */     //   425: if_icmplt -> 431
/*      */     //   428: iconst_0
/*      */     //   429: istore #16
/*      */     //   431: aload #6
/*      */     //   433: getstatic net/minecraft/class_2741.field_12538 : Lnet/minecraft/class_2758;
/*      */     //   436: iload #16
/*      */     //   438: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   441: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   444: checkcast net/minecraft/class_2680
/*      */     //   447: astore #6
/*      */     //   449: goto -> 7277
/*      */     //   452: aload #9
/*      */     //   454: instanceof net/minecraft/class_2671
/*      */     //   457: ifeq -> 610
/*      */     //   460: aload #6
/*      */     //   462: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   465: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   468: checkcast net/minecraft/class_2350
/*      */     //   471: astore #16
/*      */     //   473: aload #5
/*      */     //   475: aload #16
/*      */     //   477: iconst_m1
/*      */     //   478: invokevirtual method_10079 : (Lnet/minecraft/class_2350;I)Lnet/minecraft/class_2338;
/*      */     //   481: astore #17
/*      */     //   483: aload_3
/*      */     //   484: aload #17
/*      */     //   486: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   489: astore #18
/*      */     //   491: aload #6
/*      */     //   493: getstatic net/minecraft/class_2741.field_12492 : Lnet/minecraft/class_2754;
/*      */     //   496: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   499: getstatic net/minecraft/class_2764.field_12637 : Lnet/minecraft/class_2764;
/*      */     //   502: if_acmpne -> 511
/*      */     //   505: getstatic net/minecraft/class_2246.field_10560 : Lnet/minecraft/class_2248;
/*      */     //   508: goto -> 514
/*      */     //   511: getstatic net/minecraft/class_2246.field_10615 : Lnet/minecraft/class_2248;
/*      */     //   514: astore #19
/*      */     //   516: aload #18
/*      */     //   518: aload #19
/*      */     //   520: invokevirtual method_27852 : (Lnet/minecraft/class_2248;)Z
/*      */     //   523: ifeq -> 592
/*      */     //   526: aload #18
/*      */     //   528: getstatic net/minecraft/class_2665.field_12191 : Lnet/minecraft/class_2746;
/*      */     //   531: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   534: checkcast java/lang/Boolean
/*      */     //   537: invokevirtual booleanValue : ()Z
/*      */     //   540: ifeq -> 592
/*      */     //   543: aload #18
/*      */     //   545: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   548: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   551: aload #16
/*      */     //   553: if_acmpne -> 592
/*      */     //   556: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   559: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   562: astore #6
/*      */     //   564: aload #10
/*      */     //   566: aload #17
/*      */     //   568: aload #18
/*      */     //   570: getstatic net/minecraft/class_2665.field_12191 : Lnet/minecraft/class_2746;
/*      */     //   573: iconst_0
/*      */     //   574: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   577: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   580: checkcast net/minecraft/class_2680
/*      */     //   583: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   588: pop
/*      */     //   589: goto -> 607
/*      */     //   592: aload #6
/*      */     //   594: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   597: aload #13
/*      */     //   599: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   602: checkcast net/minecraft/class_2680
/*      */     //   605: astore #6
/*      */     //   607: goto -> 7277
/*      */     //   610: aload #9
/*      */     //   612: instanceof net/minecraft/class_2363
/*      */     //   615: ifeq -> 683
/*      */     //   618: aload #13
/*      */     //   620: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   623: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   626: if_acmpeq -> 7277
/*      */     //   629: aload #6
/*      */     //   631: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   634: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   637: checkcast net/minecraft/class_2350
/*      */     //   640: astore #16
/*      */     //   642: aload #16
/*      */     //   644: aload #13
/*      */     //   646: if_acmpne -> 665
/*      */     //   649: aload #6
/*      */     //   651: getstatic net/minecraft/class_2741.field_12548 : Lnet/minecraft/class_2746;
/*      */     //   654: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   657: checkcast net/minecraft/class_2680
/*      */     //   660: astore #6
/*      */     //   662: goto -> 680
/*      */     //   665: aload #6
/*      */     //   667: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   670: aload #13
/*      */     //   672: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   675: checkcast net/minecraft/class_2680
/*      */     //   678: astore #6
/*      */     //   680: goto -> 7277
/*      */     //   683: aload #9
/*      */     //   685: instanceof net/minecraft/class_2276
/*      */     //   688: ifeq -> 780
/*      */     //   691: aload #13
/*      */     //   693: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   696: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   699: if_acmpeq -> 7277
/*      */     //   702: aload #6
/*      */     //   704: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   707: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   710: checkcast net/minecraft/class_2350
/*      */     //   713: astore #16
/*      */     //   715: aload #16
/*      */     //   717: aload #13
/*      */     //   719: if_acmpne -> 762
/*      */     //   722: aload #9
/*      */     //   724: getstatic net/minecraft/class_2246.field_10147 : Lnet/minecraft/class_2248;
/*      */     //   727: if_acmpne -> 746
/*      */     //   730: aload #6
/*      */     //   732: getstatic net/minecraft/class_2246.field_10009 : Lnet/minecraft/class_2248;
/*      */     //   735: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   738: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   741: astore #6
/*      */     //   743: goto -> 777
/*      */     //   746: aload #6
/*      */     //   748: getstatic net/minecraft/class_2246.field_10147 : Lnet/minecraft/class_2248;
/*      */     //   751: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   754: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   757: astore #6
/*      */     //   759: goto -> 777
/*      */     //   762: aload #6
/*      */     //   764: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   767: aload #13
/*      */     //   769: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   772: checkcast net/minecraft/class_2680
/*      */     //   775: astore #6
/*      */     //   777: goto -> 7277
/*      */     //   780: aload #9
/*      */     //   782: instanceof net/minecraft/class_2533
/*      */     //   785: ifeq -> 822
/*      */     //   788: aload #9
/*      */     //   790: checkcast net/minecraft/class_2533
/*      */     //   793: astore #14
/*      */     //   795: aload #14
/*      */     //   797: getfield field_42779 : Lnet/minecraft/class_8177;
/*      */     //   800: invokevirtual comp_1471 : ()Z
/*      */     //   803: ifne -> 822
/*      */     //   806: aload #6
/*      */     //   808: getstatic net/minecraft/class_2741.field_12537 : Lnet/minecraft/class_2746;
/*      */     //   811: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   814: checkcast net/minecraft/class_2680
/*      */     //   817: astore #6
/*      */     //   819: goto -> 7277
/*      */     //   822: aload #9
/*      */     //   824: instanceof net/minecraft/class_2323
/*      */     //   827: ifeq -> 972
/*      */     //   830: aload #9
/*      */     //   832: checkcast net/minecraft/class_2323
/*      */     //   835: astore #15
/*      */     //   837: aload #15
/*      */     //   839: getfield field_42757 : Lnet/minecraft/class_8177;
/*      */     //   842: invokevirtual comp_1471 : ()Z
/*      */     //   845: ifne -> 972
/*      */     //   848: aload #6
/*      */     //   850: getstatic net/minecraft/class_2741.field_12537 : Lnet/minecraft/class_2746;
/*      */     //   853: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   856: checkcast java/lang/Boolean
/*      */     //   859: invokevirtual booleanValue : ()Z
/*      */     //   862: ifne -> 869
/*      */     //   865: iconst_1
/*      */     //   866: goto -> 870
/*      */     //   869: iconst_0
/*      */     //   870: istore #16
/*      */     //   872: aload #6
/*      */     //   874: getstatic net/minecraft/class_2741.field_12537 : Lnet/minecraft/class_2746;
/*      */     //   877: iload #16
/*      */     //   879: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   882: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   885: checkcast net/minecraft/class_2680
/*      */     //   888: astore #6
/*      */     //   890: aload #6
/*      */     //   892: getstatic net/minecraft/class_2323.field_10946 : Lnet/minecraft/class_2754;
/*      */     //   895: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   898: getstatic net/minecraft/class_2756.field_12609 : Lnet/minecraft/class_2756;
/*      */     //   901: if_acmpne -> 910
/*      */     //   904: getstatic net/minecraft/class_2350.field_11033 : Lnet/minecraft/class_2350;
/*      */     //   907: goto -> 913
/*      */     //   910: getstatic net/minecraft/class_2350.field_11036 : Lnet/minecraft/class_2350;
/*      */     //   913: astore #17
/*      */     //   915: aload #5
/*      */     //   917: aload #17
/*      */     //   919: invokevirtual method_10093 : (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
/*      */     //   922: astore #18
/*      */     //   924: aload_3
/*      */     //   925: aload #18
/*      */     //   927: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   930: astore #19
/*      */     //   932: aload #19
/*      */     //   934: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   937: instanceof net/minecraft/class_2323
/*      */     //   940: ifeq -> 969
/*      */     //   943: aload #10
/*      */     //   945: aload #18
/*      */     //   947: aload #19
/*      */     //   949: getstatic net/minecraft/class_2741.field_12537 : Lnet/minecraft/class_2746;
/*      */     //   952: iload #16
/*      */     //   954: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   957: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   960: checkcast net/minecraft/class_2680
/*      */     //   963: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   968: pop
/*      */     //   969: goto -> 7277
/*      */     //   972: aload #9
/*      */     //   974: getstatic net/minecraft/class_2246.field_10360 : Lnet/minecraft/class_2248;
/*      */     //   977: if_acmpne -> 1055
/*      */     //   980: aload_2
/*      */     //   981: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   984: astore #16
/*      */     //   986: aload #16
/*      */     //   988: getfield field_1351 : D
/*      */     //   991: aload #5
/*      */     //   993: invokevirtual method_10264 : ()I
/*      */     //   996: i2d
/*      */     //   997: dsub
/*      */     //   998: dstore #17
/*      */     //   1000: dload #17
/*      */     //   1002: ldc2_w 0.5
/*      */     //   1005: dcmpl
/*      */     //   1006: ifle -> 1032
/*      */     //   1009: getstatic net/minecraft/class_2246.field_10136 : Lnet/minecraft/class_2248;
/*      */     //   1012: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1015: getstatic net/minecraft/class_2741.field_12485 : Lnet/minecraft/class_2754;
/*      */     //   1018: getstatic net/minecraft/class_2771.field_12681 : Lnet/minecraft/class_2771;
/*      */     //   1021: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   1024: checkcast net/minecraft/class_2680
/*      */     //   1027: astore #6
/*      */     //   1029: goto -> 1052
/*      */     //   1032: getstatic net/minecraft/class_2246.field_10136 : Lnet/minecraft/class_2248;
/*      */     //   1035: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1038: getstatic net/minecraft/class_2741.field_12485 : Lnet/minecraft/class_2754;
/*      */     //   1041: getstatic net/minecraft/class_2771.field_12679 : Lnet/minecraft/class_2771;
/*      */     //   1044: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   1047: checkcast net/minecraft/class_2680
/*      */     //   1050: astore #6
/*      */     //   1052: goto -> 7277
/*      */     //   1055: aload #9
/*      */     //   1057: getstatic net/minecraft/class_2246.field_10136 : Lnet/minecraft/class_2248;
/*      */     //   1060: if_acmpne -> 1130
/*      */     //   1063: aload #6
/*      */     //   1065: getstatic net/minecraft/class_2741.field_12485 : Lnet/minecraft/class_2754;
/*      */     //   1068: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1071: checkcast net/minecraft/class_2771
/*      */     //   1074: astore #16
/*      */     //   1076: aload #16
/*      */     //   1078: getstatic net/minecraft/class_2771.field_12681 : Lnet/minecraft/class_2771;
/*      */     //   1081: if_acmpne -> 1103
/*      */     //   1084: aload #13
/*      */     //   1086: getstatic net/minecraft/class_2350.field_11036 : Lnet/minecraft/class_2350;
/*      */     //   1089: if_acmpne -> 1103
/*      */     //   1092: getstatic net/minecraft/class_2246.field_10360 : Lnet/minecraft/class_2248;
/*      */     //   1095: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1098: astore #6
/*      */     //   1100: goto -> 1127
/*      */     //   1103: aload #16
/*      */     //   1105: getstatic net/minecraft/class_2771.field_12679 : Lnet/minecraft/class_2771;
/*      */     //   1108: if_acmpne -> 1127
/*      */     //   1111: aload #13
/*      */     //   1113: getstatic net/minecraft/class_2350.field_11033 : Lnet/minecraft/class_2350;
/*      */     //   1116: if_acmpne -> 1127
/*      */     //   1119: getstatic net/minecraft/class_2246.field_10360 : Lnet/minecraft/class_2248;
/*      */     //   1122: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1125: astore #6
/*      */     //   1127: goto -> 7277
/*      */     //   1130: aload #9
/*      */     //   1132: instanceof net/minecraft/class_2482
/*      */     //   1135: ifeq -> 1482
/*      */     //   1138: aload #9
/*      */     //   1140: invokestatic getAssociatedBlocks : (Lnet/minecraft/class_2248;)Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   1143: astore #16
/*      */     //   1145: aload #16
/*      */     //   1147: ifnull -> 1479
/*      */     //   1150: aload_2
/*      */     //   1151: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   1154: astore #17
/*      */     //   1156: aload #17
/*      */     //   1158: getfield field_1352 : D
/*      */     //   1161: aload #5
/*      */     //   1163: invokevirtual method_10263 : ()I
/*      */     //   1166: i2d
/*      */     //   1167: dsub
/*      */     //   1168: dstore #18
/*      */     //   1170: aload #17
/*      */     //   1172: getfield field_1351 : D
/*      */     //   1175: aload #5
/*      */     //   1177: invokevirtual method_10264 : ()I
/*      */     //   1180: i2d
/*      */     //   1181: dsub
/*      */     //   1182: dstore #20
/*      */     //   1184: aload #17
/*      */     //   1186: getfield field_1350 : D
/*      */     //   1189: aload #5
/*      */     //   1191: invokevirtual method_10260 : ()I
/*      */     //   1194: i2d
/*      */     //   1195: dsub
/*      */     //   1196: dstore #22
/*      */     //   1198: dload #20
/*      */     //   1200: aload #13
/*      */     //   1202: invokevirtual method_10164 : ()I
/*      */     //   1205: i2f
/*      */     //   1206: ldc_w 0.25
/*      */     //   1209: fmul
/*      */     //   1210: f2d
/*      */     //   1211: dadd
/*      */     //   1212: dstore #24
/*      */     //   1214: dload #24
/*      */     //   1216: dconst_0
/*      */     //   1217: dcmpg
/*      */     //   1218: iflt -> 1228
/*      */     //   1221: dload #24
/*      */     //   1223: dconst_1
/*      */     //   1224: dcmpl
/*      */     //   1225: ifle -> 1232
/*      */     //   1228: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   1231: areturn
/*      */     //   1232: iconst_0
/*      */     //   1233: istore #26
/*      */     //   1235: dload #22
/*      */     //   1237: ldc2_w 0.5
/*      */     //   1240: dcmpg
/*      */     //   1241: ifgt -> 1247
/*      */     //   1244: iinc #26, 1
/*      */     //   1247: dload #18
/*      */     //   1249: ldc2_w 0.5
/*      */     //   1252: dcmpg
/*      */     //   1253: ifgt -> 1259
/*      */     //   1256: iinc #26, 2
/*      */     //   1259: iconst_0
/*      */     //   1260: istore #27
/*      */     //   1262: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$world$level$block$state$properties$SlabType : [I
/*      */     //   1265: aload #6
/*      */     //   1267: getstatic net/minecraft/class_2741.field_12485 : Lnet/minecraft/class_2754;
/*      */     //   1270: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1273: checkcast net/minecraft/class_2771
/*      */     //   1276: invokevirtual ordinal : ()I
/*      */     //   1279: iaload
/*      */     //   1280: tableswitch default -> 1383, 1 -> 1308, 2 -> 1334, 3 -> 1359
/*      */     //   1308: bipush #15
/*      */     //   1310: iconst_1
/*      */     //   1311: iload #26
/*      */     //   1313: iconst_4
/*      */     //   1314: iadd
/*      */     //   1315: ishl
/*      */     //   1316: ior
/*      */     //   1317: istore #27
/*      */     //   1319: aload #13
/*      */     //   1321: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   1324: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1327: if_acmpeq -> 1383
/*      */     //   1330: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   1333: areturn
/*      */     //   1334: sipush #240
/*      */     //   1337: iconst_1
/*      */     //   1338: iload #26
/*      */     //   1340: ishl
/*      */     //   1341: ior
/*      */     //   1342: istore #27
/*      */     //   1344: aload #13
/*      */     //   1346: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   1349: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   1352: if_acmpeq -> 1383
/*      */     //   1355: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   1358: areturn
/*      */     //   1359: dload #20
/*      */     //   1361: ldc2_w 0.5
/*      */     //   1364: dcmpg
/*      */     //   1365: ifgt -> 1371
/*      */     //   1368: iinc #26, 4
/*      */     //   1371: sipush #255
/*      */     //   1374: iconst_1
/*      */     //   1375: iload #26
/*      */     //   1377: ishl
/*      */     //   1378: iconst_m1
/*      */     //   1379: ixor
/*      */     //   1380: iand
/*      */     //   1381: istore #27
/*      */     //   1383: iload #27
/*      */     //   1385: aload #16
/*      */     //   1387: invokevirtual full : ()Lnet/minecraft/class_2248;
/*      */     //   1390: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1393: aload #16
/*      */     //   1395: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*      */     //   1398: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1401: aload #16
/*      */     //   1403: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*      */     //   1406: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1409: invokestatic createFromVoxel222 : (ILnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   1412: astore #28
/*      */     //   1414: aload #28
/*      */     //   1416: ifnull -> 1475
/*      */     //   1419: aload #6
/*      */     //   1421: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   1424: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   1427: ifeq -> 1475
/*      */     //   1430: aload #6
/*      */     //   1432: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   1435: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1438: checkcast java/lang/Boolean
/*      */     //   1441: invokevirtual booleanValue : ()Z
/*      */     //   1444: istore #29
/*      */     //   1446: aload #28
/*      */     //   1448: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   1451: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   1454: ifeq -> 1475
/*      */     //   1457: aload #28
/*      */     //   1459: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   1462: iload #29
/*      */     //   1464: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   1467: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   1470: checkcast net/minecraft/class_2680
/*      */     //   1473: astore #28
/*      */     //   1475: aload #28
/*      */     //   1477: astore #6
/*      */     //   1479: goto -> 7277
/*      */     //   1482: aload #9
/*      */     //   1484: instanceof net/minecraft/class_2510
/*      */     //   1487: ifeq -> 2114
/*      */     //   1490: aload #9
/*      */     //   1492: invokestatic getAssociatedBlocks : (Lnet/minecraft/class_2248;)Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   1495: astore #16
/*      */     //   1497: aload #16
/*      */     //   1499: ifnull -> 2111
/*      */     //   1502: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$world$level$block$state$properties$StairsShape : [I
/*      */     //   1505: aload #6
/*      */     //   1507: getstatic net/minecraft/class_2741.field_12503 : Lnet/minecraft/class_2754;
/*      */     //   1510: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1513: checkcast net/minecraft/class_2778
/*      */     //   1516: invokevirtual ordinal : ()I
/*      */     //   1519: iaload
/*      */     //   1520: tableswitch default -> 1556, 1 -> 1564, 2 -> 1569, 3 -> 1574, 4 -> 1578, 5 -> 1583
/*      */     //   1556: new java/lang/IncompatibleClassChangeError
/*      */     //   1559: dup
/*      */     //   1560: invokespecial <init> : ()V
/*      */     //   1563: athrow
/*      */     //   1564: bipush #10
/*      */     //   1566: goto -> 1585
/*      */     //   1569: bipush #8
/*      */     //   1571: goto -> 1585
/*      */     //   1574: iconst_2
/*      */     //   1575: goto -> 1585
/*      */     //   1578: bipush #14
/*      */     //   1580: goto -> 1585
/*      */     //   1583: bipush #11
/*      */     //   1585: istore #17
/*      */     //   1587: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$core$Direction : [I
/*      */     //   1590: aload #6
/*      */     //   1592: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   1595: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1598: checkcast net/minecraft/class_2350
/*      */     //   1601: invokevirtual ordinal : ()I
/*      */     //   1604: iaload
/*      */     //   1605: tableswitch default -> 1652, 1 -> 1636, 2 -> 1640, 3 -> 1644, 4 -> 1648
/*      */     //   1636: iconst_0
/*      */     //   1637: goto -> 1660
/*      */     //   1640: iconst_2
/*      */     //   1641: goto -> 1660
/*      */     //   1644: iconst_1
/*      */     //   1645: goto -> 1660
/*      */     //   1648: iconst_3
/*      */     //   1649: goto -> 1660
/*      */     //   1652: new java/lang/IllegalStateException
/*      */     //   1655: dup
/*      */     //   1656: invokespecial <init> : ()V
/*      */     //   1659: athrow
/*      */     //   1660: istore #18
/*      */     //   1662: iload #17
/*      */     //   1664: iconst_3
/*      */     //   1665: iand
/*      */     //   1666: iload #17
/*      */     //   1668: iconst_4
/*      */     //   1669: iand
/*      */     //   1670: iconst_1
/*      */     //   1671: ishl
/*      */     //   1672: ior
/*      */     //   1673: iload #17
/*      */     //   1675: bipush #8
/*      */     //   1677: iand
/*      */     //   1678: iconst_1
/*      */     //   1679: ishr
/*      */     //   1680: ior
/*      */     //   1681: istore #17
/*      */     //   1683: iload #17
/*      */     //   1685: iload #18
/*      */     //   1687: ishl
/*      */     //   1688: istore #17
/*      */     //   1690: iload #17
/*      */     //   1692: iload #17
/*      */     //   1694: sipush #240
/*      */     //   1697: iand
/*      */     //   1698: iconst_4
/*      */     //   1699: ishr
/*      */     //   1700: ior
/*      */     //   1701: bipush #15
/*      */     //   1703: iand
/*      */     //   1704: istore #17
/*      */     //   1706: iload #17
/*      */     //   1708: iconst_3
/*      */     //   1709: iand
/*      */     //   1710: iload #17
/*      */     //   1712: iconst_4
/*      */     //   1713: iand
/*      */     //   1714: iconst_1
/*      */     //   1715: ishl
/*      */     //   1716: ior
/*      */     //   1717: iload #17
/*      */     //   1719: bipush #8
/*      */     //   1721: iand
/*      */     //   1722: iconst_1
/*      */     //   1723: ishr
/*      */     //   1724: ior
/*      */     //   1725: istore #17
/*      */     //   1727: aload #6
/*      */     //   1729: getstatic net/minecraft/class_2741.field_12518 : Lnet/minecraft/class_2754;
/*      */     //   1732: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   1735: getstatic net/minecraft/class_2760.field_12617 : Lnet/minecraft/class_2760;
/*      */     //   1738: if_acmpne -> 1752
/*      */     //   1741: sipush #240
/*      */     //   1744: iload #17
/*      */     //   1746: ior
/*      */     //   1747: istore #19
/*      */     //   1749: goto -> 1761
/*      */     //   1752: bipush #15
/*      */     //   1754: iload #17
/*      */     //   1756: iconst_4
/*      */     //   1757: ishl
/*      */     //   1758: ior
/*      */     //   1759: istore #19
/*      */     //   1761: aload_2
/*      */     //   1762: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   1765: astore #20
/*      */     //   1767: aload #20
/*      */     //   1769: getfield field_1352 : D
/*      */     //   1772: aload #5
/*      */     //   1774: invokevirtual method_10263 : ()I
/*      */     //   1777: i2d
/*      */     //   1778: dsub
/*      */     //   1779: dstore #21
/*      */     //   1781: aload #20
/*      */     //   1783: getfield field_1351 : D
/*      */     //   1786: aload #5
/*      */     //   1788: invokevirtual method_10264 : ()I
/*      */     //   1791: i2d
/*      */     //   1792: dsub
/*      */     //   1793: dstore #23
/*      */     //   1795: aload #20
/*      */     //   1797: getfield field_1350 : D
/*      */     //   1800: aload #5
/*      */     //   1802: invokevirtual method_10260 : ()I
/*      */     //   1805: i2d
/*      */     //   1806: dsub
/*      */     //   1807: dstore #25
/*      */     //   1809: iconst_0
/*      */     //   1810: istore #27
/*      */     //   1812: dload #25
/*      */     //   1814: aload #13
/*      */     //   1816: invokevirtual method_10165 : ()I
/*      */     //   1819: i2f
/*      */     //   1820: ldc_w 0.25
/*      */     //   1823: fmul
/*      */     //   1824: f2d
/*      */     //   1825: dsub
/*      */     //   1826: ldc2_w 0.5
/*      */     //   1829: dcmpg
/*      */     //   1830: ifgt -> 1836
/*      */     //   1833: iinc #27, 1
/*      */     //   1836: dload #21
/*      */     //   1838: aload #13
/*      */     //   1840: invokevirtual method_10148 : ()I
/*      */     //   1843: i2f
/*      */     //   1844: ldc_w 0.25
/*      */     //   1847: fmul
/*      */     //   1848: f2d
/*      */     //   1849: dsub
/*      */     //   1850: ldc2_w 0.5
/*      */     //   1853: dcmpg
/*      */     //   1854: ifgt -> 1860
/*      */     //   1857: iinc #27, 2
/*      */     //   1860: dload #23
/*      */     //   1862: aload #13
/*      */     //   1864: invokevirtual method_10164 : ()I
/*      */     //   1867: i2f
/*      */     //   1868: ldc_w 0.25
/*      */     //   1871: fmul
/*      */     //   1872: f2d
/*      */     //   1873: dsub
/*      */     //   1874: ldc2_w 0.5
/*      */     //   1877: dcmpg
/*      */     //   1878: ifgt -> 1884
/*      */     //   1881: iinc #27, 4
/*      */     //   1884: iload #19
/*      */     //   1886: iconst_1
/*      */     //   1887: iload #27
/*      */     //   1889: ishl
/*      */     //   1890: iconst_m1
/*      */     //   1891: ixor
/*      */     //   1892: iand
/*      */     //   1893: istore #28
/*      */     //   1895: iload #28
/*      */     //   1897: aload #16
/*      */     //   1899: invokevirtual full : ()Lnet/minecraft/class_2248;
/*      */     //   1902: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1905: aload #16
/*      */     //   1907: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*      */     //   1910: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1913: aload #16
/*      */     //   1915: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*      */     //   1918: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   1921: invokestatic createFromVoxel222 : (ILnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   1924: astore #29
/*      */     //   1926: aload #29
/*      */     //   1928: ifnonnull -> 2046
/*      */     //   1931: iconst_0
/*      */     //   1932: istore #27
/*      */     //   1934: dload #25
/*      */     //   1936: aload #13
/*      */     //   1938: invokevirtual method_10165 : ()I
/*      */     //   1941: i2f
/*      */     //   1942: ldc_w 0.25
/*      */     //   1945: fmul
/*      */     //   1946: f2d
/*      */     //   1947: dadd
/*      */     //   1948: ldc2_w 0.5
/*      */     //   1951: dcmpg
/*      */     //   1952: ifgt -> 1958
/*      */     //   1955: iinc #27, 1
/*      */     //   1958: dload #21
/*      */     //   1960: aload #13
/*      */     //   1962: invokevirtual method_10148 : ()I
/*      */     //   1965: i2f
/*      */     //   1966: ldc_w 0.25
/*      */     //   1969: fmul
/*      */     //   1970: f2d
/*      */     //   1971: dadd
/*      */     //   1972: ldc2_w 0.5
/*      */     //   1975: dcmpg
/*      */     //   1976: ifgt -> 1982
/*      */     //   1979: iinc #27, 2
/*      */     //   1982: dload #23
/*      */     //   1984: aload #13
/*      */     //   1986: invokevirtual method_10164 : ()I
/*      */     //   1989: i2f
/*      */     //   1990: ldc_w 0.25
/*      */     //   1993: fmul
/*      */     //   1994: f2d
/*      */     //   1995: dadd
/*      */     //   1996: ldc2_w 0.5
/*      */     //   1999: dcmpg
/*      */     //   2000: ifgt -> 2006
/*      */     //   2003: iinc #27, 4
/*      */     //   2006: iload #19
/*      */     //   2008: iconst_1
/*      */     //   2009: iload #27
/*      */     //   2011: ishl
/*      */     //   2012: ior
/*      */     //   2013: istore #30
/*      */     //   2015: iload #30
/*      */     //   2017: aload #16
/*      */     //   2019: invokevirtual full : ()Lnet/minecraft/class_2248;
/*      */     //   2022: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   2025: aload #16
/*      */     //   2027: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*      */     //   2030: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   2033: aload #16
/*      */     //   2035: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*      */     //   2038: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   2041: invokestatic createFromVoxel222 : (ILnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   2044: astore #29
/*      */     //   2046: aload #29
/*      */     //   2048: ifnull -> 2107
/*      */     //   2051: aload #6
/*      */     //   2053: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   2056: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   2059: ifeq -> 2107
/*      */     //   2062: aload #6
/*      */     //   2064: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   2067: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2070: checkcast java/lang/Boolean
/*      */     //   2073: invokevirtual booleanValue : ()Z
/*      */     //   2076: istore #30
/*      */     //   2078: aload #29
/*      */     //   2080: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   2083: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   2086: ifeq -> 2107
/*      */     //   2089: aload #29
/*      */     //   2091: getstatic net/minecraft/class_2741.field_12508 : Lnet/minecraft/class_2746;
/*      */     //   2094: iload #30
/*      */     //   2096: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   2099: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   2102: checkcast net/minecraft/class_2680
/*      */     //   2105: astore #29
/*      */     //   2107: aload #29
/*      */     //   2109: astore #6
/*      */     //   2111: goto -> 7277
/*      */     //   2114: aload #9
/*      */     //   2116: instanceof net/minecraft/class_3708
/*      */     //   2119: ifeq -> 2176
/*      */     //   2122: aload #6
/*      */     //   2124: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   2127: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2130: checkcast net/minecraft/class_2350
/*      */     //   2133: astore #16
/*      */     //   2135: aload #16
/*      */     //   2137: aload #13
/*      */     //   2139: if_acmpne -> 2158
/*      */     //   2142: aload #6
/*      */     //   2144: getstatic net/minecraft/class_2741.field_12537 : Lnet/minecraft/class_2746;
/*      */     //   2147: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2150: checkcast net/minecraft/class_2680
/*      */     //   2153: astore #6
/*      */     //   2155: goto -> 2173
/*      */     //   2158: aload #6
/*      */     //   2160: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   2163: aload #13
/*      */     //   2165: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   2168: checkcast net/minecraft/class_2680
/*      */     //   2171: astore #6
/*      */     //   2173: goto -> 7277
/*      */     //   2176: aload #9
/*      */     //   2178: instanceof net/minecraft/class_2354
/*      */     //   2181: ifne -> 2192
/*      */     //   2184: aload #9
/*      */     //   2186: instanceof net/minecraft/class_2389
/*      */     //   2189: ifeq -> 2386
/*      */     //   2192: aload_2
/*      */     //   2193: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   2196: astore #16
/*      */     //   2198: aload #16
/*      */     //   2200: getfield field_1352 : D
/*      */     //   2203: aload #5
/*      */     //   2205: invokevirtual method_10263 : ()I
/*      */     //   2208: i2d
/*      */     //   2209: dsub
/*      */     //   2210: dstore #17
/*      */     //   2212: aload #16
/*      */     //   2214: getfield field_1350 : D
/*      */     //   2217: aload #5
/*      */     //   2219: invokevirtual method_10260 : ()I
/*      */     //   2222: i2d
/*      */     //   2223: dsub
/*      */     //   2224: dstore #19
/*      */     //   2226: dload #17
/*      */     //   2228: ldc2_w 0.5
/*      */     //   2231: dsub
/*      */     //   2232: invokestatic abs : (D)D
/*      */     //   2235: dstore #21
/*      */     //   2237: dload #19
/*      */     //   2239: ldc2_w 0.5
/*      */     //   2242: dsub
/*      */     //   2243: invokestatic abs : (D)D
/*      */     //   2246: dstore #23
/*      */     //   2248: dload #21
/*      */     //   2250: dload #23
/*      */     //   2252: dcmpl
/*      */     //   2253: ifle -> 2321
/*      */     //   2256: aload #13
/*      */     //   2258: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2261: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2264: if_acmpne -> 2280
/*      */     //   2267: dload #21
/*      */     //   2269: ldc2_w 0.125
/*      */     //   2272: dcmpg
/*      */     //   2273: ifge -> 2280
/*      */     //   2276: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   2279: areturn
/*      */     //   2280: dload #17
/*      */     //   2282: ldc2_w 0.5
/*      */     //   2285: dcmpl
/*      */     //   2286: ifle -> 2305
/*      */     //   2289: aload #6
/*      */     //   2291: getstatic net/minecraft/class_2741.field_12487 : Lnet/minecraft/class_2746;
/*      */     //   2294: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2297: checkcast net/minecraft/class_2680
/*      */     //   2300: astore #6
/*      */     //   2302: goto -> 2383
/*      */     //   2305: aload #6
/*      */     //   2307: getstatic net/minecraft/class_2741.field_12527 : Lnet/minecraft/class_2746;
/*      */     //   2310: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2313: checkcast net/minecraft/class_2680
/*      */     //   2316: astore #6
/*      */     //   2318: goto -> 2383
/*      */     //   2321: aload #13
/*      */     //   2323: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2326: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2329: if_acmpne -> 2345
/*      */     //   2332: dload #23
/*      */     //   2334: ldc2_w 0.125
/*      */     //   2337: dcmpg
/*      */     //   2338: ifge -> 2345
/*      */     //   2341: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   2344: areturn
/*      */     //   2345: dload #19
/*      */     //   2347: ldc2_w 0.5
/*      */     //   2350: dcmpl
/*      */     //   2351: ifle -> 2370
/*      */     //   2354: aload #6
/*      */     //   2356: getstatic net/minecraft/class_2741.field_12540 : Lnet/minecraft/class_2746;
/*      */     //   2359: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2362: checkcast net/minecraft/class_2680
/*      */     //   2365: astore #6
/*      */     //   2367: goto -> 2383
/*      */     //   2370: aload #6
/*      */     //   2372: getstatic net/minecraft/class_2741.field_12489 : Lnet/minecraft/class_2746;
/*      */     //   2375: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2378: checkcast net/minecraft/class_2680
/*      */     //   2381: astore #6
/*      */     //   2383: goto -> 7277
/*      */     //   2386: aload #9
/*      */     //   2388: instanceof net/minecraft/class_2544
/*      */     //   2391: ifeq -> 2702
/*      */     //   2394: aload_2
/*      */     //   2395: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   2398: astore #16
/*      */     //   2400: aload #16
/*      */     //   2402: getfield field_1352 : D
/*      */     //   2405: aload #5
/*      */     //   2407: invokevirtual method_10263 : ()I
/*      */     //   2410: i2d
/*      */     //   2411: dsub
/*      */     //   2412: dstore #17
/*      */     //   2414: aload #16
/*      */     //   2416: getfield field_1350 : D
/*      */     //   2419: aload #5
/*      */     //   2421: invokevirtual method_10260 : ()I
/*      */     //   2424: i2d
/*      */     //   2425: dsub
/*      */     //   2426: dstore #19
/*      */     //   2428: dload #17
/*      */     //   2430: ldc2_w 0.5
/*      */     //   2433: dsub
/*      */     //   2434: invokestatic abs : (D)D
/*      */     //   2437: dstore #21
/*      */     //   2439: dload #19
/*      */     //   2441: ldc2_w 0.5
/*      */     //   2444: dsub
/*      */     //   2445: invokestatic abs : (D)D
/*      */     //   2448: dstore #23
/*      */     //   2450: dload #21
/*      */     //   2452: dload #23
/*      */     //   2454: dcmpl
/*      */     //   2455: ifle -> 2535
/*      */     //   2458: aload #13
/*      */     //   2460: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2463: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2466: if_acmpne -> 2494
/*      */     //   2469: dload #21
/*      */     //   2471: ldc2_w 0.25
/*      */     //   2474: dcmpg
/*      */     //   2475: ifge -> 2494
/*      */     //   2478: aload #6
/*      */     //   2480: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   2483: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2486: checkcast net/minecraft/class_2680
/*      */     //   2489: astore #6
/*      */     //   2491: goto -> 2609
/*      */     //   2494: dload #17
/*      */     //   2496: ldc2_w 0.5
/*      */     //   2499: dcmpl
/*      */     //   2500: ifle -> 2519
/*      */     //   2503: aload #6
/*      */     //   2505: getstatic net/minecraft/class_2741.field_22174 : Lnet/minecraft/class_2754;
/*      */     //   2508: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2511: checkcast net/minecraft/class_2680
/*      */     //   2514: astore #6
/*      */     //   2516: goto -> 2609
/*      */     //   2519: aload #6
/*      */     //   2521: getstatic net/minecraft/class_2741.field_22177 : Lnet/minecraft/class_2754;
/*      */     //   2524: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2527: checkcast net/minecraft/class_2680
/*      */     //   2530: astore #6
/*      */     //   2532: goto -> 2609
/*      */     //   2535: aload #13
/*      */     //   2537: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2540: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   2543: if_acmpne -> 2571
/*      */     //   2546: dload #23
/*      */     //   2548: ldc2_w 0.25
/*      */     //   2551: dcmpg
/*      */     //   2552: ifge -> 2571
/*      */     //   2555: aload #6
/*      */     //   2557: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   2560: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2563: checkcast net/minecraft/class_2680
/*      */     //   2566: astore #6
/*      */     //   2568: goto -> 2609
/*      */     //   2571: dload #19
/*      */     //   2573: ldc2_w 0.5
/*      */     //   2576: dcmpl
/*      */     //   2577: ifle -> 2596
/*      */     //   2580: aload #6
/*      */     //   2582: getstatic net/minecraft/class_2741.field_22176 : Lnet/minecraft/class_2754;
/*      */     //   2585: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2588: checkcast net/minecraft/class_2680
/*      */     //   2591: astore #6
/*      */     //   2593: goto -> 2609
/*      */     //   2596: aload #6
/*      */     //   2598: getstatic net/minecraft/class_2741.field_22175 : Lnet/minecraft/class_2754;
/*      */     //   2601: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2604: checkcast net/minecraft/class_2680
/*      */     //   2607: astore #6
/*      */     //   2609: aload #6
/*      */     //   2611: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   2614: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2617: checkcast java/lang/Boolean
/*      */     //   2620: invokevirtual booleanValue : ()Z
/*      */     //   2623: ifne -> 2699
/*      */     //   2626: aload #6
/*      */     //   2628: getstatic net/minecraft/class_2741.field_22174 : Lnet/minecraft/class_2754;
/*      */     //   2631: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2634: getstatic net/minecraft/class_4778.field_22178 : Lnet/minecraft/class_4778;
/*      */     //   2637: if_acmpne -> 2699
/*      */     //   2640: aload #6
/*      */     //   2642: getstatic net/minecraft/class_2741.field_22177 : Lnet/minecraft/class_2754;
/*      */     //   2645: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2648: getstatic net/minecraft/class_4778.field_22178 : Lnet/minecraft/class_4778;
/*      */     //   2651: if_acmpne -> 2699
/*      */     //   2654: aload #6
/*      */     //   2656: getstatic net/minecraft/class_2741.field_22176 : Lnet/minecraft/class_2754;
/*      */     //   2659: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2662: getstatic net/minecraft/class_4778.field_22178 : Lnet/minecraft/class_4778;
/*      */     //   2665: if_acmpne -> 2699
/*      */     //   2668: aload #6
/*      */     //   2670: getstatic net/minecraft/class_2741.field_22175 : Lnet/minecraft/class_2754;
/*      */     //   2673: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2676: getstatic net/minecraft/class_4778.field_22178 : Lnet/minecraft/class_4778;
/*      */     //   2679: if_acmpne -> 2699
/*      */     //   2682: aload #6
/*      */     //   2684: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   2687: iconst_1
/*      */     //   2688: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*      */     //   2691: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   2694: checkcast net/minecraft/class_2680
/*      */     //   2697: astore #6
/*      */     //   2699: goto -> 7277
/*      */     //   2702: aload #9
/*      */     //   2704: getstatic net/minecraft/class_2246.field_10333 : Lnet/minecraft/class_2248;
/*      */     //   2707: if_acmpne -> 2923
/*      */     //   2710: aload_2
/*      */     //   2711: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   2714: astore #16
/*      */     //   2716: aload #16
/*      */     //   2718: getfield field_1352 : D
/*      */     //   2721: aload #5
/*      */     //   2723: invokevirtual method_10263 : ()I
/*      */     //   2726: i2d
/*      */     //   2727: dsub
/*      */     //   2728: dstore #17
/*      */     //   2730: aload #16
/*      */     //   2732: getfield field_1351 : D
/*      */     //   2735: aload #5
/*      */     //   2737: invokevirtual method_10264 : ()I
/*      */     //   2740: i2d
/*      */     //   2741: dsub
/*      */     //   2742: dstore #19
/*      */     //   2744: aload #16
/*      */     //   2746: getfield field_1350 : D
/*      */     //   2749: aload #5
/*      */     //   2751: invokevirtual method_10260 : ()I
/*      */     //   2754: i2d
/*      */     //   2755: dsub
/*      */     //   2756: dstore #21
/*      */     //   2758: dload #19
/*      */     //   2760: ldc2_w 0.15
/*      */     //   2763: dcmpg
/*      */     //   2764: ifge -> 2920
/*      */     //   2767: dload #17
/*      */     //   2769: ldc2_w 0.5625
/*      */     //   2772: dcmpl
/*      */     //   2773: iflt -> 2819
/*      */     //   2776: dload #21
/*      */     //   2778: ldc2_w 0.3125
/*      */     //   2781: dcmpl
/*      */     //   2782: iflt -> 2819
/*      */     //   2785: dload #17
/*      */     //   2787: ldc2_w 0.9375
/*      */     //   2790: dcmpg
/*      */     //   2791: ifgt -> 2819
/*      */     //   2794: dload #21
/*      */     //   2796: ldc2_w 0.6875
/*      */     //   2799: dcmpg
/*      */     //   2800: ifgt -> 2819
/*      */     //   2803: aload #6
/*      */     //   2805: getstatic net/minecraft/class_2741.field_12554 : Lnet/minecraft/class_2746;
/*      */     //   2808: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2811: checkcast net/minecraft/class_2680
/*      */     //   2814: astore #6
/*      */     //   2816: goto -> 2920
/*      */     //   2819: dload #17
/*      */     //   2821: ldc2_w 0.0625
/*      */     //   2824: dcmpl
/*      */     //   2825: iflt -> 2871
/*      */     //   2828: dload #21
/*      */     //   2830: ldc2_w 0.0625
/*      */     //   2833: dcmpl
/*      */     //   2834: iflt -> 2871
/*      */     //   2837: dload #17
/*      */     //   2839: ldc2_w 0.4375
/*      */     //   2842: dcmpg
/*      */     //   2843: ifgt -> 2871
/*      */     //   2846: dload #21
/*      */     //   2848: ldc2_w 0.4375
/*      */     //   2851: dcmpg
/*      */     //   2852: ifgt -> 2871
/*      */     //   2855: aload #6
/*      */     //   2857: getstatic net/minecraft/class_2741.field_12500 : Lnet/minecraft/class_2746;
/*      */     //   2860: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2863: checkcast net/minecraft/class_2680
/*      */     //   2866: astore #6
/*      */     //   2868: goto -> 2920
/*      */     //   2871: dload #17
/*      */     //   2873: ldc2_w 0.0625
/*      */     //   2876: dcmpl
/*      */     //   2877: iflt -> 2920
/*      */     //   2880: dload #21
/*      */     //   2882: ldc2_w 0.5625
/*      */     //   2885: dcmpl
/*      */     //   2886: iflt -> 2920
/*      */     //   2889: dload #17
/*      */     //   2891: ldc2_w 0.4375
/*      */     //   2894: dcmpg
/*      */     //   2895: ifgt -> 2920
/*      */     //   2898: dload #21
/*      */     //   2900: ldc2_w 0.9375
/*      */     //   2903: dcmpg
/*      */     //   2904: ifgt -> 2920
/*      */     //   2907: aload #6
/*      */     //   2909: getstatic net/minecraft/class_2741.field_12531 : Lnet/minecraft/class_2746;
/*      */     //   2912: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2915: checkcast net/minecraft/class_2680
/*      */     //   2918: astore #6
/*      */     //   2920: goto -> 7277
/*      */     //   2923: aload #9
/*      */     //   2925: instanceof net/minecraft/class_2349
/*      */     //   2928: ifeq -> 3096
/*      */     //   2931: aload #6
/*      */     //   2933: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   2936: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   2939: checkcast net/minecraft/class_2350
/*      */     //   2942: astore #16
/*      */     //   2944: aload #13
/*      */     //   2946: getstatic net/minecraft/class_2350.field_11036 : Lnet/minecraft/class_2350;
/*      */     //   2949: if_acmpne -> 2968
/*      */     //   2952: aload #6
/*      */     //   2954: getstatic net/minecraft/class_2741.field_12491 : Lnet/minecraft/class_2746;
/*      */     //   2957: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   2960: checkcast net/minecraft/class_2680
/*      */     //   2963: astore #6
/*      */     //   2965: goto -> 3093
/*      */     //   2968: aload #13
/*      */     //   2970: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2973: aload #16
/*      */     //   2975: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   2978: if_acmpeq -> 3093
/*      */     //   2981: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$core$Direction : [I
/*      */     //   2984: aload #16
/*      */     //   2986: invokevirtual ordinal : ()I
/*      */     //   2989: iaload
/*      */     //   2990: tableswitch default -> 3093, 1 -> 3077, 2 -> 3039, 3 -> 3058, 4 -> 3020
/*      */     //   3020: aload #6
/*      */     //   3022: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   3025: getstatic net/minecraft/class_2350.field_11035 : Lnet/minecraft/class_2350;
/*      */     //   3028: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3031: checkcast net/minecraft/class_2680
/*      */     //   3034: astore #6
/*      */     //   3036: goto -> 3093
/*      */     //   3039: aload #6
/*      */     //   3041: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   3044: getstatic net/minecraft/class_2350.field_11039 : Lnet/minecraft/class_2350;
/*      */     //   3047: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3050: checkcast net/minecraft/class_2680
/*      */     //   3053: astore #6
/*      */     //   3055: goto -> 3093
/*      */     //   3058: aload #6
/*      */     //   3060: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   3063: getstatic net/minecraft/class_2350.field_11043 : Lnet/minecraft/class_2350;
/*      */     //   3066: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3069: checkcast net/minecraft/class_2680
/*      */     //   3072: astore #6
/*      */     //   3074: goto -> 3093
/*      */     //   3077: aload #6
/*      */     //   3079: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   3082: getstatic net/minecraft/class_2350.field_11034 : Lnet/minecraft/class_2350;
/*      */     //   3085: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3088: checkcast net/minecraft/class_2680
/*      */     //   3091: astore #6
/*      */     //   3093: goto -> 7277
/*      */     //   3096: aload #9
/*      */     //   3098: instanceof net/minecraft/class_2381
/*      */     //   3101: ifeq -> 3210
/*      */     //   3104: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$core$Direction : [I
/*      */     //   3107: aload #13
/*      */     //   3109: invokevirtual ordinal : ()I
/*      */     //   3112: iaload
/*      */     //   3113: tableswitch default -> 3152, 1 -> 3172, 2 -> 3178, 3 -> 3184, 4 -> 3190, 5 -> 3160, 6 -> 3166
/*      */     //   3152: new java/lang/IncompatibleClassChangeError
/*      */     //   3155: dup
/*      */     //   3156: invokespecial <init> : ()V
/*      */     //   3159: athrow
/*      */     //   3160: getstatic net/minecraft/class_2741.field_12546 : Lnet/minecraft/class_2746;
/*      */     //   3163: goto -> 3193
/*      */     //   3166: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   3169: goto -> 3193
/*      */     //   3172: getstatic net/minecraft/class_2741.field_12489 : Lnet/minecraft/class_2746;
/*      */     //   3175: goto -> 3193
/*      */     //   3178: getstatic net/minecraft/class_2741.field_12540 : Lnet/minecraft/class_2746;
/*      */     //   3181: goto -> 3193
/*      */     //   3184: getstatic net/minecraft/class_2741.field_12527 : Lnet/minecraft/class_2746;
/*      */     //   3187: goto -> 3193
/*      */     //   3190: getstatic net/minecraft/class_2741.field_12487 : Lnet/minecraft/class_2746;
/*      */     //   3193: astore #16
/*      */     //   3195: aload #6
/*      */     //   3197: aload #16
/*      */     //   3199: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3202: checkcast net/minecraft/class_2680
/*      */     //   3205: astore #6
/*      */     //   3207: goto -> 7277
/*      */     //   3210: aload #9
/*      */     //   3212: instanceof net/minecraft/class_2283
/*      */     //   3215: ifeq -> 3446
/*      */     //   3218: aload_2
/*      */     //   3219: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   3222: astore #16
/*      */     //   3224: aload #16
/*      */     //   3226: getfield field_1352 : D
/*      */     //   3229: aload #5
/*      */     //   3231: invokevirtual method_10263 : ()I
/*      */     //   3234: i2d
/*      */     //   3235: dsub
/*      */     //   3236: dstore #17
/*      */     //   3238: aload #16
/*      */     //   3240: getfield field_1351 : D
/*      */     //   3243: aload #5
/*      */     //   3245: invokevirtual method_10264 : ()I
/*      */     //   3248: i2d
/*      */     //   3249: dsub
/*      */     //   3250: dstore #19
/*      */     //   3252: aload #16
/*      */     //   3254: getfield field_1350 : D
/*      */     //   3257: aload #5
/*      */     //   3259: invokevirtual method_10260 : ()I
/*      */     //   3262: i2d
/*      */     //   3263: dsub
/*      */     //   3264: dstore #21
/*      */     //   3266: dload #17
/*      */     //   3268: ldc2_w 0.5
/*      */     //   3271: dsub
/*      */     //   3272: invokestatic abs : (D)D
/*      */     //   3275: dstore #23
/*      */     //   3277: dload #19
/*      */     //   3279: ldc2_w 0.5
/*      */     //   3282: dsub
/*      */     //   3283: invokestatic abs : (D)D
/*      */     //   3286: dstore #25
/*      */     //   3288: dload #21
/*      */     //   3290: ldc2_w 0.5
/*      */     //   3293: dsub
/*      */     //   3294: invokestatic abs : (D)D
/*      */     //   3297: dstore #27
/*      */     //   3299: dload #23
/*      */     //   3301: dload #27
/*      */     //   3303: dcmpl
/*      */     //   3304: ifle -> 3356
/*      */     //   3307: dload #23
/*      */     //   3309: dload #25
/*      */     //   3311: dcmpl
/*      */     //   3312: ifle -> 3356
/*      */     //   3315: dload #17
/*      */     //   3317: ldc2_w 0.5
/*      */     //   3320: dcmpl
/*      */     //   3321: ifle -> 3340
/*      */     //   3324: aload #6
/*      */     //   3326: getstatic net/minecraft/class_2741.field_12487 : Lnet/minecraft/class_2746;
/*      */     //   3329: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3332: checkcast net/minecraft/class_2680
/*      */     //   3335: astore #6
/*      */     //   3337: goto -> 3443
/*      */     //   3340: aload #6
/*      */     //   3342: getstatic net/minecraft/class_2741.field_12527 : Lnet/minecraft/class_2746;
/*      */     //   3345: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3348: checkcast net/minecraft/class_2680
/*      */     //   3351: astore #6
/*      */     //   3353: goto -> 3443
/*      */     //   3356: dload #25
/*      */     //   3358: dload #27
/*      */     //   3360: dcmpl
/*      */     //   3361: ifle -> 3405
/*      */     //   3364: dload #19
/*      */     //   3366: ldc2_w 0.5
/*      */     //   3369: dcmpl
/*      */     //   3370: ifle -> 3389
/*      */     //   3373: aload #6
/*      */     //   3375: getstatic net/minecraft/class_2741.field_12519 : Lnet/minecraft/class_2746;
/*      */     //   3378: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3381: checkcast net/minecraft/class_2680
/*      */     //   3384: astore #6
/*      */     //   3386: goto -> 3443
/*      */     //   3389: aload #6
/*      */     //   3391: getstatic net/minecraft/class_2741.field_12546 : Lnet/minecraft/class_2746;
/*      */     //   3394: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3397: checkcast net/minecraft/class_2680
/*      */     //   3400: astore #6
/*      */     //   3402: goto -> 3443
/*      */     //   3405: dload #21
/*      */     //   3407: ldc2_w 0.5
/*      */     //   3410: dcmpl
/*      */     //   3411: ifle -> 3430
/*      */     //   3414: aload #6
/*      */     //   3416: getstatic net/minecraft/class_2741.field_12540 : Lnet/minecraft/class_2746;
/*      */     //   3419: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3422: checkcast net/minecraft/class_2680
/*      */     //   3425: astore #6
/*      */     //   3427: goto -> 3443
/*      */     //   3430: aload #6
/*      */     //   3432: getstatic net/minecraft/class_2741.field_12489 : Lnet/minecraft/class_2746;
/*      */     //   3435: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3438: checkcast net/minecraft/class_2680
/*      */     //   3441: astore #6
/*      */     //   3443: goto -> 7277
/*      */     //   3446: aload #9
/*      */     //   3448: getstatic net/minecraft/class_2246.field_16541 : Lnet/minecraft/class_2248;
/*      */     //   3451: if_acmpeq -> 3462
/*      */     //   3454: aload #9
/*      */     //   3456: getstatic net/minecraft/class_2246.field_22110 : Lnet/minecraft/class_2248;
/*      */     //   3459: if_acmpne -> 3478
/*      */     //   3462: aload #6
/*      */     //   3464: getstatic net/minecraft/class_2741.field_16561 : Lnet/minecraft/class_2746;
/*      */     //   3467: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   3470: checkcast net/minecraft/class_2680
/*      */     //   3473: astore #6
/*      */     //   3475: goto -> 7277
/*      */     //   3478: aload #9
/*      */     //   3480: instanceof net/minecraft/class_2241
/*      */     //   3483: ifeq -> 4433
/*      */     //   3486: aload #6
/*      */     //   3488: getstatic net/minecraft/class_2741.field_12507 : Lnet/minecraft/class_2754;
/*      */     //   3491: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   3494: ifeq -> 3505
/*      */     //   3497: getstatic net/minecraft/class_2741.field_12507 : Lnet/minecraft/class_2754;
/*      */     //   3500: astore #16
/*      */     //   3502: goto -> 3528
/*      */     //   3505: aload #6
/*      */     //   3507: getstatic net/minecraft/class_2741.field_12542 : Lnet/minecraft/class_2754;
/*      */     //   3510: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   3513: ifeq -> 3524
/*      */     //   3516: getstatic net/minecraft/class_2741.field_12542 : Lnet/minecraft/class_2754;
/*      */     //   3519: astore #16
/*      */     //   3521: goto -> 3528
/*      */     //   3524: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   3527: areturn
/*      */     //   3528: aload_2
/*      */     //   3529: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   3532: astore #17
/*      */     //   3534: aload #17
/*      */     //   3536: getfield field_1352 : D
/*      */     //   3539: aload #5
/*      */     //   3541: invokevirtual method_10263 : ()I
/*      */     //   3544: i2d
/*      */     //   3545: dsub
/*      */     //   3546: dstore #18
/*      */     //   3548: aload #17
/*      */     //   3550: getfield field_1350 : D
/*      */     //   3553: aload #5
/*      */     //   3555: invokevirtual method_10260 : ()I
/*      */     //   3558: i2d
/*      */     //   3559: dsub
/*      */     //   3560: dstore #20
/*      */     //   3562: dload #18
/*      */     //   3564: ldc2_w 0.5
/*      */     //   3567: dsub
/*      */     //   3568: invokestatic abs : (D)D
/*      */     //   3571: dstore #22
/*      */     //   3573: dload #20
/*      */     //   3575: ldc2_w 0.5
/*      */     //   3578: dsub
/*      */     //   3579: invokestatic abs : (D)D
/*      */     //   3582: dstore #24
/*      */     //   3584: aload_3
/*      */     //   3585: aload #5
/*      */     //   3587: invokevirtual method_10078 : ()Lnet/minecraft/class_2338;
/*      */     //   3590: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   3593: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   3596: instanceof net/minecraft/class_2241
/*      */     //   3599: istore #26
/*      */     //   3601: aload_3
/*      */     //   3602: aload #5
/*      */     //   3604: invokevirtual method_10067 : ()Lnet/minecraft/class_2338;
/*      */     //   3607: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   3610: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   3613: instanceof net/minecraft/class_2241
/*      */     //   3616: istore #27
/*      */     //   3618: aload_3
/*      */     //   3619: aload #5
/*      */     //   3621: invokevirtual method_10095 : ()Lnet/minecraft/class_2338;
/*      */     //   3624: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   3627: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   3630: instanceof net/minecraft/class_2241
/*      */     //   3633: istore #28
/*      */     //   3635: aload_3
/*      */     //   3636: aload #5
/*      */     //   3638: invokevirtual method_10072 : ()Lnet/minecraft/class_2338;
/*      */     //   3641: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   3644: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   3647: instanceof net/minecraft/class_2241
/*      */     //   3650: istore #29
/*      */     //   3652: aload #6
/*      */     //   3654: aload #16
/*      */     //   3656: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   3659: checkcast net/minecraft/class_2768
/*      */     //   3662: astore #30
/*      */     //   3664: getstatic com/moulberry/axiom/capabilities/Tinker$1.$SwitchMap$net$minecraft$world$level$block$state$properties$RailShape : [I
/*      */     //   3667: aload #30
/*      */     //   3669: invokevirtual ordinal : ()I
/*      */     //   3672: iaload
/*      */     //   3673: tableswitch default -> 4406, 1 -> 3728, 2 -> 3728, 3 -> 3746, 4 -> 3746, 5 -> 3764, 6 -> 4010, 7 -> 4010, 8 -> 4010, 9 -> 4010, 10 -> 4160
/*      */     //   3728: aload #6
/*      */     //   3730: aload #16
/*      */     //   3732: getstatic net/minecraft/class_2768.field_12674 : Lnet/minecraft/class_2768;
/*      */     //   3735: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3738: checkcast net/minecraft/class_2680
/*      */     //   3741: astore #6
/*      */     //   3743: goto -> 4430
/*      */     //   3746: aload #6
/*      */     //   3748: aload #16
/*      */     //   3750: getstatic net/minecraft/class_2768.field_12665 : Lnet/minecraft/class_2768;
/*      */     //   3753: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3756: checkcast net/minecraft/class_2680
/*      */     //   3759: astore #6
/*      */     //   3761: goto -> 4430
/*      */     //   3764: dload #22
/*      */     //   3766: dload #24
/*      */     //   3768: dcmpl
/*      */     //   3769: ifle -> 3824
/*      */     //   3772: dload #18
/*      */     //   3774: ldc2_w 0.5
/*      */     //   3777: dcmpg
/*      */     //   3778: ifge -> 3804
/*      */     //   3781: iload #26
/*      */     //   3783: ifeq -> 3824
/*      */     //   3786: aload #6
/*      */     //   3788: aload #16
/*      */     //   3790: getstatic net/minecraft/class_2768.field_12666 : Lnet/minecraft/class_2768;
/*      */     //   3793: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3796: checkcast net/minecraft/class_2680
/*      */     //   3799: astore #6
/*      */     //   3801: goto -> 3824
/*      */     //   3804: iload #27
/*      */     //   3806: ifeq -> 3824
/*      */     //   3809: aload #6
/*      */     //   3811: aload #16
/*      */     //   3813: getstatic net/minecraft/class_2768.field_12667 : Lnet/minecraft/class_2768;
/*      */     //   3816: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3819: checkcast net/minecraft/class_2680
/*      */     //   3822: astore #6
/*      */     //   3824: aload #7
/*      */     //   3826: aload #6
/*      */     //   3828: if_acmpne -> 4430
/*      */     //   3831: iload #26
/*      */     //   3833: ifne -> 3859
/*      */     //   3836: iload #27
/*      */     //   3838: ifne -> 3859
/*      */     //   3841: aload #6
/*      */     //   3843: aload #16
/*      */     //   3845: getstatic net/minecraft/class_2768.field_12665 : Lnet/minecraft/class_2768;
/*      */     //   3848: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3851: checkcast net/minecraft/class_2680
/*      */     //   3854: astore #6
/*      */     //   3856: goto -> 4430
/*      */     //   3859: aload #16
/*      */     //   3861: getstatic net/minecraft/class_2741.field_12507 : Lnet/minecraft/class_2754;
/*      */     //   3864: if_acmpne -> 4430
/*      */     //   3867: iload #26
/*      */     //   3869: ifeq -> 3883
/*      */     //   3872: iload #27
/*      */     //   3874: ifne -> 3883
/*      */     //   3877: iconst_1
/*      */     //   3878: istore #31
/*      */     //   3880: goto -> 3915
/*      */     //   3883: iload #26
/*      */     //   3885: ifne -> 3899
/*      */     //   3888: iload #27
/*      */     //   3890: ifeq -> 3899
/*      */     //   3893: iconst_0
/*      */     //   3894: istore #31
/*      */     //   3896: goto -> 3915
/*      */     //   3899: dload #18
/*      */     //   3901: ldc2_w 0.5
/*      */     //   3904: dcmpl
/*      */     //   3905: ifle -> 3912
/*      */     //   3908: iconst_1
/*      */     //   3909: goto -> 3913
/*      */     //   3912: iconst_0
/*      */     //   3913: istore #31
/*      */     //   3915: iload #31
/*      */     //   3917: ifeq -> 3965
/*      */     //   3920: dload #20
/*      */     //   3922: ldc2_w 0.5
/*      */     //   3925: dcmpg
/*      */     //   3926: ifge -> 3947
/*      */     //   3929: aload #6
/*      */     //   3931: aload #16
/*      */     //   3933: getstatic net/minecraft/class_2768.field_12663 : Lnet/minecraft/class_2768;
/*      */     //   3936: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3939: checkcast net/minecraft/class_2680
/*      */     //   3942: astore #6
/*      */     //   3944: goto -> 4007
/*      */     //   3947: aload #6
/*      */     //   3949: aload #16
/*      */     //   3951: getstatic net/minecraft/class_2768.field_12664 : Lnet/minecraft/class_2768;
/*      */     //   3954: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3957: checkcast net/minecraft/class_2680
/*      */     //   3960: astore #6
/*      */     //   3962: goto -> 4007
/*      */     //   3965: dload #20
/*      */     //   3967: ldc2_w 0.5
/*      */     //   3970: dcmpg
/*      */     //   3971: ifge -> 3992
/*      */     //   3974: aload #6
/*      */     //   3976: aload #16
/*      */     //   3978: getstatic net/minecraft/class_2768.field_12672 : Lnet/minecraft/class_2768;
/*      */     //   3981: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   3984: checkcast net/minecraft/class_2680
/*      */     //   3987: astore #6
/*      */     //   3989: goto -> 4007
/*      */     //   3992: aload #6
/*      */     //   3994: aload #16
/*      */     //   3996: getstatic net/minecraft/class_2768.field_12671 : Lnet/minecraft/class_2768;
/*      */     //   3999: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4002: checkcast net/minecraft/class_2680
/*      */     //   4005: astore #6
/*      */     //   4007: goto -> 4430
/*      */     //   4010: aload #30
/*      */     //   4012: getstatic net/minecraft/class_2768.field_12663 : Lnet/minecraft/class_2768;
/*      */     //   4015: if_acmpeq -> 4026
/*      */     //   4018: aload #30
/*      */     //   4020: getstatic net/minecraft/class_2768.field_12664 : Lnet/minecraft/class_2768;
/*      */     //   4023: if_acmpne -> 4031
/*      */     //   4026: iload #26
/*      */     //   4028: goto -> 4033
/*      */     //   4031: iload #27
/*      */     //   4033: istore #31
/*      */     //   4035: aload #30
/*      */     //   4037: getstatic net/minecraft/class_2768.field_12663 : Lnet/minecraft/class_2768;
/*      */     //   4040: if_acmpeq -> 4051
/*      */     //   4043: aload #30
/*      */     //   4045: getstatic net/minecraft/class_2768.field_12672 : Lnet/minecraft/class_2768;
/*      */     //   4048: if_acmpne -> 4056
/*      */     //   4051: iload #28
/*      */     //   4053: goto -> 4058
/*      */     //   4056: iload #29
/*      */     //   4058: istore #32
/*      */     //   4060: iload #31
/*      */     //   4062: ifeq -> 4088
/*      */     //   4065: iload #32
/*      */     //   4067: ifne -> 4088
/*      */     //   4070: aload #6
/*      */     //   4072: aload #16
/*      */     //   4074: getstatic net/minecraft/class_2768.field_12674 : Lnet/minecraft/class_2768;
/*      */     //   4077: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4080: checkcast net/minecraft/class_2680
/*      */     //   4083: astore #6
/*      */     //   4085: goto -> 4157
/*      */     //   4088: iload #31
/*      */     //   4090: ifne -> 4116
/*      */     //   4093: iload #32
/*      */     //   4095: ifeq -> 4116
/*      */     //   4098: aload #6
/*      */     //   4100: aload #16
/*      */     //   4102: getstatic net/minecraft/class_2768.field_12665 : Lnet/minecraft/class_2768;
/*      */     //   4105: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4108: checkcast net/minecraft/class_2680
/*      */     //   4111: astore #6
/*      */     //   4113: goto -> 4157
/*      */     //   4116: dload #22
/*      */     //   4118: dload #24
/*      */     //   4120: dcmpl
/*      */     //   4121: ifle -> 4142
/*      */     //   4124: aload #6
/*      */     //   4126: aload #16
/*      */     //   4128: getstatic net/minecraft/class_2768.field_12674 : Lnet/minecraft/class_2768;
/*      */     //   4131: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4134: checkcast net/minecraft/class_2680
/*      */     //   4137: astore #6
/*      */     //   4139: goto -> 4157
/*      */     //   4142: aload #6
/*      */     //   4144: aload #16
/*      */     //   4146: getstatic net/minecraft/class_2768.field_12665 : Lnet/minecraft/class_2768;
/*      */     //   4149: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4152: checkcast net/minecraft/class_2680
/*      */     //   4155: astore #6
/*      */     //   4157: goto -> 4430
/*      */     //   4160: dload #24
/*      */     //   4162: dload #22
/*      */     //   4164: dcmpl
/*      */     //   4165: ifle -> 4220
/*      */     //   4168: dload #20
/*      */     //   4170: ldc2_w 0.5
/*      */     //   4173: dcmpg
/*      */     //   4174: ifge -> 4200
/*      */     //   4177: iload #29
/*      */     //   4179: ifeq -> 4220
/*      */     //   4182: aload #6
/*      */     //   4184: aload #16
/*      */     //   4186: getstatic net/minecraft/class_2768.field_12670 : Lnet/minecraft/class_2768;
/*      */     //   4189: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4192: checkcast net/minecraft/class_2680
/*      */     //   4195: astore #6
/*      */     //   4197: goto -> 4220
/*      */     //   4200: iload #28
/*      */     //   4202: ifeq -> 4220
/*      */     //   4205: aload #6
/*      */     //   4207: aload #16
/*      */     //   4209: getstatic net/minecraft/class_2768.field_12668 : Lnet/minecraft/class_2768;
/*      */     //   4212: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4215: checkcast net/minecraft/class_2680
/*      */     //   4218: astore #6
/*      */     //   4220: aload #7
/*      */     //   4222: aload #6
/*      */     //   4224: if_acmpne -> 4430
/*      */     //   4227: iload #28
/*      */     //   4229: ifne -> 4255
/*      */     //   4232: iload #29
/*      */     //   4234: ifne -> 4255
/*      */     //   4237: aload #6
/*      */     //   4239: aload #16
/*      */     //   4241: getstatic net/minecraft/class_2768.field_12674 : Lnet/minecraft/class_2768;
/*      */     //   4244: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4247: checkcast net/minecraft/class_2680
/*      */     //   4250: astore #6
/*      */     //   4252: goto -> 4430
/*      */     //   4255: aload #16
/*      */     //   4257: getstatic net/minecraft/class_2741.field_12507 : Lnet/minecraft/class_2754;
/*      */     //   4260: if_acmpne -> 4430
/*      */     //   4263: iload #28
/*      */     //   4265: ifeq -> 4279
/*      */     //   4268: iload #29
/*      */     //   4270: ifne -> 4279
/*      */     //   4273: iconst_1
/*      */     //   4274: istore #31
/*      */     //   4276: goto -> 4311
/*      */     //   4279: iload #28
/*      */     //   4281: ifne -> 4295
/*      */     //   4284: iload #29
/*      */     //   4286: ifeq -> 4295
/*      */     //   4289: iconst_0
/*      */     //   4290: istore #31
/*      */     //   4292: goto -> 4311
/*      */     //   4295: dload #18
/*      */     //   4297: ldc2_w 0.5
/*      */     //   4300: dcmpl
/*      */     //   4301: ifle -> 4308
/*      */     //   4304: iconst_1
/*      */     //   4305: goto -> 4309
/*      */     //   4308: iconst_0
/*      */     //   4309: istore #31
/*      */     //   4311: iload #31
/*      */     //   4313: ifeq -> 4361
/*      */     //   4316: dload #18
/*      */     //   4318: ldc2_w 0.5
/*      */     //   4321: dcmpg
/*      */     //   4322: ifge -> 4343
/*      */     //   4325: aload #6
/*      */     //   4327: aload #16
/*      */     //   4329: getstatic net/minecraft/class_2768.field_12672 : Lnet/minecraft/class_2768;
/*      */     //   4332: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4335: checkcast net/minecraft/class_2680
/*      */     //   4338: astore #6
/*      */     //   4340: goto -> 4403
/*      */     //   4343: aload #6
/*      */     //   4345: aload #16
/*      */     //   4347: getstatic net/minecraft/class_2768.field_12663 : Lnet/minecraft/class_2768;
/*      */     //   4350: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4353: checkcast net/minecraft/class_2680
/*      */     //   4356: astore #6
/*      */     //   4358: goto -> 4403
/*      */     //   4361: dload #18
/*      */     //   4363: ldc2_w 0.5
/*      */     //   4366: dcmpg
/*      */     //   4367: ifge -> 4388
/*      */     //   4370: aload #6
/*      */     //   4372: aload #16
/*      */     //   4374: getstatic net/minecraft/class_2768.field_12671 : Lnet/minecraft/class_2768;
/*      */     //   4377: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4380: checkcast net/minecraft/class_2680
/*      */     //   4383: astore #6
/*      */     //   4385: goto -> 4403
/*      */     //   4388: aload #6
/*      */     //   4390: aload #16
/*      */     //   4392: getstatic net/minecraft/class_2768.field_12664 : Lnet/minecraft/class_2768;
/*      */     //   4395: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4398: checkcast net/minecraft/class_2680
/*      */     //   4401: astore #6
/*      */     //   4403: goto -> 4430
/*      */     //   4406: aload #6
/*      */     //   4408: getstatic net/minecraft/class_2741.field_12484 : Lnet/minecraft/class_2746;
/*      */     //   4411: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   4414: ifeq -> 4430
/*      */     //   4417: aload #6
/*      */     //   4419: getstatic net/minecraft/class_2741.field_12484 : Lnet/minecraft/class_2746;
/*      */     //   4422: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4425: checkcast net/minecraft/class_2680
/*      */     //   4428: astore #6
/*      */     //   4430: goto -> 7277
/*      */     //   4433: aload #9
/*      */     //   4435: instanceof net/minecraft/class_7714
/*      */     //   4438: ifeq -> 4720
/*      */     //   4441: aload #13
/*      */     //   4443: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4446: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   4449: if_acmpeq -> 7277
/*      */     //   4452: aload #6
/*      */     //   4454: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   4457: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   4460: checkcast net/minecraft/class_2350
/*      */     //   4463: astore #16
/*      */     //   4465: aload #16
/*      */     //   4467: aload #13
/*      */     //   4469: if_acmpne -> 4702
/*      */     //   4472: aload_2
/*      */     //   4473: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   4476: astore #17
/*      */     //   4478: aload #17
/*      */     //   4480: getfield field_1352 : D
/*      */     //   4483: aload #5
/*      */     //   4485: invokevirtual method_10263 : ()I
/*      */     //   4488: i2d
/*      */     //   4489: dsub
/*      */     //   4490: dstore #18
/*      */     //   4492: aload #17
/*      */     //   4494: getfield field_1351 : D
/*      */     //   4497: aload #5
/*      */     //   4499: invokevirtual method_10264 : ()I
/*      */     //   4502: i2d
/*      */     //   4503: dsub
/*      */     //   4504: dstore #20
/*      */     //   4506: aload #17
/*      */     //   4508: getfield field_1350 : D
/*      */     //   4511: aload #5
/*      */     //   4513: invokevirtual method_10260 : ()I
/*      */     //   4516: i2d
/*      */     //   4517: dsub
/*      */     //   4518: dstore #22
/*      */     //   4520: aload #16
/*      */     //   4522: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4525: getstatic net/minecraft/class_2350$class_2351.field_11048 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   4528: if_acmpne -> 4540
/*      */     //   4531: dconst_1
/*      */     //   4532: dload #22
/*      */     //   4534: dsub
/*      */     //   4535: dstore #24
/*      */     //   4537: goto -> 4544
/*      */     //   4540: dload #18
/*      */     //   4542: dstore #24
/*      */     //   4544: aload #16
/*      */     //   4546: invokevirtual method_10171 : ()Lnet/minecraft/class_2350$class_2352;
/*      */     //   4549: getstatic net/minecraft/class_2350$class_2352.field_11060 : Lnet/minecraft/class_2350$class_2352;
/*      */     //   4552: if_acmpne -> 4561
/*      */     //   4555: dconst_1
/*      */     //   4556: dload #24
/*      */     //   4558: dsub
/*      */     //   4559: dstore #24
/*      */     //   4561: dload #20
/*      */     //   4563: ldc2_w 0.5
/*      */     //   4566: dcmpl
/*      */     //   4567: ifle -> 4636
/*      */     //   4570: dload #24
/*      */     //   4572: ldc2_w 0.3333333432674408
/*      */     //   4575: dcmpg
/*      */     //   4576: ifge -> 4595
/*      */     //   4579: aload #6
/*      */     //   4581: getstatic net/minecraft/class_2741.field_41317 : Lnet/minecraft/class_2746;
/*      */     //   4584: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4587: checkcast net/minecraft/class_2680
/*      */     //   4590: astore #6
/*      */     //   4592: goto -> 4699
/*      */     //   4595: dload #24
/*      */     //   4597: ldc2_w 0.6666666865348816
/*      */     //   4600: dcmpg
/*      */     //   4601: ifge -> 4620
/*      */     //   4604: aload #6
/*      */     //   4606: getstatic net/minecraft/class_2741.field_41318 : Lnet/minecraft/class_2746;
/*      */     //   4609: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4612: checkcast net/minecraft/class_2680
/*      */     //   4615: astore #6
/*      */     //   4617: goto -> 4699
/*      */     //   4620: aload #6
/*      */     //   4622: getstatic net/minecraft/class_2741.field_41319 : Lnet/minecraft/class_2746;
/*      */     //   4625: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4628: checkcast net/minecraft/class_2680
/*      */     //   4631: astore #6
/*      */     //   4633: goto -> 4699
/*      */     //   4636: dload #24
/*      */     //   4638: ldc2_w 0.3333333432674408
/*      */     //   4641: dcmpg
/*      */     //   4642: ifge -> 4661
/*      */     //   4645: aload #6
/*      */     //   4647: getstatic net/minecraft/class_2741.field_41320 : Lnet/minecraft/class_2746;
/*      */     //   4650: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4653: checkcast net/minecraft/class_2680
/*      */     //   4656: astore #6
/*      */     //   4658: goto -> 4699
/*      */     //   4661: dload #24
/*      */     //   4663: ldc2_w 0.6666666865348816
/*      */     //   4666: dcmpg
/*      */     //   4667: ifge -> 4686
/*      */     //   4670: aload #6
/*      */     //   4672: getstatic net/minecraft/class_2741.field_41321 : Lnet/minecraft/class_2746;
/*      */     //   4675: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4678: checkcast net/minecraft/class_2680
/*      */     //   4681: astore #6
/*      */     //   4683: goto -> 4699
/*      */     //   4686: aload #6
/*      */     //   4688: getstatic net/minecraft/class_2741.field_41322 : Lnet/minecraft/class_2746;
/*      */     //   4691: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4694: checkcast net/minecraft/class_2680
/*      */     //   4697: astore #6
/*      */     //   4699: goto -> 4717
/*      */     //   4702: aload #6
/*      */     //   4704: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   4707: aload #13
/*      */     //   4709: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4712: checkcast net/minecraft/class_2680
/*      */     //   4715: astore #6
/*      */     //   4717: goto -> 7277
/*      */     //   4720: aload #9
/*      */     //   4722: getstatic net/minecraft/class_2246.field_10282 : Lnet/minecraft/class_2248;
/*      */     //   4725: if_acmpne -> 4788
/*      */     //   4728: aload #6
/*      */     //   4730: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   4733: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   4736: checkcast net/minecraft/class_2350
/*      */     //   4739: astore #16
/*      */     //   4741: aload #16
/*      */     //   4743: aload #13
/*      */     //   4745: invokevirtual method_10153 : ()Lnet/minecraft/class_2350;
/*      */     //   4748: if_acmpne -> 4767
/*      */     //   4751: aload #6
/*      */     //   4753: getstatic net/minecraft/class_2741.field_12484 : Lnet/minecraft/class_2746;
/*      */     //   4756: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4759: checkcast net/minecraft/class_2680
/*      */     //   4762: astore #6
/*      */     //   4764: goto -> 4785
/*      */     //   4767: aload #6
/*      */     //   4769: getstatic net/minecraft/class_2741.field_12525 : Lnet/minecraft/class_2754;
/*      */     //   4772: aload #13
/*      */     //   4774: invokevirtual method_10153 : ()Lnet/minecraft/class_2350;
/*      */     //   4777: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4780: checkcast net/minecraft/class_2680
/*      */     //   4783: astore #6
/*      */     //   4785: goto -> 7277
/*      */     //   4788: aload #9
/*      */     //   4790: getstatic net/minecraft/class_2246.field_10398 : Lnet/minecraft/class_2248;
/*      */     //   4793: if_acmpne -> 4849
/*      */     //   4796: aload #13
/*      */     //   4798: getstatic net/minecraft/class_2350.field_11033 : Lnet/minecraft/class_2350;
/*      */     //   4801: if_acmpeq -> 4849
/*      */     //   4804: aload #13
/*      */     //   4806: getstatic net/minecraft/class_2350.field_11036 : Lnet/minecraft/class_2350;
/*      */     //   4809: if_acmpne -> 4828
/*      */     //   4812: aload #6
/*      */     //   4814: getstatic net/minecraft/class_2741.field_12488 : Lnet/minecraft/class_2746;
/*      */     //   4817: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   4820: checkcast net/minecraft/class_2680
/*      */     //   4823: astore #6
/*      */     //   4825: goto -> 7277
/*      */     //   4828: aload #6
/*      */     //   4830: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   4833: aload #13
/*      */     //   4835: invokevirtual method_10153 : ()Lnet/minecraft/class_2350;
/*      */     //   4838: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4841: checkcast net/minecraft/class_2680
/*      */     //   4844: astore #6
/*      */     //   4846: goto -> 7277
/*      */     //   4849: aload #9
/*      */     //   4851: getstatic net/minecraft/class_2246.field_41072 : Lnet/minecraft/class_2248;
/*      */     //   4854: if_acmpne -> 4926
/*      */     //   4857: aload #6
/*      */     //   4859: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4862: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   4865: checkcast net/minecraft/class_2350$class_2351
/*      */     //   4868: astore #16
/*      */     //   4870: aload #16
/*      */     //   4872: aload #13
/*      */     //   4874: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4877: if_acmpeq -> 4901
/*      */     //   4880: aload #6
/*      */     //   4882: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4885: aload #13
/*      */     //   4887: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4890: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4893: checkcast net/minecraft/class_2680
/*      */     //   4896: astore #6
/*      */     //   4898: goto -> 4923
/*      */     //   4901: getstatic net/minecraft/class_2246.field_41073 : Lnet/minecraft/class_2248;
/*      */     //   4904: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   4907: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4910: aload #13
/*      */     //   4912: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4915: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4918: checkcast net/minecraft/class_2680
/*      */     //   4921: astore #6
/*      */     //   4923: goto -> 7277
/*      */     //   4926: aload #9
/*      */     //   4928: getstatic net/minecraft/class_2246.field_41073 : Lnet/minecraft/class_2248;
/*      */     //   4931: if_acmpne -> 5003
/*      */     //   4934: aload #6
/*      */     //   4936: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4939: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   4942: checkcast net/minecraft/class_2350$class_2351
/*      */     //   4945: astore #16
/*      */     //   4947: aload #16
/*      */     //   4949: aload #13
/*      */     //   4951: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4954: if_acmpeq -> 4978
/*      */     //   4957: aload #6
/*      */     //   4959: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4962: aload #13
/*      */     //   4964: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4967: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4970: checkcast net/minecraft/class_2680
/*      */     //   4973: astore #6
/*      */     //   4975: goto -> 5000
/*      */     //   4978: getstatic net/minecraft/class_2246.field_41072 : Lnet/minecraft/class_2248;
/*      */     //   4981: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   4984: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   4987: aload #13
/*      */     //   4989: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   4992: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   4995: checkcast net/minecraft/class_2680
/*      */     //   4998: astore #6
/*      */     //   5000: goto -> 7277
/*      */     //   5003: aload #9
/*      */     //   5005: instanceof net/minecraft/class_2281
/*      */     //   5008: ifeq -> 5040
/*      */     //   5011: aload #13
/*      */     //   5013: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   5016: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   5019: if_acmpeq -> 5040
/*      */     //   5022: aload #6
/*      */     //   5024: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   5027: aload #13
/*      */     //   5029: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5032: checkcast net/minecraft/class_2680
/*      */     //   5035: astore #6
/*      */     //   5037: goto -> 7277
/*      */     //   5040: getstatic com/moulberry/axiom/capabilities/Tinker.BI_STRIPPABLE_MAP : Ljava/util/Map;
/*      */     //   5043: aload #9
/*      */     //   5045: invokeinterface containsKey : (Ljava/lang/Object;)Z
/*      */     //   5050: ifeq -> 5083
/*      */     //   5053: getstatic com/moulberry/axiom/capabilities/Tinker.BI_STRIPPABLE_MAP : Ljava/util/Map;
/*      */     //   5056: aload #9
/*      */     //   5058: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5063: checkcast net/minecraft/class_2248
/*      */     //   5066: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5069: astore #16
/*      */     //   5071: aload #6
/*      */     //   5073: aload #16
/*      */     //   5075: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   5078: astore #6
/*      */     //   5080: goto -> 7277
/*      */     //   5083: aload #9
/*      */     //   5085: getstatic net/minecraft/class_2246.field_16332 : Lnet/minecraft/class_2248;
/*      */     //   5088: if_acmpne -> 5107
/*      */     //   5091: aload #6
/*      */     //   5093: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   5096: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5099: checkcast net/minecraft/class_2680
/*      */     //   5102: astore #6
/*      */     //   5104: goto -> 7277
/*      */     //   5107: aload #9
/*      */     //   5109: getstatic net/minecraft/class_2246.field_10214 : Lnet/minecraft/class_2248;
/*      */     //   5112: if_acmpne -> 5204
/*      */     //   5115: aload #6
/*      */     //   5117: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5120: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   5123: checkcast net/minecraft/class_2756
/*      */     //   5126: astore #16
/*      */     //   5128: aload #16
/*      */     //   5130: getstatic net/minecraft/class_2756.field_12609 : Lnet/minecraft/class_2756;
/*      */     //   5133: if_acmpne -> 5166
/*      */     //   5136: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5139: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5142: astore #6
/*      */     //   5144: aload #10
/*      */     //   5146: aload #5
/*      */     //   5148: invokevirtual method_10074 : ()Lnet/minecraft/class_2338;
/*      */     //   5151: getstatic net/minecraft/class_2246.field_10479 : Lnet/minecraft/class_2248;
/*      */     //   5154: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5157: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5162: pop
/*      */     //   5163: goto -> 5201
/*      */     //   5166: aload #16
/*      */     //   5168: getstatic net/minecraft/class_2756.field_12607 : Lnet/minecraft/class_2756;
/*      */     //   5171: if_acmpne -> 5201
/*      */     //   5174: getstatic net/minecraft/class_2246.field_10479 : Lnet/minecraft/class_2248;
/*      */     //   5177: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5180: astore #6
/*      */     //   5182: aload #10
/*      */     //   5184: aload #5
/*      */     //   5186: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5189: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5192: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5195: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5200: pop
/*      */     //   5201: goto -> 7277
/*      */     //   5204: aload #9
/*      */     //   5206: getstatic net/minecraft/class_2246.field_10479 : Lnet/minecraft/class_2248;
/*      */     //   5209: if_acmpne -> 5284
/*      */     //   5212: aload_3
/*      */     //   5213: aload #5
/*      */     //   5215: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5218: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   5221: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   5224: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5227: if_acmpne -> 5284
/*      */     //   5230: getstatic net/minecraft/class_2246.field_10214 : Lnet/minecraft/class_2248;
/*      */     //   5233: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5236: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5239: getstatic net/minecraft/class_2756.field_12607 : Lnet/minecraft/class_2756;
/*      */     //   5242: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5245: checkcast net/minecraft/class_2680
/*      */     //   5248: astore #6
/*      */     //   5250: aload #10
/*      */     //   5252: aload #5
/*      */     //   5254: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5257: getstatic net/minecraft/class_2246.field_10214 : Lnet/minecraft/class_2248;
/*      */     //   5260: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5263: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5266: getstatic net/minecraft/class_2756.field_12609 : Lnet/minecraft/class_2756;
/*      */     //   5269: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5272: checkcast net/minecraft/class_2680
/*      */     //   5275: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5280: pop
/*      */     //   5281: goto -> 7277
/*      */     //   5284: aload #9
/*      */     //   5286: getstatic net/minecraft/class_2246.field_10313 : Lnet/minecraft/class_2248;
/*      */     //   5289: if_acmpne -> 5381
/*      */     //   5292: aload #6
/*      */     //   5294: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5297: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   5300: checkcast net/minecraft/class_2756
/*      */     //   5303: astore #16
/*      */     //   5305: aload #16
/*      */     //   5307: getstatic net/minecraft/class_2756.field_12609 : Lnet/minecraft/class_2756;
/*      */     //   5310: if_acmpne -> 5343
/*      */     //   5313: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5316: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5319: astore #6
/*      */     //   5321: aload #10
/*      */     //   5323: aload #5
/*      */     //   5325: invokevirtual method_10074 : ()Lnet/minecraft/class_2338;
/*      */     //   5328: getstatic net/minecraft/class_2246.field_10112 : Lnet/minecraft/class_2248;
/*      */     //   5331: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5334: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5339: pop
/*      */     //   5340: goto -> 5378
/*      */     //   5343: aload #16
/*      */     //   5345: getstatic net/minecraft/class_2756.field_12607 : Lnet/minecraft/class_2756;
/*      */     //   5348: if_acmpne -> 5378
/*      */     //   5351: getstatic net/minecraft/class_2246.field_10112 : Lnet/minecraft/class_2248;
/*      */     //   5354: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5357: astore #6
/*      */     //   5359: aload #10
/*      */     //   5361: aload #5
/*      */     //   5363: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5366: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5369: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5372: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5377: pop
/*      */     //   5378: goto -> 7277
/*      */     //   5381: aload #9
/*      */     //   5383: getstatic net/minecraft/class_2246.field_10108 : Lnet/minecraft/class_2248;
/*      */     //   5386: if_acmpne -> 5412
/*      */     //   5389: getstatic net/minecraft/class_2246.field_10211 : Lnet/minecraft/class_2248;
/*      */     //   5392: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5395: getstatic net/minecraft/class_2741.field_12516 : Lnet/minecraft/class_2754;
/*      */     //   5398: getstatic net/minecraft/class_2737.field_12469 : Lnet/minecraft/class_2737;
/*      */     //   5401: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5404: checkcast net/minecraft/class_2680
/*      */     //   5407: astore #6
/*      */     //   5409: goto -> 7277
/*      */     //   5412: aload #9
/*      */     //   5414: getstatic net/minecraft/class_2246.field_10211 : Lnet/minecraft/class_2248;
/*      */     //   5417: if_acmpne -> 5495
/*      */     //   5420: aload #6
/*      */     //   5422: getstatic net/minecraft/class_2741.field_12516 : Lnet/minecraft/class_2754;
/*      */     //   5425: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5428: checkcast net/minecraft/class_2680
/*      */     //   5431: astore #6
/*      */     //   5433: aload #6
/*      */     //   5435: getstatic net/minecraft/class_2741.field_12516 : Lnet/minecraft/class_2754;
/*      */     //   5438: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   5441: checkcast net/minecraft/class_2737
/*      */     //   5444: astore #16
/*      */     //   5446: aload #16
/*      */     //   5448: getstatic net/minecraft/class_2737.field_12469 : Lnet/minecraft/class_2737;
/*      */     //   5451: if_acmpne -> 5492
/*      */     //   5454: aload_3
/*      */     //   5455: aload #5
/*      */     //   5457: invokevirtual method_10074 : ()Lnet/minecraft/class_2338;
/*      */     //   5460: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   5463: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   5466: astore #17
/*      */     //   5468: aload #17
/*      */     //   5470: getstatic net/minecraft/class_2246.field_10211 : Lnet/minecraft/class_2248;
/*      */     //   5473: if_acmpeq -> 5492
/*      */     //   5476: aload #17
/*      */     //   5478: getstatic net/minecraft/class_2246.field_10108 : Lnet/minecraft/class_2248;
/*      */     //   5481: if_acmpeq -> 5492
/*      */     //   5484: getstatic net/minecraft/class_2246.field_10108 : Lnet/minecraft/class_2248;
/*      */     //   5487: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5490: astore #6
/*      */     //   5492: goto -> 7277
/*      */     //   5495: aload #9
/*      */     //   5497: getstatic net/minecraft/class_2246.field_28675 : Lnet/minecraft/class_2248;
/*      */     //   5500: if_acmpne -> 5560
/*      */     //   5503: aload_3
/*      */     //   5504: aload #5
/*      */     //   5506: invokevirtual method_10074 : ()Lnet/minecraft/class_2338;
/*      */     //   5509: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   5512: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   5515: astore #16
/*      */     //   5517: aload #16
/*      */     //   5519: getstatic net/minecraft/class_2246.field_28675 : Lnet/minecraft/class_2248;
/*      */     //   5522: if_acmpeq -> 5533
/*      */     //   5525: aload #16
/*      */     //   5527: getstatic net/minecraft/class_2246.field_28676 : Lnet/minecraft/class_2248;
/*      */     //   5530: if_acmpne -> 5544
/*      */     //   5533: getstatic net/minecraft/class_2246.field_28676 : Lnet/minecraft/class_2248;
/*      */     //   5536: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5539: astore #6
/*      */     //   5541: goto -> 5557
/*      */     //   5544: aload #6
/*      */     //   5546: getstatic net/minecraft/class_2741.field_28716 : Lnet/minecraft/class_2746;
/*      */     //   5549: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5552: checkcast net/minecraft/class_2680
/*      */     //   5555: astore #6
/*      */     //   5557: goto -> 7277
/*      */     //   5560: aload #9
/*      */     //   5562: getstatic net/minecraft/class_2246.field_22123 : Lnet/minecraft/class_2248;
/*      */     //   5565: if_acmpne -> 5579
/*      */     //   5568: getstatic net/minecraft/class_2246.field_22124 : Lnet/minecraft/class_2248;
/*      */     //   5571: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5574: astore #6
/*      */     //   5576: goto -> 7277
/*      */     //   5579: aload #9
/*      */     //   5581: getstatic net/minecraft/class_2246.field_28679 : Lnet/minecraft/class_2248;
/*      */     //   5584: if_acmpne -> 5598
/*      */     //   5587: getstatic net/minecraft/class_2246.field_28678 : Lnet/minecraft/class_2248;
/*      */     //   5590: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5593: astore #6
/*      */     //   5595: goto -> 7277
/*      */     //   5598: aload #9
/*      */     //   5600: getstatic net/minecraft/class_2246.field_28678 : Lnet/minecraft/class_2248;
/*      */     //   5603: if_acmpne -> 5617
/*      */     //   5606: getstatic net/minecraft/class_2246.field_28679 : Lnet/minecraft/class_2248;
/*      */     //   5609: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5612: astore #6
/*      */     //   5614: goto -> 7277
/*      */     //   5617: aload #9
/*      */     //   5619: getstatic net/minecraft/class_2246.field_10219 : Lnet/minecraft/class_2248;
/*      */     //   5622: if_acmpne -> 5636
/*      */     //   5625: getstatic net/minecraft/class_2246.field_10194 : Lnet/minecraft/class_2248;
/*      */     //   5628: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5631: astore #6
/*      */     //   5633: goto -> 7277
/*      */     //   5636: aload #9
/*      */     //   5638: getstatic net/minecraft/class_2246.field_10194 : Lnet/minecraft/class_2248;
/*      */     //   5641: if_acmpne -> 5655
/*      */     //   5644: getstatic net/minecraft/class_2246.field_10219 : Lnet/minecraft/class_2248;
/*      */     //   5647: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5650: astore #6
/*      */     //   5652: goto -> 7277
/*      */     //   5655: aload #9
/*      */     //   5657: getstatic net/minecraft/class_2246.field_43230 : Lnet/minecraft/class_2248;
/*      */     //   5660: if_acmpne -> 5679
/*      */     //   5663: aload #6
/*      */     //   5665: getstatic net/minecraft/class_2741.field_12530 : Lnet/minecraft/class_2758;
/*      */     //   5668: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5671: checkcast net/minecraft/class_2680
/*      */     //   5674: astore #6
/*      */     //   5676: goto -> 7277
/*      */     //   5679: aload #9
/*      */     //   5681: getstatic net/minecraft/class_2246.field_23152 : Lnet/minecraft/class_2248;
/*      */     //   5684: if_acmpne -> 5703
/*      */     //   5687: aload #6
/*      */     //   5689: getstatic net/minecraft/class_2741.field_23187 : Lnet/minecraft/class_2758;
/*      */     //   5692: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5695: checkcast net/minecraft/class_2680
/*      */     //   5698: astore #6
/*      */     //   5700: goto -> 7277
/*      */     //   5703: aload #9
/*      */     //   5705: getstatic net/minecraft/class_2246.field_22124 : Lnet/minecraft/class_2248;
/*      */     //   5708: if_acmpne -> 5722
/*      */     //   5711: getstatic net/minecraft/class_2246.field_22123 : Lnet/minecraft/class_2248;
/*      */     //   5714: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5717: astore #6
/*      */     //   5719: goto -> 7277
/*      */     //   5722: aload #9
/*      */     //   5724: getstatic net/minecraft/class_2246.field_23078 : Lnet/minecraft/class_2248;
/*      */     //   5727: if_acmpne -> 5741
/*      */     //   5730: getstatic net/minecraft/class_2246.field_23079 : Lnet/minecraft/class_2248;
/*      */     //   5733: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5736: astore #6
/*      */     //   5738: goto -> 7277
/*      */     //   5741: aload #9
/*      */     //   5743: getstatic net/minecraft/class_2246.field_23079 : Lnet/minecraft/class_2248;
/*      */     //   5746: if_acmpne -> 5760
/*      */     //   5749: getstatic net/minecraft/class_2246.field_23078 : Lnet/minecraft/class_2248;
/*      */     //   5752: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5755: astore #6
/*      */     //   5757: goto -> 7277
/*      */     //   5760: aload #9
/*      */     //   5762: getstatic net/minecraft/class_2246.field_10112 : Lnet/minecraft/class_2248;
/*      */     //   5765: if_acmpne -> 5840
/*      */     //   5768: aload_3
/*      */     //   5769: aload #5
/*      */     //   5771: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5774: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   5777: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   5780: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
/*      */     //   5783: if_acmpne -> 5840
/*      */     //   5786: getstatic net/minecraft/class_2246.field_10313 : Lnet/minecraft/class_2248;
/*      */     //   5789: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5792: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5795: getstatic net/minecraft/class_2756.field_12607 : Lnet/minecraft/class_2756;
/*      */     //   5798: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5801: checkcast net/minecraft/class_2680
/*      */     //   5804: astore #6
/*      */     //   5806: aload #10
/*      */     //   5808: aload #5
/*      */     //   5810: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
/*      */     //   5813: getstatic net/minecraft/class_2246.field_10313 : Lnet/minecraft/class_2248;
/*      */     //   5816: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5819: getstatic net/minecraft/class_2741.field_12533 : Lnet/minecraft/class_2754;
/*      */     //   5822: getstatic net/minecraft/class_2756.field_12609 : Lnet/minecraft/class_2756;
/*      */     //   5825: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5828: checkcast net/minecraft/class_2680
/*      */     //   5831: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   5836: pop
/*      */     //   5837: goto -> 7277
/*      */     //   5840: aload #9
/*      */     //   5842: instanceof net/minecraft/class_2366
/*      */     //   5845: ifeq -> 5864
/*      */     //   5848: aload #6
/*      */     //   5850: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   5853: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5856: checkcast net/minecraft/class_2680
/*      */     //   5859: astore #6
/*      */     //   5861: goto -> 7277
/*      */     //   5864: aload #9
/*      */     //   5866: instanceof net/minecraft/class_2344
/*      */     //   5869: ifeq -> 5932
/*      */     //   5872: aload #6
/*      */     //   5874: getstatic net/minecraft/class_2741.field_12510 : Lnet/minecraft/class_2758;
/*      */     //   5877: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   5880: checkcast java/lang/Integer
/*      */     //   5883: invokevirtual intValue : ()I
/*      */     //   5886: bipush #7
/*      */     //   5888: if_icmpeq -> 5912
/*      */     //   5891: aload #6
/*      */     //   5893: getstatic net/minecraft/class_2741.field_12510 : Lnet/minecraft/class_2758;
/*      */     //   5896: bipush #7
/*      */     //   5898: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   5901: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5904: checkcast net/minecraft/class_2680
/*      */     //   5907: astore #6
/*      */     //   5909: goto -> 7277
/*      */     //   5912: aload #6
/*      */     //   5914: getstatic net/minecraft/class_2741.field_12510 : Lnet/minecraft/class_2758;
/*      */     //   5917: iconst_0
/*      */     //   5918: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   5921: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   5924: checkcast net/minecraft/class_2680
/*      */     //   5927: astore #6
/*      */     //   5929: goto -> 7277
/*      */     //   5932: aload #9
/*      */     //   5934: instanceof net/minecraft/class_3736
/*      */     //   5937: ifeq -> 5956
/*      */     //   5940: aload #6
/*      */     //   5942: getstatic net/minecraft/class_2741.field_16562 : Lnet/minecraft/class_2746;
/*      */     //   5945: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   5948: checkcast net/minecraft/class_2680
/*      */     //   5951: astore #6
/*      */     //   5953: goto -> 7277
/*      */     //   5956: aload #9
/*      */     //   5958: getstatic net/minecraft/class_2246.field_27164 : Lnet/minecraft/class_2248;
/*      */     //   5961: if_acmpne -> 5980
/*      */     //   5964: aload #6
/*      */     //   5966: getstatic net/minecraft/class_2246.field_27163 : Lnet/minecraft/class_2248;
/*      */     //   5969: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5972: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   5975: astore #6
/*      */     //   5977: goto -> 7277
/*      */     //   5980: aload #9
/*      */     //   5982: getstatic net/minecraft/class_2246.field_27163 : Lnet/minecraft/class_2248;
/*      */     //   5985: if_acmpne -> 6004
/*      */     //   5988: aload #6
/*      */     //   5990: getstatic net/minecraft/class_2246.field_27162 : Lnet/minecraft/class_2248;
/*      */     //   5993: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   5996: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   5999: astore #6
/*      */     //   6001: goto -> 7277
/*      */     //   6004: aload #9
/*      */     //   6006: getstatic net/minecraft/class_2246.field_27162 : Lnet/minecraft/class_2248;
/*      */     //   6009: if_acmpne -> 6028
/*      */     //   6012: aload #6
/*      */     //   6014: getstatic net/minecraft/class_2246.field_27161 : Lnet/minecraft/class_2248;
/*      */     //   6017: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6020: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   6023: astore #6
/*      */     //   6025: goto -> 7277
/*      */     //   6028: aload #9
/*      */     //   6030: getstatic net/minecraft/class_2246.field_27161 : Lnet/minecraft/class_2248;
/*      */     //   6033: if_acmpne -> 6052
/*      */     //   6036: aload #6
/*      */     //   6038: getstatic net/minecraft/class_2246.field_27164 : Lnet/minecraft/class_2248;
/*      */     //   6041: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6044: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   6047: astore #6
/*      */     //   6049: goto -> 7277
/*      */     //   6052: aload #6
/*      */     //   6054: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   6057: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6060: ifeq -> 6084
/*      */     //   6063: aload #6
/*      */     //   6065: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   6068: aload #13
/*      */     //   6070: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   6073: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6076: checkcast net/minecraft/class_2680
/*      */     //   6079: astore #6
/*      */     //   6081: goto -> 7277
/*      */     //   6084: aload #6
/*      */     //   6086: getstatic net/minecraft/class_2741.field_12493 : Lnet/minecraft/class_2746;
/*      */     //   6089: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6092: ifeq -> 6111
/*      */     //   6095: aload #6
/*      */     //   6097: getstatic net/minecraft/class_2741.field_12493 : Lnet/minecraft/class_2746;
/*      */     //   6100: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6103: checkcast net/minecraft/class_2680
/*      */     //   6106: astore #6
/*      */     //   6108: goto -> 7277
/*      */     //   6111: aload #6
/*      */     //   6113: getstatic net/minecraft/class_2741.field_42835 : Lnet/minecraft/class_2758;
/*      */     //   6116: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6119: ifeq -> 6138
/*      */     //   6122: aload #6
/*      */     //   6124: getstatic net/minecraft/class_2741.field_42835 : Lnet/minecraft/class_2758;
/*      */     //   6127: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6130: checkcast net/minecraft/class_2680
/*      */     //   6133: astore #6
/*      */     //   6135: goto -> 7277
/*      */     //   6138: aload #6
/*      */     //   6140: getstatic net/minecraft/class_2741.field_12548 : Lnet/minecraft/class_2746;
/*      */     //   6143: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6146: ifeq -> 6165
/*      */     //   6149: aload #6
/*      */     //   6151: getstatic net/minecraft/class_2741.field_12548 : Lnet/minecraft/class_2746;
/*      */     //   6154: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6157: checkcast net/minecraft/class_2680
/*      */     //   6160: astore #6
/*      */     //   6162: goto -> 7277
/*      */     //   6165: aload #6
/*      */     //   6167: getstatic net/minecraft/class_2741.field_28716 : Lnet/minecraft/class_2746;
/*      */     //   6170: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6173: ifeq -> 6192
/*      */     //   6176: aload #6
/*      */     //   6178: getstatic net/minecraft/class_2741.field_28716 : Lnet/minecraft/class_2746;
/*      */     //   6181: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6184: checkcast net/minecraft/class_2680
/*      */     //   6187: astore #6
/*      */     //   6189: goto -> 7277
/*      */     //   6192: aload #6
/*      */     //   6194: getstatic net/minecraft/class_2741.field_42836 : Lnet/minecraft/class_2758;
/*      */     //   6197: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6200: ifeq -> 6219
/*      */     //   6203: aload #6
/*      */     //   6205: getstatic net/minecraft/class_2741.field_42836 : Lnet/minecraft/class_2758;
/*      */     //   6208: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6211: checkcast net/minecraft/class_2680
/*      */     //   6214: astore #6
/*      */     //   6216: goto -> 7277
/*      */     //   6219: aload #6
/*      */     //   6221: getstatic net/minecraft/class_2741.field_12536 : Lnet/minecraft/class_2758;
/*      */     //   6224: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6227: ifeq -> 6246
/*      */     //   6230: aload #6
/*      */     //   6232: getstatic net/minecraft/class_2741.field_12536 : Lnet/minecraft/class_2758;
/*      */     //   6235: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6238: checkcast net/minecraft/class_2680
/*      */     //   6241: astore #6
/*      */     //   6243: goto -> 7277
/*      */     //   6246: aload #6
/*      */     //   6248: getstatic net/minecraft/class_2741.field_12509 : Lnet/minecraft/class_2758;
/*      */     //   6251: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6254: ifeq -> 6273
/*      */     //   6257: aload #6
/*      */     //   6259: getstatic net/minecraft/class_2741.field_12509 : Lnet/minecraft/class_2758;
/*      */     //   6262: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6265: checkcast net/minecraft/class_2680
/*      */     //   6268: astore #6
/*      */     //   6270: goto -> 7277
/*      */     //   6273: aload #6
/*      */     //   6275: getstatic net/minecraft/class_2741.field_28063 : Lnet/minecraft/class_2754;
/*      */     //   6278: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6281: ifeq -> 6300
/*      */     //   6284: aload #6
/*      */     //   6286: getstatic net/minecraft/class_2741.field_28063 : Lnet/minecraft/class_2754;
/*      */     //   6289: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6292: checkcast net/minecraft/class_2680
/*      */     //   6295: astore #6
/*      */     //   6297: goto -> 7277
/*      */     //   6300: aload #9
/*      */     //   6302: getstatic net/minecraft/class_2246.field_10593 : Lnet/minecraft/class_2248;
/*      */     //   6305: if_acmpne -> 6332
/*      */     //   6308: getstatic net/minecraft/class_2246.field_27097 : Lnet/minecraft/class_2248;
/*      */     //   6311: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6314: getstatic net/minecraft/class_2741.field_12513 : Lnet/minecraft/class_2758;
/*      */     //   6317: iconst_1
/*      */     //   6318: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   6321: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6324: checkcast net/minecraft/class_2680
/*      */     //   6327: astore #6
/*      */     //   6329: goto -> 7277
/*      */     //   6332: aload #6
/*      */     //   6334: getstatic net/minecraft/class_2741.field_12513 : Lnet/minecraft/class_2758;
/*      */     //   6337: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6340: ifeq -> 6396
/*      */     //   6343: aload #9
/*      */     //   6345: getstatic net/minecraft/class_2246.field_27097 : Lnet/minecraft/class_2248;
/*      */     //   6348: if_acmpne -> 6380
/*      */     //   6351: aload #6
/*      */     //   6353: getstatic net/minecraft/class_2741.field_12513 : Lnet/minecraft/class_2758;
/*      */     //   6356: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   6359: checkcast java/lang/Integer
/*      */     //   6362: invokevirtual intValue : ()I
/*      */     //   6365: iconst_3
/*      */     //   6366: if_icmpne -> 6380
/*      */     //   6369: getstatic net/minecraft/class_2246.field_10593 : Lnet/minecraft/class_2248;
/*      */     //   6372: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6375: astore #6
/*      */     //   6377: goto -> 7277
/*      */     //   6380: aload #6
/*      */     //   6382: getstatic net/minecraft/class_2741.field_12513 : Lnet/minecraft/class_2758;
/*      */     //   6385: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6388: checkcast net/minecraft/class_2680
/*      */     //   6391: astore #6
/*      */     //   6393: goto -> 7277
/*      */     //   6396: aload #6
/*      */     //   6398: getstatic net/minecraft/class_2741.field_17586 : Lnet/minecraft/class_2758;
/*      */     //   6401: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6404: ifeq -> 6423
/*      */     //   6407: aload #6
/*      */     //   6409: getstatic net/minecraft/class_2741.field_17586 : Lnet/minecraft/class_2758;
/*      */     //   6412: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6415: checkcast net/minecraft/class_2680
/*      */     //   6418: astore #6
/*      */     //   6420: goto -> 7277
/*      */     //   6423: aload #6
/*      */     //   6425: getstatic net/minecraft/class_2741.field_17393 : Lnet/minecraft/class_2746;
/*      */     //   6428: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6431: ifeq -> 6450
/*      */     //   6434: aload #6
/*      */     //   6436: getstatic net/minecraft/class_2741.field_17393 : Lnet/minecraft/class_2746;
/*      */     //   6439: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6442: checkcast net/minecraft/class_2680
/*      */     //   6445: astore #6
/*      */     //   6447: goto -> 7277
/*      */     //   6450: aload #6
/*      */     //   6452: getstatic net/minecraft/class_2741.field_28717 : Lnet/minecraft/class_2754;
/*      */     //   6455: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6458: ifeq -> 6477
/*      */     //   6461: aload #6
/*      */     //   6463: getstatic net/minecraft/class_2741.field_28717 : Lnet/minecraft/class_2754;
/*      */     //   6466: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6469: checkcast net/minecraft/class_2680
/*      */     //   6472: astore #6
/*      */     //   6474: goto -> 7277
/*      */     //   6477: aload #6
/*      */     //   6479: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   6482: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6485: ifeq -> 6518
/*      */     //   6488: aload #6
/*      */     //   6490: invokevirtual method_28501 : ()Ljava/util/Collection;
/*      */     //   6493: invokeinterface size : ()I
/*      */     //   6498: iconst_1
/*      */     //   6499: if_icmpne -> 6518
/*      */     //   6502: aload #6
/*      */     //   6504: getstatic net/minecraft/class_2741.field_12496 : Lnet/minecraft/class_2754;
/*      */     //   6507: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6510: checkcast net/minecraft/class_2680
/*      */     //   6513: astore #6
/*      */     //   6515: goto -> 7277
/*      */     //   6518: aload #6
/*      */     //   6520: getstatic net/minecraft/class_2741.field_20432 : Lnet/minecraft/class_2758;
/*      */     //   6523: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6526: ifeq -> 6591
/*      */     //   6529: aload #6
/*      */     //   6531: getstatic net/minecraft/class_2741.field_20432 : Lnet/minecraft/class_2758;
/*      */     //   6534: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   6537: checkcast java/lang/Integer
/*      */     //   6540: invokevirtual intValue : ()I
/*      */     //   6543: istore #16
/*      */     //   6545: iload #16
/*      */     //   6547: iconst_5
/*      */     //   6548: if_icmpne -> 6571
/*      */     //   6551: aload #6
/*      */     //   6553: getstatic net/minecraft/class_2741.field_20432 : Lnet/minecraft/class_2758;
/*      */     //   6556: iconst_0
/*      */     //   6557: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   6560: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6563: checkcast net/minecraft/class_2680
/*      */     //   6566: astore #6
/*      */     //   6568: goto -> 6588
/*      */     //   6571: aload #6
/*      */     //   6573: getstatic net/minecraft/class_2741.field_20432 : Lnet/minecraft/class_2758;
/*      */     //   6576: iconst_5
/*      */     //   6577: invokestatic valueOf : (I)Ljava/lang/Integer;
/*      */     //   6580: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6583: checkcast net/minecraft/class_2680
/*      */     //   6586: astore #6
/*      */     //   6588: goto -> 7277
/*      */     //   6591: aload #9
/*      */     //   6593: getstatic net/minecraft/class_2246.field_46287 : Lnet/minecraft/class_2248;
/*      */     //   6596: if_acmpeq -> 6607
/*      */     //   6599: aload #9
/*      */     //   6601: getstatic net/minecraft/class_2246.field_46286 : Lnet/minecraft/class_2248;
/*      */     //   6604: if_acmpne -> 6701
/*      */     //   6607: aload #6
/*      */     //   6609: getstatic net/minecraft/class_2741.field_12550 : Lnet/minecraft/class_2758;
/*      */     //   6612: invokevirtual method_11654 : (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
/*      */     //   6615: checkcast java/lang/Integer
/*      */     //   6618: invokevirtual intValue : ()I
/*      */     //   6621: istore #16
/*      */     //   6623: iload #16
/*      */     //   6625: bipush #7
/*      */     //   6627: if_icmpne -> 6685
/*      */     //   6630: aload #13
/*      */     //   6632: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   6635: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   6638: if_acmpeq -> 6685
/*      */     //   6641: aload #9
/*      */     //   6643: getstatic net/minecraft/class_2246.field_46287 : Lnet/minecraft/class_2248;
/*      */     //   6646: if_acmpne -> 6655
/*      */     //   6649: getstatic net/minecraft/class_2246.field_46285 : Lnet/minecraft/class_2248;
/*      */     //   6652: goto -> 6658
/*      */     //   6655: getstatic net/minecraft/class_2246.field_46284 : Lnet/minecraft/class_2248;
/*      */     //   6658: astore #17
/*      */     //   6660: aload #17
/*      */     //   6662: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6665: astore #6
/*      */     //   6667: aload #6
/*      */     //   6669: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   6672: aload #13
/*      */     //   6674: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6677: checkcast net/minecraft/class_2680
/*      */     //   6680: astore #6
/*      */     //   6682: goto -> 6698
/*      */     //   6685: aload #6
/*      */     //   6687: getstatic net/minecraft/class_2741.field_12550 : Lnet/minecraft/class_2758;
/*      */     //   6690: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6693: checkcast net/minecraft/class_2680
/*      */     //   6696: astore #6
/*      */     //   6698: goto -> 7277
/*      */     //   6701: aload #9
/*      */     //   6703: getstatic net/minecraft/class_2246.field_46285 : Lnet/minecraft/class_2248;
/*      */     //   6706: if_acmpeq -> 6717
/*      */     //   6709: aload #9
/*      */     //   6711: getstatic net/minecraft/class_2246.field_46284 : Lnet/minecraft/class_2248;
/*      */     //   6714: if_acmpne -> 6775
/*      */     //   6717: aload #13
/*      */     //   6719: invokevirtual method_10166 : ()Lnet/minecraft/class_2350$class_2351;
/*      */     //   6722: getstatic net/minecraft/class_2350$class_2351.field_11052 : Lnet/minecraft/class_2350$class_2351;
/*      */     //   6725: if_acmpne -> 6757
/*      */     //   6728: aload #9
/*      */     //   6730: getstatic net/minecraft/class_2246.field_46285 : Lnet/minecraft/class_2248;
/*      */     //   6733: if_acmpne -> 6742
/*      */     //   6736: getstatic net/minecraft/class_2246.field_46287 : Lnet/minecraft/class_2248;
/*      */     //   6739: goto -> 6745
/*      */     //   6742: getstatic net/minecraft/class_2246.field_46286 : Lnet/minecraft/class_2248;
/*      */     //   6745: astore #16
/*      */     //   6747: aload #16
/*      */     //   6749: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   6752: astore #6
/*      */     //   6754: goto -> 7277
/*      */     //   6757: aload #6
/*      */     //   6759: getstatic net/minecraft/class_2741.field_12481 : Lnet/minecraft/class_2754;
/*      */     //   6762: aload #13
/*      */     //   6764: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*      */     //   6767: checkcast net/minecraft/class_2680
/*      */     //   6770: astore #6
/*      */     //   6772: goto -> 7277
/*      */     //   6775: aload #6
/*      */     //   6777: getstatic net/minecraft/class_2741.field_12532 : Lnet/minecraft/class_2758;
/*      */     //   6780: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6783: ifeq -> 6802
/*      */     //   6786: aload #6
/*      */     //   6788: getstatic net/minecraft/class_2741.field_12532 : Lnet/minecraft/class_2758;
/*      */     //   6791: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6794: checkcast net/minecraft/class_2680
/*      */     //   6797: astore #6
/*      */     //   6799: goto -> 7277
/*      */     //   6802: aload #6
/*      */     //   6804: getstatic net/minecraft/class_2741.field_12521 : Lnet/minecraft/class_2758;
/*      */     //   6807: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6810: ifeq -> 6829
/*      */     //   6813: aload #6
/*      */     //   6815: getstatic net/minecraft/class_2741.field_12521 : Lnet/minecraft/class_2758;
/*      */     //   6818: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6821: checkcast net/minecraft/class_2680
/*      */     //   6824: astore #6
/*      */     //   6826: goto -> 7277
/*      */     //   6829: aload #6
/*      */     //   6831: getstatic net/minecraft/class_2741.field_12556 : Lnet/minecraft/class_2758;
/*      */     //   6834: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6837: ifeq -> 6856
/*      */     //   6840: aload #6
/*      */     //   6842: getstatic net/minecraft/class_2741.field_12556 : Lnet/minecraft/class_2758;
/*      */     //   6845: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6848: checkcast net/minecraft/class_2680
/*      */     //   6851: astore #6
/*      */     //   6853: goto -> 7277
/*      */     //   6856: aload #6
/*      */     //   6858: getstatic net/minecraft/class_2741.field_12497 : Lnet/minecraft/class_2758;
/*      */     //   6861: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6864: ifeq -> 6883
/*      */     //   6867: aload #6
/*      */     //   6869: getstatic net/minecraft/class_2741.field_12497 : Lnet/minecraft/class_2758;
/*      */     //   6872: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6875: checkcast net/minecraft/class_2680
/*      */     //   6878: astore #6
/*      */     //   6880: goto -> 7277
/*      */     //   6883: aload #6
/*      */     //   6885: getstatic net/minecraft/class_2741.field_37654 : Lnet/minecraft/class_2758;
/*      */     //   6888: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6891: ifeq -> 6910
/*      */     //   6894: aload #6
/*      */     //   6896: getstatic net/minecraft/class_2741.field_37654 : Lnet/minecraft/class_2758;
/*      */     //   6899: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6902: checkcast net/minecraft/class_2680
/*      */     //   6905: astore #6
/*      */     //   6907: goto -> 7277
/*      */     //   6910: aload #6
/*      */     //   6912: getstatic net/minecraft/class_2741.field_12482 : Lnet/minecraft/class_2758;
/*      */     //   6915: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6918: ifeq -> 6937
/*      */     //   6921: aload #6
/*      */     //   6923: getstatic net/minecraft/class_2741.field_12482 : Lnet/minecraft/class_2758;
/*      */     //   6926: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6929: checkcast net/minecraft/class_2680
/*      */     //   6932: astore #6
/*      */     //   6934: goto -> 7277
/*      */     //   6937: aload #6
/*      */     //   6939: getstatic net/minecraft/class_2741.field_12550 : Lnet/minecraft/class_2758;
/*      */     //   6942: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6945: ifeq -> 6964
/*      */     //   6948: aload #6
/*      */     //   6950: getstatic net/minecraft/class_2741.field_12550 : Lnet/minecraft/class_2758;
/*      */     //   6953: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6956: checkcast net/minecraft/class_2680
/*      */     //   6959: astore #6
/*      */     //   6961: goto -> 7277
/*      */     //   6964: aload #6
/*      */     //   6966: getstatic net/minecraft/class_2741.field_12498 : Lnet/minecraft/class_2758;
/*      */     //   6969: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6972: ifeq -> 6991
/*      */     //   6975: aload #6
/*      */     //   6977: getstatic net/minecraft/class_2741.field_12498 : Lnet/minecraft/class_2758;
/*      */     //   6980: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   6983: checkcast net/minecraft/class_2680
/*      */     //   6986: astore #6
/*      */     //   6988: goto -> 7277
/*      */     //   6991: aload #6
/*      */     //   6993: getstatic net/minecraft/class_2741.field_12517 : Lnet/minecraft/class_2758;
/*      */     //   6996: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   6999: ifeq -> 7018
/*      */     //   7002: aload #6
/*      */     //   7004: getstatic net/minecraft/class_2741.field_12517 : Lnet/minecraft/class_2758;
/*      */     //   7007: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   7010: checkcast net/minecraft/class_2680
/*      */     //   7013: astore #6
/*      */     //   7015: goto -> 7277
/*      */     //   7018: aload #6
/*      */     //   7020: getstatic net/minecraft/class_2741.field_12505 : Lnet/minecraft/class_2758;
/*      */     //   7023: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   7026: ifeq -> 7045
/*      */     //   7029: aload #6
/*      */     //   7031: getstatic net/minecraft/class_2741.field_12505 : Lnet/minecraft/class_2758;
/*      */     //   7034: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   7037: checkcast net/minecraft/class_2680
/*      */     //   7040: astore #6
/*      */     //   7042: goto -> 7277
/*      */     //   7045: aload #9
/*      */     //   7047: instanceof net/minecraft/class_2323
/*      */     //   7050: ifne -> 7112
/*      */     //   7053: aload #9
/*      */     //   7055: instanceof net/minecraft/class_2533
/*      */     //   7058: ifne -> 7112
/*      */     //   7061: aload #9
/*      */     //   7063: instanceof net/minecraft/class_2312
/*      */     //   7066: ifne -> 7112
/*      */     //   7069: aload #9
/*      */     //   7071: instanceof net/minecraft/class_2401
/*      */     //   7074: ifne -> 7112
/*      */     //   7077: aload #9
/*      */     //   7079: instanceof net/minecraft/class_2269
/*      */     //   7082: ifne -> 7112
/*      */     //   7085: aload #6
/*      */     //   7087: getstatic net/minecraft/class_2741.field_12484 : Lnet/minecraft/class_2746;
/*      */     //   7090: invokevirtual method_28498 : (Lnet/minecraft/class_2769;)Z
/*      */     //   7093: ifeq -> 7112
/*      */     //   7096: aload #6
/*      */     //   7098: getstatic net/minecraft/class_2741.field_12484 : Lnet/minecraft/class_2746;
/*      */     //   7101: invokevirtual method_28493 : (Lnet/minecraft/class_2769;)Ljava/lang/Object;
/*      */     //   7104: checkcast net/minecraft/class_2680
/*      */     //   7107: astore #6
/*      */     //   7109: goto -> 7277
/*      */     //   7112: aload_2
/*      */     //   7113: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   7116: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*      */     //   7119: getfield field_1724 : Lnet/minecraft/class_746;
/*      */     //   7122: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*      */     //   7125: invokevirtual method_1022 : (Lnet/minecraft/class_243;)D
/*      */     //   7128: ldc2_w 0.5
/*      */     //   7131: dcmpg
/*      */     //   7132: ifge -> 7139
/*      */     //   7135: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   7138: areturn
/*      */     //   7139: aload #9
/*      */     //   7141: invokestatic getAssociatedBlocks : (Lnet/minecraft/class_2248;)Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   7144: astore #16
/*      */     //   7146: aload #16
/*      */     //   7148: ifnull -> 7277
/*      */     //   7151: aload_2
/*      */     //   7152: invokevirtual method_17784 : ()Lnet/minecraft/class_243;
/*      */     //   7155: astore #17
/*      */     //   7157: aload #17
/*      */     //   7159: getfield field_1352 : D
/*      */     //   7162: aload #5
/*      */     //   7164: invokevirtual method_10263 : ()I
/*      */     //   7167: i2d
/*      */     //   7168: dsub
/*      */     //   7169: dstore #18
/*      */     //   7171: aload #17
/*      */     //   7173: getfield field_1351 : D
/*      */     //   7176: aload #5
/*      */     //   7178: invokevirtual method_10264 : ()I
/*      */     //   7181: i2d
/*      */     //   7182: dsub
/*      */     //   7183: dstore #20
/*      */     //   7185: aload #17
/*      */     //   7187: getfield field_1350 : D
/*      */     //   7190: aload #5
/*      */     //   7192: invokevirtual method_10260 : ()I
/*      */     //   7195: i2d
/*      */     //   7196: dsub
/*      */     //   7197: dstore #22
/*      */     //   7199: iconst_0
/*      */     //   7200: istore #24
/*      */     //   7202: dload #22
/*      */     //   7204: ldc2_w 0.5
/*      */     //   7207: dcmpg
/*      */     //   7208: ifgt -> 7214
/*      */     //   7211: iinc #24, 1
/*      */     //   7214: dload #18
/*      */     //   7216: ldc2_w 0.5
/*      */     //   7219: dcmpg
/*      */     //   7220: ifgt -> 7226
/*      */     //   7223: iinc #24, 2
/*      */     //   7226: dload #20
/*      */     //   7228: ldc2_w 0.5
/*      */     //   7231: dcmpg
/*      */     //   7232: ifgt -> 7238
/*      */     //   7235: iinc #24, 4
/*      */     //   7238: sipush #255
/*      */     //   7241: iconst_1
/*      */     //   7242: iload #24
/*      */     //   7244: ishl
/*      */     //   7245: iconst_m1
/*      */     //   7246: ixor
/*      */     //   7247: iand
/*      */     //   7248: aload #16
/*      */     //   7250: invokevirtual full : ()Lnet/minecraft/class_2248;
/*      */     //   7253: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7256: aload #16
/*      */     //   7258: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*      */     //   7261: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7264: aload #16
/*      */     //   7266: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*      */     //   7269: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7272: invokestatic createFromVoxel222 : (ILnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7275: astore #6
/*      */     //   7277: goto -> 7827
/*      */     //   7280: aload #4
/*      */     //   7282: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
/*      */     //   7285: astore #13
/*      */     //   7287: aload #13
/*      */     //   7289: instanceof net/minecraft/class_1769
/*      */     //   7292: ifeq -> 7351
/*      */     //   7295: aload #13
/*      */     //   7297: checkcast net/minecraft/class_1769
/*      */     //   7300: astore #11
/*      */     //   7302: aload #9
/*      */     //   7304: invokestatic getAssociatedDyedBlocks : (Lnet/minecraft/class_2248;)Ljava/util/EnumMap;
/*      */     //   7307: astore #13
/*      */     //   7309: aload #13
/*      */     //   7311: ifnull -> 7348
/*      */     //   7314: aload #13
/*      */     //   7316: aload #11
/*      */     //   7318: invokevirtual method_7802 : ()Lnet/minecraft/class_1767;
/*      */     //   7321: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   7324: checkcast net/minecraft/class_2248
/*      */     //   7327: astore #14
/*      */     //   7329: aload #14
/*      */     //   7331: aload #9
/*      */     //   7333: if_acmpeq -> 7348
/*      */     //   7336: aload #6
/*      */     //   7338: aload #14
/*      */     //   7340: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7343: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7346: astore #6
/*      */     //   7348: goto -> 7827
/*      */     //   7351: aload #4
/*      */     //   7353: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
/*      */     //   7356: getstatic net/minecraft/class_1802.field_28654 : Lnet/minecraft/class_1792;
/*      */     //   7359: if_acmpne -> 7563
/*      */     //   7362: aload #9
/*      */     //   7364: getstatic net/minecraft/class_2246.field_10445 : Lnet/minecraft/class_2248;
/*      */     //   7367: if_acmpne -> 7381
/*      */     //   7370: getstatic net/minecraft/class_2246.field_9989 : Lnet/minecraft/class_2248;
/*      */     //   7373: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7376: astore #6
/*      */     //   7378: goto -> 7827
/*      */     //   7381: aload #9
/*      */     //   7383: getstatic net/minecraft/class_2246.field_10596 : Lnet/minecraft/class_2248;
/*      */     //   7386: if_acmpne -> 7405
/*      */     //   7389: aload #6
/*      */     //   7391: getstatic net/minecraft/class_2246.field_10207 : Lnet/minecraft/class_2248;
/*      */     //   7394: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7397: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7400: astore #6
/*      */     //   7402: goto -> 7827
/*      */     //   7405: aload #9
/*      */     //   7407: getstatic net/minecraft/class_2246.field_10351 : Lnet/minecraft/class_2248;
/*      */     //   7410: if_acmpne -> 7429
/*      */     //   7413: aload #6
/*      */     //   7415: getstatic net/minecraft/class_2246.field_10405 : Lnet/minecraft/class_2248;
/*      */     //   7418: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7421: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7424: astore #6
/*      */     //   7426: goto -> 7827
/*      */     //   7429: aload #9
/*      */     //   7431: getstatic net/minecraft/class_2246.field_10625 : Lnet/minecraft/class_2248;
/*      */     //   7434: if_acmpne -> 7453
/*      */     //   7437: aload #6
/*      */     //   7439: getstatic net/minecraft/class_2246.field_9990 : Lnet/minecraft/class_2248;
/*      */     //   7442: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7445: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7448: astore #6
/*      */     //   7450: goto -> 7827
/*      */     //   7453: aload #9
/*      */     //   7455: getstatic net/minecraft/class_2246.field_10056 : Lnet/minecraft/class_2248;
/*      */     //   7458: if_acmpne -> 7472
/*      */     //   7461: getstatic net/minecraft/class_2246.field_10065 : Lnet/minecraft/class_2248;
/*      */     //   7464: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7467: astore #6
/*      */     //   7469: goto -> 7827
/*      */     //   7472: aload #9
/*      */     //   7474: getstatic net/minecraft/class_2246.field_10392 : Lnet/minecraft/class_2248;
/*      */     //   7477: if_acmpne -> 7496
/*      */     //   7480: aload #6
/*      */     //   7482: getstatic net/minecraft/class_2246.field_10173 : Lnet/minecraft/class_2248;
/*      */     //   7485: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7488: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7491: astore #6
/*      */     //   7493: goto -> 7827
/*      */     //   7496: aload #9
/*      */     //   7498: getstatic net/minecraft/class_2246.field_10131 : Lnet/minecraft/class_2248;
/*      */     //   7501: if_acmpne -> 7520
/*      */     //   7504: aload #6
/*      */     //   7506: getstatic net/minecraft/class_2246.field_10024 : Lnet/minecraft/class_2248;
/*      */     //   7509: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7512: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7515: astore #6
/*      */     //   7517: goto -> 7827
/*      */     //   7520: aload #9
/*      */     //   7522: getstatic net/minecraft/class_2246.field_10252 : Lnet/minecraft/class_2248;
/*      */     //   7525: if_acmpne -> 7544
/*      */     //   7528: aload #6
/*      */     //   7530: getstatic net/minecraft/class_2246.field_10059 : Lnet/minecraft/class_2248;
/*      */     //   7533: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7536: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7539: astore #6
/*      */     //   7541: goto -> 7827
/*      */     //   7544: aload #9
/*      */     //   7546: getstatic net/minecraft/class_2246.field_10387 : Lnet/minecraft/class_2248;
/*      */     //   7549: if_acmpne -> 7827
/*      */     //   7552: getstatic net/minecraft/class_2246.field_10480 : Lnet/minecraft/class_2248;
/*      */     //   7555: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7558: astore #6
/*      */     //   7560: goto -> 7827
/*      */     //   7563: aload #4
/*      */     //   7565: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
/*      */     //   7568: getstatic net/minecraft/class_1802.field_8868 : Lnet/minecraft/class_1792;
/*      */     //   7571: if_acmpne -> 7775
/*      */     //   7574: aload #9
/*      */     //   7576: getstatic net/minecraft/class_2246.field_9989 : Lnet/minecraft/class_2248;
/*      */     //   7579: if_acmpne -> 7593
/*      */     //   7582: getstatic net/minecraft/class_2246.field_10445 : Lnet/minecraft/class_2248;
/*      */     //   7585: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7588: astore #6
/*      */     //   7590: goto -> 7827
/*      */     //   7593: aload #9
/*      */     //   7595: getstatic net/minecraft/class_2246.field_10207 : Lnet/minecraft/class_2248;
/*      */     //   7598: if_acmpne -> 7617
/*      */     //   7601: aload #6
/*      */     //   7603: getstatic net/minecraft/class_2246.field_10596 : Lnet/minecraft/class_2248;
/*      */     //   7606: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7609: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7612: astore #6
/*      */     //   7614: goto -> 7827
/*      */     //   7617: aload #9
/*      */     //   7619: getstatic net/minecraft/class_2246.field_10405 : Lnet/minecraft/class_2248;
/*      */     //   7622: if_acmpne -> 7641
/*      */     //   7625: aload #6
/*      */     //   7627: getstatic net/minecraft/class_2246.field_10351 : Lnet/minecraft/class_2248;
/*      */     //   7630: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7633: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7636: astore #6
/*      */     //   7638: goto -> 7827
/*      */     //   7641: aload #9
/*      */     //   7643: getstatic net/minecraft/class_2246.field_9990 : Lnet/minecraft/class_2248;
/*      */     //   7646: if_acmpne -> 7665
/*      */     //   7649: aload #6
/*      */     //   7651: getstatic net/minecraft/class_2246.field_10625 : Lnet/minecraft/class_2248;
/*      */     //   7654: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7657: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7660: astore #6
/*      */     //   7662: goto -> 7827
/*      */     //   7665: aload #9
/*      */     //   7667: getstatic net/minecraft/class_2246.field_10065 : Lnet/minecraft/class_2248;
/*      */     //   7670: if_acmpne -> 7684
/*      */     //   7673: getstatic net/minecraft/class_2246.field_10056 : Lnet/minecraft/class_2248;
/*      */     //   7676: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7679: astore #6
/*      */     //   7681: goto -> 7827
/*      */     //   7684: aload #9
/*      */     //   7686: getstatic net/minecraft/class_2246.field_10173 : Lnet/minecraft/class_2248;
/*      */     //   7689: if_acmpne -> 7708
/*      */     //   7692: aload #6
/*      */     //   7694: getstatic net/minecraft/class_2246.field_10392 : Lnet/minecraft/class_2248;
/*      */     //   7697: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7700: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7703: astore #6
/*      */     //   7705: goto -> 7827
/*      */     //   7708: aload #9
/*      */     //   7710: getstatic net/minecraft/class_2246.field_10024 : Lnet/minecraft/class_2248;
/*      */     //   7713: if_acmpne -> 7732
/*      */     //   7716: aload #6
/*      */     //   7718: getstatic net/minecraft/class_2246.field_10131 : Lnet/minecraft/class_2248;
/*      */     //   7721: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7724: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7727: astore #6
/*      */     //   7729: goto -> 7827
/*      */     //   7732: aload #9
/*      */     //   7734: getstatic net/minecraft/class_2246.field_10059 : Lnet/minecraft/class_2248;
/*      */     //   7737: if_acmpne -> 7756
/*      */     //   7740: aload #6
/*      */     //   7742: getstatic net/minecraft/class_2246.field_10252 : Lnet/minecraft/class_2248;
/*      */     //   7745: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7748: invokestatic copyProperties : (Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2680;
/*      */     //   7751: astore #6
/*      */     //   7753: goto -> 7827
/*      */     //   7756: aload #9
/*      */     //   7758: getstatic net/minecraft/class_2246.field_10480 : Lnet/minecraft/class_2248;
/*      */     //   7761: if_acmpne -> 7827
/*      */     //   7764: getstatic net/minecraft/class_2246.field_10387 : Lnet/minecraft/class_2248;
/*      */     //   7767: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7770: astore #6
/*      */     //   7772: goto -> 7827
/*      */     //   7775: aload #4
/*      */     //   7777: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
/*      */     //   7780: astore #13
/*      */     //   7782: aload #13
/*      */     //   7784: instanceof net/minecraft/class_1747
/*      */     //   7787: ifeq -> 7827
/*      */     //   7790: aload #13
/*      */     //   7792: checkcast net/minecraft/class_1747
/*      */     //   7795: astore #12
/*      */     //   7797: aload #12
/*      */     //   7799: invokevirtual method_7711 : ()Lnet/minecraft/class_2248;
/*      */     //   7802: invokestatic getAssociatedPotBlock : (Lnet/minecraft/class_2248;)Lnet/minecraft/class_2248;
/*      */     //   7805: astore #13
/*      */     //   7807: aload #13
/*      */     //   7809: ifnull -> 7827
/*      */     //   7812: aload #9
/*      */     //   7814: instanceof net/minecraft/class_2362
/*      */     //   7817: ifeq -> 7827
/*      */     //   7820: aload #13
/*      */     //   7822: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*      */     //   7825: astore #6
/*      */     //   7827: aload #6
/*      */     //   7829: ifnonnull -> 7836
/*      */     //   7832: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   7835: areturn
/*      */     //   7836: aload #7
/*      */     //   7838: aload #6
/*      */     //   7840: if_acmpeq -> 8223
/*      */     //   7843: aload_3
/*      */     //   7844: invokevirtual method_41925 : ()Lnet/minecraft/class_7202;
/*      */     //   7847: invokevirtual method_41937 : ()Lnet/minecraft/class_7202;
/*      */     //   7850: astore #11
/*      */     //   7852: aload #11
/*      */     //   7854: invokevirtual method_41942 : ()I
/*      */     //   7857: istore #12
/*      */     //   7859: aload #10
/*      */     //   7861: aload #5
/*      */     //   7863: aload #6
/*      */     //   7865: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   7870: pop
/*      */     //   7871: invokestatic isActive : ()Z
/*      */     //   7874: ifeq -> 8094
/*      */     //   7877: new java/util/HashMap
/*      */     //   7880: dup
/*      */     //   7881: invokespecial <init> : ()V
/*      */     //   7884: astore #13
/*      */     //   7886: aload #10
/*      */     //   7888: invokeinterface entrySet : ()Ljava/util/Set;
/*      */     //   7893: invokeinterface iterator : ()Ljava/util/Iterator;
/*      */     //   7898: astore #14
/*      */     //   7900: aload #14
/*      */     //   7902: invokeinterface hasNext : ()Z
/*      */     //   7907: ifeq -> 8085
/*      */     //   7910: aload #14
/*      */     //   7912: invokeinterface next : ()Ljava/lang/Object;
/*      */     //   7917: checkcast java/util/Map$Entry
/*      */     //   7920: astore #15
/*      */     //   7922: aload #15
/*      */     //   7924: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   7929: checkcast net/minecraft/class_2338
/*      */     //   7932: aload #15
/*      */     //   7934: invokeinterface getValue : ()Ljava/lang/Object;
/*      */     //   7939: checkcast net/minecraft/class_2680
/*      */     //   7942: invokestatic of : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;
/*      */     //   7945: invokestatic applySymmetry : (Ljava/util/Map;)Ljava/util/Map;
/*      */     //   7948: astore #16
/*      */     //   7950: aload_3
/*      */     //   7951: aload #15
/*      */     //   7953: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   7958: checkcast net/minecraft/class_2338
/*      */     //   7961: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   7964: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   7967: astore #17
/*      */     //   7969: aload #16
/*      */     //   7971: invokeinterface entrySet : ()Ljava/util/Set;
/*      */     //   7976: invokeinterface iterator : ()Ljava/util/Iterator;
/*      */     //   7981: astore #18
/*      */     //   7983: aload #18
/*      */     //   7985: invokeinterface hasNext : ()Z
/*      */     //   7990: ifeq -> 8082
/*      */     //   7993: aload #18
/*      */     //   7995: invokeinterface next : ()Ljava/lang/Object;
/*      */     //   8000: checkcast java/util/Map$Entry
/*      */     //   8003: astore #19
/*      */     //   8005: aload #10
/*      */     //   8007: aload #19
/*      */     //   8009: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   8014: invokeinterface containsKey : (Ljava/lang/Object;)Z
/*      */     //   8019: ifeq -> 8025
/*      */     //   8022: goto -> 7983
/*      */     //   8025: aload_3
/*      */     //   8026: aload #19
/*      */     //   8028: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   8033: checkcast net/minecraft/class_2338
/*      */     //   8036: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
/*      */     //   8039: invokevirtual method_26204 : ()Lnet/minecraft/class_2248;
/*      */     //   8042: astore #20
/*      */     //   8044: aload #20
/*      */     //   8046: aload #17
/*      */     //   8048: if_acmpne -> 8079
/*      */     //   8051: aload #13
/*      */     //   8053: aload #19
/*      */     //   8055: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   8060: checkcast net/minecraft/class_2338
/*      */     //   8063: aload #19
/*      */     //   8065: invokeinterface getValue : ()Ljava/lang/Object;
/*      */     //   8070: checkcast net/minecraft/class_2680
/*      */     //   8073: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   8078: pop
/*      */     //   8079: goto -> 7983
/*      */     //   8082: goto -> 7900
/*      */     //   8085: aload #10
/*      */     //   8087: aload #13
/*      */     //   8089: invokeinterface putAll : (Ljava/util/Map;)V
/*      */     //   8094: aload #10
/*      */     //   8096: invokeinterface entrySet : ()Ljava/util/Set;
/*      */     //   8101: invokeinterface iterator : ()Ljava/util/Iterator;
/*      */     //   8106: astore #13
/*      */     //   8108: aload #13
/*      */     //   8110: invokeinterface hasNext : ()Z
/*      */     //   8115: ifeq -> 8160
/*      */     //   8118: aload #13
/*      */     //   8120: invokeinterface next : ()Ljava/lang/Object;
/*      */     //   8125: checkcast java/util/Map$Entry
/*      */     //   8128: astore #14
/*      */     //   8130: aload_3
/*      */     //   8131: aload #14
/*      */     //   8133: invokeinterface getKey : ()Ljava/lang/Object;
/*      */     //   8138: checkcast net/minecraft/class_2338
/*      */     //   8141: aload #14
/*      */     //   8143: invokeinterface getValue : ()Ljava/lang/Object;
/*      */     //   8148: checkcast net/minecraft/class_2680
/*      */     //   8151: bipush #19
/*      */     //   8153: invokevirtual method_8652 : (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)Z
/*      */     //   8156: pop
/*      */     //   8157: goto -> 8108
/*      */     //   8160: new com/moulberry/axiom/packets/AxiomServerboundSetBlock
/*      */     //   8163: dup
/*      */     //   8164: aload #10
/*      */     //   8166: iconst_0
/*      */     //   8167: iconst_2
/*      */     //   8168: iconst_0
/*      */     //   8169: aload_2
/*      */     //   8170: aload_1
/*      */     //   8171: iload #12
/*      */     //   8173: invokespecial <init> : (Ljava/util/Map;ZIZLnet/minecraft/class_3965;Lnet/minecraft/class_1268;I)V
/*      */     //   8176: invokevirtual send : ()V
/*      */     //   8179: aload #11
/*      */     //   8181: ifnull -> 8219
/*      */     //   8184: aload #11
/*      */     //   8186: invokevirtual close : ()V
/*      */     //   8189: goto -> 8219
/*      */     //   8192: astore #12
/*      */     //   8194: aload #11
/*      */     //   8196: ifnull -> 8216
/*      */     //   8199: aload #11
/*      */     //   8201: invokevirtual close : ()V
/*      */     //   8204: goto -> 8216
/*      */     //   8207: astore #13
/*      */     //   8209: aload #12
/*      */     //   8211: aload #13
/*      */     //   8213: invokevirtual addSuppressed : (Ljava/lang/Throwable;)V
/*      */     //   8216: aload #12
/*      */     //   8218: athrow
/*      */     //   8219: getstatic net/minecraft/class_1269.field_5812 : Lnet/minecraft/class_1269$class_9860;
/*      */     //   8222: areturn
/*      */     //   8223: getstatic net/minecraft/class_1269.field_5811 : Lnet/minecraft/class_1269$class_9859;
/*      */     //   8226: areturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #51	-> 0
/*      */     //   #52	-> 7
/*      */     //   #53	-> 15
/*      */     //   #54	-> 25
/*      */     //   #55	-> 38
/*      */     //   #57	-> 49
/*      */     //   #59	-> 56
/*      */     //   #60	-> 62
/*      */     //   #61	-> 70
/*      */     //   #63	-> 74
/*      */     //   #64	-> 81
/*      */     //   #65	-> 101
/*      */     //   #67	-> 105
/*      */     //   #69	-> 112
/*      */     //   #71	-> 121
/*      */     //   #72	-> 136
/*      */     //   #73	-> 142
/*      */     //   #74	-> 150
/*      */     //   #75	-> 163
/*      */     //   #76	-> 182
/*      */     //   #77	-> 191
/*      */     //   #79	-> 207
/*      */     //   #80	-> 214
/*      */     //   #81	-> 219
/*      */     //   #82	-> 236
/*      */     //   #83	-> 251
/*      */     //   #84	-> 262
/*      */     //   #82	-> 268
/*      */     //   #87	-> 277
/*      */     //   #89	-> 290
/*      */     //   #90	-> 295
/*      */     //   #91	-> 324
/*      */     //   #92	-> 332
/*      */     //   #94	-> 348
/*      */     //   #97	-> 365
/*      */     //   #99	-> 380
/*      */     //   #100	-> 402
/*      */     //   #101	-> 418
/*      */     //   #102	-> 421
/*      */     //   #103	-> 428
/*      */     //   #105	-> 431
/*      */     //   #106	-> 449
/*      */     //   #107	-> 460
/*      */     //   #108	-> 473
/*      */     //   #109	-> 483
/*      */     //   #111	-> 491
/*      */     //   #112	-> 516
/*      */     //   #113	-> 556
/*      */     //   #114	-> 564
/*      */     //   #116	-> 592
/*      */     //   #118	-> 607
/*      */     //   #119	-> 618
/*      */     //   #120	-> 629
/*      */     //   #122	-> 642
/*      */     //   #123	-> 649
/*      */     //   #125	-> 665
/*      */     //   #127	-> 680
/*      */     //   #128	-> 683
/*      */     //   #129	-> 691
/*      */     //   #130	-> 702
/*      */     //   #132	-> 715
/*      */     //   #133	-> 722
/*      */     //   #134	-> 730
/*      */     //   #136	-> 746
/*      */     //   #139	-> 762
/*      */     //   #141	-> 777
/*      */     //   #142	-> 780
/*      */     //   #143	-> 806
/*      */     //   #144	-> 822
/*      */     //   #145	-> 848
/*      */     //   #146	-> 872
/*      */     //   #148	-> 890
/*      */     //   #149	-> 915
/*      */     //   #151	-> 924
/*      */     //   #152	-> 932
/*      */     //   #153	-> 943
/*      */     //   #155	-> 969
/*      */     //   #156	-> 980
/*      */     //   #157	-> 986
/*      */     //   #159	-> 1000
/*      */     //   #160	-> 1009
/*      */     //   #161	-> 1021
/*      */     //   #163	-> 1032
/*      */     //   #164	-> 1044
/*      */     //   #166	-> 1052
/*      */     //   #167	-> 1063
/*      */     //   #168	-> 1076
/*      */     //   #169	-> 1092
/*      */     //   #170	-> 1103
/*      */     //   #171	-> 1119
/*      */     //   #173	-> 1127
/*      */     //   #174	-> 1138
/*      */     //   #175	-> 1145
/*      */     //   #176	-> 1150
/*      */     //   #177	-> 1156
/*      */     //   #178	-> 1170
/*      */     //   #179	-> 1184
/*      */     //   #181	-> 1198
/*      */     //   #182	-> 1214
/*      */     //   #184	-> 1232
/*      */     //   #185	-> 1235
/*      */     //   #186	-> 1247
/*      */     //   #188	-> 1259
/*      */     //   #189	-> 1262
/*      */     //   #191	-> 1308
/*      */     //   #192	-> 1319
/*      */     //   #195	-> 1334
/*      */     //   #196	-> 1344
/*      */     //   #199	-> 1359
/*      */     //   #200	-> 1371
/*      */     //   #204	-> 1383
/*      */     //   #205	-> 1387
/*      */     //   #206	-> 1395
/*      */     //   #207	-> 1403
/*      */     //   #204	-> 1409
/*      */     //   #208	-> 1414
/*      */     //   #209	-> 1430
/*      */     //   #210	-> 1446
/*      */     //   #211	-> 1457
/*      */     //   #214	-> 1475
/*      */     //   #216	-> 1479
/*      */     //   #217	-> 1490
/*      */     //   #218	-> 1497
/*      */     //   #219	-> 1502
/*      */     //   #220	-> 1564
/*      */     //   #221	-> 1569
/*      */     //   #222	-> 1574
/*      */     //   #223	-> 1578
/*      */     //   #224	-> 1583
/*      */     //   #227	-> 1587
/*      */     //   #228	-> 1636
/*      */     //   #229	-> 1640
/*      */     //   #230	-> 1644
/*      */     //   #231	-> 1648
/*      */     //   #232	-> 1652
/*      */     //   #236	-> 1662
/*      */     //   #239	-> 1683
/*      */     //   #240	-> 1690
/*      */     //   #243	-> 1706
/*      */     //   #246	-> 1727
/*      */     //   #247	-> 1741
/*      */     //   #249	-> 1752
/*      */     //   #252	-> 1761
/*      */     //   #253	-> 1767
/*      */     //   #254	-> 1781
/*      */     //   #255	-> 1795
/*      */     //   #257	-> 1809
/*      */     //   #258	-> 1812
/*      */     //   #259	-> 1836
/*      */     //   #260	-> 1860
/*      */     //   #262	-> 1884
/*      */     //   #263	-> 1895
/*      */     //   #264	-> 1899
/*      */     //   #265	-> 1907
/*      */     //   #266	-> 1915
/*      */     //   #263	-> 1921
/*      */     //   #268	-> 1926
/*      */     //   #269	-> 1931
/*      */     //   #270	-> 1934
/*      */     //   #271	-> 1958
/*      */     //   #272	-> 1982
/*      */     //   #274	-> 2006
/*      */     //   #275	-> 2015
/*      */     //   #276	-> 2019
/*      */     //   #277	-> 2027
/*      */     //   #278	-> 2035
/*      */     //   #275	-> 2041
/*      */     //   #281	-> 2046
/*      */     //   #282	-> 2062
/*      */     //   #283	-> 2078
/*      */     //   #284	-> 2089
/*      */     //   #287	-> 2107
/*      */     //   #289	-> 2111
/*      */     //   #290	-> 2122
/*      */     //   #292	-> 2135
/*      */     //   #293	-> 2142
/*      */     //   #295	-> 2158
/*      */     //   #297	-> 2173
/*      */     //   #298	-> 2192
/*      */     //   #299	-> 2198
/*      */     //   #300	-> 2212
/*      */     //   #302	-> 2226
/*      */     //   #303	-> 2237
/*      */     //   #305	-> 2248
/*      */     //   #306	-> 2256
/*      */     //   #307	-> 2280
/*      */     //   #308	-> 2289
/*      */     //   #310	-> 2305
/*      */     //   #313	-> 2321
/*      */     //   #314	-> 2345
/*      */     //   #315	-> 2354
/*      */     //   #317	-> 2370
/*      */     //   #320	-> 2383
/*      */     //   #321	-> 2394
/*      */     //   #322	-> 2400
/*      */     //   #323	-> 2414
/*      */     //   #325	-> 2428
/*      */     //   #326	-> 2439
/*      */     //   #328	-> 2450
/*      */     //   #329	-> 2458
/*      */     //   #330	-> 2478
/*      */     //   #331	-> 2494
/*      */     //   #332	-> 2503
/*      */     //   #334	-> 2519
/*      */     //   #337	-> 2535
/*      */     //   #338	-> 2555
/*      */     //   #339	-> 2571
/*      */     //   #340	-> 2580
/*      */     //   #342	-> 2596
/*      */     //   #346	-> 2609
/*      */     //   #347	-> 2631
/*      */     //   #348	-> 2645
/*      */     //   #349	-> 2659
/*      */     //   #350	-> 2673
/*      */     //   #351	-> 2682
/*      */     //   #353	-> 2699
/*      */     //   #354	-> 2710
/*      */     //   #355	-> 2716
/*      */     //   #356	-> 2730
/*      */     //   #357	-> 2744
/*      */     //   #359	-> 2758
/*      */     //   #360	-> 2767
/*      */     //   #361	-> 2803
/*      */     //   #362	-> 2819
/*      */     //   #363	-> 2855
/*      */     //   #364	-> 2871
/*      */     //   #365	-> 2907
/*      */     //   #368	-> 2920
/*      */     //   #369	-> 2931
/*      */     //   #370	-> 2944
/*      */     //   #371	-> 2952
/*      */     //   #372	-> 2968
/*      */     //   #373	-> 2981
/*      */     //   #374	-> 3020
/*      */     //   #375	-> 3039
/*      */     //   #376	-> 3058
/*      */     //   #377	-> 3077
/*      */     //   #380	-> 3093
/*      */     //   #381	-> 3104
/*      */     //   #382	-> 3160
/*      */     //   #383	-> 3166
/*      */     //   #384	-> 3172
/*      */     //   #385	-> 3178
/*      */     //   #386	-> 3184
/*      */     //   #387	-> 3190
/*      */     //   #390	-> 3195
/*      */     //   #391	-> 3207
/*      */     //   #392	-> 3218
/*      */     //   #393	-> 3224
/*      */     //   #394	-> 3238
/*      */     //   #395	-> 3252
/*      */     //   #397	-> 3266
/*      */     //   #398	-> 3277
/*      */     //   #399	-> 3288
/*      */     //   #401	-> 3299
/*      */     //   #402	-> 3315
/*      */     //   #403	-> 3324
/*      */     //   #405	-> 3340
/*      */     //   #407	-> 3356
/*      */     //   #408	-> 3364
/*      */     //   #409	-> 3373
/*      */     //   #411	-> 3389
/*      */     //   #414	-> 3405
/*      */     //   #415	-> 3414
/*      */     //   #417	-> 3430
/*      */     //   #420	-> 3443
/*      */     //   #421	-> 3462
/*      */     //   #422	-> 3478
/*      */     //   #424	-> 3486
/*      */     //   #425	-> 3497
/*      */     //   #426	-> 3505
/*      */     //   #427	-> 3516
/*      */     //   #429	-> 3524
/*      */     //   #432	-> 3528
/*      */     //   #433	-> 3534
/*      */     //   #434	-> 3548
/*      */     //   #436	-> 3562
/*      */     //   #437	-> 3573
/*      */     //   #439	-> 3584
/*      */     //   #440	-> 3601
/*      */     //   #441	-> 3618
/*      */     //   #442	-> 3635
/*      */     //   #444	-> 3652
/*      */     //   #445	-> 3664
/*      */     //   #447	-> 3728
/*      */     //   #448	-> 3743
/*      */     //   #450	-> 3746
/*      */     //   #451	-> 3761
/*      */     //   #453	-> 3764
/*      */     //   #454	-> 3772
/*      */     //   #455	-> 3781
/*      */     //   #457	-> 3804
/*      */     //   #461	-> 3824
/*      */     //   #462	-> 3831
/*      */     //   #463	-> 3841
/*      */     //   #464	-> 3859
/*      */     //   #466	-> 3867
/*      */     //   #467	-> 3877
/*      */     //   #468	-> 3883
/*      */     //   #469	-> 3893
/*      */     //   #471	-> 3899
/*      */     //   #474	-> 3915
/*      */     //   #475	-> 3920
/*      */     //   #476	-> 3929
/*      */     //   #478	-> 3947
/*      */     //   #481	-> 3965
/*      */     //   #482	-> 3974
/*      */     //   #484	-> 3992
/*      */     //   #487	-> 4007
/*      */     //   #491	-> 4010
/*      */     //   #492	-> 4035
/*      */     //   #494	-> 4060
/*      */     //   #495	-> 4070
/*      */     //   #496	-> 4088
/*      */     //   #497	-> 4098
/*      */     //   #498	-> 4116
/*      */     //   #499	-> 4124
/*      */     //   #501	-> 4142
/*      */     //   #503	-> 4157
/*      */     //   #505	-> 4160
/*      */     //   #506	-> 4168
/*      */     //   #507	-> 4177
/*      */     //   #509	-> 4200
/*      */     //   #513	-> 4220
/*      */     //   #514	-> 4227
/*      */     //   #515	-> 4237
/*      */     //   #516	-> 4255
/*      */     //   #518	-> 4263
/*      */     //   #519	-> 4273
/*      */     //   #520	-> 4279
/*      */     //   #521	-> 4289
/*      */     //   #523	-> 4295
/*      */     //   #526	-> 4311
/*      */     //   #527	-> 4316
/*      */     //   #528	-> 4325
/*      */     //   #530	-> 4343
/*      */     //   #533	-> 4361
/*      */     //   #534	-> 4370
/*      */     //   #536	-> 4388
/*      */     //   #539	-> 4403
/*      */     //   #543	-> 4406
/*      */     //   #544	-> 4417
/*      */     //   #548	-> 4430
/*      */     //   #549	-> 4441
/*      */     //   #550	-> 4452
/*      */     //   #552	-> 4465
/*      */     //   #553	-> 4472
/*      */     //   #554	-> 4478
/*      */     //   #555	-> 4492
/*      */     //   #556	-> 4506
/*      */     //   #559	-> 4520
/*      */     //   #560	-> 4531
/*      */     //   #562	-> 4540
/*      */     //   #564	-> 4544
/*      */     //   #565	-> 4555
/*      */     //   #568	-> 4561
/*      */     //   #569	-> 4570
/*      */     //   #570	-> 4579
/*      */     //   #571	-> 4595
/*      */     //   #572	-> 4604
/*      */     //   #574	-> 4620
/*      */     //   #577	-> 4636
/*      */     //   #578	-> 4645
/*      */     //   #579	-> 4661
/*      */     //   #580	-> 4670
/*      */     //   #582	-> 4686
/*      */     //   #586	-> 4699
/*      */     //   #587	-> 4702
/*      */     //   #589	-> 4717
/*      */     //   #590	-> 4720
/*      */     //   #591	-> 4728
/*      */     //   #592	-> 4741
/*      */     //   #593	-> 4751
/*      */     //   #595	-> 4767
/*      */     //   #597	-> 4785
/*      */     //   #598	-> 4804
/*      */     //   #599	-> 4812
/*      */     //   #601	-> 4828
/*      */     //   #603	-> 4849
/*      */     //   #604	-> 4857
/*      */     //   #605	-> 4870
/*      */     //   #606	-> 4880
/*      */     //   #608	-> 4901
/*      */     //   #610	-> 4923
/*      */     //   #611	-> 4934
/*      */     //   #612	-> 4947
/*      */     //   #613	-> 4957
/*      */     //   #615	-> 4978
/*      */     //   #617	-> 5000
/*      */     //   #618	-> 5022
/*      */     //   #619	-> 5040
/*      */     //   #620	-> 5053
/*      */     //   #621	-> 5071
/*      */     //   #622	-> 5080
/*      */     //   #623	-> 5091
/*      */     //   #624	-> 5107
/*      */     //   #625	-> 5115
/*      */     //   #626	-> 5128
/*      */     //   #627	-> 5136
/*      */     //   #628	-> 5144
/*      */     //   #629	-> 5166
/*      */     //   #630	-> 5174
/*      */     //   #631	-> 5182
/*      */     //   #633	-> 5201
/*      */     //   #634	-> 5230
/*      */     //   #635	-> 5250
/*      */     //   #636	-> 5284
/*      */     //   #637	-> 5292
/*      */     //   #638	-> 5305
/*      */     //   #639	-> 5313
/*      */     //   #640	-> 5321
/*      */     //   #641	-> 5343
/*      */     //   #642	-> 5351
/*      */     //   #643	-> 5359
/*      */     //   #645	-> 5378
/*      */     //   #646	-> 5389
/*      */     //   #647	-> 5412
/*      */     //   #648	-> 5420
/*      */     //   #650	-> 5433
/*      */     //   #651	-> 5446
/*      */     //   #652	-> 5454
/*      */     //   #653	-> 5468
/*      */     //   #654	-> 5484
/*      */     //   #657	-> 5492
/*      */     //   #658	-> 5503
/*      */     //   #659	-> 5517
/*      */     //   #660	-> 5533
/*      */     //   #662	-> 5544
/*      */     //   #664	-> 5557
/*      */     //   #665	-> 5568
/*      */     //   #666	-> 5579
/*      */     //   #667	-> 5587
/*      */     //   #668	-> 5598
/*      */     //   #669	-> 5606
/*      */     //   #670	-> 5617
/*      */     //   #671	-> 5625
/*      */     //   #672	-> 5636
/*      */     //   #673	-> 5644
/*      */     //   #674	-> 5655
/*      */     //   #675	-> 5663
/*      */     //   #676	-> 5679
/*      */     //   #677	-> 5687
/*      */     //   #678	-> 5703
/*      */     //   #679	-> 5711
/*      */     //   #680	-> 5722
/*      */     //   #681	-> 5730
/*      */     //   #682	-> 5741
/*      */     //   #683	-> 5749
/*      */     //   #684	-> 5760
/*      */     //   #685	-> 5786
/*      */     //   #686	-> 5806
/*      */     //   #687	-> 5840
/*      */     //   #688	-> 5848
/*      */     //   #689	-> 5864
/*      */     //   #690	-> 5872
/*      */     //   #691	-> 5891
/*      */     //   #693	-> 5912
/*      */     //   #695	-> 5932
/*      */     //   #696	-> 5940
/*      */     //   #697	-> 5956
/*      */     //   #698	-> 5964
/*      */     //   #699	-> 5980
/*      */     //   #700	-> 5988
/*      */     //   #701	-> 6004
/*      */     //   #702	-> 6012
/*      */     //   #703	-> 6028
/*      */     //   #704	-> 6036
/*      */     //   #705	-> 6052
/*      */     //   #706	-> 6063
/*      */     //   #707	-> 6084
/*      */     //   #708	-> 6095
/*      */     //   #709	-> 6111
/*      */     //   #710	-> 6122
/*      */     //   #711	-> 6138
/*      */     //   #712	-> 6149
/*      */     //   #713	-> 6165
/*      */     //   #714	-> 6176
/*      */     //   #715	-> 6192
/*      */     //   #716	-> 6203
/*      */     //   #717	-> 6219
/*      */     //   #718	-> 6230
/*      */     //   #719	-> 6246
/*      */     //   #720	-> 6257
/*      */     //   #721	-> 6273
/*      */     //   #722	-> 6284
/*      */     //   #723	-> 6300
/*      */     //   #724	-> 6308
/*      */     //   #725	-> 6332
/*      */     //   #726	-> 6343
/*      */     //   #727	-> 6369
/*      */     //   #729	-> 6380
/*      */     //   #731	-> 6396
/*      */     //   #732	-> 6407
/*      */     //   #733	-> 6423
/*      */     //   #734	-> 6434
/*      */     //   #735	-> 6450
/*      */     //   #736	-> 6461
/*      */     //   #737	-> 6477
/*      */     //   #738	-> 6502
/*      */     //   #739	-> 6518
/*      */     //   #740	-> 6529
/*      */     //   #741	-> 6545
/*      */     //   #742	-> 6551
/*      */     //   #744	-> 6571
/*      */     //   #746	-> 6588
/*      */     //   #747	-> 6607
/*      */     //   #748	-> 6623
/*      */     //   #749	-> 6641
/*      */     //   #750	-> 6660
/*      */     //   #751	-> 6667
/*      */     //   #752	-> 6682
/*      */     //   #753	-> 6685
/*      */     //   #755	-> 6698
/*      */     //   #756	-> 6717
/*      */     //   #757	-> 6728
/*      */     //   #758	-> 6747
/*      */     //   #759	-> 6754
/*      */     //   #760	-> 6757
/*      */     //   #762	-> 6775
/*      */     //   #763	-> 6786
/*      */     //   #764	-> 6802
/*      */     //   #765	-> 6813
/*      */     //   #766	-> 6829
/*      */     //   #767	-> 6840
/*      */     //   #768	-> 6856
/*      */     //   #769	-> 6867
/*      */     //   #770	-> 6883
/*      */     //   #771	-> 6894
/*      */     //   #772	-> 6910
/*      */     //   #773	-> 6921
/*      */     //   #774	-> 6937
/*      */     //   #775	-> 6948
/*      */     //   #776	-> 6964
/*      */     //   #777	-> 6975
/*      */     //   #778	-> 6991
/*      */     //   #779	-> 7002
/*      */     //   #780	-> 7018
/*      */     //   #781	-> 7029
/*      */     //   #782	-> 7045
/*      */     //   #784	-> 7090
/*      */     //   #785	-> 7096
/*      */     //   #787	-> 7112
/*      */     //   #788	-> 7135
/*      */     //   #791	-> 7139
/*      */     //   #792	-> 7146
/*      */     //   #793	-> 7151
/*      */     //   #794	-> 7157
/*      */     //   #795	-> 7171
/*      */     //   #796	-> 7185
/*      */     //   #798	-> 7199
/*      */     //   #799	-> 7202
/*      */     //   #800	-> 7214
/*      */     //   #801	-> 7226
/*      */     //   #803	-> 7238
/*      */     //   #804	-> 7250
/*      */     //   #805	-> 7258
/*      */     //   #806	-> 7266
/*      */     //   #803	-> 7272
/*      */     //   #809	-> 7277
/*      */     //   #810	-> 7302
/*      */     //   #811	-> 7309
/*      */     //   #812	-> 7314
/*      */     //   #813	-> 7329
/*      */     //   #814	-> 7336
/*      */     //   #817	-> 7348
/*      */     //   #818	-> 7362
/*      */     //   #819	-> 7370
/*      */     //   #820	-> 7381
/*      */     //   #821	-> 7389
/*      */     //   #822	-> 7405
/*      */     //   #823	-> 7413
/*      */     //   #824	-> 7429
/*      */     //   #825	-> 7437
/*      */     //   #826	-> 7453
/*      */     //   #827	-> 7461
/*      */     //   #828	-> 7472
/*      */     //   #829	-> 7480
/*      */     //   #830	-> 7496
/*      */     //   #831	-> 7504
/*      */     //   #832	-> 7520
/*      */     //   #833	-> 7528
/*      */     //   #834	-> 7544
/*      */     //   #835	-> 7552
/*      */     //   #837	-> 7563
/*      */     //   #838	-> 7574
/*      */     //   #839	-> 7582
/*      */     //   #840	-> 7593
/*      */     //   #841	-> 7601
/*      */     //   #842	-> 7617
/*      */     //   #843	-> 7625
/*      */     //   #844	-> 7641
/*      */     //   #845	-> 7649
/*      */     //   #846	-> 7665
/*      */     //   #847	-> 7673
/*      */     //   #848	-> 7684
/*      */     //   #849	-> 7692
/*      */     //   #850	-> 7708
/*      */     //   #851	-> 7716
/*      */     //   #852	-> 7732
/*      */     //   #853	-> 7740
/*      */     //   #854	-> 7756
/*      */     //   #855	-> 7764
/*      */     //   #857	-> 7775
/*      */     //   #858	-> 7797
/*      */     //   #859	-> 7807
/*      */     //   #860	-> 7820
/*      */     //   #864	-> 7827
/*      */     //   #865	-> 7836
/*      */     //   #866	-> 7843
/*      */     //   #867	-> 7852
/*      */     //   #869	-> 7859
/*      */     //   #871	-> 7871
/*      */     //   #872	-> 7877
/*      */     //   #874	-> 7886
/*      */     //   #875	-> 7922
/*      */     //   #877	-> 7950
/*      */     //   #878	-> 7969
/*      */     //   #879	-> 8005
/*      */     //   #880	-> 8022
/*      */     //   #883	-> 8025
/*      */     //   #884	-> 8044
/*      */     //   #885	-> 8051
/*      */     //   #887	-> 8079
/*      */     //   #888	-> 8082
/*      */     //   #890	-> 8085
/*      */     //   #893	-> 8094
/*      */     //   #894	-> 8130
/*      */     //   #895	-> 8157
/*      */     //   #897	-> 8160
/*      */     //   #898	-> 8176
/*      */     //   #899	-> 8179
/*      */     //   #866	-> 8192
/*      */     //   #901	-> 8219
/*      */     //   #904	-> 8223
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   290	90	20	headBlock	Lnet/minecraft/class_2680;
/*      */     //   163	217	16	currentFacing	Lnet/minecraft/class_2350;
/*      */     //   182	198	17	pistonType	Lnet/minecraft/class_2764;
/*      */     //   191	189	18	offset	Lnet/minecraft/class_2338;
/*      */     //   207	173	19	extended	Z
/*      */     //   418	31	16	fluidLevel	I
/*      */     //   473	134	16	headFacingDirection	Lnet/minecraft/class_2350;
/*      */     //   483	124	17	baseBlockPosition	Lnet/minecraft/class_2338;
/*      */     //   491	116	18	baseBlock	Lnet/minecraft/class_2680;
/*      */     //   516	91	19	baseBlockType	Lnet/minecraft/class_2248;
/*      */     //   642	38	16	currentFacing	Lnet/minecraft/class_2350;
/*      */     //   715	62	16	currentFacing	Lnet/minecraft/class_2350;
/*      */     //   795	27	14	trapDoorBlock	Lnet/minecraft/class_2533;
/*      */     //   872	97	16	open	Z
/*      */     //   915	54	17	otherDoorPart	Lnet/minecraft/class_2350;
/*      */     //   924	45	18	otherDoorPos	Lnet/minecraft/class_2338;
/*      */     //   932	37	19	otherDoorBlockState	Lnet/minecraft/class_2680;
/*      */     //   837	135	15	doorBlock	Lnet/minecraft/class_2323;
/*      */     //   986	66	16	location	Lnet/minecraft/class_243;
/*      */     //   1000	52	17	relativeY	D
/*      */     //   1076	51	16	slabType	Lnet/minecraft/class_2771;
/*      */     //   1446	29	29	waterlogged	Z
/*      */     //   1156	323	17	location	Lnet/minecraft/class_243;
/*      */     //   1170	309	18	relativeX	D
/*      */     //   1184	295	20	relativeY	D
/*      */     //   1198	281	22	relativeZ	D
/*      */     //   1214	265	24	offsetRelativeY	D
/*      */     //   1235	244	26	index	I
/*      */     //   1262	217	27	voxel	I
/*      */     //   1414	65	28	newBlockState	Lnet/minecraft/class_2680;
/*      */     //   1145	334	16	hdVoxelBaseBlocks	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   1749	3	19	voxel	I
/*      */     //   2015	31	30	addVoxel	I
/*      */     //   2078	29	30	waterlogged	Z
/*      */     //   1587	524	17	opposite	I
/*      */     //   1662	449	18	rotate	I
/*      */     //   1761	350	19	voxel	I
/*      */     //   1767	344	20	location	Lnet/minecraft/class_243;
/*      */     //   1781	330	21	relativeX	D
/*      */     //   1795	316	23	relativeY	D
/*      */     //   1809	302	25	relativeZ	D
/*      */     //   1812	299	27	index	I
/*      */     //   1895	216	28	removeVoxel	I
/*      */     //   1926	185	29	newBlockState	Lnet/minecraft/class_2680;
/*      */     //   1497	614	16	hdVoxelBaseBlocks	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   2135	38	16	currentFacing	Lnet/minecraft/class_2350;
/*      */     //   2198	185	16	location	Lnet/minecraft/class_243;
/*      */     //   2212	171	17	relativeX	D
/*      */     //   2226	157	19	relativeZ	D
/*      */     //   2237	146	21	absX	D
/*      */     //   2248	135	23	absZ	D
/*      */     //   2400	299	16	location	Lnet/minecraft/class_243;
/*      */     //   2414	285	17	relativeX	D
/*      */     //   2428	271	19	relativeZ	D
/*      */     //   2439	260	21	absX	D
/*      */     //   2450	249	23	absZ	D
/*      */     //   2716	204	16	location	Lnet/minecraft/class_243;
/*      */     //   2730	190	17	relativeX	D
/*      */     //   2744	176	19	relativeY	D
/*      */     //   2758	162	21	relativeZ	D
/*      */     //   2944	149	16	facing	Lnet/minecraft/class_2350;
/*      */     //   3195	12	16	property	Lnet/minecraft/class_2746;
/*      */     //   3224	219	16	location	Lnet/minecraft/class_243;
/*      */     //   3238	205	17	relativeX	D
/*      */     //   3252	191	19	relativeY	D
/*      */     //   3266	177	21	relativeZ	D
/*      */     //   3277	166	23	absX	D
/*      */     //   3288	155	25	absY	D
/*      */     //   3299	144	27	absZ	D
/*      */     //   3502	3	16	property	Lnet/minecraft/class_2769;
/*      */     //   3521	3	16	property	Lnet/minecraft/class_2769;
/*      */     //   3880	3	31	eastBias	Z
/*      */     //   3896	3	31	eastBias	Z
/*      */     //   3915	92	31	eastBias	Z
/*      */     //   4035	122	31	x	Z
/*      */     //   4060	97	32	z	Z
/*      */     //   4276	3	31	northBias	Z
/*      */     //   4292	3	31	northBias	Z
/*      */     //   4311	92	31	northBias	Z
/*      */     //   3528	902	16	property	Lnet/minecraft/class_2769;
/*      */     //   3534	896	17	location	Lnet/minecraft/class_243;
/*      */     //   3548	882	18	relativeX	D
/*      */     //   3562	868	20	relativeZ	D
/*      */     //   3573	857	22	absX	D
/*      */     //   3584	846	24	absZ	D
/*      */     //   3601	829	26	east	Z
/*      */     //   3618	812	27	west	Z
/*      */     //   3635	795	28	north	Z
/*      */     //   3652	778	29	south	Z
/*      */     //   3664	766	30	shape	Lnet/minecraft/class_2768;
/*      */     //   4537	3	24	across	D
/*      */     //   4478	221	17	location	Lnet/minecraft/class_243;
/*      */     //   4492	207	18	relativeX	D
/*      */     //   4506	193	20	relativeY	D
/*      */     //   4520	179	22	relativeZ	D
/*      */     //   4544	155	24	across	D
/*      */     //   4465	252	16	currentFacing	Lnet/minecraft/class_2350;
/*      */     //   4741	44	16	blockDirection	Lnet/minecraft/class_2350;
/*      */     //   4870	53	16	axis	Lnet/minecraft/class_2350$class_2351;
/*      */     //   4947	53	16	axis	Lnet/minecraft/class_2350$class_2351;
/*      */     //   5071	9	16	newBlockState	Lnet/minecraft/class_2680;
/*      */     //   5128	73	16	half	Lnet/minecraft/class_2756;
/*      */     //   5305	73	16	half	Lnet/minecraft/class_2756;
/*      */     //   5468	24	17	belowBlock	Lnet/minecraft/class_2248;
/*      */     //   5446	46	16	bambooLeaves	Lnet/minecraft/class_2737;
/*      */     //   5517	40	16	belowBlock	Lnet/minecraft/class_2248;
/*      */     //   6545	43	16	honey	I
/*      */     //   6660	22	17	attachedStem	Lnet/minecraft/class_2248;
/*      */     //   6623	75	16	age	I
/*      */     //   6747	7	16	stem	Lnet/minecraft/class_2248;
/*      */     //   7157	120	17	location	Lnet/minecraft/class_243;
/*      */     //   7171	106	18	relativeX	D
/*      */     //   7185	92	20	relativeY	D
/*      */     //   7199	78	22	relativeZ	D
/*      */     //   7202	75	24	index	I
/*      */     //   7146	131	16	hdVoxelBaseBlocks	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*      */     //   142	7135	13	direction	Lnet/minecraft/class_2350;
/*      */     //   7329	19	14	newBlock	Lnet/minecraft/class_2248;
/*      */     //   7309	39	13	map	Ljava/util/EnumMap;
/*      */     //   7302	49	11	dyeItem	Lnet/minecraft/class_1769;
/*      */     //   7807	20	13	flowerPot	Lnet/minecraft/class_2248;
/*      */     //   7797	30	12	blockItem	Lnet/minecraft/class_1747;
/*      */     //   8044	35	20	mirroredOriginalBlock	Lnet/minecraft/class_2248;
/*      */     //   8005	74	19	entry	Ljava/util/Map$Entry;
/*      */     //   7950	132	16	mirrored	Ljava/util/Map;
/*      */     //   7969	113	17	originalBlock	Lnet/minecraft/class_2248;
/*      */     //   7922	160	15	extraEntry	Ljava/util/Map$Entry;
/*      */     //   7886	208	13	symmetryBlocks	Ljava/util/Map;
/*      */     //   8130	27	14	entry	Ljava/util/Map$Entry;
/*      */     //   7859	320	12	seq	I
/*      */     //   7852	367	11	blockStatePredictionHandler	Lnet/minecraft/class_7202;
/*      */     //   0	8227	0	localPlayer	Lnet/minecraft/class_746;
/*      */     //   0	8227	1	interactionHand	Lnet/minecraft/class_1268;
/*      */     //   0	8227	2	blockHitResult	Lnet/minecraft/class_3965;
/*      */     //   7	8220	3	level	Lnet/minecraft/class_638;
/*      */     //   56	8171	4	itemStack	Lnet/minecraft/class_1799;
/*      */     //   62	8165	5	blockPos	Lnet/minecraft/class_2338;
/*      */     //   70	8157	6	blockState	Lnet/minecraft/class_2680;
/*      */     //   74	8153	7	originalBlockState	Lnet/minecraft/class_2680;
/*      */     //   81	8146	8	customBlockState	Lcom/moulberry/axiom/custom_blocks/CustomBlockState;
/*      */     //   112	8115	9	block	Lnet/minecraft/class_2248;
/*      */     //   121	8106	10	extraBlocks	Ljava/util/Map;
/*      */     // Local variable type table:
/*      */     //   start	length	slot	name	signature
/*      */     //   3502	3	16	property	Lnet/minecraft/class_2769<Lnet/minecraft/class_2768;>;
/*      */     //   3521	3	16	property	Lnet/minecraft/class_2769<Lnet/minecraft/class_2768;>;
/*      */     //   3528	902	16	property	Lnet/minecraft/class_2769<Lnet/minecraft/class_2768;>;
/*      */     //   7309	39	13	map	Ljava/util/EnumMap<Lnet/minecraft/class_1767;Lnet/minecraft/class_2248;>;
/*      */     //   8005	74	19	entry	Ljava/util/Map$Entry<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     //   7950	132	16	mirrored	Ljava/util/Map<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     //   7922	160	15	extraEntry	Ljava/util/Map$Entry<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     //   7886	208	13	symmetryBlocks	Ljava/util/Map<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     //   8130	27	14	entry	Ljava/util/Map$Entry<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     //   121	8106	10	extraBlocks	Ljava/util/Map<Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;>;
/*      */     // Exception table:
/*      */     //   from	to	target	type
/*      */     //   7852	8179	8192	java/lang/Throwable
/*      */     //   8199	8204	8207	java/lang/Throwable
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  907 */   public static int[] validVoxel222 = new int[] { 0, 255, 240, 15, 248, 244, 242, 241, 252, 250, 245, 243, 247, 251, 253, 254, 143, 79, 47, 31, 207, 175, 95, 63, 127, 191, 223, 239 };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class_2680 createFromVoxel222(int voxel, class_2680 full, class_2680 stair, class_2680 slab) {
/*  948 */     if (voxel == 0)
/*  949 */       return class_2246.field_10124.method_9564(); 
/*  950 */     if (voxel == 255)
/*  951 */       return full; 
/*  952 */     if ((voxel & 0xF0) == 240) {
/*  953 */       int upperCount = Integer.bitCount(voxel & 0xF);
/*  954 */       if (upperCount == 0)
/*  955 */         return (class_2680)slab.method_11657((class_2769)class_2482.field_11501, (Comparable)class_2771.field_12681); 
/*  956 */       if (upperCount == 1) {
/*  957 */         class_2350 stairFacing; stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12617);
/*  958 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12708);
/*      */ 
/*      */         
/*  961 */         if ((voxel & 0x1) != 0) {
/*  962 */           stairFacing = class_2350.field_11035;
/*  963 */         } else if ((voxel & 0x2) != 0) {
/*  964 */           stairFacing = class_2350.field_11034;
/*  965 */         } else if ((voxel & 0x4) != 0) {
/*  966 */           stairFacing = class_2350.field_11039;
/*      */         } else {
/*  968 */           stairFacing = class_2350.field_11043;
/*      */         } 
/*      */         
/*  971 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/*  972 */       }  if (upperCount == 2) {
/*  973 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12617);
/*  974 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12710);
/*      */         
/*  976 */         class_2350 stairFacing = null;
/*  977 */         if ((voxel & 0x1) != 0) {
/*  978 */           if ((voxel & 0x2) != 0) {
/*  979 */             stairFacing = class_2350.field_11034;
/*  980 */           } else if ((voxel & 0x4) != 0) {
/*  981 */             stairFacing = class_2350.field_11035;
/*      */           } 
/*  983 */         } else if ((voxel & 0x8) != 0) {
/*  984 */           if ((voxel & 0x2) != 0) {
/*  985 */             stairFacing = class_2350.field_11043;
/*  986 */           } else if ((voxel & 0x4) != 0) {
/*  987 */             stairFacing = class_2350.field_11039;
/*      */           } 
/*      */         } 
/*      */         
/*  991 */         if (stairFacing == null) return null; 
/*  992 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/*  993 */       }  if (upperCount == 3) {
/*  994 */         class_2350 stairFacing; stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12617);
/*  995 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12712);
/*      */ 
/*      */         
/*  998 */         if ((voxel & 0x1) == 0) {
/*  999 */           stairFacing = class_2350.field_11043;
/* 1000 */         } else if ((voxel & 0x2) == 0) {
/* 1001 */           stairFacing = class_2350.field_11039;
/* 1002 */         } else if ((voxel & 0x4) == 0) {
/* 1003 */           stairFacing = class_2350.field_11034;
/*      */         } else {
/* 1005 */           stairFacing = class_2350.field_11035;
/*      */         } 
/*      */         
/* 1008 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/*      */       } 
/* 1010 */     } else if ((voxel & 0xF) == 15) {
/* 1011 */       int lowerCount = Integer.bitCount(voxel & 0xF0);
/* 1012 */       if (lowerCount == 0)
/* 1013 */         return (class_2680)slab.method_11657((class_2769)class_2482.field_11501, (Comparable)class_2771.field_12679); 
/* 1014 */       if (lowerCount == 1) {
/* 1015 */         class_2350 stairFacing; stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12619);
/* 1016 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12708);
/*      */ 
/*      */         
/* 1019 */         if ((voxel & 0x10) != 0) {
/* 1020 */           stairFacing = class_2350.field_11035;
/* 1021 */         } else if ((voxel & 0x20) != 0) {
/* 1022 */           stairFacing = class_2350.field_11034;
/* 1023 */         } else if ((voxel & 0x40) != 0) {
/* 1024 */           stairFacing = class_2350.field_11039;
/*      */         } else {
/* 1026 */           stairFacing = class_2350.field_11043;
/*      */         } 
/*      */         
/* 1029 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/* 1030 */       }  if (lowerCount == 2) {
/* 1031 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12619);
/* 1032 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12710);
/*      */         
/* 1034 */         class_2350 stairFacing = null;
/* 1035 */         if ((voxel & 0x10) != 0) {
/* 1036 */           if ((voxel & 0x20) != 0) {
/* 1037 */             stairFacing = class_2350.field_11034;
/* 1038 */           } else if ((voxel & 0x40) != 0) {
/* 1039 */             stairFacing = class_2350.field_11035;
/*      */           } 
/* 1041 */         } else if ((voxel & 0x80) != 0) {
/* 1042 */           if ((voxel & 0x20) != 0) {
/* 1043 */             stairFacing = class_2350.field_11043;
/* 1044 */           } else if ((voxel & 0x40) != 0) {
/* 1045 */             stairFacing = class_2350.field_11039;
/*      */           } 
/*      */         } 
/*      */         
/* 1049 */         if (stairFacing == null) return null; 
/* 1050 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/* 1051 */       }  if (lowerCount == 3) {
/* 1052 */         class_2350 stairFacing; stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12619);
/* 1053 */         stair = (class_2680)stair.method_11657((class_2769)class_2741.field_12503, (Comparable)class_2778.field_12712);
/*      */ 
/*      */         
/* 1056 */         if ((voxel & 0x10) == 0) {
/* 1057 */           stairFacing = class_2350.field_11043;
/* 1058 */         } else if ((voxel & 0x20) == 0) {
/* 1059 */           stairFacing = class_2350.field_11039;
/* 1060 */         } else if ((voxel & 0x40) == 0) {
/* 1061 */           stairFacing = class_2350.field_11034;
/*      */         } else {
/* 1063 */           stairFacing = class_2350.field_11035;
/*      */         } 
/*      */         
/* 1066 */         return (class_2680)stair.method_11657((class_2769)class_2741.field_12481, (Comparable)stairFacing);
/*      */       } 
/*      */     } 
/* 1069 */     return null;
/*      */   }
/*      */   
/*      */   private static class_2680 copyProperties(class_2680 from, class_2680 to) {
/* 1073 */     for (class_2769<?> property : (Iterable<class_2769<?>>)from.method_26204().method_9595().method_11659()) {
/* 1074 */       if (!to.method_28498(property))
/* 1075 */         continue;  to = copyProperty(from, to, property);
/*      */     } 
/* 1077 */     return to;
/*      */   }
/*      */   
/*      */   private static <T extends Comparable<T>> class_2680 copyProperty(class_2680 from, class_2680 to, class_2769<T> property) {
/* 1081 */     return (class_2680)to.method_11657(property, from.method_11654(property));
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean startDestroyBlockCreative(class_3965 blockHitResult) {
/* 1086 */     class_638 level = (class_310.method_1551()).field_1687;
/* 1087 */     if (level == null) return false; 
/* 1088 */     if (!Capability.TINKER.isEnabled() || !AxiomClient.isAxiomActive()) return false;
/*      */     
/* 1090 */     class_2680 blockState = level.method_8320(blockHitResult.method_17777());
/* 1091 */     if (blockState.method_26204() instanceof class_2482 && 
/* 1092 */       blockState.method_11654((class_2769)class_2741.field_12485) == class_2771.field_12682) {
/* 1093 */       class_2338 blockPos = blockHitResult.method_17777();
/* 1094 */       class_243 location = blockHitResult.method_17784();
/* 1095 */       double relativeY = location.field_1351 - blockPos.method_10264();
/*      */ 
/*      */       
/* 1098 */       blockState = (class_2680)blockState.method_11657((class_2769)class_2741.field_12485, (relativeY > 0.5D) ? (Comparable)class_2771.field_12681 : (Comparable)class_2771.field_12679);
/*      */       
/* 1100 */       class_7202 blockStatePredictionHandler = level.method_41925().method_41937(); 
/* 1101 */       try { int seq = blockStatePredictionHandler.method_41942();
/* 1102 */         level.method_8652(blockPos, blockState, 19);
/*      */         
/* 1104 */         (new AxiomServerboundSetBlock(Map.of(blockPos, blockState), false, 2, true, blockHitResult, class_1268.field_5808, seq))
/* 1105 */           .send();
/* 1106 */         if (blockStatePredictionHandler != null) blockStatePredictionHandler.close();  } catch (Throwable throwable) { if (blockStatePredictionHandler != null)
/*      */           try { blockStatePredictionHandler.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */             throw throwable; }
/* 1109 */        class_2680 opposite = (class_2680)blockState.method_11657((class_2769)class_2741.field_12485, (relativeY > 0.5D) ? (Comparable)class_2771.field_12679 : (Comparable)class_2771.field_12681);
/* 1110 */       if (!opposite.method_26215()) {
/* 1111 */         class_2498 soundType = opposite.method_26231();
/* 1112 */         level.method_45446(blockPos, soundType.method_10595(), class_3419.field_15245, (soundType
/* 1113 */             .method_10597() + 1.0F) / 2.0F, soundType.method_10599() * 0.8F, false);
/*      */       } 
/* 1115 */       level.method_31595(blockPos, opposite);
/*      */       
/* 1117 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 1121 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean renderHitOutline(class_4587 poseStack, class_4588 vertexConsumer, class_1297 entity, double camX, double camY, double camZ, class_2338 blockPos, class_2680 blockState) {
/* 1126 */     class_638 level = (class_310.method_1551()).field_1687;
/* 1127 */     if (level == null) return false; 
/* 1128 */     if (!AxiomClient.isAxiomActive() || EditorUI.isActive() || BuilderToolManager.isToolSlotActive()) return false; 
/* 1129 */     if (!Capability.TINKER.isEnabled()) return false;
/*      */     
/* 1131 */     if (blockState.method_26204() instanceof class_2482 && 
/* 1132 */       blockState.method_11654((class_2769)class_2741.field_12485) == class_2771.field_12682) {
/* 1133 */       class_3965 blockHitResult = (class_3965)(class_310.method_1551()).field_1765;
/* 1134 */       class_243 location = blockHitResult.method_17784();
/* 1135 */       double relativeY = location.field_1351 - blockPos.method_10264();
/*      */       
/* 1137 */       blockState = (class_2680)blockState.method_11657((class_2769)class_2741.field_12485, (relativeY > 0.5D) ? (Comparable)class_2771.field_12679 : (Comparable)class_2771.field_12681);
/*      */       
/* 1139 */       class_265 voxelShape = blockState.method_26172((class_1922)level, blockPos, class_3726.method_16195(entity));
/*      */       
/* 1141 */       double x = blockPos.method_10263() - camX;
/* 1142 */       double y = blockPos.method_10264() - camY;
/* 1143 */       double z = blockPos.method_10260() - camZ;
/*      */       
/* 1145 */       class_4587.class_4665 pose = poseStack.method_23760();
/* 1146 */       voxelShape.method_1104((k, l, m, n, o, p) -> {
/*      */             float q = (float)(n - k);
/*      */ 
/*      */             
/*      */             float r = (float)(o - l);
/*      */ 
/*      */             
/*      */             float s = (float)(p - m);
/*      */ 
/*      */             
/*      */             float t = class_3532.method_15355(q * q + r * r + s * s);
/*      */ 
/*      */             
/*      */             vertexConsumer.method_22918(pose.method_23761(), (float)(k + x), (float)(l + y), (float)(m + z)).method_22915(0.0F, 0.0F, 0.0F, 0.4F).method_60831(pose, q /= t, r /= t, s /= t);
/*      */             
/*      */             vertexConsumer.method_22918(pose.method_23761(), (float)(n + x), (float)(o + y), (float)(p + z)).method_22915(0.0F, 0.0F, 0.0F, 0.4F).method_60831(pose, q, r, s);
/*      */           });
/*      */       
/* 1164 */       return true;
/*      */     } 
/*      */     
/* 1167 */     return false;
/*      */   }
/*      */   
/*      */   static {
/*      */     for (Map.Entry<class_2248, class_2248> entry : (Iterable<Map.Entry<class_2248, class_2248>>)class_1743.field_7898.entrySet()) {
/*      */       BI_STRIPPABLE_MAP.put(entry.getKey(), entry.getValue());
/*      */       BI_STRIPPABLE_MAP.put(entry.getValue(), entry.getKey());
/*      */     } 
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\Tinker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */