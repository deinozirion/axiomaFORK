/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class NodePathImpl
/*     */   implements NodePath
/*     */ {
/*  28 */   static final NodePath EMPTY = new NodePathImpl(new Object[0], false);
/*     */   
/*     */   private final Object[] arr;
/*     */   
/*     */   NodePathImpl(Object[] arr, boolean copy) {
/*  33 */     Objects.requireNonNull(arr);
/*  34 */     this.arr = copy ? Arrays.<Object>copyOf(arr, arr.length) : arr;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object get(int i) {
/*  39 */     return this.arr[i];
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  44 */     return this.arr.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public NodePath withAppendedChild(Object childKey) {
/*  49 */     Objects.requireNonNull(childKey, "childKey");
/*  50 */     Object[] arr = this.arr;
/*  51 */     if (arr.length == 0) {
/*  52 */       return new NodePathImpl(new Object[] { childKey }, false);
/*     */     }
/*     */     
/*  55 */     Object[] childPath = Arrays.copyOf(arr, arr.length + 1);
/*  56 */     childPath[childPath.length - 1] = childKey;
/*     */     
/*  58 */     return new NodePathImpl(childPath, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public NodePath with(int index, Object value) throws IndexOutOfBoundsException {
/*  63 */     Objects.requireNonNull(value, "value");
/*  64 */     Object[] arr = this.arr;
/*  65 */     if (index < 0 || index >= arr.length) {
/*  66 */       throw new IndexOutOfBoundsException("Index " + index + " is not within limit of [0," + arr.length + ")");
/*     */     }
/*  68 */     Object[] newPath = Arrays.copyOf(arr, arr.length);
/*  69 */     newPath[index] = value;
/*  70 */     return new NodePathImpl(newPath, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public NodePath plus(NodePath other) {
/*  75 */     Objects.requireNonNull(other, "other");
/*     */ 
/*     */     
/*  78 */     if (this.arr.length == 0)
/*  79 */       return other; 
/*  80 */     if (other.size() == 0) {
/*  81 */       return this;
/*     */     }
/*     */     
/*  84 */     Object[] otherArr = (other instanceof NodePathImpl) ? ((NodePathImpl)other).arr : other.array();
/*  85 */     Object[] result = new Object[this.arr.length + otherArr.length];
/*  86 */     System.arraycopy(this.arr, 0, result, 0, this.arr.length);
/*  87 */     System.arraycopy(otherArr, 0, result, this.arr.length, otherArr.length);
/*  88 */     return new NodePathImpl(result, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object[] array() {
/*  93 */     return Arrays.copyOf(this.arr, this.arr.length);
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<Object> iterator() {
/*  98 */     return Arrays.<Object>asList(this.arr).iterator();
/*     */   }
/*     */ 
/*     */   
/*     */   public NodePath copy() {
/* 103 */     return new NodePathImpl(this.arr, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 108 */     if (this == other) {
/* 109 */       return true;
/*     */     }
/*     */     
/* 112 */     if (other == null || getClass() != other.getClass()) {
/* 113 */       return false;
/*     */     }
/*     */     
/* 116 */     NodePathImpl that = (NodePathImpl)other;
/* 117 */     return Arrays.equals(this.arr, that.arr);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 122 */     return Arrays.hashCode(this.arr);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 127 */     return Arrays.toString(this.arr);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\NodePathImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */