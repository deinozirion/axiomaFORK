/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class InstructionConst
/*     */ {
/*  40 */   public static final Instruction NOP = new NOP();
/*  41 */   public static final Instruction ACONST_NULL = new ACONST_NULL();
/*  42 */   public static final Instruction ICONST_M1 = new ICONST(-1);
/*  43 */   public static final Instruction ICONST_0 = new ICONST(0);
/*  44 */   public static final Instruction ICONST_1 = new ICONST(1);
/*  45 */   public static final Instruction ICONST_2 = new ICONST(2);
/*  46 */   public static final Instruction ICONST_3 = new ICONST(3);
/*  47 */   public static final Instruction ICONST_4 = new ICONST(4);
/*  48 */   public static final Instruction ICONST_5 = new ICONST(5);
/*  49 */   public static final Instruction LCONST_0 = new LCONST(0L);
/*  50 */   public static final Instruction LCONST_1 = new LCONST(1L);
/*  51 */   public static final Instruction FCONST_0 = new FCONST(0.0F);
/*  52 */   public static final Instruction FCONST_1 = new FCONST(1.0F);
/*  53 */   public static final Instruction FCONST_2 = new FCONST(2.0F);
/*  54 */   public static final Instruction DCONST_0 = new DCONST(0.0D);
/*  55 */   public static final Instruction DCONST_1 = new DCONST(1.0D);
/*  56 */   public static final ArrayInstruction IALOAD = new IALOAD();
/*  57 */   public static final ArrayInstruction LALOAD = new LALOAD();
/*  58 */   public static final ArrayInstruction FALOAD = new FALOAD();
/*  59 */   public static final ArrayInstruction DALOAD = new DALOAD();
/*  60 */   public static final ArrayInstruction AALOAD = new AALOAD();
/*  61 */   public static final ArrayInstruction BALOAD = new BALOAD();
/*  62 */   public static final ArrayInstruction CALOAD = new CALOAD();
/*  63 */   public static final ArrayInstruction SALOAD = new SALOAD();
/*  64 */   public static final ArrayInstruction IASTORE = new IASTORE();
/*  65 */   public static final ArrayInstruction LASTORE = new LASTORE();
/*  66 */   public static final ArrayInstruction FASTORE = new FASTORE();
/*  67 */   public static final ArrayInstruction DASTORE = new DASTORE();
/*  68 */   public static final ArrayInstruction AASTORE = new AASTORE();
/*  69 */   public static final ArrayInstruction BASTORE = new BASTORE();
/*  70 */   public static final ArrayInstruction CASTORE = new CASTORE();
/*  71 */   public static final ArrayInstruction SASTORE = new SASTORE();
/*  72 */   public static final StackInstruction POP = new POP();
/*  73 */   public static final StackInstruction POP2 = new POP2();
/*  74 */   public static final StackInstruction DUP = new DUP();
/*  75 */   public static final StackInstruction DUP_X1 = new DUP_X1();
/*  76 */   public static final StackInstruction DUP_X2 = new DUP_X2();
/*  77 */   public static final StackInstruction DUP2 = new DUP2();
/*  78 */   public static final StackInstruction DUP2_X1 = new DUP2_X1();
/*  79 */   public static final StackInstruction DUP2_X2 = new DUP2_X2();
/*  80 */   public static final StackInstruction SWAP = new SWAP();
/*  81 */   public static final ArithmeticInstruction IADD = new IADD();
/*  82 */   public static final ArithmeticInstruction LADD = new LADD();
/*  83 */   public static final ArithmeticInstruction FADD = new FADD();
/*  84 */   public static final ArithmeticInstruction DADD = new DADD();
/*  85 */   public static final ArithmeticInstruction ISUB = new ISUB();
/*  86 */   public static final ArithmeticInstruction LSUB = new LSUB();
/*  87 */   public static final ArithmeticInstruction FSUB = new FSUB();
/*  88 */   public static final ArithmeticInstruction DSUB = new DSUB();
/*  89 */   public static final ArithmeticInstruction IMUL = new IMUL();
/*  90 */   public static final ArithmeticInstruction LMUL = new LMUL();
/*  91 */   public static final ArithmeticInstruction FMUL = new FMUL();
/*  92 */   public static final ArithmeticInstruction DMUL = new DMUL();
/*  93 */   public static final ArithmeticInstruction IDIV = new IDIV();
/*  94 */   public static final ArithmeticInstruction LDIV = new LDIV();
/*  95 */   public static final ArithmeticInstruction FDIV = new FDIV();
/*  96 */   public static final ArithmeticInstruction DDIV = new DDIV();
/*  97 */   public static final ArithmeticInstruction IREM = new IREM();
/*  98 */   public static final ArithmeticInstruction LREM = new LREM();
/*  99 */   public static final ArithmeticInstruction FREM = new FREM();
/* 100 */   public static final ArithmeticInstruction DREM = new DREM();
/* 101 */   public static final ArithmeticInstruction INEG = new INEG();
/* 102 */   public static final ArithmeticInstruction LNEG = new LNEG();
/* 103 */   public static final ArithmeticInstruction FNEG = new FNEG();
/* 104 */   public static final ArithmeticInstruction DNEG = new DNEG();
/* 105 */   public static final ArithmeticInstruction ISHL = new ISHL();
/* 106 */   public static final ArithmeticInstruction LSHL = new LSHL();
/* 107 */   public static final ArithmeticInstruction ISHR = new ISHR();
/* 108 */   public static final ArithmeticInstruction LSHR = new LSHR();
/* 109 */   public static final ArithmeticInstruction IUSHR = new IUSHR();
/* 110 */   public static final ArithmeticInstruction LUSHR = new LUSHR();
/* 111 */   public static final ArithmeticInstruction IAND = new IAND();
/* 112 */   public static final ArithmeticInstruction LAND = new LAND();
/* 113 */   public static final ArithmeticInstruction IOR = new IOR();
/* 114 */   public static final ArithmeticInstruction LOR = new LOR();
/* 115 */   public static final ArithmeticInstruction IXOR = new IXOR();
/* 116 */   public static final ArithmeticInstruction LXOR = new LXOR();
/* 117 */   public static final ConversionInstruction I2L = new I2L();
/* 118 */   public static final ConversionInstruction I2F = new I2F();
/* 119 */   public static final ConversionInstruction I2D = new I2D();
/* 120 */   public static final ConversionInstruction L2I = new L2I();
/* 121 */   public static final ConversionInstruction L2F = new L2F();
/* 122 */   public static final ConversionInstruction L2D = new L2D();
/* 123 */   public static final ConversionInstruction F2I = new F2I();
/* 124 */   public static final ConversionInstruction F2L = new F2L();
/* 125 */   public static final ConversionInstruction F2D = new F2D();
/* 126 */   public static final ConversionInstruction D2I = new D2I();
/* 127 */   public static final ConversionInstruction D2L = new D2L();
/* 128 */   public static final ConversionInstruction D2F = new D2F();
/* 129 */   public static final ConversionInstruction I2B = new I2B();
/* 130 */   public static final ConversionInstruction I2C = new I2C();
/* 131 */   public static final ConversionInstruction I2S = new I2S();
/* 132 */   public static final Instruction LCMP = new LCMP();
/* 133 */   public static final Instruction FCMPL = new FCMPL();
/* 134 */   public static final Instruction FCMPG = new FCMPG();
/* 135 */   public static final Instruction DCMPL = new DCMPL();
/* 136 */   public static final Instruction DCMPG = new DCMPG();
/* 137 */   public static final ReturnInstruction IRETURN = new IRETURN();
/* 138 */   public static final ReturnInstruction LRETURN = new LRETURN();
/* 139 */   public static final ReturnInstruction FRETURN = new FRETURN();
/* 140 */   public static final ReturnInstruction DRETURN = new DRETURN();
/* 141 */   public static final ReturnInstruction ARETURN = new ARETURN();
/* 142 */   public static final ReturnInstruction RETURN = new RETURN();
/* 143 */   public static final Instruction ARRAYLENGTH = new ARRAYLENGTH();
/* 144 */   public static final Instruction ATHROW = new ATHROW();
/* 145 */   public static final Instruction MONITORENTER = new MONITORENTER();
/* 146 */   public static final Instruction MONITOREXIT = new MONITOREXIT();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 152 */   public static final LocalVariableInstruction THIS = new ALOAD(0);
/* 153 */   public static final LocalVariableInstruction ALOAD_0 = THIS;
/* 154 */   public static final LocalVariableInstruction ALOAD_1 = new ALOAD(1);
/* 155 */   public static final LocalVariableInstruction ALOAD_2 = new ALOAD(2);
/* 156 */   public static final LocalVariableInstruction ILOAD_0 = new ILOAD(0);
/* 157 */   public static final LocalVariableInstruction ILOAD_1 = new ILOAD(1);
/* 158 */   public static final LocalVariableInstruction ILOAD_2 = new ILOAD(2);
/* 159 */   public static final LocalVariableInstruction ASTORE_0 = new ASTORE(0);
/* 160 */   public static final LocalVariableInstruction ASTORE_1 = new ASTORE(1);
/* 161 */   public static final LocalVariableInstruction ASTORE_2 = new ASTORE(2);
/* 162 */   public static final LocalVariableInstruction ISTORE_0 = new ISTORE(0);
/* 163 */   public static final LocalVariableInstruction ISTORE_1 = new ISTORE(1);
/* 164 */   public static final LocalVariableInstruction ISTORE_2 = new ISTORE(2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 169 */   static final Instruction[] INSTRUCTIONS = new Instruction[256];
/*     */   
/*     */   static {
/* 172 */     INSTRUCTIONS[0] = NOP;
/* 173 */     INSTRUCTIONS[1] = ACONST_NULL;
/* 174 */     INSTRUCTIONS[2] = ICONST_M1;
/* 175 */     INSTRUCTIONS[3] = ICONST_0;
/* 176 */     INSTRUCTIONS[4] = ICONST_1;
/* 177 */     INSTRUCTIONS[5] = ICONST_2;
/* 178 */     INSTRUCTIONS[6] = ICONST_3;
/* 179 */     INSTRUCTIONS[7] = ICONST_4;
/* 180 */     INSTRUCTIONS[8] = ICONST_5;
/* 181 */     INSTRUCTIONS[9] = LCONST_0;
/* 182 */     INSTRUCTIONS[10] = LCONST_1;
/* 183 */     INSTRUCTIONS[11] = FCONST_0;
/* 184 */     INSTRUCTIONS[12] = FCONST_1;
/* 185 */     INSTRUCTIONS[13] = FCONST_2;
/* 186 */     INSTRUCTIONS[14] = DCONST_0;
/* 187 */     INSTRUCTIONS[15] = DCONST_1;
/* 188 */     INSTRUCTIONS[46] = IALOAD;
/* 189 */     INSTRUCTIONS[47] = LALOAD;
/* 190 */     INSTRUCTIONS[48] = FALOAD;
/* 191 */     INSTRUCTIONS[49] = DALOAD;
/* 192 */     INSTRUCTIONS[50] = AALOAD;
/* 193 */     INSTRUCTIONS[51] = BALOAD;
/* 194 */     INSTRUCTIONS[52] = CALOAD;
/* 195 */     INSTRUCTIONS[53] = SALOAD;
/* 196 */     INSTRUCTIONS[79] = IASTORE;
/* 197 */     INSTRUCTIONS[80] = LASTORE;
/* 198 */     INSTRUCTIONS[81] = FASTORE;
/* 199 */     INSTRUCTIONS[82] = DASTORE;
/* 200 */     INSTRUCTIONS[83] = AASTORE;
/* 201 */     INSTRUCTIONS[84] = BASTORE;
/* 202 */     INSTRUCTIONS[85] = CASTORE;
/* 203 */     INSTRUCTIONS[86] = SASTORE;
/* 204 */     INSTRUCTIONS[87] = POP;
/* 205 */     INSTRUCTIONS[88] = POP2;
/* 206 */     INSTRUCTIONS[89] = DUP;
/* 207 */     INSTRUCTIONS[90] = DUP_X1;
/* 208 */     INSTRUCTIONS[91] = DUP_X2;
/* 209 */     INSTRUCTIONS[92] = DUP2;
/* 210 */     INSTRUCTIONS[93] = DUP2_X1;
/* 211 */     INSTRUCTIONS[94] = DUP2_X2;
/* 212 */     INSTRUCTIONS[95] = SWAP;
/* 213 */     INSTRUCTIONS[96] = IADD;
/* 214 */     INSTRUCTIONS[97] = LADD;
/* 215 */     INSTRUCTIONS[98] = FADD;
/* 216 */     INSTRUCTIONS[99] = DADD;
/* 217 */     INSTRUCTIONS[100] = ISUB;
/* 218 */     INSTRUCTIONS[101] = LSUB;
/* 219 */     INSTRUCTIONS[102] = FSUB;
/* 220 */     INSTRUCTIONS[103] = DSUB;
/* 221 */     INSTRUCTIONS[104] = IMUL;
/* 222 */     INSTRUCTIONS[105] = LMUL;
/* 223 */     INSTRUCTIONS[106] = FMUL;
/* 224 */     INSTRUCTIONS[107] = DMUL;
/* 225 */     INSTRUCTIONS[108] = IDIV;
/* 226 */     INSTRUCTIONS[109] = LDIV;
/* 227 */     INSTRUCTIONS[110] = FDIV;
/* 228 */     INSTRUCTIONS[111] = DDIV;
/* 229 */     INSTRUCTIONS[112] = IREM;
/* 230 */     INSTRUCTIONS[113] = LREM;
/* 231 */     INSTRUCTIONS[114] = FREM;
/* 232 */     INSTRUCTIONS[115] = DREM;
/* 233 */     INSTRUCTIONS[116] = INEG;
/* 234 */     INSTRUCTIONS[117] = LNEG;
/* 235 */     INSTRUCTIONS[118] = FNEG;
/* 236 */     INSTRUCTIONS[119] = DNEG;
/* 237 */     INSTRUCTIONS[120] = ISHL;
/* 238 */     INSTRUCTIONS[121] = LSHL;
/* 239 */     INSTRUCTIONS[122] = ISHR;
/* 240 */     INSTRUCTIONS[123] = LSHR;
/* 241 */     INSTRUCTIONS[124] = IUSHR;
/* 242 */     INSTRUCTIONS[125] = LUSHR;
/* 243 */     INSTRUCTIONS[126] = IAND;
/* 244 */     INSTRUCTIONS[127] = LAND;
/* 245 */     INSTRUCTIONS[128] = IOR;
/* 246 */     INSTRUCTIONS[129] = LOR;
/* 247 */     INSTRUCTIONS[130] = IXOR;
/* 248 */     INSTRUCTIONS[131] = LXOR;
/* 249 */     INSTRUCTIONS[133] = I2L;
/* 250 */     INSTRUCTIONS[134] = I2F;
/* 251 */     INSTRUCTIONS[135] = I2D;
/* 252 */     INSTRUCTIONS[136] = L2I;
/* 253 */     INSTRUCTIONS[137] = L2F;
/* 254 */     INSTRUCTIONS[138] = L2D;
/* 255 */     INSTRUCTIONS[139] = F2I;
/* 256 */     INSTRUCTIONS[140] = F2L;
/* 257 */     INSTRUCTIONS[141] = F2D;
/* 258 */     INSTRUCTIONS[142] = D2I;
/* 259 */     INSTRUCTIONS[143] = D2L;
/* 260 */     INSTRUCTIONS[144] = D2F;
/* 261 */     INSTRUCTIONS[145] = I2B;
/* 262 */     INSTRUCTIONS[146] = I2C;
/* 263 */     INSTRUCTIONS[147] = I2S;
/* 264 */     INSTRUCTIONS[148] = LCMP;
/* 265 */     INSTRUCTIONS[149] = FCMPL;
/* 266 */     INSTRUCTIONS[150] = FCMPG;
/* 267 */     INSTRUCTIONS[151] = DCMPL;
/* 268 */     INSTRUCTIONS[152] = DCMPG;
/* 269 */     INSTRUCTIONS[172] = IRETURN;
/* 270 */     INSTRUCTIONS[173] = LRETURN;
/* 271 */     INSTRUCTIONS[174] = FRETURN;
/* 272 */     INSTRUCTIONS[175] = DRETURN;
/* 273 */     INSTRUCTIONS[176] = ARETURN;
/* 274 */     INSTRUCTIONS[177] = RETURN;
/* 275 */     INSTRUCTIONS[190] = ARRAYLENGTH;
/* 276 */     INSTRUCTIONS[191] = ATHROW;
/* 277 */     INSTRUCTIONS[194] = MONITORENTER;
/* 278 */     INSTRUCTIONS[195] = MONITOREXIT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Instruction getInstruction(int index) {
/* 288 */     return INSTRUCTIONS[index];
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionConst.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */