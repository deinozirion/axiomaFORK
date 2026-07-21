/*     */ package org.luaj.vm2;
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
/*     */ public abstract class WeakSlot
/*     */   implements LuaTable.Slot
/*     */ {
/*     */   protected Object key;
/*     */   protected Object value;
/*     */   protected LuaTable.Slot next;
/*     */   
/*     */   protected WeakSlot(Object key, Object value, LuaTable.Slot next) {
/* 112 */     this.key = key;
/* 113 */     this.value = value;
/* 114 */     this.next = next;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract int keyindex(int paramInt);
/*     */ 
/*     */   
/*     */   public abstract LuaTable.Slot set(LuaValue paramLuaValue);
/*     */   
/*     */   public LuaTable.StrongSlot first() {
/* 124 */     LuaValue key = strongkey();
/* 125 */     LuaValue value = strongvalue();
/* 126 */     if (key != null && value != null) {
/* 127 */       return new LuaTable.NormalEntry(key, value);
/*     */     }
/* 129 */     this.key = null;
/* 130 */     this.value = null;
/* 131 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaTable.StrongSlot find(LuaValue key) {
/* 137 */     LuaTable.StrongSlot first = first();
/* 138 */     return (first != null) ? first.find(key) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean keyeq(LuaValue key) {
/* 143 */     LuaTable.StrongSlot first = first();
/* 144 */     return (first != null && first.keyeq(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaTable.Slot rest() {
/* 149 */     return this.next;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int arraykey(int max) {
/* 155 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaTable.Slot set(LuaTable.StrongSlot target, LuaValue value) {
/* 160 */     LuaValue key = strongkey();
/* 161 */     if (key != null && target.find(key) != null)
/* 162 */       return set(value); 
/* 163 */     if (key != null) {
/*     */       
/* 165 */       this.next = this.next.set(target, value);
/* 166 */       return this;
/*     */     } 
/*     */     
/* 169 */     return this.next.set(target, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaTable.Slot add(LuaTable.Slot entry) {
/* 175 */     this.next = (this.next != null) ? this.next.add(entry) : entry;
/* 176 */     if (strongkey() != null && strongvalue() != null) {
/* 177 */       return this;
/*     */     }
/* 179 */     return this.next;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaTable.Slot remove(LuaTable.StrongSlot target) {
/* 185 */     LuaValue key = strongkey();
/* 186 */     if (key == null)
/* 187 */       return this.next.remove(target); 
/* 188 */     if (target.keyeq(key)) {
/* 189 */       this.value = null;
/* 190 */       return this;
/*     */     } 
/* 192 */     this.next = this.next.remove(target);
/* 193 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LuaTable.Slot relink(LuaTable.Slot rest) {
/* 199 */     if (strongkey() != null && strongvalue() != null) {
/* 200 */       if (rest == null && this.next == null) {
/* 201 */         return this;
/*     */       }
/* 203 */       return copy(rest);
/*     */     } 
/*     */     
/* 206 */     return rest;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue strongkey() {
/* 211 */     return (LuaValue)this.key;
/*     */   }
/*     */   
/*     */   public LuaValue strongvalue() {
/* 215 */     return (LuaValue)this.value;
/*     */   }
/*     */   
/*     */   protected abstract WeakSlot copy(LuaTable.Slot paramSlot);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\WeakTable$WeakSlot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */