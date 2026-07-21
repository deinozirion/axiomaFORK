/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InstructionHandle
/*     */ {
/*  46 */   public static final InstructionHandle[] EMPTY_ARRAY = new InstructionHandle[0];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  51 */   static final InstructionTargeter[] EMPTY_INSTRUCTION_TARGETER_ARRAY = new InstructionTargeter[0];
/*     */   private InstructionHandle next;
/*     */   private InstructionHandle prev;
/*     */   private Instruction instruction;
/*     */   
/*     */   static InstructionHandle getInstructionHandle(Instruction i) {
/*  57 */     return new InstructionHandle(i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*  68 */   protected int i_position = -1;
/*     */   
/*     */   private Set<InstructionTargeter> targeters;
/*     */   
/*     */   private Map<Object, Object> attributes;
/*     */   
/*     */   protected InstructionHandle(Instruction i) {
/*  75 */     setInstruction(i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  84 */     this.instruction.accept(v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAttribute(Object key, Object attr) {
/*  94 */     if (this.attributes == null) {
/*  95 */       this.attributes = new HashMap<>(3);
/*     */     }
/*  97 */     this.attributes.put(key, attr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected void addHandle() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTargeter(InstructionTargeter t) {
/* 114 */     if (this.targeters == null) {
/* 115 */       this.targeters = new HashSet<>();
/*     */     }
/*     */     
/* 118 */     this.targeters.add(t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dispose() {
/* 125 */     this.next = this.prev = null;
/* 126 */     this.instruction.dispose();
/* 127 */     this.instruction = null;
/* 128 */     this.i_position = -1;
/* 129 */     this.attributes = null;
/* 130 */     removeAllTargeters();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getAttribute(Object key) {
/* 139 */     if (this.attributes != null) {
/* 140 */       return this.attributes.get(key);
/*     */     }
/* 142 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<Object> getAttributes() {
/* 149 */     if (this.attributes == null) {
/* 150 */       this.attributes = new HashMap<>(3);
/*     */     }
/* 152 */     return this.attributes.values();
/*     */   }
/*     */   
/*     */   public final Instruction getInstruction() {
/* 156 */     return this.instruction;
/*     */   }
/*     */   
/*     */   public final InstructionHandle getNext() {
/* 160 */     return this.next;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPosition() {
/* 168 */     return this.i_position;
/*     */   }
/*     */   
/*     */   public final InstructionHandle getPrev() {
/* 172 */     return this.prev;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionTargeter[] getTargeters() {
/* 179 */     if (!hasTargeters()) {
/* 180 */       return EMPTY_INSTRUCTION_TARGETER_ARRAY;
/*     */     }
/* 182 */     InstructionTargeter[] t = new InstructionTargeter[this.targeters.size()];
/* 183 */     this.targeters.toArray(t);
/* 184 */     return t;
/*     */   }
/*     */   
/*     */   public boolean hasTargeters() {
/* 188 */     return (this.targeters != null && !this.targeters.isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAllTargeters() {
/* 195 */     if (this.targeters != null) {
/* 196 */       this.targeters.clear();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAttribute(Object key) {
/* 206 */     if (this.attributes != null) {
/* 207 */       this.attributes.remove(key);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTargeter(InstructionTargeter t) {
/* 215 */     if (this.targeters != null) {
/* 216 */       this.targeters.remove(t);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInstruction(Instruction i) {
/* 224 */     if (i == null) {
/* 225 */       throw new ClassGenException("Assigning null to handle");
/*     */     }
/* 227 */     if (getClass() != BranchHandle.class && i instanceof BranchInstruction) {
/* 228 */       throw new ClassGenException("Assigning branch instruction " + i + " to plain handle");
/*     */     }
/* 230 */     if (this.instruction != null) {
/* 231 */       this.instruction.dispose();
/*     */     }
/* 233 */     this.instruction = i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final InstructionHandle setNext(InstructionHandle next) {
/* 241 */     this.next = next;
/* 242 */     return next;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setPosition(int pos) {
/* 249 */     this.i_position = pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final InstructionHandle setPrev(InstructionHandle prev) {
/* 257 */     this.prev = prev;
/* 258 */     return prev;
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
/*     */   public Instruction swapInstruction(Instruction i) {
/* 271 */     Instruction oldInstruction = this.instruction;
/* 272 */     this.instruction = i;
/* 273 */     return oldInstruction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 281 */     return toString(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 288 */     return Utility.format(this.i_position, 4, false, ' ') + ": " + this.instruction.toString(verbose);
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
/*     */   protected int updatePosition(int offset, int maxOffset) {
/* 301 */     this.i_position += offset;
/* 302 */     return 0;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionHandle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */