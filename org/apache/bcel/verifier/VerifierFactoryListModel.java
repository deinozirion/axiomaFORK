/*    */ package org.apache.bcel.verifier;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.TreeSet;
/*    */ import javax.swing.ListModel;
/*    */ import javax.swing.event.ListDataEvent;
/*    */ import javax.swing.event.ListDataListener;
/*    */ import org.apache.commons.lang3.ArrayUtils;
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
/*    */ public class VerifierFactoryListModel
/*    */   implements VerifierFactoryObserver, ListModel<String>
/*    */ {
/* 35 */   private final List<ListDataListener> listeners = new ArrayList<>();
/* 36 */   private final Set<String> cache = new TreeSet<>();
/*    */   
/*    */   public VerifierFactoryListModel() {
/* 39 */     VerifierFactory.attach(this);
/* 40 */     update(null);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void addListDataListener(ListDataListener l) {
/* 45 */     this.listeners.add(l);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized String getElementAt(int index) {
/* 50 */     return ((String[])this.cache.toArray((T[])ArrayUtils.EMPTY_STRING_ARRAY))[index];
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized int getSize() {
/* 55 */     return this.cache.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void removeListDataListener(ListDataListener l) {
/* 60 */     this.listeners.remove(l);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void update(String s) {
/* 65 */     Verifier[] verifiers = VerifierFactory.getVerifiers();
/* 66 */     int verifierLen = verifiers.length;
/* 67 */     this.cache.clear();
/* 68 */     for (Verifier verifier : verifiers) {
/* 69 */       this.cache.add(verifier.getClassName());
/*    */     }
/* 71 */     for (ListDataListener listener : this.listeners)
/* 72 */       listener.contentsChanged(new ListDataEvent(this, 0, 0, verifierLen - 1)); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\VerifierFactoryListModel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */