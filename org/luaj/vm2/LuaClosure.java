/*     */ package org.luaj.vm2;
/*     */ 
/*     */ import org.luaj.vm2.lib.DebugLib;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LuaClosure
/*     */   extends LuaFunction
/*     */ {
/* 100 */   private static final UpValue[] NOUPVALUES = new UpValue[0];
/*     */ 
/*     */ 
/*     */   
/*     */   public final Prototype p;
/*     */ 
/*     */ 
/*     */   
/*     */   public UpValue[] upValues;
/*     */ 
/*     */ 
/*     */   
/*     */   final Globals globals;
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaClosure(Prototype p, LuaValue env) {
/* 117 */     this.p = p;
/* 118 */     initupvalue1(env);
/* 119 */     this.globals = (env instanceof Globals) ? (Globals)env : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void initupvalue1(LuaValue env) {
/* 124 */     if (this.p.upvalues == null || this.p.upvalues.length == 0) {
/* 125 */       this.upValues = NOUPVALUES;
/*     */     } else {
/* 127 */       this.upValues = new UpValue[this.p.upvalues.length];
/* 128 */       this.upValues[0] = new UpValue(new LuaValue[] { env }, 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isclosure() {
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaClosure optclosure(LuaClosure defval) {
/* 139 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaClosure checkclosure() {
/* 144 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public String tojstring() {
/* 149 */     return "function: " + this.p.toString();
/*     */   }
/*     */   
/*     */   private LuaValue[] getNewStack() {
/* 153 */     int max = this.p.maxstacksize;
/* 154 */     LuaValue[] stack = new LuaValue[max];
/* 155 */     System.arraycopy(NILS, 0, stack, 0, max);
/* 156 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   public final LuaValue call() {
/* 161 */     LuaValue[] stack = getNewStack();
/* 162 */     return execute(stack, NONE).arg1();
/*     */   }
/*     */ 
/*     */   
/*     */   public final LuaValue call(LuaValue arg) {
/* 167 */     LuaValue[] stack = getNewStack();
/* 168 */     switch (this.p.numparams)
/*     */     { default:
/* 170 */         stack[0] = arg;
/* 171 */         return execute(stack, NONE).arg1();
/*     */       case 0:
/* 173 */         break; }  return execute(stack, arg).arg1();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final LuaValue call(LuaValue arg1, LuaValue arg2) {
/* 179 */     LuaValue[] stack = getNewStack();
/* 180 */     switch (this.p.numparams)
/*     */     { default:
/* 182 */         stack[0] = arg1;
/* 183 */         stack[1] = arg2;
/* 184 */         return execute(stack, NONE).arg1();
/*     */       case 1:
/* 186 */         stack[0] = arg1;
/* 187 */         return execute(stack, arg2).arg1();
/*     */       case 0:
/* 189 */         break; }  return execute(stack, (this.p.is_vararg != 0) ? varargsOf(arg1, arg2) : NONE).arg1();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
/* 195 */     LuaValue[] stack = getNewStack();
/* 196 */     switch (this.p.numparams)
/*     */     { default:
/* 198 */         stack[0] = arg1;
/* 199 */         stack[1] = arg2;
/* 200 */         stack[2] = arg3;
/* 201 */         return execute(stack, NONE).arg1();
/*     */       case 2:
/* 203 */         stack[0] = arg1;
/* 204 */         stack[1] = arg2;
/* 205 */         return execute(stack, arg3).arg1();
/*     */       case 1:
/* 207 */         stack[0] = arg1;
/* 208 */         return execute(stack, (this.p.is_vararg != 0) ? varargsOf(arg2, arg3) : NONE).arg1();
/*     */       case 0:
/* 210 */         break; }  return execute(stack, (this.p.is_vararg != 0) ? varargsOf(arg1, arg2, arg3) : NONE).arg1();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Varargs invoke(Varargs varargs) {
/* 216 */     return onInvoke(varargs).eval();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Varargs onInvoke(Varargs varargs) {
/* 221 */     LuaValue[] stack = getNewStack();
/* 222 */     for (int i = 0; i < this.p.numparams; i++)
/* 223 */       stack[i] = varargs.arg(i + 1); 
/* 224 */     return execute(stack, (this.p.is_vararg != 0) ? varargs.subargs(this.p.numparams + 1) : NONE);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Varargs execute(LuaValue[] stack, Varargs varargs) {
/*     */     // Byte code:
/*     */     //   0: iconst_0
/*     */     //   1: istore #7
/*     */     //   3: iconst_0
/*     */     //   4: istore #8
/*     */     //   6: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   9: astore #10
/*     */     //   11: aload_0
/*     */     //   12: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   15: getfield code : [I
/*     */     //   18: astore #11
/*     */     //   20: aload_0
/*     */     //   21: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   24: getfield k : [Lorg/luaj/vm2/LuaValue;
/*     */     //   27: astore #12
/*     */     //   29: aload_0
/*     */     //   30: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   33: getfield p : [Lorg/luaj/vm2/Prototype;
/*     */     //   36: arraylength
/*     */     //   37: ifle -> 48
/*     */     //   40: aload_1
/*     */     //   41: arraylength
/*     */     //   42: anewarray org/luaj/vm2/UpValue
/*     */     //   45: goto -> 49
/*     */     //   48: aconst_null
/*     */     //   49: astore #13
/*     */     //   51: aload_0
/*     */     //   52: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   55: ifnull -> 81
/*     */     //   58: aload_0
/*     */     //   59: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   62: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   65: ifnull -> 81
/*     */     //   68: aload_0
/*     */     //   69: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   72: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   75: aload_0
/*     */     //   76: aload_2
/*     */     //   77: aload_1
/*     */     //   78: invokevirtual onCall : (Lorg/luaj/vm2/LuaClosure;Lorg/luaj/vm2/Varargs;[Lorg/luaj/vm2/LuaValue;)V
/*     */     //   81: aload_0
/*     */     //   82: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   85: ifnull -> 114
/*     */     //   88: aload_0
/*     */     //   89: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   92: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   95: ifnull -> 114
/*     */     //   98: aload_0
/*     */     //   99: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   102: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   105: iload #7
/*     */     //   107: aload #10
/*     */     //   109: iload #8
/*     */     //   111: invokevirtual onInstruction : (ILorg/luaj/vm2/Varargs;I)V
/*     */     //   114: aload #11
/*     */     //   116: iload #7
/*     */     //   118: iaload
/*     */     //   119: istore_3
/*     */     //   120: iload_3
/*     */     //   121: bipush #6
/*     */     //   123: ishr
/*     */     //   124: sipush #255
/*     */     //   127: iand
/*     */     //   128: istore #4
/*     */     //   130: iload_3
/*     */     //   131: bipush #63
/*     */     //   133: iand
/*     */     //   134: tableswitch default -> 3798, 0 -> 308, 1 -> 321, 2 -> 335, 3 -> 413, 4 -> 446, 5 -> 473, 6 -> 492, 7 -> 547, 8 -> 596, 9 -> 674, 10 -> 693, 11 -> 765, 12 -> 791, 13 -> 851, 14 -> 923, 15 -> 995, 16 -> 1067, 17 -> 1139, 18 -> 1211, 19 -> 1283, 20 -> 1299, 21 -> 1315, 22 -> 1331, 23 -> 1420, 24 -> 1492, 25 -> 1576, 26 -> 1660, 27 -> 1744, 28 -> 1772, 29 -> 1814, 30 -> 2246, 31 -> 2790, 32 -> 3136, 33 -> 3225, 34 -> 3308, 35 -> 3379, 36 -> 3417, 37 -> 3600, 38 -> 3724, 39 -> 3787
/*     */     //   308: aload_1
/*     */     //   309: iload #4
/*     */     //   311: aload_1
/*     */     //   312: iload_3
/*     */     //   313: bipush #23
/*     */     //   315: iushr
/*     */     //   316: aaload
/*     */     //   317: aastore
/*     */     //   318: goto -> 3815
/*     */     //   321: aload_1
/*     */     //   322: iload #4
/*     */     //   324: aload #12
/*     */     //   326: iload_3
/*     */     //   327: bipush #14
/*     */     //   329: iushr
/*     */     //   330: aaload
/*     */     //   331: aastore
/*     */     //   332: goto -> 3815
/*     */     //   335: iinc #7, 1
/*     */     //   338: aload #11
/*     */     //   340: iload #7
/*     */     //   342: iaload
/*     */     //   343: istore_3
/*     */     //   344: iload_3
/*     */     //   345: bipush #63
/*     */     //   347: iand
/*     */     //   348: bipush #39
/*     */     //   350: if_icmpeq -> 399
/*     */     //   353: iload_3
/*     */     //   354: bipush #63
/*     */     //   356: iand
/*     */     //   357: istore #14
/*     */     //   359: new org/luaj/vm2/LuaError
/*     */     //   362: dup
/*     */     //   363: iload #14
/*     */     //   365: getstatic org/luaj/vm2/Print.OPNAMES : [Ljava/lang/String;
/*     */     //   368: arraylength
/*     */     //   369: iconst_1
/*     */     //   370: isub
/*     */     //   371: if_icmpge -> 383
/*     */     //   374: getstatic org/luaj/vm2/Print.OPNAMES : [Ljava/lang/String;
/*     */     //   377: iload #14
/*     */     //   379: aaload
/*     */     //   380: goto -> 390
/*     */     //   383: iload #14
/*     */     //   385: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
/*     */     //   390: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   395: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   398: athrow
/*     */     //   399: aload_1
/*     */     //   400: iload #4
/*     */     //   402: aload #12
/*     */     //   404: iload_3
/*     */     //   405: bipush #6
/*     */     //   407: iushr
/*     */     //   408: aaload
/*     */     //   409: aastore
/*     */     //   410: goto -> 3815
/*     */     //   413: aload_1
/*     */     //   414: iload #4
/*     */     //   416: iload_3
/*     */     //   417: bipush #23
/*     */     //   419: iushr
/*     */     //   420: ifeq -> 429
/*     */     //   423: getstatic org/luaj/vm2/LuaValue.TRUE : Lorg/luaj/vm2/LuaBoolean;
/*     */     //   426: goto -> 432
/*     */     //   429: getstatic org/luaj/vm2/LuaValue.FALSE : Lorg/luaj/vm2/LuaBoolean;
/*     */     //   432: aastore
/*     */     //   433: iload_3
/*     */     //   434: ldc 8372224
/*     */     //   436: iand
/*     */     //   437: ifeq -> 3815
/*     */     //   440: iinc #7, 1
/*     */     //   443: goto -> 3815
/*     */     //   446: iload_3
/*     */     //   447: bipush #23
/*     */     //   449: iushr
/*     */     //   450: istore #5
/*     */     //   452: iload #5
/*     */     //   454: iinc #5, -1
/*     */     //   457: iflt -> 3815
/*     */     //   460: aload_1
/*     */     //   461: iload #4
/*     */     //   463: iinc #4, 1
/*     */     //   466: getstatic org/luaj/vm2/LuaValue.NIL : Lorg/luaj/vm2/LuaValue;
/*     */     //   469: aastore
/*     */     //   470: goto -> 452
/*     */     //   473: aload_1
/*     */     //   474: iload #4
/*     */     //   476: aload_0
/*     */     //   477: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   480: iload_3
/*     */     //   481: bipush #23
/*     */     //   483: iushr
/*     */     //   484: aaload
/*     */     //   485: invokevirtual getValue : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   488: aastore
/*     */     //   489: goto -> 3815
/*     */     //   492: aload_1
/*     */     //   493: iload #4
/*     */     //   495: aload_0
/*     */     //   496: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   499: iload_3
/*     */     //   500: bipush #23
/*     */     //   502: iushr
/*     */     //   503: aaload
/*     */     //   504: invokevirtual getValue : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   507: iload_3
/*     */     //   508: bipush #14
/*     */     //   510: ishr
/*     */     //   511: sipush #511
/*     */     //   514: iand
/*     */     //   515: dup
/*     */     //   516: istore #6
/*     */     //   518: sipush #255
/*     */     //   521: if_icmple -> 536
/*     */     //   524: aload #12
/*     */     //   526: iload #6
/*     */     //   528: sipush #255
/*     */     //   531: iand
/*     */     //   532: aaload
/*     */     //   533: goto -> 540
/*     */     //   536: aload_1
/*     */     //   537: iload #6
/*     */     //   539: aaload
/*     */     //   540: invokevirtual get : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   543: aastore
/*     */     //   544: goto -> 3815
/*     */     //   547: aload_1
/*     */     //   548: iload #4
/*     */     //   550: aload_1
/*     */     //   551: iload_3
/*     */     //   552: bipush #23
/*     */     //   554: iushr
/*     */     //   555: aaload
/*     */     //   556: iload_3
/*     */     //   557: bipush #14
/*     */     //   559: ishr
/*     */     //   560: sipush #511
/*     */     //   563: iand
/*     */     //   564: dup
/*     */     //   565: istore #6
/*     */     //   567: sipush #255
/*     */     //   570: if_icmple -> 585
/*     */     //   573: aload #12
/*     */     //   575: iload #6
/*     */     //   577: sipush #255
/*     */     //   580: iand
/*     */     //   581: aaload
/*     */     //   582: goto -> 589
/*     */     //   585: aload_1
/*     */     //   586: iload #6
/*     */     //   588: aaload
/*     */     //   589: invokevirtual get : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   592: aastore
/*     */     //   593: goto -> 3815
/*     */     //   596: aload_0
/*     */     //   597: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   600: iload #4
/*     */     //   602: aaload
/*     */     //   603: invokevirtual getValue : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   606: iload_3
/*     */     //   607: bipush #23
/*     */     //   609: iushr
/*     */     //   610: dup
/*     */     //   611: istore #5
/*     */     //   613: sipush #255
/*     */     //   616: if_icmple -> 631
/*     */     //   619: aload #12
/*     */     //   621: iload #5
/*     */     //   623: sipush #255
/*     */     //   626: iand
/*     */     //   627: aaload
/*     */     //   628: goto -> 635
/*     */     //   631: aload_1
/*     */     //   632: iload #5
/*     */     //   634: aaload
/*     */     //   635: iload_3
/*     */     //   636: bipush #14
/*     */     //   638: ishr
/*     */     //   639: sipush #511
/*     */     //   642: iand
/*     */     //   643: dup
/*     */     //   644: istore #6
/*     */     //   646: sipush #255
/*     */     //   649: if_icmple -> 664
/*     */     //   652: aload #12
/*     */     //   654: iload #6
/*     */     //   656: sipush #255
/*     */     //   659: iand
/*     */     //   660: aaload
/*     */     //   661: goto -> 668
/*     */     //   664: aload_1
/*     */     //   665: iload #6
/*     */     //   667: aaload
/*     */     //   668: invokevirtual set : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)V
/*     */     //   671: goto -> 3815
/*     */     //   674: aload_0
/*     */     //   675: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   678: iload_3
/*     */     //   679: bipush #23
/*     */     //   681: iushr
/*     */     //   682: aaload
/*     */     //   683: aload_1
/*     */     //   684: iload #4
/*     */     //   686: aaload
/*     */     //   687: invokevirtual setValue : (Lorg/luaj/vm2/LuaValue;)V
/*     */     //   690: goto -> 3815
/*     */     //   693: aload_1
/*     */     //   694: iload #4
/*     */     //   696: aaload
/*     */     //   697: iload_3
/*     */     //   698: bipush #23
/*     */     //   700: iushr
/*     */     //   701: dup
/*     */     //   702: istore #5
/*     */     //   704: sipush #255
/*     */     //   707: if_icmple -> 722
/*     */     //   710: aload #12
/*     */     //   712: iload #5
/*     */     //   714: sipush #255
/*     */     //   717: iand
/*     */     //   718: aaload
/*     */     //   719: goto -> 726
/*     */     //   722: aload_1
/*     */     //   723: iload #5
/*     */     //   725: aaload
/*     */     //   726: iload_3
/*     */     //   727: bipush #14
/*     */     //   729: ishr
/*     */     //   730: sipush #511
/*     */     //   733: iand
/*     */     //   734: dup
/*     */     //   735: istore #6
/*     */     //   737: sipush #255
/*     */     //   740: if_icmple -> 755
/*     */     //   743: aload #12
/*     */     //   745: iload #6
/*     */     //   747: sipush #255
/*     */     //   750: iand
/*     */     //   751: aaload
/*     */     //   752: goto -> 759
/*     */     //   755: aload_1
/*     */     //   756: iload #6
/*     */     //   758: aaload
/*     */     //   759: invokevirtual set : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)V
/*     */     //   762: goto -> 3815
/*     */     //   765: aload_1
/*     */     //   766: iload #4
/*     */     //   768: new org/luaj/vm2/LuaTable
/*     */     //   771: dup
/*     */     //   772: iload_3
/*     */     //   773: bipush #23
/*     */     //   775: iushr
/*     */     //   776: iload_3
/*     */     //   777: bipush #14
/*     */     //   779: ishr
/*     */     //   780: sipush #511
/*     */     //   783: iand
/*     */     //   784: invokespecial <init> : (II)V
/*     */     //   787: aastore
/*     */     //   788: goto -> 3815
/*     */     //   791: aload_1
/*     */     //   792: iload #4
/*     */     //   794: iconst_1
/*     */     //   795: iadd
/*     */     //   796: aload_1
/*     */     //   797: iload_3
/*     */     //   798: bipush #23
/*     */     //   800: iushr
/*     */     //   801: aaload
/*     */     //   802: dup
/*     */     //   803: astore #9
/*     */     //   805: aastore
/*     */     //   806: aload_1
/*     */     //   807: iload #4
/*     */     //   809: aload #9
/*     */     //   811: iload_3
/*     */     //   812: bipush #14
/*     */     //   814: ishr
/*     */     //   815: sipush #511
/*     */     //   818: iand
/*     */     //   819: dup
/*     */     //   820: istore #6
/*     */     //   822: sipush #255
/*     */     //   825: if_icmple -> 840
/*     */     //   828: aload #12
/*     */     //   830: iload #6
/*     */     //   832: sipush #255
/*     */     //   835: iand
/*     */     //   836: aaload
/*     */     //   837: goto -> 844
/*     */     //   840: aload_1
/*     */     //   841: iload #6
/*     */     //   843: aaload
/*     */     //   844: invokevirtual get : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   847: aastore
/*     */     //   848: goto -> 3815
/*     */     //   851: aload_1
/*     */     //   852: iload #4
/*     */     //   854: iload_3
/*     */     //   855: bipush #23
/*     */     //   857: iushr
/*     */     //   858: dup
/*     */     //   859: istore #5
/*     */     //   861: sipush #255
/*     */     //   864: if_icmple -> 879
/*     */     //   867: aload #12
/*     */     //   869: iload #5
/*     */     //   871: sipush #255
/*     */     //   874: iand
/*     */     //   875: aaload
/*     */     //   876: goto -> 883
/*     */     //   879: aload_1
/*     */     //   880: iload #5
/*     */     //   882: aaload
/*     */     //   883: iload_3
/*     */     //   884: bipush #14
/*     */     //   886: ishr
/*     */     //   887: sipush #511
/*     */     //   890: iand
/*     */     //   891: dup
/*     */     //   892: istore #6
/*     */     //   894: sipush #255
/*     */     //   897: if_icmple -> 912
/*     */     //   900: aload #12
/*     */     //   902: iload #6
/*     */     //   904: sipush #255
/*     */     //   907: iand
/*     */     //   908: aaload
/*     */     //   909: goto -> 916
/*     */     //   912: aload_1
/*     */     //   913: iload #6
/*     */     //   915: aaload
/*     */     //   916: invokevirtual add : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   919: aastore
/*     */     //   920: goto -> 3815
/*     */     //   923: aload_1
/*     */     //   924: iload #4
/*     */     //   926: iload_3
/*     */     //   927: bipush #23
/*     */     //   929: iushr
/*     */     //   930: dup
/*     */     //   931: istore #5
/*     */     //   933: sipush #255
/*     */     //   936: if_icmple -> 951
/*     */     //   939: aload #12
/*     */     //   941: iload #5
/*     */     //   943: sipush #255
/*     */     //   946: iand
/*     */     //   947: aaload
/*     */     //   948: goto -> 955
/*     */     //   951: aload_1
/*     */     //   952: iload #5
/*     */     //   954: aaload
/*     */     //   955: iload_3
/*     */     //   956: bipush #14
/*     */     //   958: ishr
/*     */     //   959: sipush #511
/*     */     //   962: iand
/*     */     //   963: dup
/*     */     //   964: istore #6
/*     */     //   966: sipush #255
/*     */     //   969: if_icmple -> 984
/*     */     //   972: aload #12
/*     */     //   974: iload #6
/*     */     //   976: sipush #255
/*     */     //   979: iand
/*     */     //   980: aaload
/*     */     //   981: goto -> 988
/*     */     //   984: aload_1
/*     */     //   985: iload #6
/*     */     //   987: aaload
/*     */     //   988: invokevirtual sub : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   991: aastore
/*     */     //   992: goto -> 3815
/*     */     //   995: aload_1
/*     */     //   996: iload #4
/*     */     //   998: iload_3
/*     */     //   999: bipush #23
/*     */     //   1001: iushr
/*     */     //   1002: dup
/*     */     //   1003: istore #5
/*     */     //   1005: sipush #255
/*     */     //   1008: if_icmple -> 1023
/*     */     //   1011: aload #12
/*     */     //   1013: iload #5
/*     */     //   1015: sipush #255
/*     */     //   1018: iand
/*     */     //   1019: aaload
/*     */     //   1020: goto -> 1027
/*     */     //   1023: aload_1
/*     */     //   1024: iload #5
/*     */     //   1026: aaload
/*     */     //   1027: iload_3
/*     */     //   1028: bipush #14
/*     */     //   1030: ishr
/*     */     //   1031: sipush #511
/*     */     //   1034: iand
/*     */     //   1035: dup
/*     */     //   1036: istore #6
/*     */     //   1038: sipush #255
/*     */     //   1041: if_icmple -> 1056
/*     */     //   1044: aload #12
/*     */     //   1046: iload #6
/*     */     //   1048: sipush #255
/*     */     //   1051: iand
/*     */     //   1052: aaload
/*     */     //   1053: goto -> 1060
/*     */     //   1056: aload_1
/*     */     //   1057: iload #6
/*     */     //   1059: aaload
/*     */     //   1060: invokevirtual mul : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1063: aastore
/*     */     //   1064: goto -> 3815
/*     */     //   1067: aload_1
/*     */     //   1068: iload #4
/*     */     //   1070: iload_3
/*     */     //   1071: bipush #23
/*     */     //   1073: iushr
/*     */     //   1074: dup
/*     */     //   1075: istore #5
/*     */     //   1077: sipush #255
/*     */     //   1080: if_icmple -> 1095
/*     */     //   1083: aload #12
/*     */     //   1085: iload #5
/*     */     //   1087: sipush #255
/*     */     //   1090: iand
/*     */     //   1091: aaload
/*     */     //   1092: goto -> 1099
/*     */     //   1095: aload_1
/*     */     //   1096: iload #5
/*     */     //   1098: aaload
/*     */     //   1099: iload_3
/*     */     //   1100: bipush #14
/*     */     //   1102: ishr
/*     */     //   1103: sipush #511
/*     */     //   1106: iand
/*     */     //   1107: dup
/*     */     //   1108: istore #6
/*     */     //   1110: sipush #255
/*     */     //   1113: if_icmple -> 1128
/*     */     //   1116: aload #12
/*     */     //   1118: iload #6
/*     */     //   1120: sipush #255
/*     */     //   1123: iand
/*     */     //   1124: aaload
/*     */     //   1125: goto -> 1132
/*     */     //   1128: aload_1
/*     */     //   1129: iload #6
/*     */     //   1131: aaload
/*     */     //   1132: invokevirtual div : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1135: aastore
/*     */     //   1136: goto -> 3815
/*     */     //   1139: aload_1
/*     */     //   1140: iload #4
/*     */     //   1142: iload_3
/*     */     //   1143: bipush #23
/*     */     //   1145: iushr
/*     */     //   1146: dup
/*     */     //   1147: istore #5
/*     */     //   1149: sipush #255
/*     */     //   1152: if_icmple -> 1167
/*     */     //   1155: aload #12
/*     */     //   1157: iload #5
/*     */     //   1159: sipush #255
/*     */     //   1162: iand
/*     */     //   1163: aaload
/*     */     //   1164: goto -> 1171
/*     */     //   1167: aload_1
/*     */     //   1168: iload #5
/*     */     //   1170: aaload
/*     */     //   1171: iload_3
/*     */     //   1172: bipush #14
/*     */     //   1174: ishr
/*     */     //   1175: sipush #511
/*     */     //   1178: iand
/*     */     //   1179: dup
/*     */     //   1180: istore #6
/*     */     //   1182: sipush #255
/*     */     //   1185: if_icmple -> 1200
/*     */     //   1188: aload #12
/*     */     //   1190: iload #6
/*     */     //   1192: sipush #255
/*     */     //   1195: iand
/*     */     //   1196: aaload
/*     */     //   1197: goto -> 1204
/*     */     //   1200: aload_1
/*     */     //   1201: iload #6
/*     */     //   1203: aaload
/*     */     //   1204: invokevirtual mod : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1207: aastore
/*     */     //   1208: goto -> 3815
/*     */     //   1211: aload_1
/*     */     //   1212: iload #4
/*     */     //   1214: iload_3
/*     */     //   1215: bipush #23
/*     */     //   1217: iushr
/*     */     //   1218: dup
/*     */     //   1219: istore #5
/*     */     //   1221: sipush #255
/*     */     //   1224: if_icmple -> 1239
/*     */     //   1227: aload #12
/*     */     //   1229: iload #5
/*     */     //   1231: sipush #255
/*     */     //   1234: iand
/*     */     //   1235: aaload
/*     */     //   1236: goto -> 1243
/*     */     //   1239: aload_1
/*     */     //   1240: iload #5
/*     */     //   1242: aaload
/*     */     //   1243: iload_3
/*     */     //   1244: bipush #14
/*     */     //   1246: ishr
/*     */     //   1247: sipush #511
/*     */     //   1250: iand
/*     */     //   1251: dup
/*     */     //   1252: istore #6
/*     */     //   1254: sipush #255
/*     */     //   1257: if_icmple -> 1272
/*     */     //   1260: aload #12
/*     */     //   1262: iload #6
/*     */     //   1264: sipush #255
/*     */     //   1267: iand
/*     */     //   1268: aaload
/*     */     //   1269: goto -> 1276
/*     */     //   1272: aload_1
/*     */     //   1273: iload #6
/*     */     //   1275: aaload
/*     */     //   1276: invokevirtual pow : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1279: aastore
/*     */     //   1280: goto -> 3815
/*     */     //   1283: aload_1
/*     */     //   1284: iload #4
/*     */     //   1286: aload_1
/*     */     //   1287: iload_3
/*     */     //   1288: bipush #23
/*     */     //   1290: iushr
/*     */     //   1291: aaload
/*     */     //   1292: invokevirtual neg : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   1295: aastore
/*     */     //   1296: goto -> 3815
/*     */     //   1299: aload_1
/*     */     //   1300: iload #4
/*     */     //   1302: aload_1
/*     */     //   1303: iload_3
/*     */     //   1304: bipush #23
/*     */     //   1306: iushr
/*     */     //   1307: aaload
/*     */     //   1308: invokevirtual not : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   1311: aastore
/*     */     //   1312: goto -> 3815
/*     */     //   1315: aload_1
/*     */     //   1316: iload #4
/*     */     //   1318: aload_1
/*     */     //   1319: iload_3
/*     */     //   1320: bipush #23
/*     */     //   1322: iushr
/*     */     //   1323: aaload
/*     */     //   1324: invokevirtual len : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   1327: aastore
/*     */     //   1328: goto -> 3815
/*     */     //   1331: iload_3
/*     */     //   1332: bipush #23
/*     */     //   1334: iushr
/*     */     //   1335: istore #5
/*     */     //   1337: iload_3
/*     */     //   1338: bipush #14
/*     */     //   1340: ishr
/*     */     //   1341: sipush #511
/*     */     //   1344: iand
/*     */     //   1345: istore #6
/*     */     //   1347: iload #6
/*     */     //   1349: iload #5
/*     */     //   1351: iconst_1
/*     */     //   1352: iadd
/*     */     //   1353: if_icmple -> 1400
/*     */     //   1356: aload_1
/*     */     //   1357: iload #6
/*     */     //   1359: aaload
/*     */     //   1360: invokevirtual buffer : ()Lorg/luaj/vm2/Buffer;
/*     */     //   1363: astore #14
/*     */     //   1365: iinc #6, -1
/*     */     //   1368: iload #6
/*     */     //   1370: iload #5
/*     */     //   1372: if_icmplt -> 1388
/*     */     //   1375: aload #14
/*     */     //   1377: aload_1
/*     */     //   1378: iload #6
/*     */     //   1380: aaload
/*     */     //   1381: invokevirtual concatTo : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/Buffer;
/*     */     //   1384: pop
/*     */     //   1385: goto -> 1365
/*     */     //   1388: aload_1
/*     */     //   1389: iload #4
/*     */     //   1391: aload #14
/*     */     //   1393: invokevirtual value : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   1396: aastore
/*     */     //   1397: goto -> 3815
/*     */     //   1400: aload_1
/*     */     //   1401: iload #4
/*     */     //   1403: aload_1
/*     */     //   1404: iload #6
/*     */     //   1406: iconst_1
/*     */     //   1407: isub
/*     */     //   1408: aaload
/*     */     //   1409: aload_1
/*     */     //   1410: iload #6
/*     */     //   1412: aaload
/*     */     //   1413: invokevirtual concat : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1416: aastore
/*     */     //   1417: goto -> 3815
/*     */     //   1420: iload #7
/*     */     //   1422: iload_3
/*     */     //   1423: bipush #14
/*     */     //   1425: iushr
/*     */     //   1426: ldc_w 131071
/*     */     //   1429: isub
/*     */     //   1430: iadd
/*     */     //   1431: istore #7
/*     */     //   1433: iload #4
/*     */     //   1435: ifle -> 3815
/*     */     //   1438: iinc #4, -1
/*     */     //   1441: aload #13
/*     */     //   1443: arraylength
/*     */     //   1444: istore #5
/*     */     //   1446: iinc #5, -1
/*     */     //   1449: iload #5
/*     */     //   1451: iflt -> 3815
/*     */     //   1454: aload #13
/*     */     //   1456: iload #5
/*     */     //   1458: aaload
/*     */     //   1459: ifnull -> 1446
/*     */     //   1462: aload #13
/*     */     //   1464: iload #5
/*     */     //   1466: aaload
/*     */     //   1467: getfield index : I
/*     */     //   1470: iload #4
/*     */     //   1472: if_icmplt -> 1446
/*     */     //   1475: aload #13
/*     */     //   1477: iload #5
/*     */     //   1479: aaload
/*     */     //   1480: invokevirtual close : ()V
/*     */     //   1483: aload #13
/*     */     //   1485: iload #5
/*     */     //   1487: aconst_null
/*     */     //   1488: aastore
/*     */     //   1489: goto -> 1446
/*     */     //   1492: iload_3
/*     */     //   1493: bipush #23
/*     */     //   1495: iushr
/*     */     //   1496: dup
/*     */     //   1497: istore #5
/*     */     //   1499: sipush #255
/*     */     //   1502: if_icmple -> 1517
/*     */     //   1505: aload #12
/*     */     //   1507: iload #5
/*     */     //   1509: sipush #255
/*     */     //   1512: iand
/*     */     //   1513: aaload
/*     */     //   1514: goto -> 1521
/*     */     //   1517: aload_1
/*     */     //   1518: iload #5
/*     */     //   1520: aaload
/*     */     //   1521: iload_3
/*     */     //   1522: bipush #14
/*     */     //   1524: ishr
/*     */     //   1525: sipush #511
/*     */     //   1528: iand
/*     */     //   1529: dup
/*     */     //   1530: istore #6
/*     */     //   1532: sipush #255
/*     */     //   1535: if_icmple -> 1550
/*     */     //   1538: aload #12
/*     */     //   1540: iload #6
/*     */     //   1542: sipush #255
/*     */     //   1545: iand
/*     */     //   1546: aaload
/*     */     //   1547: goto -> 1554
/*     */     //   1550: aload_1
/*     */     //   1551: iload #6
/*     */     //   1553: aaload
/*     */     //   1554: invokevirtual eq_b : (Lorg/luaj/vm2/LuaValue;)Z
/*     */     //   1557: iload #4
/*     */     //   1559: ifeq -> 1566
/*     */     //   1562: iconst_1
/*     */     //   1563: goto -> 1567
/*     */     //   1566: iconst_0
/*     */     //   1567: if_icmpeq -> 3815
/*     */     //   1570: iinc #7, 1
/*     */     //   1573: goto -> 3815
/*     */     //   1576: iload_3
/*     */     //   1577: bipush #23
/*     */     //   1579: iushr
/*     */     //   1580: dup
/*     */     //   1581: istore #5
/*     */     //   1583: sipush #255
/*     */     //   1586: if_icmple -> 1601
/*     */     //   1589: aload #12
/*     */     //   1591: iload #5
/*     */     //   1593: sipush #255
/*     */     //   1596: iand
/*     */     //   1597: aaload
/*     */     //   1598: goto -> 1605
/*     */     //   1601: aload_1
/*     */     //   1602: iload #5
/*     */     //   1604: aaload
/*     */     //   1605: iload_3
/*     */     //   1606: bipush #14
/*     */     //   1608: ishr
/*     */     //   1609: sipush #511
/*     */     //   1612: iand
/*     */     //   1613: dup
/*     */     //   1614: istore #6
/*     */     //   1616: sipush #255
/*     */     //   1619: if_icmple -> 1634
/*     */     //   1622: aload #12
/*     */     //   1624: iload #6
/*     */     //   1626: sipush #255
/*     */     //   1629: iand
/*     */     //   1630: aaload
/*     */     //   1631: goto -> 1638
/*     */     //   1634: aload_1
/*     */     //   1635: iload #6
/*     */     //   1637: aaload
/*     */     //   1638: invokevirtual lt_b : (Lorg/luaj/vm2/LuaValue;)Z
/*     */     //   1641: iload #4
/*     */     //   1643: ifeq -> 1650
/*     */     //   1646: iconst_1
/*     */     //   1647: goto -> 1651
/*     */     //   1650: iconst_0
/*     */     //   1651: if_icmpeq -> 3815
/*     */     //   1654: iinc #7, 1
/*     */     //   1657: goto -> 3815
/*     */     //   1660: iload_3
/*     */     //   1661: bipush #23
/*     */     //   1663: iushr
/*     */     //   1664: dup
/*     */     //   1665: istore #5
/*     */     //   1667: sipush #255
/*     */     //   1670: if_icmple -> 1685
/*     */     //   1673: aload #12
/*     */     //   1675: iload #5
/*     */     //   1677: sipush #255
/*     */     //   1680: iand
/*     */     //   1681: aaload
/*     */     //   1682: goto -> 1689
/*     */     //   1685: aload_1
/*     */     //   1686: iload #5
/*     */     //   1688: aaload
/*     */     //   1689: iload_3
/*     */     //   1690: bipush #14
/*     */     //   1692: ishr
/*     */     //   1693: sipush #511
/*     */     //   1696: iand
/*     */     //   1697: dup
/*     */     //   1698: istore #6
/*     */     //   1700: sipush #255
/*     */     //   1703: if_icmple -> 1718
/*     */     //   1706: aload #12
/*     */     //   1708: iload #6
/*     */     //   1710: sipush #255
/*     */     //   1713: iand
/*     */     //   1714: aaload
/*     */     //   1715: goto -> 1722
/*     */     //   1718: aload_1
/*     */     //   1719: iload #6
/*     */     //   1721: aaload
/*     */     //   1722: invokevirtual lteq_b : (Lorg/luaj/vm2/LuaValue;)Z
/*     */     //   1725: iload #4
/*     */     //   1727: ifeq -> 1734
/*     */     //   1730: iconst_1
/*     */     //   1731: goto -> 1735
/*     */     //   1734: iconst_0
/*     */     //   1735: if_icmpeq -> 3815
/*     */     //   1738: iinc #7, 1
/*     */     //   1741: goto -> 3815
/*     */     //   1744: aload_1
/*     */     //   1745: iload #4
/*     */     //   1747: aaload
/*     */     //   1748: invokevirtual toboolean : ()Z
/*     */     //   1751: iload_3
/*     */     //   1752: ldc 8372224
/*     */     //   1754: iand
/*     */     //   1755: ifeq -> 1762
/*     */     //   1758: iconst_1
/*     */     //   1759: goto -> 1763
/*     */     //   1762: iconst_0
/*     */     //   1763: if_icmpeq -> 3815
/*     */     //   1766: iinc #7, 1
/*     */     //   1769: goto -> 3815
/*     */     //   1772: aload_1
/*     */     //   1773: iload_3
/*     */     //   1774: bipush #23
/*     */     //   1776: iushr
/*     */     //   1777: aaload
/*     */     //   1778: dup
/*     */     //   1779: astore #9
/*     */     //   1781: invokevirtual toboolean : ()Z
/*     */     //   1784: iload_3
/*     */     //   1785: ldc 8372224
/*     */     //   1787: iand
/*     */     //   1788: ifeq -> 1795
/*     */     //   1791: iconst_1
/*     */     //   1792: goto -> 1796
/*     */     //   1795: iconst_0
/*     */     //   1796: if_icmpeq -> 1805
/*     */     //   1799: iinc #7, 1
/*     */     //   1802: goto -> 3815
/*     */     //   1805: aload_1
/*     */     //   1806: iload #4
/*     */     //   1808: aload #9
/*     */     //   1810: aastore
/*     */     //   1811: goto -> 3815
/*     */     //   1814: iload_3
/*     */     //   1815: sipush #-16384
/*     */     //   1818: iand
/*     */     //   1819: lookupswitch default -> 2133, 8388608 -> 1908, 8404992 -> 1961, 8421376 -> 2041, 16777216 -> 1933, 16793600 -> 1972, 16809984 -> 2055, 25182208 -> 1989, 25198592 -> 2075, 33570816 -> 2012, 33587200 -> 2101
/*     */     //   1908: aload_1
/*     */     //   1909: iload #4
/*     */     //   1911: aaload
/*     */     //   1912: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   1915: invokevirtual invoke : (Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   1918: astore #10
/*     */     //   1920: iload #4
/*     */     //   1922: aload #10
/*     */     //   1924: invokevirtual narg : ()I
/*     */     //   1927: iadd
/*     */     //   1928: istore #8
/*     */     //   1930: goto -> 3815
/*     */     //   1933: aload_1
/*     */     //   1934: iload #4
/*     */     //   1936: aaload
/*     */     //   1937: aload_1
/*     */     //   1938: iload #4
/*     */     //   1940: iconst_1
/*     */     //   1941: iadd
/*     */     //   1942: aaload
/*     */     //   1943: invokevirtual invoke : (Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   1946: astore #10
/*     */     //   1948: iload #4
/*     */     //   1950: aload #10
/*     */     //   1952: invokevirtual narg : ()I
/*     */     //   1955: iadd
/*     */     //   1956: istore #8
/*     */     //   1958: goto -> 3815
/*     */     //   1961: aload_1
/*     */     //   1962: iload #4
/*     */     //   1964: aaload
/*     */     //   1965: invokevirtual call : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   1968: pop
/*     */     //   1969: goto -> 3815
/*     */     //   1972: aload_1
/*     */     //   1973: iload #4
/*     */     //   1975: aaload
/*     */     //   1976: aload_1
/*     */     //   1977: iload #4
/*     */     //   1979: iconst_1
/*     */     //   1980: iadd
/*     */     //   1981: aaload
/*     */     //   1982: invokevirtual call : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   1985: pop
/*     */     //   1986: goto -> 3815
/*     */     //   1989: aload_1
/*     */     //   1990: iload #4
/*     */     //   1992: aaload
/*     */     //   1993: aload_1
/*     */     //   1994: iload #4
/*     */     //   1996: iconst_1
/*     */     //   1997: iadd
/*     */     //   1998: aaload
/*     */     //   1999: aload_1
/*     */     //   2000: iload #4
/*     */     //   2002: iconst_2
/*     */     //   2003: iadd
/*     */     //   2004: aaload
/*     */     //   2005: invokevirtual call : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   2008: pop
/*     */     //   2009: goto -> 3815
/*     */     //   2012: aload_1
/*     */     //   2013: iload #4
/*     */     //   2015: aaload
/*     */     //   2016: aload_1
/*     */     //   2017: iload #4
/*     */     //   2019: iconst_1
/*     */     //   2020: iadd
/*     */     //   2021: aaload
/*     */     //   2022: aload_1
/*     */     //   2023: iload #4
/*     */     //   2025: iconst_2
/*     */     //   2026: iadd
/*     */     //   2027: aaload
/*     */     //   2028: aload_1
/*     */     //   2029: iload #4
/*     */     //   2031: iconst_3
/*     */     //   2032: iadd
/*     */     //   2033: aaload
/*     */     //   2034: invokevirtual call : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   2037: pop
/*     */     //   2038: goto -> 3815
/*     */     //   2041: aload_1
/*     */     //   2042: iload #4
/*     */     //   2044: aload_1
/*     */     //   2045: iload #4
/*     */     //   2047: aaload
/*     */     //   2048: invokevirtual call : ()Lorg/luaj/vm2/LuaValue;
/*     */     //   2051: aastore
/*     */     //   2052: goto -> 3815
/*     */     //   2055: aload_1
/*     */     //   2056: iload #4
/*     */     //   2058: aload_1
/*     */     //   2059: iload #4
/*     */     //   2061: aaload
/*     */     //   2062: aload_1
/*     */     //   2063: iload #4
/*     */     //   2065: iconst_1
/*     */     //   2066: iadd
/*     */     //   2067: aaload
/*     */     //   2068: invokevirtual call : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   2071: aastore
/*     */     //   2072: goto -> 3815
/*     */     //   2075: aload_1
/*     */     //   2076: iload #4
/*     */     //   2078: aload_1
/*     */     //   2079: iload #4
/*     */     //   2081: aaload
/*     */     //   2082: aload_1
/*     */     //   2083: iload #4
/*     */     //   2085: iconst_1
/*     */     //   2086: iadd
/*     */     //   2087: aaload
/*     */     //   2088: aload_1
/*     */     //   2089: iload #4
/*     */     //   2091: iconst_2
/*     */     //   2092: iadd
/*     */     //   2093: aaload
/*     */     //   2094: invokevirtual call : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   2097: aastore
/*     */     //   2098: goto -> 3815
/*     */     //   2101: aload_1
/*     */     //   2102: iload #4
/*     */     //   2104: aload_1
/*     */     //   2105: iload #4
/*     */     //   2107: aaload
/*     */     //   2108: aload_1
/*     */     //   2109: iload #4
/*     */     //   2111: iconst_1
/*     */     //   2112: iadd
/*     */     //   2113: aaload
/*     */     //   2114: aload_1
/*     */     //   2115: iload #4
/*     */     //   2117: iconst_2
/*     */     //   2118: iadd
/*     */     //   2119: aaload
/*     */     //   2120: aload_1
/*     */     //   2121: iload #4
/*     */     //   2123: iconst_3
/*     */     //   2124: iadd
/*     */     //   2125: aaload
/*     */     //   2126: invokevirtual call : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   2129: aastore
/*     */     //   2130: goto -> 3815
/*     */     //   2133: iload_3
/*     */     //   2134: bipush #23
/*     */     //   2136: iushr
/*     */     //   2137: istore #5
/*     */     //   2139: iload_3
/*     */     //   2140: bipush #14
/*     */     //   2142: ishr
/*     */     //   2143: sipush #511
/*     */     //   2146: iand
/*     */     //   2147: istore #6
/*     */     //   2149: aload_1
/*     */     //   2150: iload #4
/*     */     //   2152: aaload
/*     */     //   2153: iload #5
/*     */     //   2155: ifle -> 2173
/*     */     //   2158: aload_1
/*     */     //   2159: iload #4
/*     */     //   2161: iconst_1
/*     */     //   2162: iadd
/*     */     //   2163: iload #5
/*     */     //   2165: iconst_1
/*     */     //   2166: isub
/*     */     //   2167: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;II)Lorg/luaj/vm2/Varargs;
/*     */     //   2170: goto -> 2196
/*     */     //   2173: aload_1
/*     */     //   2174: iload #4
/*     */     //   2176: iconst_1
/*     */     //   2177: iadd
/*     */     //   2178: iload #8
/*     */     //   2180: aload #10
/*     */     //   2182: invokevirtual narg : ()I
/*     */     //   2185: isub
/*     */     //   2186: iload #4
/*     */     //   2188: iconst_1
/*     */     //   2189: iadd
/*     */     //   2190: isub
/*     */     //   2191: aload #10
/*     */     //   2193: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;IILorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2196: invokevirtual invoke : (Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2199: astore #10
/*     */     //   2201: iload #6
/*     */     //   2203: ifle -> 2226
/*     */     //   2206: aload #10
/*     */     //   2208: aload_1
/*     */     //   2209: iload #4
/*     */     //   2211: iload #6
/*     */     //   2213: iconst_1
/*     */     //   2214: isub
/*     */     //   2215: invokevirtual copyto : ([Lorg/luaj/vm2/LuaValue;II)V
/*     */     //   2218: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   2221: astore #10
/*     */     //   2223: goto -> 3815
/*     */     //   2226: iload #4
/*     */     //   2228: aload #10
/*     */     //   2230: invokevirtual narg : ()I
/*     */     //   2233: iadd
/*     */     //   2234: istore #8
/*     */     //   2236: aload #10
/*     */     //   2238: invokevirtual dealias : ()Lorg/luaj/vm2/Varargs;
/*     */     //   2241: astore #10
/*     */     //   2243: goto -> 3815
/*     */     //   2246: iload_3
/*     */     //   2247: ldc_w -8388608
/*     */     //   2250: iand
/*     */     //   2251: lookupswitch default -> 2657, 8388608 -> 2292, 16777216 -> 2375, 25165824 -> 2461, 33554432 -> 2556
/*     */     //   2292: new org/luaj/vm2/TailcallVarargs
/*     */     //   2295: dup
/*     */     //   2296: aload_1
/*     */     //   2297: iload #4
/*     */     //   2299: aaload
/*     */     //   2300: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   2303: invokespecial <init> : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)V
/*     */     //   2306: astore #14
/*     */     //   2308: aload #13
/*     */     //   2310: ifnull -> 2345
/*     */     //   2313: aload #13
/*     */     //   2315: arraylength
/*     */     //   2316: istore #15
/*     */     //   2318: iinc #15, -1
/*     */     //   2321: iload #15
/*     */     //   2323: iflt -> 2345
/*     */     //   2326: aload #13
/*     */     //   2328: iload #15
/*     */     //   2330: aaload
/*     */     //   2331: ifnull -> 2318
/*     */     //   2334: aload #13
/*     */     //   2336: iload #15
/*     */     //   2338: aaload
/*     */     //   2339: invokevirtual close : ()V
/*     */     //   2342: goto -> 2318
/*     */     //   2345: aload_0
/*     */     //   2346: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2349: ifnull -> 2372
/*     */     //   2352: aload_0
/*     */     //   2353: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2356: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2359: ifnull -> 2372
/*     */     //   2362: aload_0
/*     */     //   2363: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2366: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2369: invokevirtual onReturn : ()V
/*     */     //   2372: aload #14
/*     */     //   2374: areturn
/*     */     //   2375: new org/luaj/vm2/TailcallVarargs
/*     */     //   2378: dup
/*     */     //   2379: aload_1
/*     */     //   2380: iload #4
/*     */     //   2382: aaload
/*     */     //   2383: aload_1
/*     */     //   2384: iload #4
/*     */     //   2386: iconst_1
/*     */     //   2387: iadd
/*     */     //   2388: aaload
/*     */     //   2389: invokespecial <init> : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)V
/*     */     //   2392: astore #14
/*     */     //   2394: aload #13
/*     */     //   2396: ifnull -> 2431
/*     */     //   2399: aload #13
/*     */     //   2401: arraylength
/*     */     //   2402: istore #15
/*     */     //   2404: iinc #15, -1
/*     */     //   2407: iload #15
/*     */     //   2409: iflt -> 2431
/*     */     //   2412: aload #13
/*     */     //   2414: iload #15
/*     */     //   2416: aaload
/*     */     //   2417: ifnull -> 2404
/*     */     //   2420: aload #13
/*     */     //   2422: iload #15
/*     */     //   2424: aaload
/*     */     //   2425: invokevirtual close : ()V
/*     */     //   2428: goto -> 2404
/*     */     //   2431: aload_0
/*     */     //   2432: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2435: ifnull -> 2458
/*     */     //   2438: aload_0
/*     */     //   2439: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2442: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2445: ifnull -> 2458
/*     */     //   2448: aload_0
/*     */     //   2449: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2452: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2455: invokevirtual onReturn : ()V
/*     */     //   2458: aload #14
/*     */     //   2460: areturn
/*     */     //   2461: new org/luaj/vm2/TailcallVarargs
/*     */     //   2464: dup
/*     */     //   2465: aload_1
/*     */     //   2466: iload #4
/*     */     //   2468: aaload
/*     */     //   2469: aload_1
/*     */     //   2470: iload #4
/*     */     //   2472: iconst_1
/*     */     //   2473: iadd
/*     */     //   2474: aaload
/*     */     //   2475: aload_1
/*     */     //   2476: iload #4
/*     */     //   2478: iconst_2
/*     */     //   2479: iadd
/*     */     //   2480: aaload
/*     */     //   2481: invokestatic varargsOf : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2484: invokespecial <init> : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)V
/*     */     //   2487: astore #14
/*     */     //   2489: aload #13
/*     */     //   2491: ifnull -> 2526
/*     */     //   2494: aload #13
/*     */     //   2496: arraylength
/*     */     //   2497: istore #15
/*     */     //   2499: iinc #15, -1
/*     */     //   2502: iload #15
/*     */     //   2504: iflt -> 2526
/*     */     //   2507: aload #13
/*     */     //   2509: iload #15
/*     */     //   2511: aaload
/*     */     //   2512: ifnull -> 2499
/*     */     //   2515: aload #13
/*     */     //   2517: iload #15
/*     */     //   2519: aaload
/*     */     //   2520: invokevirtual close : ()V
/*     */     //   2523: goto -> 2499
/*     */     //   2526: aload_0
/*     */     //   2527: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2530: ifnull -> 2553
/*     */     //   2533: aload_0
/*     */     //   2534: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2537: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2540: ifnull -> 2553
/*     */     //   2543: aload_0
/*     */     //   2544: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2547: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2550: invokevirtual onReturn : ()V
/*     */     //   2553: aload #14
/*     */     //   2555: areturn
/*     */     //   2556: new org/luaj/vm2/TailcallVarargs
/*     */     //   2559: dup
/*     */     //   2560: aload_1
/*     */     //   2561: iload #4
/*     */     //   2563: aaload
/*     */     //   2564: aload_1
/*     */     //   2565: iload #4
/*     */     //   2567: iconst_1
/*     */     //   2568: iadd
/*     */     //   2569: aaload
/*     */     //   2570: aload_1
/*     */     //   2571: iload #4
/*     */     //   2573: iconst_2
/*     */     //   2574: iadd
/*     */     //   2575: aaload
/*     */     //   2576: aload_1
/*     */     //   2577: iload #4
/*     */     //   2579: iconst_3
/*     */     //   2580: iadd
/*     */     //   2581: aaload
/*     */     //   2582: invokestatic varargsOf : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2585: invokespecial <init> : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)V
/*     */     //   2588: astore #14
/*     */     //   2590: aload #13
/*     */     //   2592: ifnull -> 2627
/*     */     //   2595: aload #13
/*     */     //   2597: arraylength
/*     */     //   2598: istore #15
/*     */     //   2600: iinc #15, -1
/*     */     //   2603: iload #15
/*     */     //   2605: iflt -> 2627
/*     */     //   2608: aload #13
/*     */     //   2610: iload #15
/*     */     //   2612: aaload
/*     */     //   2613: ifnull -> 2600
/*     */     //   2616: aload #13
/*     */     //   2618: iload #15
/*     */     //   2620: aaload
/*     */     //   2621: invokevirtual close : ()V
/*     */     //   2624: goto -> 2600
/*     */     //   2627: aload_0
/*     */     //   2628: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2631: ifnull -> 2654
/*     */     //   2634: aload_0
/*     */     //   2635: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2638: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2641: ifnull -> 2654
/*     */     //   2644: aload_0
/*     */     //   2645: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2648: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2651: invokevirtual onReturn : ()V
/*     */     //   2654: aload #14
/*     */     //   2656: areturn
/*     */     //   2657: iload_3
/*     */     //   2658: bipush #23
/*     */     //   2660: iushr
/*     */     //   2661: istore #5
/*     */     //   2663: iload #5
/*     */     //   2665: ifle -> 2683
/*     */     //   2668: aload_1
/*     */     //   2669: iload #4
/*     */     //   2671: iconst_1
/*     */     //   2672: iadd
/*     */     //   2673: iload #5
/*     */     //   2675: iconst_1
/*     */     //   2676: isub
/*     */     //   2677: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;II)Lorg/luaj/vm2/Varargs;
/*     */     //   2680: goto -> 2706
/*     */     //   2683: aload_1
/*     */     //   2684: iload #4
/*     */     //   2686: iconst_1
/*     */     //   2687: iadd
/*     */     //   2688: iload #8
/*     */     //   2690: aload #10
/*     */     //   2692: invokevirtual narg : ()I
/*     */     //   2695: isub
/*     */     //   2696: iload #4
/*     */     //   2698: iconst_1
/*     */     //   2699: iadd
/*     */     //   2700: isub
/*     */     //   2701: aload #10
/*     */     //   2703: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;IILorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2706: astore #10
/*     */     //   2708: new org/luaj/vm2/TailcallVarargs
/*     */     //   2711: dup
/*     */     //   2712: aload_1
/*     */     //   2713: iload #4
/*     */     //   2715: aaload
/*     */     //   2716: aload #10
/*     */     //   2718: invokespecial <init> : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)V
/*     */     //   2721: astore #14
/*     */     //   2723: aload #13
/*     */     //   2725: ifnull -> 2760
/*     */     //   2728: aload #13
/*     */     //   2730: arraylength
/*     */     //   2731: istore #15
/*     */     //   2733: iinc #15, -1
/*     */     //   2736: iload #15
/*     */     //   2738: iflt -> 2760
/*     */     //   2741: aload #13
/*     */     //   2743: iload #15
/*     */     //   2745: aaload
/*     */     //   2746: ifnull -> 2733
/*     */     //   2749: aload #13
/*     */     //   2751: iload #15
/*     */     //   2753: aaload
/*     */     //   2754: invokevirtual close : ()V
/*     */     //   2757: goto -> 2733
/*     */     //   2760: aload_0
/*     */     //   2761: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2764: ifnull -> 2787
/*     */     //   2767: aload_0
/*     */     //   2768: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2771: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2774: ifnull -> 2787
/*     */     //   2777: aload_0
/*     */     //   2778: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2781: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2784: invokevirtual onReturn : ()V
/*     */     //   2787: aload #14
/*     */     //   2789: areturn
/*     */     //   2790: iload_3
/*     */     //   2791: bipush #23
/*     */     //   2793: iushr
/*     */     //   2794: istore #5
/*     */     //   2796: iload #5
/*     */     //   2798: tableswitch default -> 3057, 0 -> 2824, 1 -> 2912, 2 -> 2984
/*     */     //   2824: aload_1
/*     */     //   2825: iload #4
/*     */     //   2827: iload #8
/*     */     //   2829: aload #10
/*     */     //   2831: invokevirtual narg : ()I
/*     */     //   2834: isub
/*     */     //   2835: iload #4
/*     */     //   2837: isub
/*     */     //   2838: aload #10
/*     */     //   2840: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;IILorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   2843: astore #14
/*     */     //   2845: aload #13
/*     */     //   2847: ifnull -> 2882
/*     */     //   2850: aload #13
/*     */     //   2852: arraylength
/*     */     //   2853: istore #15
/*     */     //   2855: iinc #15, -1
/*     */     //   2858: iload #15
/*     */     //   2860: iflt -> 2882
/*     */     //   2863: aload #13
/*     */     //   2865: iload #15
/*     */     //   2867: aaload
/*     */     //   2868: ifnull -> 2855
/*     */     //   2871: aload #13
/*     */     //   2873: iload #15
/*     */     //   2875: aaload
/*     */     //   2876: invokevirtual close : ()V
/*     */     //   2879: goto -> 2855
/*     */     //   2882: aload_0
/*     */     //   2883: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2886: ifnull -> 2909
/*     */     //   2889: aload_0
/*     */     //   2890: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2893: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2896: ifnull -> 2909
/*     */     //   2899: aload_0
/*     */     //   2900: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2903: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2906: invokevirtual onReturn : ()V
/*     */     //   2909: aload #14
/*     */     //   2911: areturn
/*     */     //   2912: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   2915: astore #14
/*     */     //   2917: aload #13
/*     */     //   2919: ifnull -> 2954
/*     */     //   2922: aload #13
/*     */     //   2924: arraylength
/*     */     //   2925: istore #15
/*     */     //   2927: iinc #15, -1
/*     */     //   2930: iload #15
/*     */     //   2932: iflt -> 2954
/*     */     //   2935: aload #13
/*     */     //   2937: iload #15
/*     */     //   2939: aaload
/*     */     //   2940: ifnull -> 2927
/*     */     //   2943: aload #13
/*     */     //   2945: iload #15
/*     */     //   2947: aaload
/*     */     //   2948: invokevirtual close : ()V
/*     */     //   2951: goto -> 2927
/*     */     //   2954: aload_0
/*     */     //   2955: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2958: ifnull -> 2981
/*     */     //   2961: aload_0
/*     */     //   2962: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2965: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2968: ifnull -> 2981
/*     */     //   2971: aload_0
/*     */     //   2972: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   2975: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   2978: invokevirtual onReturn : ()V
/*     */     //   2981: aload #14
/*     */     //   2983: areturn
/*     */     //   2984: aload_1
/*     */     //   2985: iload #4
/*     */     //   2987: aaload
/*     */     //   2988: astore #14
/*     */     //   2990: aload #13
/*     */     //   2992: ifnull -> 3027
/*     */     //   2995: aload #13
/*     */     //   2997: arraylength
/*     */     //   2998: istore #15
/*     */     //   3000: iinc #15, -1
/*     */     //   3003: iload #15
/*     */     //   3005: iflt -> 3027
/*     */     //   3008: aload #13
/*     */     //   3010: iload #15
/*     */     //   3012: aaload
/*     */     //   3013: ifnull -> 3000
/*     */     //   3016: aload #13
/*     */     //   3018: iload #15
/*     */     //   3020: aaload
/*     */     //   3021: invokevirtual close : ()V
/*     */     //   3024: goto -> 3000
/*     */     //   3027: aload_0
/*     */     //   3028: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3031: ifnull -> 3054
/*     */     //   3034: aload_0
/*     */     //   3035: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3038: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3041: ifnull -> 3054
/*     */     //   3044: aload_0
/*     */     //   3045: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3048: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3051: invokevirtual onReturn : ()V
/*     */     //   3054: aload #14
/*     */     //   3056: areturn
/*     */     //   3057: aload_1
/*     */     //   3058: iload #4
/*     */     //   3060: iload #5
/*     */     //   3062: iconst_1
/*     */     //   3063: isub
/*     */     //   3064: invokestatic varargsOf : ([Lorg/luaj/vm2/LuaValue;II)Lorg/luaj/vm2/Varargs;
/*     */     //   3067: astore #14
/*     */     //   3069: aload #13
/*     */     //   3071: ifnull -> 3106
/*     */     //   3074: aload #13
/*     */     //   3076: arraylength
/*     */     //   3077: istore #15
/*     */     //   3079: iinc #15, -1
/*     */     //   3082: iload #15
/*     */     //   3084: iflt -> 3106
/*     */     //   3087: aload #13
/*     */     //   3089: iload #15
/*     */     //   3091: aaload
/*     */     //   3092: ifnull -> 3079
/*     */     //   3095: aload #13
/*     */     //   3097: iload #15
/*     */     //   3099: aaload
/*     */     //   3100: invokevirtual close : ()V
/*     */     //   3103: goto -> 3079
/*     */     //   3106: aload_0
/*     */     //   3107: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3110: ifnull -> 3133
/*     */     //   3113: aload_0
/*     */     //   3114: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3117: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3120: ifnull -> 3133
/*     */     //   3123: aload_0
/*     */     //   3124: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3127: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3130: invokevirtual onReturn : ()V
/*     */     //   3133: aload #14
/*     */     //   3135: areturn
/*     */     //   3136: aload_1
/*     */     //   3137: iload #4
/*     */     //   3139: iconst_1
/*     */     //   3140: iadd
/*     */     //   3141: aaload
/*     */     //   3142: astore #14
/*     */     //   3144: aload_1
/*     */     //   3145: iload #4
/*     */     //   3147: iconst_2
/*     */     //   3148: iadd
/*     */     //   3149: aaload
/*     */     //   3150: astore #15
/*     */     //   3152: aload_1
/*     */     //   3153: iload #4
/*     */     //   3155: aaload
/*     */     //   3156: aload #15
/*     */     //   3158: invokevirtual add : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   3161: astore #16
/*     */     //   3163: aload #15
/*     */     //   3165: iconst_0
/*     */     //   3166: invokevirtual gt_b : (I)Z
/*     */     //   3169: ifeq -> 3185
/*     */     //   3172: aload #16
/*     */     //   3174: aload #14
/*     */     //   3176: invokevirtual lteq_b : (Lorg/luaj/vm2/LuaValue;)Z
/*     */     //   3179: ifeq -> 3222
/*     */     //   3182: goto -> 3195
/*     */     //   3185: aload #16
/*     */     //   3187: aload #14
/*     */     //   3189: invokevirtual gteq_b : (Lorg/luaj/vm2/LuaValue;)Z
/*     */     //   3192: ifeq -> 3222
/*     */     //   3195: aload_1
/*     */     //   3196: iload #4
/*     */     //   3198: aload #16
/*     */     //   3200: aastore
/*     */     //   3201: aload_1
/*     */     //   3202: iload #4
/*     */     //   3204: iconst_3
/*     */     //   3205: iadd
/*     */     //   3206: aload #16
/*     */     //   3208: aastore
/*     */     //   3209: iload #7
/*     */     //   3211: iload_3
/*     */     //   3212: bipush #14
/*     */     //   3214: iushr
/*     */     //   3215: ldc_w 131071
/*     */     //   3218: isub
/*     */     //   3219: iadd
/*     */     //   3220: istore #7
/*     */     //   3222: goto -> 3815
/*     */     //   3225: aload_1
/*     */     //   3226: iload #4
/*     */     //   3228: aaload
/*     */     //   3229: ldc_w ''for' initial value must be a number'
/*     */     //   3232: invokevirtual checknumber : (Ljava/lang/String;)Lorg/luaj/vm2/LuaNumber;
/*     */     //   3235: astore #14
/*     */     //   3237: aload_1
/*     */     //   3238: iload #4
/*     */     //   3240: iconst_1
/*     */     //   3241: iadd
/*     */     //   3242: aaload
/*     */     //   3243: ldc_w ''for' limit must be a number'
/*     */     //   3246: invokevirtual checknumber : (Ljava/lang/String;)Lorg/luaj/vm2/LuaNumber;
/*     */     //   3249: astore #15
/*     */     //   3251: aload_1
/*     */     //   3252: iload #4
/*     */     //   3254: iconst_2
/*     */     //   3255: iadd
/*     */     //   3256: aaload
/*     */     //   3257: ldc_w ''for' step must be a number'
/*     */     //   3260: invokevirtual checknumber : (Ljava/lang/String;)Lorg/luaj/vm2/LuaNumber;
/*     */     //   3263: astore #16
/*     */     //   3265: aload_1
/*     */     //   3266: iload #4
/*     */     //   3268: aload #14
/*     */     //   3270: aload #16
/*     */     //   3272: invokevirtual sub : (Lorg/luaj/vm2/LuaValue;)Lorg/luaj/vm2/LuaValue;
/*     */     //   3275: aastore
/*     */     //   3276: aload_1
/*     */     //   3277: iload #4
/*     */     //   3279: iconst_1
/*     */     //   3280: iadd
/*     */     //   3281: aload #15
/*     */     //   3283: aastore
/*     */     //   3284: aload_1
/*     */     //   3285: iload #4
/*     */     //   3287: iconst_2
/*     */     //   3288: iadd
/*     */     //   3289: aload #16
/*     */     //   3291: aastore
/*     */     //   3292: iload #7
/*     */     //   3294: iload_3
/*     */     //   3295: bipush #14
/*     */     //   3297: iushr
/*     */     //   3298: ldc_w 131071
/*     */     //   3301: isub
/*     */     //   3302: iadd
/*     */     //   3303: istore #7
/*     */     //   3305: goto -> 3815
/*     */     //   3308: aload_1
/*     */     //   3309: iload #4
/*     */     //   3311: aaload
/*     */     //   3312: aload_1
/*     */     //   3313: iload #4
/*     */     //   3315: iconst_1
/*     */     //   3316: iadd
/*     */     //   3317: aaload
/*     */     //   3318: aload_1
/*     */     //   3319: iload #4
/*     */     //   3321: iconst_2
/*     */     //   3322: iadd
/*     */     //   3323: aaload
/*     */     //   3324: invokestatic varargsOf : (Lorg/luaj/vm2/LuaValue;Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   3327: invokevirtual invoke : (Lorg/luaj/vm2/Varargs;)Lorg/luaj/vm2/Varargs;
/*     */     //   3330: astore #10
/*     */     //   3332: iload_3
/*     */     //   3333: bipush #14
/*     */     //   3335: ishr
/*     */     //   3336: sipush #511
/*     */     //   3339: iand
/*     */     //   3340: istore #6
/*     */     //   3342: iinc #6, -1
/*     */     //   3345: iload #6
/*     */     //   3347: iflt -> 3371
/*     */     //   3350: aload_1
/*     */     //   3351: iload #4
/*     */     //   3353: iconst_3
/*     */     //   3354: iadd
/*     */     //   3355: iload #6
/*     */     //   3357: iadd
/*     */     //   3358: aload #10
/*     */     //   3360: iload #6
/*     */     //   3362: iconst_1
/*     */     //   3363: iadd
/*     */     //   3364: invokevirtual arg : (I)Lorg/luaj/vm2/LuaValue;
/*     */     //   3367: aastore
/*     */     //   3368: goto -> 3342
/*     */     //   3371: getstatic org/luaj/vm2/LuaClosure.NONE : Lorg/luaj/vm2/LuaValue;
/*     */     //   3374: astore #10
/*     */     //   3376: goto -> 3815
/*     */     //   3379: aload_1
/*     */     //   3380: iload #4
/*     */     //   3382: iconst_1
/*     */     //   3383: iadd
/*     */     //   3384: aaload
/*     */     //   3385: invokevirtual isnil : ()Z
/*     */     //   3388: ifne -> 3815
/*     */     //   3391: aload_1
/*     */     //   3392: iload #4
/*     */     //   3394: aload_1
/*     */     //   3395: iload #4
/*     */     //   3397: iconst_1
/*     */     //   3398: iadd
/*     */     //   3399: aaload
/*     */     //   3400: aastore
/*     */     //   3401: iload #7
/*     */     //   3403: iload_3
/*     */     //   3404: bipush #14
/*     */     //   3406: iushr
/*     */     //   3407: ldc_w 131071
/*     */     //   3410: isub
/*     */     //   3411: iadd
/*     */     //   3412: istore #7
/*     */     //   3414: goto -> 3815
/*     */     //   3417: iload_3
/*     */     //   3418: bipush #14
/*     */     //   3420: ishr
/*     */     //   3421: sipush #511
/*     */     //   3424: iand
/*     */     //   3425: dup
/*     */     //   3426: istore #6
/*     */     //   3428: ifne -> 3441
/*     */     //   3431: aload #11
/*     */     //   3433: iinc #7, 1
/*     */     //   3436: iload #7
/*     */     //   3438: iaload
/*     */     //   3439: istore #6
/*     */     //   3441: iload #6
/*     */     //   3443: iconst_1
/*     */     //   3444: isub
/*     */     //   3445: bipush #50
/*     */     //   3447: imul
/*     */     //   3448: istore #14
/*     */     //   3450: aload_1
/*     */     //   3451: iload #4
/*     */     //   3453: aaload
/*     */     //   3454: astore #9
/*     */     //   3456: iload_3
/*     */     //   3457: bipush #23
/*     */     //   3459: iushr
/*     */     //   3460: dup
/*     */     //   3461: istore #5
/*     */     //   3463: ifne -> 3554
/*     */     //   3466: iload #8
/*     */     //   3468: iload #4
/*     */     //   3470: isub
/*     */     //   3471: iconst_1
/*     */     //   3472: isub
/*     */     //   3473: istore #5
/*     */     //   3475: iload #5
/*     */     //   3477: aload #10
/*     */     //   3479: invokevirtual narg : ()I
/*     */     //   3482: isub
/*     */     //   3483: istore #15
/*     */     //   3485: iconst_1
/*     */     //   3486: istore #16
/*     */     //   3488: iload #16
/*     */     //   3490: iload #15
/*     */     //   3492: if_icmpgt -> 3518
/*     */     //   3495: aload #9
/*     */     //   3497: iload #14
/*     */     //   3499: iload #16
/*     */     //   3501: iadd
/*     */     //   3502: aload_1
/*     */     //   3503: iload #4
/*     */     //   3505: iload #16
/*     */     //   3507: iadd
/*     */     //   3508: aaload
/*     */     //   3509: invokevirtual set : (ILorg/luaj/vm2/LuaValue;)V
/*     */     //   3512: iinc #16, 1
/*     */     //   3515: goto -> 3488
/*     */     //   3518: iload #16
/*     */     //   3520: iload #5
/*     */     //   3522: if_icmpgt -> 3551
/*     */     //   3525: aload #9
/*     */     //   3527: iload #14
/*     */     //   3529: iload #16
/*     */     //   3531: iadd
/*     */     //   3532: aload #10
/*     */     //   3534: iload #16
/*     */     //   3536: iload #15
/*     */     //   3538: isub
/*     */     //   3539: invokevirtual arg : (I)Lorg/luaj/vm2/LuaValue;
/*     */     //   3542: invokevirtual set : (ILorg/luaj/vm2/LuaValue;)V
/*     */     //   3545: iinc #16, 1
/*     */     //   3548: goto -> 3518
/*     */     //   3551: goto -> 3597
/*     */     //   3554: aload #9
/*     */     //   3556: iload #14
/*     */     //   3558: iload #5
/*     */     //   3560: iadd
/*     */     //   3561: invokevirtual presize : (I)V
/*     */     //   3564: iconst_1
/*     */     //   3565: istore #15
/*     */     //   3567: iload #15
/*     */     //   3569: iload #5
/*     */     //   3571: if_icmpgt -> 3597
/*     */     //   3574: aload #9
/*     */     //   3576: iload #14
/*     */     //   3578: iload #15
/*     */     //   3580: iadd
/*     */     //   3581: aload_1
/*     */     //   3582: iload #4
/*     */     //   3584: iload #15
/*     */     //   3586: iadd
/*     */     //   3587: aaload
/*     */     //   3588: invokevirtual set : (ILorg/luaj/vm2/LuaValue;)V
/*     */     //   3591: iinc #15, 1
/*     */     //   3594: goto -> 3567
/*     */     //   3597: goto -> 3815
/*     */     //   3600: aload_0
/*     */     //   3601: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   3604: getfield p : [Lorg/luaj/vm2/Prototype;
/*     */     //   3607: iload_3
/*     */     //   3608: bipush #14
/*     */     //   3610: iushr
/*     */     //   3611: aaload
/*     */     //   3612: astore #14
/*     */     //   3614: new org/luaj/vm2/LuaClosure
/*     */     //   3617: dup
/*     */     //   3618: aload #14
/*     */     //   3620: aload_0
/*     */     //   3621: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3624: invokespecial <init> : (Lorg/luaj/vm2/Prototype;Lorg/luaj/vm2/LuaValue;)V
/*     */     //   3627: astore #15
/*     */     //   3629: aload #14
/*     */     //   3631: getfield upvalues : [Lorg/luaj/vm2/Upvaldesc;
/*     */     //   3634: astore #16
/*     */     //   3636: iconst_0
/*     */     //   3637: istore #17
/*     */     //   3639: aload #16
/*     */     //   3641: arraylength
/*     */     //   3642: istore #18
/*     */     //   3644: iload #17
/*     */     //   3646: iload #18
/*     */     //   3648: if_icmpge -> 3715
/*     */     //   3651: aload #16
/*     */     //   3653: iload #17
/*     */     //   3655: aaload
/*     */     //   3656: getfield instack : Z
/*     */     //   3659: ifeq -> 3688
/*     */     //   3662: aload #15
/*     */     //   3664: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   3667: iload #17
/*     */     //   3669: aload_0
/*     */     //   3670: aload_1
/*     */     //   3671: aload #16
/*     */     //   3673: iload #17
/*     */     //   3675: aaload
/*     */     //   3676: getfield idx : S
/*     */     //   3679: aload #13
/*     */     //   3681: invokevirtual findupval : ([Lorg/luaj/vm2/LuaValue;S[Lorg/luaj/vm2/UpValue;)Lorg/luaj/vm2/UpValue;
/*     */     //   3684: aastore
/*     */     //   3685: goto -> 3709
/*     */     //   3688: aload #15
/*     */     //   3690: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   3693: iload #17
/*     */     //   3695: aload_0
/*     */     //   3696: getfield upValues : [Lorg/luaj/vm2/UpValue;
/*     */     //   3699: aload #16
/*     */     //   3701: iload #17
/*     */     //   3703: aaload
/*     */     //   3704: getfield idx : S
/*     */     //   3707: aaload
/*     */     //   3708: aastore
/*     */     //   3709: iinc #17, 1
/*     */     //   3712: goto -> 3644
/*     */     //   3715: aload_1
/*     */     //   3716: iload #4
/*     */     //   3718: aload #15
/*     */     //   3720: aastore
/*     */     //   3721: goto -> 3815
/*     */     //   3724: iload_3
/*     */     //   3725: bipush #23
/*     */     //   3727: iushr
/*     */     //   3728: istore #5
/*     */     //   3730: iload #5
/*     */     //   3732: ifne -> 3753
/*     */     //   3735: iload #4
/*     */     //   3737: aload_2
/*     */     //   3738: invokevirtual narg : ()I
/*     */     //   3741: dup
/*     */     //   3742: istore #5
/*     */     //   3744: iadd
/*     */     //   3745: istore #8
/*     */     //   3747: aload_2
/*     */     //   3748: astore #10
/*     */     //   3750: goto -> 3815
/*     */     //   3753: iconst_1
/*     */     //   3754: istore #14
/*     */     //   3756: iload #14
/*     */     //   3758: iload #5
/*     */     //   3760: if_icmpge -> 3784
/*     */     //   3763: aload_1
/*     */     //   3764: iload #4
/*     */     //   3766: iload #14
/*     */     //   3768: iadd
/*     */     //   3769: iconst_1
/*     */     //   3770: isub
/*     */     //   3771: aload_2
/*     */     //   3772: iload #14
/*     */     //   3774: invokevirtual arg : (I)Lorg/luaj/vm2/LuaValue;
/*     */     //   3777: aastore
/*     */     //   3778: iinc #14, 1
/*     */     //   3781: goto -> 3756
/*     */     //   3784: goto -> 3815
/*     */     //   3787: new java/lang/IllegalArgumentException
/*     */     //   3790: dup
/*     */     //   3791: ldc_w 'Uexecutable opcode: OP_EXTRAARG'
/*     */     //   3794: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3797: athrow
/*     */     //   3798: new java/lang/IllegalArgumentException
/*     */     //   3801: dup
/*     */     //   3802: iload_3
/*     */     //   3803: bipush #63
/*     */     //   3805: iand
/*     */     //   3806: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
/*     */     //   3811: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3814: athrow
/*     */     //   3815: iinc #7, 1
/*     */     //   3818: goto -> 81
/*     */     //   3821: astore #14
/*     */     //   3823: aload #14
/*     */     //   3825: getfield traceback : Ljava/lang/String;
/*     */     //   3828: ifnonnull -> 3843
/*     */     //   3831: aload_0
/*     */     //   3832: aload #14
/*     */     //   3834: aload_0
/*     */     //   3835: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   3838: iload #7
/*     */     //   3840: invokevirtual processErrorHooks : (Lorg/luaj/vm2/LuaError;Lorg/luaj/vm2/Prototype;I)V
/*     */     //   3843: aload #14
/*     */     //   3845: athrow
/*     */     //   3846: astore #14
/*     */     //   3848: new org/luaj/vm2/LuaError
/*     */     //   3851: dup
/*     */     //   3852: aload #14
/*     */     //   3854: invokespecial <init> : (Ljava/lang/Throwable;)V
/*     */     //   3857: astore #15
/*     */     //   3859: aload_0
/*     */     //   3860: aload #15
/*     */     //   3862: aload_0
/*     */     //   3863: getfield p : Lorg/luaj/vm2/Prototype;
/*     */     //   3866: iload #7
/*     */     //   3868: invokevirtual processErrorHooks : (Lorg/luaj/vm2/LuaError;Lorg/luaj/vm2/Prototype;I)V
/*     */     //   3871: aload #15
/*     */     //   3873: athrow
/*     */     //   3874: astore #19
/*     */     //   3876: aload #13
/*     */     //   3878: ifnull -> 3913
/*     */     //   3881: aload #13
/*     */     //   3883: arraylength
/*     */     //   3884: istore #20
/*     */     //   3886: iinc #20, -1
/*     */     //   3889: iload #20
/*     */     //   3891: iflt -> 3913
/*     */     //   3894: aload #13
/*     */     //   3896: iload #20
/*     */     //   3898: aaload
/*     */     //   3899: ifnull -> 3886
/*     */     //   3902: aload #13
/*     */     //   3904: iload #20
/*     */     //   3906: aaload
/*     */     //   3907: invokevirtual close : ()V
/*     */     //   3910: goto -> 3886
/*     */     //   3913: aload_0
/*     */     //   3914: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3917: ifnull -> 3940
/*     */     //   3920: aload_0
/*     */     //   3921: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3924: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3927: ifnull -> 3940
/*     */     //   3930: aload_0
/*     */     //   3931: getfield globals : Lorg/luaj/vm2/Globals;
/*     */     //   3934: getfield debuglib : Lorg/luaj/vm2/lib/DebugLib;
/*     */     //   3937: invokevirtual onReturn : ()V
/*     */     //   3940: aload #19
/*     */     //   3942: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #229	-> 0
/*     */     //   #231	-> 6
/*     */     //   #232	-> 11
/*     */     //   #233	-> 20
/*     */     //   #237	-> 29
/*     */     //   #240	-> 51
/*     */     //   #241	-> 68
/*     */     //   #246	-> 81
/*     */     //   #247	-> 98
/*     */     //   #250	-> 114
/*     */     //   #251	-> 120
/*     */     //   #254	-> 130
/*     */     //   #257	-> 308
/*     */     //   #258	-> 318
/*     */     //   #261	-> 321
/*     */     //   #262	-> 332
/*     */     //   #265	-> 335
/*     */     //   #266	-> 338
/*     */     //   #267	-> 344
/*     */     //   #268	-> 353
/*     */     //   #269	-> 359
/*     */     //   #270	-> 363
/*     */     //   #272	-> 399
/*     */     //   #273	-> 410
/*     */     //   #276	-> 413
/*     */     //   #277	-> 433
/*     */     //   #278	-> 440
/*     */     //   #282	-> 446
/*     */     //   #283	-> 460
/*     */     //   #287	-> 473
/*     */     //   #288	-> 489
/*     */     //   #291	-> 492
/*     */     //   #292	-> 544
/*     */     //   #295	-> 547
/*     */     //   #296	-> 593
/*     */     //   #299	-> 596
/*     */     //   #300	-> 635
/*     */     //   #299	-> 668
/*     */     //   #301	-> 671
/*     */     //   #304	-> 674
/*     */     //   #305	-> 690
/*     */     //   #308	-> 693
/*     */     //   #309	-> 726
/*     */     //   #308	-> 759
/*     */     //   #310	-> 762
/*     */     //   #313	-> 765
/*     */     //   #314	-> 788
/*     */     //   #317	-> 791
/*     */     //   #318	-> 806
/*     */     //   #319	-> 848
/*     */     //   #322	-> 851
/*     */     //   #323	-> 883
/*     */     //   #324	-> 920
/*     */     //   #327	-> 923
/*     */     //   #328	-> 955
/*     */     //   #329	-> 992
/*     */     //   #332	-> 995
/*     */     //   #333	-> 1027
/*     */     //   #334	-> 1064
/*     */     //   #337	-> 1067
/*     */     //   #338	-> 1099
/*     */     //   #339	-> 1136
/*     */     //   #342	-> 1139
/*     */     //   #343	-> 1171
/*     */     //   #344	-> 1208
/*     */     //   #347	-> 1211
/*     */     //   #348	-> 1243
/*     */     //   #349	-> 1280
/*     */     //   #352	-> 1283
/*     */     //   #353	-> 1296
/*     */     //   #356	-> 1299
/*     */     //   #357	-> 1312
/*     */     //   #360	-> 1315
/*     */     //   #361	-> 1328
/*     */     //   #364	-> 1331
/*     */     //   #365	-> 1337
/*     */     //   #366	-> 1347
/*     */     //   #367	-> 1356
/*     */     //   #368	-> 1365
/*     */     //   #369	-> 1375
/*     */     //   #370	-> 1388
/*     */     //   #371	-> 1397
/*     */     //   #372	-> 1400
/*     */     //   #375	-> 1417
/*     */     //   #378	-> 1420
/*     */     //   #379	-> 1433
/*     */     //   #380	-> 1438
/*     */     //   #381	-> 1454
/*     */     //   #382	-> 1475
/*     */     //   #383	-> 1483
/*     */     //   #389	-> 1492
/*     */     //   #390	-> 1521
/*     */     //   #391	-> 1570
/*     */     //   #395	-> 1576
/*     */     //   #396	-> 1605
/*     */     //   #397	-> 1654
/*     */     //   #401	-> 1660
/*     */     //   #402	-> 1689
/*     */     //   #403	-> 1738
/*     */     //   #407	-> 1744
/*     */     //   #408	-> 1766
/*     */     //   #413	-> 1772
/*     */     //   #414	-> 1799
/*     */     //   #416	-> 1805
/*     */     //   #417	-> 1811
/*     */     //   #420	-> 1814
/*     */     //   #422	-> 1908
/*     */     //   #423	-> 1920
/*     */     //   #424	-> 1930
/*     */     //   #426	-> 1933
/*     */     //   #427	-> 1948
/*     */     //   #428	-> 1958
/*     */     //   #430	-> 1961
/*     */     //   #431	-> 1969
/*     */     //   #433	-> 1972
/*     */     //   #434	-> 1986
/*     */     //   #436	-> 1989
/*     */     //   #437	-> 2009
/*     */     //   #439	-> 2012
/*     */     //   #440	-> 2038
/*     */     //   #442	-> 2041
/*     */     //   #443	-> 2052
/*     */     //   #445	-> 2055
/*     */     //   #446	-> 2072
/*     */     //   #448	-> 2075
/*     */     //   #449	-> 2098
/*     */     //   #451	-> 2101
/*     */     //   #452	-> 2130
/*     */     //   #454	-> 2133
/*     */     //   #455	-> 2139
/*     */     //   #456	-> 2149
/*     */     //   #457	-> 2173
/*     */     //   #456	-> 2196
/*     */     //   #458	-> 2201
/*     */     //   #459	-> 2206
/*     */     //   #460	-> 2218
/*     */     //   #462	-> 2226
/*     */     //   #463	-> 2236
/*     */     //   #465	-> 2243
/*     */     //   #469	-> 2246
/*     */     //   #471	-> 2292
/*     */     //   #602	-> 2308
/*     */     //   #603	-> 2313
/*     */     //   #604	-> 2326
/*     */     //   #605	-> 2334
/*     */     //   #606	-> 2345
/*     */     //   #607	-> 2362
/*     */     //   #471	-> 2372
/*     */     //   #473	-> 2375
/*     */     //   #602	-> 2394
/*     */     //   #603	-> 2399
/*     */     //   #604	-> 2412
/*     */     //   #605	-> 2420
/*     */     //   #606	-> 2431
/*     */     //   #607	-> 2448
/*     */     //   #473	-> 2458
/*     */     //   #475	-> 2461
/*     */     //   #602	-> 2489
/*     */     //   #603	-> 2494
/*     */     //   #604	-> 2507
/*     */     //   #605	-> 2515
/*     */     //   #606	-> 2526
/*     */     //   #607	-> 2543
/*     */     //   #475	-> 2553
/*     */     //   #477	-> 2556
/*     */     //   #602	-> 2590
/*     */     //   #603	-> 2595
/*     */     //   #604	-> 2608
/*     */     //   #605	-> 2616
/*     */     //   #606	-> 2627
/*     */     //   #607	-> 2644
/*     */     //   #477	-> 2654
/*     */     //   #479	-> 2657
/*     */     //   #480	-> 2663
/*     */     //   #481	-> 2683
/*     */     //   #482	-> 2708
/*     */     //   #602	-> 2723
/*     */     //   #603	-> 2728
/*     */     //   #604	-> 2741
/*     */     //   #605	-> 2749
/*     */     //   #606	-> 2760
/*     */     //   #607	-> 2777
/*     */     //   #482	-> 2787
/*     */     //   #486	-> 2790
/*     */     //   #487	-> 2796
/*     */     //   #489	-> 2824
/*     */     //   #602	-> 2845
/*     */     //   #603	-> 2850
/*     */     //   #604	-> 2863
/*     */     //   #605	-> 2871
/*     */     //   #606	-> 2882
/*     */     //   #607	-> 2899
/*     */     //   #489	-> 2909
/*     */     //   #491	-> 2912
/*     */     //   #602	-> 2917
/*     */     //   #603	-> 2922
/*     */     //   #604	-> 2935
/*     */     //   #605	-> 2943
/*     */     //   #606	-> 2954
/*     */     //   #607	-> 2971
/*     */     //   #491	-> 2981
/*     */     //   #493	-> 2984
/*     */     //   #602	-> 2990
/*     */     //   #603	-> 2995
/*     */     //   #604	-> 3008
/*     */     //   #605	-> 3016
/*     */     //   #606	-> 3027
/*     */     //   #607	-> 3044
/*     */     //   #493	-> 3054
/*     */     //   #495	-> 3057
/*     */     //   #602	-> 3069
/*     */     //   #603	-> 3074
/*     */     //   #604	-> 3087
/*     */     //   #605	-> 3095
/*     */     //   #606	-> 3106
/*     */     //   #607	-> 3123
/*     */     //   #495	-> 3133
/*     */     //   #500	-> 3136
/*     */     //   #501	-> 3144
/*     */     //   #502	-> 3152
/*     */     //   #503	-> 3163
/*     */     //   #504	-> 3195
/*     */     //   #505	-> 3201
/*     */     //   #506	-> 3209
/*     */     //   #509	-> 3222
/*     */     //   #513	-> 3225
/*     */     //   #514	-> 3237
/*     */     //   #515	-> 3251
/*     */     //   #516	-> 3265
/*     */     //   #517	-> 3276
/*     */     //   #518	-> 3284
/*     */     //   #519	-> 3292
/*     */     //   #521	-> 3305
/*     */     //   #524	-> 3308
/*     */     //   #525	-> 3332
/*     */     //   #526	-> 3342
/*     */     //   #527	-> 3350
/*     */     //   #528	-> 3371
/*     */     //   #529	-> 3376
/*     */     //   #532	-> 3379
/*     */     //   #533	-> 3391
/*     */     //   #534	-> 3401
/*     */     //   #540	-> 3417
/*     */     //   #541	-> 3431
/*     */     //   #542	-> 3441
/*     */     //   #543	-> 3450
/*     */     //   #544	-> 3456
/*     */     //   #545	-> 3466
/*     */     //   #546	-> 3475
/*     */     //   #547	-> 3485
/*     */     //   #548	-> 3488
/*     */     //   #549	-> 3495
/*     */     //   #548	-> 3512
/*     */     //   #550	-> 3518
/*     */     //   #551	-> 3525
/*     */     //   #550	-> 3545
/*     */     //   #552	-> 3551
/*     */     //   #553	-> 3554
/*     */     //   #554	-> 3564
/*     */     //   #555	-> 3574
/*     */     //   #554	-> 3591
/*     */     //   #558	-> 3597
/*     */     //   #562	-> 3600
/*     */     //   #563	-> 3614
/*     */     //   #564	-> 3629
/*     */     //   #565	-> 3636
/*     */     //   #566	-> 3651
/*     */     //   #567	-> 3662
/*     */     //   #569	-> 3688
/*     */     //   #565	-> 3709
/*     */     //   #571	-> 3715
/*     */     //   #573	-> 3721
/*     */     //   #576	-> 3724
/*     */     //   #577	-> 3730
/*     */     //   #578	-> 3735
/*     */     //   #579	-> 3747
/*     */     //   #581	-> 3753
/*     */     //   #582	-> 3763
/*     */     //   #581	-> 3778
/*     */     //   #584	-> 3784
/*     */     //   #587	-> 3787
/*     */     //   #590	-> 3798
/*     */     //   #245	-> 3815
/*     */     //   #593	-> 3821
/*     */     //   #594	-> 3823
/*     */     //   #595	-> 3831
/*     */     //   #596	-> 3843
/*     */     //   #597	-> 3846
/*     */     //   #598	-> 3848
/*     */     //   #599	-> 3859
/*     */     //   #600	-> 3871
/*     */     //   #602	-> 3874
/*     */     //   #603	-> 3881
/*     */     //   #604	-> 3894
/*     */     //   #605	-> 3902
/*     */     //   #606	-> 3913
/*     */     //   #607	-> 3930
/*     */     //   #608	-> 3940
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   359	40	14	op	I
/*     */     //   452	21	5	b	I
/*     */     //   518	29	6	c	I
/*     */     //   567	29	6	c	I
/*     */     //   613	61	5	b	I
/*     */     //   646	28	6	c	I
/*     */     //   704	61	5	b	I
/*     */     //   737	28	6	c	I
/*     */     //   822	29	6	c	I
/*     */     //   805	46	9	o	Lorg/luaj/vm2/LuaValue;
/*     */     //   861	62	5	b	I
/*     */     //   894	29	6	c	I
/*     */     //   933	62	5	b	I
/*     */     //   966	29	6	c	I
/*     */     //   1005	62	5	b	I
/*     */     //   1038	29	6	c	I
/*     */     //   1077	62	5	b	I
/*     */     //   1110	29	6	c	I
/*     */     //   1149	62	5	b	I
/*     */     //   1182	29	6	c	I
/*     */     //   1221	62	5	b	I
/*     */     //   1254	29	6	c	I
/*     */     //   1365	32	14	sb	Lorg/luaj/vm2/Buffer;
/*     */     //   1337	83	5	b	I
/*     */     //   1347	73	6	c	I
/*     */     //   1446	46	5	b	I
/*     */     //   1499	77	5	b	I
/*     */     //   1532	44	6	c	I
/*     */     //   1583	77	5	b	I
/*     */     //   1616	44	6	c	I
/*     */     //   1667	77	5	b	I
/*     */     //   1700	44	6	c	I
/*     */     //   1781	33	9	o	Lorg/luaj/vm2/LuaValue;
/*     */     //   2139	107	5	b	I
/*     */     //   2149	97	6	c	I
/*     */     //   2318	27	15	u	I
/*     */     //   2404	27	15	u	I
/*     */     //   2499	27	15	u	I
/*     */     //   2600	27	15	u	I
/*     */     //   2733	27	15	u	I
/*     */     //   2663	127	5	b	I
/*     */     //   2855	27	15	u	I
/*     */     //   2927	27	15	u	I
/*     */     //   3000	27	15	u	I
/*     */     //   3079	27	15	u	I
/*     */     //   2796	340	5	b	I
/*     */     //   3144	78	14	limit	Lorg/luaj/vm2/LuaValue;
/*     */     //   3152	70	15	step	Lorg/luaj/vm2/LuaValue;
/*     */     //   3163	59	16	idx	Lorg/luaj/vm2/LuaValue;
/*     */     //   3237	68	14	init	Lorg/luaj/vm2/LuaValue;
/*     */     //   3251	54	15	limit	Lorg/luaj/vm2/LuaValue;
/*     */     //   3265	40	16	step	Lorg/luaj/vm2/LuaValue;
/*     */     //   3342	37	6	c	I
/*     */     //   3485	66	15	m	I
/*     */     //   3488	63	16	j	I
/*     */     //   3567	30	15	j	I
/*     */     //   3450	147	14	offset	I
/*     */     //   3463	137	5	b	I
/*     */     //   3428	172	6	c	I
/*     */     //   3456	144	9	o	Lorg/luaj/vm2/LuaValue;
/*     */     //   3639	76	17	j	I
/*     */     //   3644	71	18	nup	I
/*     */     //   3614	107	14	newp	Lorg/luaj/vm2/Prototype;
/*     */     //   3629	92	15	ncl	Lorg/luaj/vm2/LuaClosure;
/*     */     //   3636	85	16	uv	[Lorg/luaj/vm2/Upvaldesc;
/*     */     //   3756	28	14	j	I
/*     */     //   3730	57	5	b	I
/*     */     //   120	3701	3	i	I
/*     */     //   130	3691	4	a	I
/*     */     //   3823	23	14	le	Lorg/luaj/vm2/LuaError;
/*     */     //   3859	15	15	le	Lorg/luaj/vm2/LuaError;
/*     */     //   3848	26	14	e	Ljava/lang/Exception;
/*     */     //   3886	27	20	u	I
/*     */     //   0	3943	0	this	Lorg/luaj/vm2/LuaClosure;
/*     */     //   0	3943	1	stack	[Lorg/luaj/vm2/LuaValue;
/*     */     //   0	3943	2	varargs	Lorg/luaj/vm2/Varargs;
/*     */     //   3	3940	7	pc	I
/*     */     //   6	3937	8	top	I
/*     */     //   11	3932	10	v	Lorg/luaj/vm2/Varargs;
/*     */     //   20	3923	11	code	[I
/*     */     //   29	3914	12	k	[Lorg/luaj/vm2/LuaValue;
/*     */     //   51	3892	13	openups	[Lorg/luaj/vm2/UpValue;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   81	2308	3821	org/luaj/vm2/LuaError
/*     */     //   81	2308	3846	java/lang/Exception
/*     */     //   81	2308	3874	finally
/*     */     //   2375	2394	3821	org/luaj/vm2/LuaError
/*     */     //   2375	2394	3846	java/lang/Exception
/*     */     //   2375	2394	3874	finally
/*     */     //   2461	2489	3821	org/luaj/vm2/LuaError
/*     */     //   2461	2489	3846	java/lang/Exception
/*     */     //   2461	2489	3874	finally
/*     */     //   2556	2590	3821	org/luaj/vm2/LuaError
/*     */     //   2556	2590	3846	java/lang/Exception
/*     */     //   2556	2590	3874	finally
/*     */     //   2657	2723	3821	org/luaj/vm2/LuaError
/*     */     //   2657	2723	3846	java/lang/Exception
/*     */     //   2657	2723	3874	finally
/*     */     //   2790	2845	3821	org/luaj/vm2/LuaError
/*     */     //   2790	2845	3846	java/lang/Exception
/*     */     //   2790	2845	3874	finally
/*     */     //   2912	2917	3821	org/luaj/vm2/LuaError
/*     */     //   2912	2917	3846	java/lang/Exception
/*     */     //   2912	2917	3874	finally
/*     */     //   2984	2990	3821	org/luaj/vm2/LuaError
/*     */     //   2984	2990	3846	java/lang/Exception
/*     */     //   2984	2990	3874	finally
/*     */     //   3057	3069	3821	org/luaj/vm2/LuaError
/*     */     //   3057	3069	3846	java/lang/Exception
/*     */     //   3057	3069	3874	finally
/*     */     //   3136	3821	3821	org/luaj/vm2/LuaError
/*     */     //   3136	3821	3846	java/lang/Exception
/*     */     //   3136	3876	3874	finally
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String errorHook(String msg, int level) {
/* 617 */     if (this.globals == null)
/* 618 */       return msg; 
/* 619 */     LuaThread r = this.globals.running;
/* 620 */     if (r.errorfunc == null)
/* 621 */       return (this.globals.debuglib != null) ? (msg + "\n" + msg) : msg; 
/* 622 */     LuaValue e = r.errorfunc;
/* 623 */     r.errorfunc = null;
/*     */     try {
/* 625 */       return e.call(LuaValue.valueOf(msg)).tojstring();
/* 626 */     } catch (Throwable t) {
/* 627 */       return "error in error handling";
/*     */     } finally {
/* 629 */       r.errorfunc = e;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void processErrorHooks(LuaError le, Prototype p, int pc) {
/* 634 */     String file = "?";
/* 635 */     int line = -1;
/*     */     
/* 637 */     DebugLib.CallFrame frame = null;
/* 638 */     if (this.globals != null && this.globals.debuglib != null) {
/* 639 */       frame = this.globals.debuglib.getCallFrame(le.level);
/* 640 */       if (frame != null) {
/* 641 */         String src = frame.shortsource();
/* 642 */         file = (src != null) ? src : "?";
/* 643 */         line = frame.currentline();
/*     */       } 
/*     */     } 
/* 646 */     if (frame == null) {
/* 647 */       file = (p.source != null) ? p.source.tojstring() : "?";
/* 648 */       line = (p.lineinfo != null && pc >= 0 && pc < p.lineinfo.length) ? p.lineinfo[pc] : -1;
/*     */     } 
/*     */     
/* 651 */     le.fileline = file + ":" + file;
/* 652 */     le.traceback = errorHook(le.getMessage(), le.level);
/*     */   }
/*     */   
/*     */   private UpValue findupval(LuaValue[] stack, short idx, UpValue[] openups) {
/* 656 */     int n = openups.length; int i;
/* 657 */     for (i = 0; i < n; i++) {
/* 658 */       if (openups[i] != null && (openups[i]).index == idx)
/* 659 */         return openups[i]; 
/* 660 */     }  for (i = 0; i < n; i++) {
/* 661 */       if (openups[i] == null)
/* 662 */       { openups[i] = new UpValue(stack, idx); return new UpValue(stack, idx); } 
/* 663 */     }  error("No space for upvalue");
/* 664 */     return null;
/*     */   }
/*     */   
/*     */   protected LuaValue getUpvalue(int i) {
/* 668 */     return this.upValues[i].getValue();
/*     */   }
/*     */   
/*     */   protected void setUpvalue(int i, LuaValue v) {
/* 672 */     this.upValues[i].setValue(v);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 677 */     return "<" + this.p.shortsource() + ":" + this.p.linedefined + ">";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\LuaClosure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */