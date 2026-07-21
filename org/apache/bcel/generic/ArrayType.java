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
/*     */ public final class ArrayType
/*     */   extends ReferenceType
/*     */ {
/*     */   private final int dimensions;
/*     */   private final Type basicType;
/*     */   
/*     */   public ArrayType(byte type, int dimensions) {
/*  35 */     this(BasicType.getType(type), dimensions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayType(String className, int dimensions) {
/*  44 */     this(ObjectType.getInstance(className), dimensions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayType(Type type, int dimensions) {
/*  53 */     super((byte)13, "<dummy>"); ArrayType array;
/*  54 */     if (dimensions < 1 || dimensions > 255) {
/*  55 */       throw new ClassGenException("Invalid number of dimensions: " + dimensions);
/*     */     }
/*  57 */     switch (type.getType()) {
/*     */       case 13:
/*  59 */         array = (ArrayType)type;
/*  60 */         this.dimensions = dimensions + array.dimensions;
/*  61 */         this.basicType = array.basicType;
/*     */         break;
/*     */       case 12:
/*  64 */         throw new ClassGenException("Invalid type: void[]");
/*     */       default:
/*  66 */         this.dimensions = dimensions;
/*  67 */         this.basicType = type;
/*     */         break;
/*     */     } 
/*  70 */     StringBuilder buf = new StringBuilder();
/*  71 */     for (int i = 0; i < this.dimensions; i++) {
/*  72 */       buf.append('[');
/*     */     }
/*  74 */     buf.append(this.basicType.getSignature());
/*  75 */     setSignature(buf.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object type) {
/*  83 */     if (type instanceof ArrayType) {
/*  84 */       ArrayType array = (ArrayType)type;
/*  85 */       return (array.dimensions == this.dimensions && array.basicType.equals(this.basicType));
/*     */     } 
/*  87 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getBasicType() {
/*  94 */     return this.basicType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDimensions() {
/* 101 */     return this.dimensions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getElementType() {
/* 108 */     if (this.dimensions == 1) {
/* 109 */       return this.basicType;
/*     */     }
/* 111 */     return new ArrayType(this.basicType, this.dimensions - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 119 */     return this.basicType.hashCode() ^ this.dimensions;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ArrayType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */