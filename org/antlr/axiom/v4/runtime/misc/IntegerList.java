/*     */ package org.antlr.axiom.v4.runtime.misc;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IntegerList
/*     */ {
/*  18 */   private static int[] EMPTY_DATA = new int[0];
/*     */   
/*     */   private static final int INITIAL_SIZE = 4;
/*     */   
/*     */   private static final int MAX_ARRAY_SIZE = 2147483639;
/*     */   
/*     */   private int[] _data;
/*     */   
/*     */   private int _size;
/*     */   
/*     */   public IntegerList() {
/*  29 */     this._data = EMPTY_DATA;
/*     */   }
/*     */   
/*     */   public IntegerList(int capacity) {
/*  33 */     if (capacity < 0) {
/*  34 */       throw new IllegalArgumentException();
/*     */     }
/*     */     
/*  37 */     if (capacity == 0) {
/*  38 */       this._data = EMPTY_DATA;
/*     */     } else {
/*     */       
/*  41 */       this._data = new int[capacity];
/*     */     } 
/*     */   }
/*     */   
/*     */   public IntegerList(IntegerList list) {
/*  46 */     this._data = (int[])list._data.clone();
/*  47 */     this._size = list._size;
/*     */   }
/*     */   
/*     */   public IntegerList(Collection<Integer> list) {
/*  51 */     this(list.size());
/*  52 */     for (Integer value : list) {
/*  53 */       add(value.intValue());
/*     */     }
/*     */   }
/*     */   
/*     */   public final void add(int value) {
/*  58 */     if (this._data.length == this._size) {
/*  59 */       ensureCapacity(this._size + 1);
/*     */     }
/*     */     
/*  62 */     this._data[this._size] = value;
/*  63 */     this._size++;
/*     */   }
/*     */   
/*     */   public final void addAll(int[] array) {
/*  67 */     ensureCapacity(this._size + array.length);
/*  68 */     System.arraycopy(array, 0, this._data, this._size, array.length);
/*  69 */     this._size += array.length;
/*     */   }
/*     */   
/*     */   public final void addAll(IntegerList list) {
/*  73 */     ensureCapacity(this._size + list._size);
/*  74 */     System.arraycopy(list._data, 0, this._data, this._size, list._size);
/*  75 */     this._size += list._size;
/*     */   }
/*     */   
/*     */   public final void addAll(Collection<Integer> list) {
/*  79 */     ensureCapacity(this._size + list.size());
/*  80 */     int current = 0;
/*  81 */     for (Iterator<Integer> iterator = list.iterator(); iterator.hasNext(); ) { int x = ((Integer)iterator.next()).intValue();
/*  82 */       this._data[this._size + current] = x;
/*  83 */       current++; }
/*     */     
/*  85 */     this._size += list.size();
/*     */   }
/*     */   
/*     */   public final int get(int index) {
/*  89 */     if (index < 0 || index >= this._size) {
/*  90 */       throw new IndexOutOfBoundsException();
/*     */     }
/*     */     
/*  93 */     return this._data[index];
/*     */   }
/*     */   
/*     */   public final boolean contains(int value) {
/*  97 */     for (int i = 0; i < this._size; i++) {
/*  98 */       if (this._data[i] == value) {
/*  99 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 103 */     return false;
/*     */   }
/*     */   
/*     */   public final int set(int index, int value) {
/* 107 */     if (index < 0 || index >= this._size) {
/* 108 */       throw new IndexOutOfBoundsException();
/*     */     }
/*     */     
/* 111 */     int previous = this._data[index];
/* 112 */     this._data[index] = value;
/* 113 */     return previous;
/*     */   }
/*     */   
/*     */   public final int removeAt(int index) {
/* 117 */     int value = get(index);
/* 118 */     System.arraycopy(this._data, index + 1, this._data, index, this._size - index - 1);
/* 119 */     this._data[this._size - 1] = 0;
/* 120 */     this._size--;
/* 121 */     return value;
/*     */   }
/*     */   
/*     */   public final void removeRange(int fromIndex, int toIndex) {
/* 125 */     if (fromIndex < 0 || toIndex < 0 || fromIndex > this._size || toIndex > this._size) {
/* 126 */       throw new IndexOutOfBoundsException();
/*     */     }
/* 128 */     if (fromIndex > toIndex) {
/* 129 */       throw new IllegalArgumentException();
/*     */     }
/*     */     
/* 132 */     System.arraycopy(this._data, toIndex, this._data, fromIndex, this._size - toIndex);
/* 133 */     Arrays.fill(this._data, this._size - toIndex - fromIndex, this._size, 0);
/* 134 */     this._size -= toIndex - fromIndex;
/*     */   }
/*     */   
/*     */   public final boolean isEmpty() {
/* 138 */     return (this._size == 0);
/*     */   }
/*     */   
/*     */   public final int size() {
/* 142 */     return this._size;
/*     */   }
/*     */   
/*     */   public final void trimToSize() {
/* 146 */     if (this._data.length == this._size) {
/*     */       return;
/*     */     }
/*     */     
/* 150 */     this._data = Arrays.copyOf(this._data, this._size);
/*     */   }
/*     */   
/*     */   public final void clear() {
/* 154 */     Arrays.fill(this._data, 0, this._size, 0);
/* 155 */     this._size = 0;
/*     */   }
/*     */   
/*     */   public final int[] toArray() {
/* 159 */     if (this._size == 0) {
/* 160 */       return EMPTY_DATA;
/*     */     }
/*     */     
/* 163 */     return Arrays.copyOf(this._data, this._size);
/*     */   }
/*     */   
/*     */   public final void sort() {
/* 167 */     Arrays.sort(this._data, 0, this._size);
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
/*     */   public boolean equals(Object o) {
/* 190 */     if (o == this) {
/* 191 */       return true;
/*     */     }
/*     */     
/* 194 */     if (!(o instanceof IntegerList)) {
/* 195 */       return false;
/*     */     }
/*     */     
/* 198 */     IntegerList other = (IntegerList)o;
/* 199 */     if (this._size != other._size) {
/* 200 */       return false;
/*     */     }
/*     */     
/* 203 */     for (int i = 0; i < this._size; i++) {
/* 204 */       if (this._data[i] != other._data[i]) {
/* 205 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 209 */     return true;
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
/*     */   public int hashCode() {
/* 223 */     int hashCode = 1;
/* 224 */     for (int i = 0; i < this._size; i++) {
/* 225 */       hashCode = 31 * hashCode + this._data[i];
/*     */     }
/*     */     
/* 228 */     return hashCode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 236 */     return Arrays.toString(toArray());
/*     */   }
/*     */   
/*     */   public final int binarySearch(int key) {
/* 240 */     return Arrays.binarySearch(this._data, 0, this._size, key);
/*     */   }
/*     */   
/*     */   public final int binarySearch(int fromIndex, int toIndex, int key) {
/* 244 */     if (fromIndex < 0 || toIndex < 0 || fromIndex > this._size || toIndex > this._size) {
/* 245 */       throw new IndexOutOfBoundsException();
/*     */     }
/* 247 */     if (fromIndex > toIndex) {
/* 248 */       throw new IllegalArgumentException();
/*     */     }
/*     */     
/* 251 */     return Arrays.binarySearch(this._data, fromIndex, toIndex, key);
/*     */   }
/*     */   private void ensureCapacity(int capacity) {
/*     */     int newLength;
/* 255 */     if (capacity < 0 || capacity > 2147483639) {
/* 256 */       throw new OutOfMemoryError();
/*     */     }
/*     */ 
/*     */     
/* 260 */     if (this._data.length == 0) {
/* 261 */       newLength = 4;
/*     */     } else {
/*     */       
/* 264 */       newLength = this._data.length;
/*     */     } 
/*     */     
/* 267 */     while (newLength < capacity) {
/* 268 */       newLength *= 2;
/* 269 */       if (newLength < 0 || newLength > 2147483639) {
/* 270 */         newLength = 2147483639;
/*     */       }
/*     */     } 
/*     */     
/* 274 */     this._data = Arrays.copyOf(this._data, newLength);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final char[] toCharArray() {
/* 285 */     char[] resultArray = new char[this._size];
/* 286 */     int resultIdx = 0;
/* 287 */     boolean calculatedPreciseResultSize = false;
/* 288 */     for (int i = 0; i < this._size; i++) {
/* 289 */       int codePoint = this._data[i];
/*     */ 
/*     */       
/* 292 */       if (!calculatedPreciseResultSize && 
/* 293 */         Character.isSupplementaryCodePoint(codePoint)) {
/* 294 */         resultArray = Arrays.copyOf(resultArray, charArraySize());
/* 295 */         calculatedPreciseResultSize = true;
/*     */       } 
/*     */ 
/*     */       
/* 299 */       int charsWritten = Character.toChars(codePoint, resultArray, resultIdx);
/* 300 */       resultIdx += charsWritten;
/*     */     } 
/* 302 */     return resultArray;
/*     */   }
/*     */   
/*     */   private int charArraySize() {
/* 306 */     int result = 0;
/* 307 */     for (int i = 0; i < this._size; i++) {
/* 308 */       result += Character.charCount(this._data[i]);
/*     */     }
/* 310 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\IntegerList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */