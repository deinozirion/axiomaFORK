/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StackMapEntry
/*     */   implements Node, Cloneable
/*     */ {
/*  39 */   private static final StackMapType[] EMPTY_STACK_MAP_TYPE_ARRAY = new StackMapType[0];
/*     */ 
/*     */   
/*     */   private int frameType;
/*     */   
/*     */   private int byteCodeOffset;
/*     */   
/*     */   private StackMapType[] typesOfLocals;
/*     */   
/*     */   private StackMapType[] typesOfStackItems;
/*     */   
/*     */   private ConstantPool constantPool;
/*     */ 
/*     */   
/*     */   StackMapEntry(DataInput input, ConstantPool constantPool) throws IOException {
/*  54 */     this(input.readByte() & 0xFF, -1, null, null, constantPool);
/*     */     
/*  56 */     if (this.frameType >= 0 && this.frameType <= 63) {
/*  57 */       this.byteCodeOffset = this.frameType - 0;
/*  58 */     } else if (this.frameType >= 64 && this.frameType <= 127) {
/*  59 */       this.byteCodeOffset = this.frameType - 64;
/*  60 */       this.typesOfStackItems = new StackMapType[1];
/*  61 */       this.typesOfStackItems[0] = new StackMapType(input, constantPool);
/*  62 */     } else if (this.frameType == 247) {
/*  63 */       this.byteCodeOffset = input.readShort();
/*  64 */       this.typesOfStackItems = new StackMapType[1];
/*  65 */       this.typesOfStackItems[0] = new StackMapType(input, constantPool);
/*  66 */     } else if (this.frameType >= 248 && this.frameType <= 250) {
/*  67 */       this.byteCodeOffset = input.readShort();
/*  68 */     } else if (this.frameType == 251) {
/*  69 */       this.byteCodeOffset = input.readShort();
/*  70 */     } else if (this.frameType >= 252 && this.frameType <= 254) {
/*  71 */       this.byteCodeOffset = input.readShort();
/*  72 */       int numberOfLocals = this.frameType - 251;
/*  73 */       this.typesOfLocals = new StackMapType[numberOfLocals];
/*  74 */       for (int i = 0; i < numberOfLocals; i++) {
/*  75 */         this.typesOfLocals[i] = new StackMapType(input, constantPool);
/*     */       }
/*  77 */     } else if (this.frameType == 255) {
/*  78 */       this.byteCodeOffset = input.readShort();
/*  79 */       int numberOfLocals = input.readShort();
/*  80 */       this.typesOfLocals = new StackMapType[numberOfLocals];
/*  81 */       for (int i = 0; i < numberOfLocals; i++) {
/*  82 */         this.typesOfLocals[i] = new StackMapType(input, constantPool);
/*     */       }
/*  84 */       int numberOfStackItems = input.readShort();
/*  85 */       this.typesOfStackItems = new StackMapType[numberOfStackItems];
/*  86 */       for (int j = 0; j < numberOfStackItems; j++) {
/*  87 */         this.typesOfStackItems[j] = new StackMapType(input, constantPool);
/*     */       }
/*     */     } else {
/*     */       
/*  91 */       throw new ClassFormatException("Invalid frame type found while parsing stack map table: " + this.frameType);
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
/*     */   @java.lang.Deprecated
/*     */   public StackMapEntry(int byteCodeOffset, int numberOfLocals, StackMapType[] typesOfLocals, int numberOfStackItems, StackMapType[] typesOfStackItems, ConstantPool constantPool) {
/* 109 */     this.byteCodeOffset = byteCodeOffset;
/* 110 */     this.typesOfLocals = (typesOfLocals != null) ? typesOfLocals : EMPTY_STACK_MAP_TYPE_ARRAY;
/* 111 */     this.typesOfStackItems = (typesOfStackItems != null) ? typesOfStackItems : EMPTY_STACK_MAP_TYPE_ARRAY;
/* 112 */     this.constantPool = constantPool;
/* 113 */     if (numberOfLocals < 0) {
/* 114 */       throw new IllegalArgumentException("numberOfLocals < 0");
/*     */     }
/* 116 */     if (numberOfStackItems < 0) {
/* 117 */       throw new IllegalArgumentException("numberOfStackItems < 0");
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
/*     */   public StackMapEntry(int tag, int byteCodeOffset, StackMapType[] typesOfLocals, StackMapType[] typesOfStackItems, ConstantPool constantPool) {
/* 132 */     this.frameType = tag;
/* 133 */     this.byteCodeOffset = byteCodeOffset;
/* 134 */     this.typesOfLocals = (typesOfLocals != null) ? typesOfLocals : EMPTY_STACK_MAP_TYPE_ARRAY;
/* 135 */     this.typesOfStackItems = (typesOfStackItems != null) ? typesOfStackItems : EMPTY_STACK_MAP_TYPE_ARRAY;
/* 136 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/* 147 */     v.visitStackMapEntry(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StackMapEntry copy() {
/*     */     StackMapEntry e;
/*     */     try {
/* 156 */       e = (StackMapEntry)clone();
/* 157 */     } catch (CloneNotSupportedException ex) {
/* 158 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */     
/* 161 */     e.typesOfLocals = new StackMapType[this.typesOfLocals.length];
/* 162 */     Arrays.setAll(e.typesOfLocals, i -> this.typesOfLocals[i].copy());
/* 163 */     e.typesOfStackItems = new StackMapType[this.typesOfStackItems.length];
/* 164 */     Arrays.setAll(e.typesOfStackItems, i -> this.typesOfStackItems[i].copy());
/* 165 */     return e;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 175 */     file.write(this.frameType);
/* 176 */     if (this.frameType >= 64 && this.frameType <= 127) {
/* 177 */       this.typesOfStackItems[0].dump(file);
/* 178 */     } else if (this.frameType == 247) {
/* 179 */       file.writeShort(this.byteCodeOffset);
/* 180 */       this.typesOfStackItems[0].dump(file);
/* 181 */     } else if (this.frameType >= 248 && this.frameType <= 250) {
/* 182 */       file.writeShort(this.byteCodeOffset);
/* 183 */     } else if (this.frameType == 251) {
/* 184 */       file.writeShort(this.byteCodeOffset);
/* 185 */     } else if (this.frameType >= 252 && this.frameType <= 254) {
/* 186 */       file.writeShort(this.byteCodeOffset);
/* 187 */       for (StackMapType type : this.typesOfLocals) {
/* 188 */         type.dump(file);
/*     */       }
/* 190 */     } else if (this.frameType == 255) {
/* 191 */       file.writeShort(this.byteCodeOffset);
/* 192 */       file.writeShort(this.typesOfLocals.length);
/* 193 */       for (StackMapType type : this.typesOfLocals) {
/* 194 */         type.dump(file);
/*     */       }
/* 196 */       file.writeShort(this.typesOfStackItems.length);
/* 197 */       for (StackMapType type : this.typesOfStackItems) {
/* 198 */         type.dump(file);
/*     */       }
/* 200 */     } else if (this.frameType < 0 || this.frameType > 63) {
/*     */       
/* 202 */       throw new ClassFormatException("Invalid Stack map table tag: " + this.frameType);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getByteCodeOffset() {
/* 207 */     return this.byteCodeOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getConstantPool() {
/* 214 */     return this.constantPool;
/*     */   }
/*     */   
/*     */   public int getFrameType() {
/* 218 */     return this.frameType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getMapEntrySize() {
/* 226 */     if (this.frameType >= 0 && this.frameType <= 63) {
/* 227 */       return 1;
/*     */     }
/* 229 */     if (this.frameType >= 64 && this.frameType <= 127) {
/* 230 */       return 1 + (this.typesOfStackItems[0].hasIndex() ? 3 : 1);
/*     */     }
/* 232 */     if (this.frameType == 247) {
/* 233 */       return 3 + (this.typesOfStackItems[0].hasIndex() ? 3 : 1);
/*     */     }
/* 235 */     if ((this.frameType >= 248 && this.frameType <= 250) || this.frameType == 251) {
/* 236 */       return 3;
/*     */     }
/* 238 */     if (this.frameType >= 252 && this.frameType <= 254) {
/* 239 */       int i = 3;
/* 240 */       for (StackMapType typesOfLocal : this.typesOfLocals) {
/* 241 */         i += typesOfLocal.hasIndex() ? 3 : 1;
/*     */       }
/* 243 */       return i;
/*     */     } 
/* 245 */     if (this.frameType != 255) {
/* 246 */       throw new IllegalStateException("Invalid StackMap frameType: " + this.frameType);
/*     */     }
/* 248 */     int len = 7;
/* 249 */     for (StackMapType typesOfLocal : this.typesOfLocals) {
/* 250 */       len += typesOfLocal.hasIndex() ? 3 : 1;
/*     */     }
/* 252 */     for (StackMapType typesOfStackItem : this.typesOfStackItems) {
/* 253 */       len += typesOfStackItem.hasIndex() ? 3 : 1;
/*     */     }
/* 255 */     return len;
/*     */   }
/*     */   
/*     */   public int getNumberOfLocals() {
/* 259 */     return this.typesOfLocals.length;
/*     */   }
/*     */   
/*     */   public int getNumberOfStackItems() {
/* 263 */     return this.typesOfStackItems.length;
/*     */   }
/*     */   
/*     */   public StackMapType[] getTypesOfLocals() {
/* 267 */     return this.typesOfLocals;
/*     */   }
/*     */   
/*     */   public StackMapType[] getTypesOfStackItems() {
/* 271 */     return this.typesOfStackItems;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean invalidFrameType(int f) {
/* 276 */     return (f != 247 && (f < 248 || f > 250) && f != 251 && (f < 252 || f > 254) && f != 255);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setByteCodeOffset(int newOffset) {
/* 285 */     if (newOffset < 0 || newOffset > 32767) {
/* 286 */       throw new IllegalArgumentException("Invalid StackMap offset: " + newOffset);
/*     */     }
/*     */     
/* 289 */     if (this.frameType >= 0 && this.frameType <= 63) {
/* 290 */       if (newOffset > 63) {
/* 291 */         this.frameType = 251;
/*     */       } else {
/* 293 */         this.frameType = newOffset;
/*     */       } 
/* 295 */     } else if (this.frameType >= 64 && this.frameType <= 127) {
/* 296 */       if (newOffset > 63) {
/* 297 */         this.frameType = 247;
/*     */       } else {
/* 299 */         this.frameType = 64 + newOffset;
/*     */       } 
/* 301 */     } else if (invalidFrameType(this.frameType)) {
/* 302 */       throw new IllegalStateException("Invalid StackMap frameType: " + this.frameType);
/*     */     } 
/* 304 */     this.byteCodeOffset = newOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantPool(ConstantPool constantPool) {
/* 311 */     this.constantPool = constantPool;
/*     */   }
/*     */   
/*     */   public void setFrameType(int ft) {
/* 315 */     if (ft >= 0 && ft <= 63) {
/* 316 */       this.byteCodeOffset = ft - 0;
/* 317 */     } else if (ft >= 64 && ft <= 127) {
/* 318 */       this.byteCodeOffset = ft - 64;
/* 319 */     } else if (invalidFrameType(ft)) {
/* 320 */       throw new IllegalArgumentException("Invalid StackMap frameType");
/*     */     } 
/* 322 */     this.frameType = ft;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @java.lang.Deprecated
/*     */   public void setNumberOfLocals(int n) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @java.lang.Deprecated
/*     */   public void setNumberOfStackItems(int n) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTypesOfLocals(StackMapType[] types) {
/* 342 */     this.typesOfLocals = (types != null) ? types : EMPTY_STACK_MAP_TYPE_ARRAY;
/*     */   }
/*     */   
/*     */   public void setTypesOfStackItems(StackMapType[] types) {
/* 346 */     this.typesOfStackItems = (types != null) ? types : EMPTY_STACK_MAP_TYPE_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 354 */     StringBuilder buf = new StringBuilder(64);
/* 355 */     buf.append("(");
/* 356 */     if (this.frameType >= 0 && this.frameType <= 63) {
/* 357 */       buf.append("SAME");
/* 358 */     } else if (this.frameType >= 64 && this.frameType <= 127) {
/* 359 */       buf.append("SAME_LOCALS_1_STACK");
/* 360 */     } else if (this.frameType == 247) {
/* 361 */       buf.append("SAME_LOCALS_1_STACK_EXTENDED");
/* 362 */     } else if (this.frameType >= 248 && this.frameType <= 250) {
/* 363 */       buf.append("CHOP ").append(String.valueOf(251 - this.frameType));
/* 364 */     } else if (this.frameType == 251) {
/* 365 */       buf.append("SAME_EXTENDED");
/* 366 */     } else if (this.frameType >= 252 && this.frameType <= 254) {
/* 367 */       buf.append("APPEND ").append(String.valueOf(this.frameType - 251));
/* 368 */     } else if (this.frameType == 255) {
/* 369 */       buf.append("FULL");
/*     */     } else {
/* 371 */       buf.append("UNKNOWN (").append(this.frameType).append(")");
/*     */     } 
/* 373 */     buf.append(", offset delta=").append(this.byteCodeOffset);
/* 374 */     if (this.typesOfLocals.length > 0) {
/* 375 */       buf.append(", locals={");
/* 376 */       for (int i = 0; i < this.typesOfLocals.length; i++) {
/* 377 */         buf.append(this.typesOfLocals[i]);
/* 378 */         if (i < this.typesOfLocals.length - 1) {
/* 379 */           buf.append(", ");
/*     */         }
/*     */       } 
/* 382 */       buf.append("}");
/*     */     } 
/* 384 */     if (this.typesOfStackItems.length > 0) {
/* 385 */       buf.append(", stack items={");
/* 386 */       for (int i = 0; i < this.typesOfStackItems.length; i++) {
/* 387 */         buf.append(this.typesOfStackItems[i]);
/* 388 */         if (i < this.typesOfStackItems.length - 1) {
/* 389 */           buf.append(", ");
/*     */         }
/*     */       } 
/* 392 */       buf.append("}");
/*     */     } 
/* 394 */     buf.append(")");
/* 395 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateByteCodeOffset(int delta) {
/* 405 */     setByteCodeOffset(this.byteCodeOffset + delta);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\StackMapEntry.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */