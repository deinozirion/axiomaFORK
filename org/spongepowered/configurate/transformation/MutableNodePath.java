/*    */ package org.spongepowered.configurate.transformation;
/*    */ 
/*    */ import com.google.errorprone.annotations.concurrent.LazyInit;
/*    */ import java.util.Arrays;
/*    */ import java.util.Iterator;
/*    */ import java.util.Objects;
/*    */ import org.spongepowered.configurate.NodePath;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class MutableNodePath
/*    */   implements NodePath
/*    */ {
/*    */   @LazyInit
/*    */   Object[] arr;
/*    */   
/*    */   public Object get(int i) {
/* 36 */     return this.arr[i];
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 41 */     return this.arr.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object[] array() {
/* 46 */     return Arrays.copyOf(this.arr, this.arr.length);
/*    */   }
/*    */ 
/*    */   
/*    */   public NodePath withAppendedChild(Object childKey) {
/* 51 */     return copy().withAppendedChild(childKey);
/*    */   }
/*    */ 
/*    */   
/*    */   public NodePath with(int index, Object value) throws IndexOutOfBoundsException {
/* 56 */     return copy().with(index, value);
/*    */   }
/*    */ 
/*    */   
/*    */   public NodePath plus(NodePath other) {
/* 61 */     Objects.requireNonNull(other, "other");
/* 62 */     Object[] otherArr = other.array();
/* 63 */     Object[] target = Arrays.copyOf(this.arr, this.arr.length + otherArr.length);
/* 64 */     System.arraycopy(otherArr, 0, target, this.arr.length, otherArr.length);
/*    */     
/* 66 */     return NodePath.of(target);
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterator<Object> iterator() {
/* 71 */     return Arrays.<Object>asList(this.arr).iterator();
/*    */   }
/*    */ 
/*    */   
/*    */   public NodePath copy() {
/* 76 */     return NodePath.path(this.arr);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\MutableNodePath.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */