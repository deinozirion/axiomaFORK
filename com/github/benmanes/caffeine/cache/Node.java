/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import com.google.errorprone.annotations.concurrent.GuardedBy;
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.util.Locale;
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
/*     */ abstract class Node<K, V>
/*     */   implements AccessOrderDeque.AccessOrder<Node<K, V>>, WriteOrderDeque.WriteOrder<Node<K, V>>
/*     */ {
/*     */   public static final int WINDOW = 0;
/*     */   public static final int PROBATION = 1;
/*     */   public static final int PROTECTED = 2;
/*     */   
/*     */   @GuardedBy("this")
/*     */   public int getWeight() {
/*  71 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @GuardedBy("this")
/*     */   public void setWeight(int weight) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPolicyWeight() {
/*  82 */     return 1;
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
/*     */   public void setPolicyWeight(int weight) {}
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
/*     */   public long getVariableTime() {
/* 117 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVariableTime(long time) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean casVariableTime(long expect, long update) {
/* 131 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public Node<K, V> getPreviousInVariableOrder() {
/* 136 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPreviousInVariableOrder(Node<K, V> prev) {
/* 141 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public Node<K, V> getNextInVariableOrder() {
/* 146 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNextInVariableOrder(Node<K, V> prev) {
/* 151 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean inWindow() {
/* 162 */     return (getQueueType() == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean inMainProbation() {
/* 167 */     return (getQueueType() == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean inMainProtected() {
/* 172 */     return (getQueueType() == 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void makeWindow() {
/* 177 */     setQueueType(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void makeMainProbation() {
/* 182 */     setQueueType(1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void makeMainProtected() {
/* 187 */     setQueueType(2);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getQueueType() {
/* 192 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setQueueType(int queueType) {
/* 197 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getAccessTime() {
/* 202 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAccessTime(long time) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Node<K, V> getPreviousInAccessOrder() {
/* 214 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPreviousInAccessOrder(Node<K, V> prev) {
/* 220 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node<K, V> getNextInAccessOrder() {
/* 226 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNextInAccessOrder(Node<K, V> next) {
/* 232 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getWriteTime() {
/* 239 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWriteTime(long time) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean casWriteTime(long expect, long update) {
/* 253 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node<K, V> getPreviousInWriteOrder() {
/* 259 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPreviousInWriteOrder(Node<K, V> prev) {
/* 265 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node<K, V> getNextInWriteOrder() {
/* 271 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNextInWriteOrder(Node<K, V> next) {
/* 277 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 283 */     return String.format(Locale.US, "%s=[key=%s, value=%s, weight=%d, queueType=%,d, accessTimeNS=%,d, writeTimeNS=%,d, varTimeNs=%,d, prevInAccess=%s, nextInAccess=%s, prevInWrite=%s, nextInWrite=%s]", new Object[] {
/*     */           
/* 285 */           getClass().getSimpleName(), getKey(), getValue(), Integer.valueOf(getWeight()), 
/* 286 */           Integer.valueOf(getQueueType()), Long.valueOf(getAccessTime()), Long.valueOf(getWriteTime()), Long.valueOf(getVariableTime()), 
/* 287 */           Boolean.valueOf((getPreviousInAccessOrder() != null)), Boolean.valueOf((getNextInAccessOrder() != null)), 
/* 288 */           Boolean.valueOf((getPreviousInWriteOrder() != null)), Boolean.valueOf((getNextInWriteOrder() != null))
/*     */         });
/*     */   }
/*     */   
/*     */   public abstract K getKey();
/*     */   
/*     */   public abstract Object getKeyReference();
/*     */   
/*     */   public abstract V getValue();
/*     */   
/*     */   public abstract Object getValueReference();
/*     */   
/*     */   @GuardedBy("this")
/*     */   public abstract void setValue(V paramV, ReferenceQueue<V> paramReferenceQueue);
/*     */   
/*     */   public abstract boolean containsValue(Object paramObject);
/*     */   
/*     */   public abstract boolean isAlive();
/*     */   
/*     */   @GuardedBy("this")
/*     */   public abstract boolean isRetired();
/*     */   
/*     */   @GuardedBy("this")
/*     */   public abstract boolean isDead();
/*     */   
/*     */   @GuardedBy("this")
/*     */   public abstract void retire();
/*     */   
/*     */   @GuardedBy("this")
/*     */   public abstract void die();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Node.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */