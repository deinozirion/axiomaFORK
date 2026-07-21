/*   */ package com.github.luben.zstd;
/*   */ 
/*   */ abstract class SharedDictBase
/*   */   extends AutoCloseBase
/*   */ {
/*   */   protected void finalize() {
/* 7 */     close();
/*   */   }
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\SharedDictBase.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */