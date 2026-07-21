/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.util.ByteSequence;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Instruction
/*     */   implements Cloneable
/*     */ {
/*  31 */   static final Instruction[] EMPTY_ARRAY = new Instruction[0];
/*     */   
/*  33 */   private static InstructionComparator cmp = InstructionComparator.DEFAULT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static InstructionComparator getComparator() {
/*  43 */     return cmp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isValidByte(int value) {
/*  54 */     return (value >= -128 && value <= 127);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isValidShort(int value) {
/*  65 */     return (value >= -32768 && value <= 32767);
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
/*     */   public static Instruction readInstruction(ByteSequence bytes) throws IOException {
/*  79 */     boolean wide = false;
/*  80 */     short opcode = (short)bytes.readUnsignedByte();
/*  81 */     Instruction obj = null;
/*  82 */     if (opcode == 196) {
/*  83 */       wide = true;
/*  84 */       opcode = (short)bytes.readUnsignedByte();
/*     */     } 
/*  86 */     Instruction instruction = InstructionConst.getInstruction(opcode);
/*  87 */     if (instruction != null) {
/*  88 */       return instruction;
/*     */     }
/*     */     
/*  91 */     switch (opcode) {
/*     */       case 16:
/*  93 */         obj = new BIPUSH();
/*     */         break;
/*     */       case 17:
/*  96 */         obj = new SIPUSH();
/*     */         break;
/*     */       case 18:
/*  99 */         obj = new LDC();
/*     */         break;
/*     */       case 19:
/* 102 */         obj = new LDC_W();
/*     */         break;
/*     */       case 20:
/* 105 */         obj = new LDC2_W();
/*     */         break;
/*     */       case 21:
/* 108 */         obj = new ILOAD();
/*     */         break;
/*     */       case 22:
/* 111 */         obj = new LLOAD();
/*     */         break;
/*     */       case 23:
/* 114 */         obj = new FLOAD();
/*     */         break;
/*     */       case 24:
/* 117 */         obj = new DLOAD();
/*     */         break;
/*     */       case 25:
/* 120 */         obj = new ALOAD();
/*     */         break;
/*     */       case 26:
/* 123 */         obj = new ILOAD(0);
/*     */         break;
/*     */       case 27:
/* 126 */         obj = new ILOAD(1);
/*     */         break;
/*     */       case 28:
/* 129 */         obj = new ILOAD(2);
/*     */         break;
/*     */       case 29:
/* 132 */         obj = new ILOAD(3);
/*     */         break;
/*     */       case 30:
/* 135 */         obj = new LLOAD(0);
/*     */         break;
/*     */       case 31:
/* 138 */         obj = new LLOAD(1);
/*     */         break;
/*     */       case 32:
/* 141 */         obj = new LLOAD(2);
/*     */         break;
/*     */       case 33:
/* 144 */         obj = new LLOAD(3);
/*     */         break;
/*     */       case 34:
/* 147 */         obj = new FLOAD(0);
/*     */         break;
/*     */       case 35:
/* 150 */         obj = new FLOAD(1);
/*     */         break;
/*     */       case 36:
/* 153 */         obj = new FLOAD(2);
/*     */         break;
/*     */       case 37:
/* 156 */         obj = new FLOAD(3);
/*     */         break;
/*     */       case 38:
/* 159 */         obj = new DLOAD(0);
/*     */         break;
/*     */       case 39:
/* 162 */         obj = new DLOAD(1);
/*     */         break;
/*     */       case 40:
/* 165 */         obj = new DLOAD(2);
/*     */         break;
/*     */       case 41:
/* 168 */         obj = new DLOAD(3);
/*     */         break;
/*     */       case 42:
/* 171 */         obj = new ALOAD(0);
/*     */         break;
/*     */       case 43:
/* 174 */         obj = new ALOAD(1);
/*     */         break;
/*     */       case 44:
/* 177 */         obj = new ALOAD(2);
/*     */         break;
/*     */       case 45:
/* 180 */         obj = new ALOAD(3);
/*     */         break;
/*     */       case 54:
/* 183 */         obj = new ISTORE();
/*     */         break;
/*     */       case 55:
/* 186 */         obj = new LSTORE();
/*     */         break;
/*     */       case 56:
/* 189 */         obj = new FSTORE();
/*     */         break;
/*     */       case 57:
/* 192 */         obj = new DSTORE();
/*     */         break;
/*     */       case 58:
/* 195 */         obj = new ASTORE();
/*     */         break;
/*     */       case 59:
/* 198 */         obj = new ISTORE(0);
/*     */         break;
/*     */       case 60:
/* 201 */         obj = new ISTORE(1);
/*     */         break;
/*     */       case 61:
/* 204 */         obj = new ISTORE(2);
/*     */         break;
/*     */       case 62:
/* 207 */         obj = new ISTORE(3);
/*     */         break;
/*     */       case 63:
/* 210 */         obj = new LSTORE(0);
/*     */         break;
/*     */       case 64:
/* 213 */         obj = new LSTORE(1);
/*     */         break;
/*     */       case 65:
/* 216 */         obj = new LSTORE(2);
/*     */         break;
/*     */       case 66:
/* 219 */         obj = new LSTORE(3);
/*     */         break;
/*     */       case 67:
/* 222 */         obj = new FSTORE(0);
/*     */         break;
/*     */       case 68:
/* 225 */         obj = new FSTORE(1);
/*     */         break;
/*     */       case 69:
/* 228 */         obj = new FSTORE(2);
/*     */         break;
/*     */       case 70:
/* 231 */         obj = new FSTORE(3);
/*     */         break;
/*     */       case 71:
/* 234 */         obj = new DSTORE(0);
/*     */         break;
/*     */       case 72:
/* 237 */         obj = new DSTORE(1);
/*     */         break;
/*     */       case 73:
/* 240 */         obj = new DSTORE(2);
/*     */         break;
/*     */       case 74:
/* 243 */         obj = new DSTORE(3);
/*     */         break;
/*     */       case 75:
/* 246 */         obj = new ASTORE(0);
/*     */         break;
/*     */       case 76:
/* 249 */         obj = new ASTORE(1);
/*     */         break;
/*     */       case 77:
/* 252 */         obj = new ASTORE(2);
/*     */         break;
/*     */       case 78:
/* 255 */         obj = new ASTORE(3);
/*     */         break;
/*     */       case 132:
/* 258 */         obj = new IINC();
/*     */         break;
/*     */       case 153:
/* 261 */         obj = new IFEQ();
/*     */         break;
/*     */       case 154:
/* 264 */         obj = new IFNE();
/*     */         break;
/*     */       case 155:
/* 267 */         obj = new IFLT();
/*     */         break;
/*     */       case 156:
/* 270 */         obj = new IFGE();
/*     */         break;
/*     */       case 157:
/* 273 */         obj = new IFGT();
/*     */         break;
/*     */       case 158:
/* 276 */         obj = new IFLE();
/*     */         break;
/*     */       case 159:
/* 279 */         obj = new IF_ICMPEQ();
/*     */         break;
/*     */       case 160:
/* 282 */         obj = new IF_ICMPNE();
/*     */         break;
/*     */       case 161:
/* 285 */         obj = new IF_ICMPLT();
/*     */         break;
/*     */       case 162:
/* 288 */         obj = new IF_ICMPGE();
/*     */         break;
/*     */       case 163:
/* 291 */         obj = new IF_ICMPGT();
/*     */         break;
/*     */       case 164:
/* 294 */         obj = new IF_ICMPLE();
/*     */         break;
/*     */       case 165:
/* 297 */         obj = new IF_ACMPEQ();
/*     */         break;
/*     */       case 166:
/* 300 */         obj = new IF_ACMPNE();
/*     */         break;
/*     */       case 167:
/* 303 */         obj = new GOTO();
/*     */         break;
/*     */       case 168:
/* 306 */         obj = new JSR();
/*     */         break;
/*     */       case 169:
/* 309 */         obj = new RET();
/*     */         break;
/*     */       case 170:
/* 312 */         obj = new TABLESWITCH();
/*     */         break;
/*     */       case 171:
/* 315 */         obj = new LOOKUPSWITCH();
/*     */         break;
/*     */       case 178:
/* 318 */         obj = new GETSTATIC();
/*     */         break;
/*     */       case 179:
/* 321 */         obj = new PUTSTATIC();
/*     */         break;
/*     */       case 180:
/* 324 */         obj = new GETFIELD();
/*     */         break;
/*     */       case 181:
/* 327 */         obj = new PUTFIELD();
/*     */         break;
/*     */       case 182:
/* 330 */         obj = new INVOKEVIRTUAL();
/*     */         break;
/*     */       case 183:
/* 333 */         obj = new INVOKESPECIAL();
/*     */         break;
/*     */       case 184:
/* 336 */         obj = new INVOKESTATIC();
/*     */         break;
/*     */       case 185:
/* 339 */         obj = new INVOKEINTERFACE();
/*     */         break;
/*     */       case 186:
/* 342 */         obj = new INVOKEDYNAMIC();
/*     */         break;
/*     */       case 187:
/* 345 */         obj = new NEW();
/*     */         break;
/*     */       case 188:
/* 348 */         obj = new NEWARRAY();
/*     */         break;
/*     */       case 189:
/* 351 */         obj = new ANEWARRAY();
/*     */         break;
/*     */       case 192:
/* 354 */         obj = new CHECKCAST();
/*     */         break;
/*     */       case 193:
/* 357 */         obj = new INSTANCEOF();
/*     */         break;
/*     */       case 197:
/* 360 */         obj = new MULTIANEWARRAY();
/*     */         break;
/*     */       case 198:
/* 363 */         obj = new IFNULL();
/*     */         break;
/*     */       case 199:
/* 366 */         obj = new IFNONNULL();
/*     */         break;
/*     */       case 200:
/* 369 */         obj = new GOTO_W();
/*     */         break;
/*     */       case 201:
/* 372 */         obj = new JSR_W();
/*     */         break;
/*     */       case 202:
/* 375 */         obj = new BREAKPOINT();
/*     */         break;
/*     */       case 254:
/* 378 */         obj = new IMPDEP1();
/*     */         break;
/*     */       case 255:
/* 381 */         obj = new IMPDEP2();
/*     */         break;
/*     */       default:
/* 384 */         throw new ClassGenException("Illegal opcode detected: " + opcode);
/*     */     } 
/*     */ 
/*     */     
/* 388 */     if (wide && !(obj instanceof LocalVariableInstruction) && !(obj instanceof RET)) {
/* 389 */       throw new ClassGenException("Illegal opcode after wide: " + opcode);
/*     */     }
/* 391 */     obj.setOpcode(opcode);
/* 392 */     obj.initFromFile(bytes, wide);
/* 393 */     return obj;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void setComparator(InstructionComparator c) {
/* 403 */     cmp = c;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/* 409 */   protected short length = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/* 415 */   protected short opcode = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Instruction() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Instruction(short opcode, short length) {
/* 425 */     this.length = length;
/* 426 */     this.opcode = opcode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void accept(Visitor paramVisitor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int consumeStack(ConstantPoolGen cpg) {
/* 445 */     return Const.getConsumeStack(this.opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Instruction copy() {
/* 456 */     Instruction i = null;
/*     */     
/* 458 */     if (InstructionConst.getInstruction(getOpcode()) != null) {
/* 459 */       i = this;
/*     */     } else {
/*     */       try {
/* 462 */         i = (Instruction)clone();
/* 463 */       } catch (CloneNotSupportedException e) {
/* 464 */         System.err.println(e);
/*     */       } 
/*     */     } 
/* 467 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dispose() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/* 482 */     out.writeByte(this.opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object that) {
/* 492 */     return (that instanceof Instruction && cmp.equals(this, (Instruction)that));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLength() {
/* 499 */     return this.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 506 */     return Const.getOpcodeName(this.opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getOpcode() {
/* 513 */     return this.opcode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 524 */     return this.opcode;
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
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int produceStack(ConstantPoolGen cpg) {
/* 546 */     return Const.getProduceStack(this.opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setLength(int length) {
/* 555 */     this.length = (short)length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setOpcode(short opcode) {
/* 562 */     this.opcode = opcode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 570 */     return toString(true);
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
/*     */   public String toString(boolean verbose) {
/* 582 */     if (verbose) {
/* 583 */       return getName() + "[" + this.opcode + "](" + this.length + ")";
/*     */     }
/* 585 */     return getName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 592 */     return toString(false);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\Instruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */