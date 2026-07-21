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
/*     */ @Deprecated
/*     */ public interface InstructionConstants
/*     */ {
/*     */   public static class Clinit {}
/*     */   
/*  42 */   public static final Instruction NOP = InstructionConst.NOP;
/*  43 */   public static final Instruction ACONST_NULL = InstructionConst.ACONST_NULL;
/*  44 */   public static final Instruction ICONST_M1 = InstructionConst.ICONST_M1;
/*  45 */   public static final Instruction ICONST_0 = InstructionConst.ICONST_0;
/*  46 */   public static final Instruction ICONST_1 = InstructionConst.ICONST_1;
/*  47 */   public static final Instruction ICONST_2 = InstructionConst.ICONST_2;
/*  48 */   public static final Instruction ICONST_3 = InstructionConst.ICONST_3;
/*  49 */   public static final Instruction ICONST_4 = InstructionConst.ICONST_4;
/*  50 */   public static final Instruction ICONST_5 = InstructionConst.ICONST_5;
/*  51 */   public static final Instruction LCONST_0 = InstructionConst.LCONST_0;
/*  52 */   public static final Instruction LCONST_1 = InstructionConst.LCONST_1;
/*  53 */   public static final Instruction FCONST_0 = InstructionConst.FCONST_0;
/*  54 */   public static final Instruction FCONST_1 = InstructionConst.FCONST_1;
/*  55 */   public static final Instruction FCONST_2 = InstructionConst.FCONST_2;
/*  56 */   public static final Instruction DCONST_0 = InstructionConst.FCONST_2;
/*  57 */   public static final Instruction DCONST_1 = InstructionConst.DCONST_1;
/*  58 */   public static final ArrayInstruction IALOAD = InstructionConst.IALOAD;
/*  59 */   public static final ArrayInstruction LALOAD = InstructionConst.LALOAD;
/*  60 */   public static final ArrayInstruction FALOAD = InstructionConst.FALOAD;
/*  61 */   public static final ArrayInstruction DALOAD = InstructionConst.DALOAD;
/*  62 */   public static final ArrayInstruction AALOAD = InstructionConst.AALOAD;
/*  63 */   public static final ArrayInstruction BALOAD = InstructionConst.BALOAD;
/*  64 */   public static final ArrayInstruction CALOAD = InstructionConst.CALOAD;
/*  65 */   public static final ArrayInstruction SALOAD = InstructionConst.SALOAD;
/*  66 */   public static final ArrayInstruction IASTORE = InstructionConst.IASTORE;
/*  67 */   public static final ArrayInstruction LASTORE = InstructionConst.LASTORE;
/*  68 */   public static final ArrayInstruction FASTORE = InstructionConst.FASTORE;
/*  69 */   public static final ArrayInstruction DASTORE = InstructionConst.DASTORE;
/*  70 */   public static final ArrayInstruction AASTORE = InstructionConst.AASTORE;
/*  71 */   public static final ArrayInstruction BASTORE = InstructionConst.BASTORE;
/*  72 */   public static final ArrayInstruction CASTORE = InstructionConst.CASTORE;
/*  73 */   public static final ArrayInstruction SASTORE = InstructionConst.SASTORE;
/*  74 */   public static final StackInstruction POP = InstructionConst.POP;
/*  75 */   public static final StackInstruction POP2 = InstructionConst.POP2;
/*  76 */   public static final StackInstruction DUP = InstructionConst.DUP;
/*  77 */   public static final StackInstruction DUP_X1 = InstructionConst.DUP_X1;
/*  78 */   public static final StackInstruction DUP_X2 = InstructionConst.DUP_X2;
/*  79 */   public static final StackInstruction DUP2 = InstructionConst.DUP2;
/*  80 */   public static final StackInstruction DUP2_X1 = InstructionConst.DUP2_X1;
/*  81 */   public static final StackInstruction DUP2_X2 = InstructionConst.DUP2_X2;
/*  82 */   public static final StackInstruction SWAP = InstructionConst.SWAP;
/*  83 */   public static final ArithmeticInstruction IADD = InstructionConst.IADD;
/*  84 */   public static final ArithmeticInstruction LADD = InstructionConst.LADD;
/*  85 */   public static final ArithmeticInstruction FADD = InstructionConst.FADD;
/*  86 */   public static final ArithmeticInstruction DADD = InstructionConst.DADD;
/*  87 */   public static final ArithmeticInstruction ISUB = InstructionConst.ISUB;
/*  88 */   public static final ArithmeticInstruction LSUB = InstructionConst.LSUB;
/*  89 */   public static final ArithmeticInstruction FSUB = InstructionConst.FSUB;
/*  90 */   public static final ArithmeticInstruction DSUB = InstructionConst.DSUB;
/*  91 */   public static final ArithmeticInstruction IMUL = InstructionConst.IMUL;
/*  92 */   public static final ArithmeticInstruction LMUL = InstructionConst.LMUL;
/*  93 */   public static final ArithmeticInstruction FMUL = InstructionConst.FMUL;
/*  94 */   public static final ArithmeticInstruction DMUL = InstructionConst.DMUL;
/*  95 */   public static final ArithmeticInstruction IDIV = InstructionConst.IDIV;
/*  96 */   public static final ArithmeticInstruction LDIV = InstructionConst.LDIV;
/*  97 */   public static final ArithmeticInstruction FDIV = InstructionConst.FDIV;
/*  98 */   public static final ArithmeticInstruction DDIV = InstructionConst.DDIV;
/*  99 */   public static final ArithmeticInstruction IREM = InstructionConst.IREM;
/* 100 */   public static final ArithmeticInstruction LREM = InstructionConst.LREM;
/* 101 */   public static final ArithmeticInstruction FREM = InstructionConst.FREM;
/* 102 */   public static final ArithmeticInstruction DREM = InstructionConst.DREM;
/* 103 */   public static final ArithmeticInstruction INEG = InstructionConst.INEG;
/* 104 */   public static final ArithmeticInstruction LNEG = InstructionConst.LNEG;
/* 105 */   public static final ArithmeticInstruction FNEG = InstructionConst.FNEG;
/* 106 */   public static final ArithmeticInstruction DNEG = InstructionConst.DNEG;
/* 107 */   public static final ArithmeticInstruction ISHL = InstructionConst.ISHL;
/* 108 */   public static final ArithmeticInstruction LSHL = InstructionConst.LSHL;
/* 109 */   public static final ArithmeticInstruction ISHR = InstructionConst.ISHR;
/* 110 */   public static final ArithmeticInstruction LSHR = InstructionConst.LSHR;
/* 111 */   public static final ArithmeticInstruction IUSHR = InstructionConst.IUSHR;
/* 112 */   public static final ArithmeticInstruction LUSHR = InstructionConst.LUSHR;
/* 113 */   public static final ArithmeticInstruction IAND = InstructionConst.IAND;
/* 114 */   public static final ArithmeticInstruction LAND = InstructionConst.LAND;
/* 115 */   public static final ArithmeticInstruction IOR = InstructionConst.IOR;
/* 116 */   public static final ArithmeticInstruction LOR = InstructionConst.LOR;
/* 117 */   public static final ArithmeticInstruction IXOR = InstructionConst.IXOR;
/* 118 */   public static final ArithmeticInstruction LXOR = InstructionConst.LXOR;
/* 119 */   public static final ConversionInstruction I2L = InstructionConst.I2L;
/* 120 */   public static final ConversionInstruction I2F = InstructionConst.I2F;
/* 121 */   public static final ConversionInstruction I2D = InstructionConst.I2D;
/* 122 */   public static final ConversionInstruction L2I = InstructionConst.L2I;
/* 123 */   public static final ConversionInstruction L2F = InstructionConst.L2F;
/* 124 */   public static final ConversionInstruction L2D = InstructionConst.L2D;
/* 125 */   public static final ConversionInstruction F2I = InstructionConst.F2I;
/* 126 */   public static final ConversionInstruction F2L = InstructionConst.F2L;
/* 127 */   public static final ConversionInstruction F2D = InstructionConst.F2D;
/* 128 */   public static final ConversionInstruction D2I = InstructionConst.D2I;
/* 129 */   public static final ConversionInstruction D2L = InstructionConst.D2L;
/* 130 */   public static final ConversionInstruction D2F = InstructionConst.D2F;
/* 131 */   public static final ConversionInstruction I2B = InstructionConst.I2B;
/* 132 */   public static final ConversionInstruction I2C = InstructionConst.I2C;
/* 133 */   public static final ConversionInstruction I2S = InstructionConst.I2S;
/* 134 */   public static final Instruction LCMP = InstructionConst.LCMP;
/* 135 */   public static final Instruction FCMPL = InstructionConst.FCMPL;
/* 136 */   public static final Instruction FCMPG = InstructionConst.FCMPG;
/* 137 */   public static final Instruction DCMPL = InstructionConst.DCMPL;
/* 138 */   public static final Instruction DCMPG = InstructionConst.DCMPG;
/* 139 */   public static final ReturnInstruction IRETURN = InstructionConst.IRETURN;
/* 140 */   public static final ReturnInstruction LRETURN = InstructionConst.LRETURN;
/* 141 */   public static final ReturnInstruction FRETURN = InstructionConst.FRETURN;
/* 142 */   public static final ReturnInstruction DRETURN = InstructionConst.DRETURN;
/* 143 */   public static final ReturnInstruction ARETURN = InstructionConst.ARETURN;
/* 144 */   public static final ReturnInstruction RETURN = InstructionConst.RETURN;
/* 145 */   public static final Instruction ARRAYLENGTH = InstructionConst.ARRAYLENGTH;
/* 146 */   public static final Instruction ATHROW = InstructionConst.ATHROW;
/* 147 */   public static final Instruction MONITORENTER = InstructionConst.MONITORENTER;
/* 148 */   public static final Instruction MONITOREXIT = InstructionConst.MONITOREXIT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 154 */   public static final LocalVariableInstruction THIS = InstructionConst.THIS;
/* 155 */   public static final LocalVariableInstruction ALOAD_0 = THIS;
/* 156 */   public static final LocalVariableInstruction ALOAD_1 = InstructionConst.ALOAD_1;
/* 157 */   public static final LocalVariableInstruction ALOAD_2 = InstructionConst.ALOAD_2;
/* 158 */   public static final LocalVariableInstruction ILOAD_0 = InstructionConst.ILOAD_0;
/* 159 */   public static final LocalVariableInstruction ILOAD_1 = InstructionConst.ILOAD_1;
/* 160 */   public static final LocalVariableInstruction ILOAD_2 = InstructionConst.ILOAD_2;
/* 161 */   public static final LocalVariableInstruction ASTORE_0 = InstructionConst.ASTORE_0;
/* 162 */   public static final LocalVariableInstruction ASTORE_1 = InstructionConst.ASTORE_1;
/* 163 */   public static final LocalVariableInstruction ASTORE_2 = InstructionConst.ASTORE_2;
/* 164 */   public static final LocalVariableInstruction ISTORE_0 = InstructionConst.ISTORE_0;
/* 165 */   public static final LocalVariableInstruction ISTORE_1 = InstructionConst.ISTORE_1;
/* 166 */   public static final LocalVariableInstruction ISTORE_2 = InstructionConst.ISTORE_2;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 171 */   public static final Instruction[] INSTRUCTIONS = InstructionConst.INSTRUCTIONS;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 176 */   public static final Clinit bla = new Clinit();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionConstants.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */