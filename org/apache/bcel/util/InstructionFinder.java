/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.generic.ClassGenException;
/*     */ import org.apache.bcel.generic.InstructionHandle;
/*     */ import org.apache.bcel.generic.InstructionList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InstructionFinder
/*     */ {
/*     */   private static final int OFFSET = 32767;
/*     */   private static final int NO_OPCODES = 256;
/*  81 */   private static final Map<String, String> map = new HashMap<>();
/*     */   private final InstructionList il;
/*     */   
/*     */   static {
/*  85 */     map.put("arithmeticinstruction", "(irem|lrem|iand|ior|ineg|isub|lneg|fneg|fmul|ldiv|fadd|lxor|frem|idiv|land|ixor|ishr|fsub|lshl|fdiv|iadd|lor|dmul|lsub|ishl|imul|lmul|lushr|dneg|iushr|lshr|ddiv|drem|dadd|ladd|dsub)");
/*     */     
/*  87 */     map.put("invokeinstruction", "(invokevirtual|invokeinterface|invokestatic|invokespecial|invokedynamic)");
/*  88 */     map.put("arrayinstruction", "(baload|aastore|saload|caload|fastore|lastore|iaload|castore|iastore|aaload|bastore|sastore|faload|laload|daload|dastore)");
/*     */     
/*  90 */     map.put("gotoinstruction", "(goto|goto_w)");
/*  91 */     map.put("conversioninstruction", "(d2l|l2d|i2s|d2i|l2i|i2b|l2f|d2f|f2i|i2d|i2l|f2d|i2c|f2l|i2f)");
/*  92 */     map.put("localvariableinstruction", "(fstore|iinc|lload|dstore|dload|iload|aload|astore|istore|fload|lstore)");
/*  93 */     map.put("loadinstruction", "(fload|dload|lload|iload|aload)");
/*  94 */     map.put("fieldinstruction", "(getfield|putstatic|getstatic|putfield)");
/*  95 */     map.put("cpinstruction", "(ldc2_w|invokeinterface|invokedynamic|multianewarray|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|ldc_w|invokestatic|invokevirtual|putfield|ldc|new|anewarray)");
/*     */     
/*  97 */     map.put("stackinstruction", "(dup2|swap|dup2_x2|pop|pop2|dup|dup2_x1|dup_x2|dup_x1)");
/*  98 */     map.put("branchinstruction", "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)");
/*     */     
/* 100 */     map.put("returninstruction", "(lreturn|ireturn|freturn|dreturn|areturn|return)");
/* 101 */     map.put("storeinstruction", "(istore|fstore|dstore|astore|lstore)");
/* 102 */     map.put("select", "(tableswitch|lookupswitch)");
/* 103 */     map.put("ifinstruction", "(ifeq|ifgt|if_icmpne|if_icmpeq|ifge|ifnull|ifne|if_icmple|if_icmpge|if_acmpeq|if_icmplt|if_acmpne|ifnonnull|iflt|if_icmpgt|ifle)");
/*     */     
/* 105 */     map.put("jsrinstruction", "(jsr|jsr_w)");
/* 106 */     map.put("variablelengthinstruction", "(tableswitch|jsr|goto|lookupswitch)");
/* 107 */     map.put("unconditionalbranch", "(goto|jsr|jsr_w|athrow|goto_w)");
/* 108 */     map.put("constantpushinstruction", "(dconst|bipush|sipush|fconst|iconst|lconst)");
/* 109 */     map.put("typedinstruction", "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dastore|ret|f2d|f2i|drem|iinc|i2c|checkcast|frem|lreturn|astore|lushr|daload|dneg|fastore|istore|lshl|ldiv|lstore|areturn|ishr|ldc_w|invokeinterface|invokedynamic|aastore|lxor|ishl|l2d|i2f|return|faload|sipush|iushr|caload|instanceof|invokespecial|putfield|fmul|ireturn|laload|d2f|lneg|ixor|i2l|fdiv|lastore|multianewarray|i2b|getstatic|i2d|putstatic|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|freturn|ldc|aconst_null|castore|lmul|ldc2_w|dadd|iconst|f2l|ddiv|dstore|land|jsr|anewarray|dmul|bipush|dsub|sastore|d2i|i2s|lshr|iadd|l2i|lload|bastore|fstore|fneg|iload|fadd|baload|fconst|ior|ineg|dreturn|l2f|lconst|getfield|invokevirtual|invokestatic|iastore)");
/*     */     
/* 111 */     map.put("popinstruction", "(fstore|dstore|pop|pop2|astore|putstatic|istore|lstore)");
/* 112 */     map.put("allocationinstruction", "(multianewarray|new|anewarray|newarray)");
/* 113 */     map.put("indexedinstruction", "(lload|lstore|fload|ldc2_w|invokeinterface|invokedynamic|multianewarray|astore|dload|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|dstore|istore|iinc|ldc_w|ret|fstore|invokestatic|iload|putfield|invokevirtual|ldc|new|aload|anewarray)");
/*     */     
/* 115 */     map.put("pushinstruction", "(dup|lload|dup2|bipush|fload|ldc2_w|sipush|lconst|fconst|dload|getstatic|ldc_w|aconst_null|dconst|iload|ldc|iconst|aload)");
/* 116 */     map.put("stackproducer", "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dup|f2d|f2i|drem|i2c|checkcast|frem|lushr|daload|dneg|lshl|ldiv|ishr|ldc_w|invokeinterface|invokedynamic|lxor|ishl|l2d|i2f|faload|sipush|iushr|caload|instanceof|invokespecial|fmul|laload|d2f|lneg|ixor|i2l|fdiv|getstatic|i2b|swap|i2d|dup2|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|ldc|arraylength|aconst_null|tableswitch|lmul|ldc2_w|iconst|dadd|f2l|ddiv|land|jsr|anewarray|dmul|bipush|dsub|d2i|newarray|i2s|lshr|iadd|lload|l2i|fneg|iload|fadd|baload|fconst|lookupswitch|ior|ineg|lconst|l2f|getfield|invokevirtual|invokestatic)");
/*     */     
/* 118 */     map.put("stackconsumer", "(imul|lsub|lor|iflt|fcmpg|if_icmpgt|iand|ifeq|if_icmplt|lrem|ifnonnull|idiv|d2l|isub|dcmpg|dastore|if_icmpeq|f2d|f2i|drem|i2c|checkcast|frem|lreturn|astore|lushr|pop2|monitorexit|dneg|fastore|istore|lshl|ldiv|lstore|areturn|if_icmpge|ishr|monitorenter|invokeinterface|invokedynamic|aastore|lxor|ishl|l2d|i2f|return|iushr|instanceof|invokespecial|fmul|ireturn|d2f|lneg|ixor|pop|i2l|ifnull|fdiv|lastore|i2b|if_acmpeq|ifge|swap|i2d|putstatic|fcmpl|ladd|irem|dcmpl|fsub|freturn|ifgt|castore|lmul|dadd|f2l|ddiv|dstore|land|if_icmpne|if_acmpne|dmul|dsub|sastore|ifle|d2i|i2s|lshr|iadd|l2i|bastore|fstore|fneg|fadd|ior|ineg|ifne|dreturn|l2f|if_icmple|getfield|invokevirtual|invokestatic|iastore)");
/*     */     
/* 120 */     map.put("exceptionthrower", "(irem|lrem|laload|putstatic|baload|dastore|areturn|getstatic|ldiv|anewarray|iastore|castore|idiv|saload|lastore|fastore|putfield|lreturn|caload|getfield|return|aastore|freturn|newarray|instanceof|multianewarray|athrow|faload|iaload|aaload|dreturn|monitorenter|checkcast|bastore|arraylength|new|invokevirtual|sastore|ldc_w|ireturn|invokespecial|monitorexit|invokeinterface|invokedynamic|ldc|invokestatic|daload)");
/*     */     
/* 122 */     map.put("loadclass", "(multianewarray|invokeinterface|invokedynamic|instanceof|invokespecial|putfield|checkcast|putstatic|invokevirtual|new|getstatic|invokestatic|getfield|anewarray)");
/*     */     
/* 124 */     map.put("instructiontargeter", "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)");
/*     */ 
/*     */     
/* 127 */     map.put("if_icmp", "(if_icmpne|if_icmpeq|if_icmple|if_icmpge|if_icmplt|if_icmpgt)");
/* 128 */     map.put("if_acmp", "(if_acmpeq|if_acmpne)");
/* 129 */     map.put("if", "(ifeq|ifne|iflt|ifge|ifgt|ifle)");
/*     */     
/* 131 */     map.put("iconst", precompile((short)3, (short)8, (short)2));
/* 132 */     map.put("lconst", new String(new char[] { '(', makeChar((short)9), '|', makeChar((short)10), ')' }));
/* 133 */     map.put("dconst", new String(new char[] { '(', makeChar((short)14), '|', makeChar((short)15), ')' }));
/* 134 */     map.put("fconst", new String(new char[] { '(', makeChar((short)11), '|', makeChar((short)12), '|', makeChar((short)13), ')' }));
/* 135 */     map.put("lload", precompile((short)30, (short)33, (short)22));
/* 136 */     map.put("iload", precompile((short)26, (short)29, (short)21));
/* 137 */     map.put("dload", precompile((short)38, (short)41, (short)24));
/* 138 */     map.put("fload", precompile((short)34, (short)37, (short)23));
/* 139 */     map.put("aload", precompile((short)42, (short)45, (short)25));
/* 140 */     map.put("lstore", precompile((short)63, (short)66, (short)55));
/* 141 */     map.put("istore", precompile((short)59, (short)62, (short)54));
/* 142 */     map.put("dstore", precompile((short)71, (short)74, (short)57));
/* 143 */     map.put("fstore", precompile((short)67, (short)70, (short)56));
/* 144 */     map.put("astore", precompile((short)75, (short)78, (short)58));
/*     */     
/* 146 */     map.forEach((key, value) -> {
/*     */           char ch = value.charAt(1);
/*     */           
/*     */           if (ch < '翿') {
/*     */             map.put(key, compilePattern(value));
/*     */           }
/*     */         });
/* 153 */     StringBuilder buf = new StringBuilder("(");
/* 154 */     for (short i = 0; i < 256; i = (short)(i + 1)) {
/* 155 */       if (Const.getNoOfOperands(i) != -1) {
/* 156 */         buf.append(makeChar(i));
/* 157 */         if (i < 255) {
/* 158 */           buf.append('|');
/*     */         }
/*     */       } 
/*     */     } 
/* 162 */     buf.append(')');
/* 163 */     map.put("instruction", buf.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String ilString;
/*     */ 
/*     */   
/*     */   private InstructionHandle[] handles;
/*     */ 
/*     */   
/*     */   private static String compilePattern(String pattern) {
/* 175 */     String lower = pattern.toLowerCase(Locale.ENGLISH);
/* 176 */     StringBuilder buf = new StringBuilder();
/* 177 */     int size = pattern.length();
/* 178 */     for (int i = 0; i < size; i++) {
/* 179 */       char ch = lower.charAt(i);
/* 180 */       if (Character.isLetterOrDigit(ch)) {
/* 181 */         StringBuilder name = new StringBuilder();
/* 182 */         while ((Character.isLetterOrDigit(ch) || ch == '_') && i < size) {
/* 183 */           name.append(ch);
/* 184 */           if (++i >= size) {
/*     */             break;
/*     */           }
/* 187 */           ch = lower.charAt(i);
/*     */         } 
/* 189 */         i--;
/* 190 */         buf.append(mapName(name.toString()));
/* 191 */       } else if (!Character.isWhitespace(ch)) {
/* 192 */         buf.append(ch);
/*     */       } 
/*     */     } 
/* 195 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static char makeChar(short opcode) {
/* 202 */     return (char)(opcode + 32767);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String mapName(String pattern) {
/* 212 */     String result = map.get(pattern);
/* 213 */     if (result != null) {
/* 214 */       return result;
/*     */     }
/* 216 */     for (short i = 0; i < 256; i = (short)(i + 1)) {
/* 217 */       if (pattern.equals(Const.getOpcodeName(i))) {
/* 218 */         return String.valueOf(makeChar(i));
/*     */       }
/*     */     } 
/* 221 */     throw new IllegalArgumentException("Instruction unknown: " + pattern);
/*     */   }
/*     */   
/*     */   private static String precompile(short from, short to, short extra) {
/* 225 */     StringBuilder buf = new StringBuilder("("); short i;
/* 226 */     for (i = from; i <= to; i = (short)(i + 1)) {
/* 227 */       buf.append(makeChar(i));
/* 228 */       buf.append('|');
/*     */     } 
/* 230 */     buf.append(makeChar(extra));
/* 231 */     buf.append(")");
/* 232 */     return buf.toString();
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
/*     */   public InstructionFinder(InstructionList il) {
/* 246 */     this.il = il;
/* 247 */     reread();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final InstructionList getInstructionList() {
/* 254 */     return this.il;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private InstructionHandle[] getMatch(int matchedFrom, int matchLength) {
/* 261 */     return Arrays.<InstructionHandle>copyOfRange(this.handles, matchedFrom, matchedFrom + matchLength);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void reread() {
/* 268 */     int size = this.il.getLength();
/* 269 */     char[] buf = new char[size];
/* 270 */     this.handles = this.il.getInstructionHandles();
/*     */     
/* 272 */     for (int i = 0; i < size; i++) {
/* 273 */       buf[i] = makeChar(this.handles[i].getInstruction().getOpcode());
/*     */     }
/* 275 */     this.ilString = new String(buf);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Iterator<InstructionHandle[]> search(String pattern) {
/* 285 */     return search(pattern, this.il.getStart(), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Iterator<InstructionHandle[]> search(String pattern, CodeConstraint constraint) {
/* 296 */     return search(pattern, this.il.getStart(), constraint);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Iterator<InstructionHandle[]> search(String pattern, InstructionHandle from) {
/* 307 */     return search(pattern, from, null);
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
/*     */   public final Iterator<InstructionHandle[]> search(String pattern, InstructionHandle from, CodeConstraint constraint) {
/* 337 */     String search = compilePattern(pattern);
/* 338 */     int start = -1;
/* 339 */     for (int i = 0; i < this.handles.length; i++) {
/* 340 */       if (this.handles[i] == from) {
/* 341 */         start = i;
/*     */         break;
/*     */       } 
/*     */     } 
/* 345 */     if (start == -1) {
/* 346 */       throw new ClassGenException("Instruction handle " + from + " not found in instruction list.");
/*     */     }
/* 348 */     Pattern regex = Pattern.compile(search);
/* 349 */     List<InstructionHandle[]> matches = (List)new ArrayList<>();
/* 350 */     Matcher matcher = regex.matcher(this.ilString);
/* 351 */     while (start < this.ilString.length() && matcher.find(start)) {
/* 352 */       int startExpr = matcher.start();
/* 353 */       int endExpr = matcher.end();
/* 354 */       int lenExpr = endExpr - startExpr;
/* 355 */       InstructionHandle[] match = getMatch(startExpr, lenExpr);
/* 356 */       if (constraint == null || constraint.checkCode(match)) {
/* 357 */         matches.add(match);
/*     */       }
/* 359 */       start = endExpr;
/*     */     } 
/* 361 */     return (Iterator)matches.iterator();
/*     */   }
/*     */   
/*     */   public static interface CodeConstraint {
/*     */     boolean checkCode(InstructionHandle[] param1ArrayOfInstructionHandle);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\InstructionFinder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */