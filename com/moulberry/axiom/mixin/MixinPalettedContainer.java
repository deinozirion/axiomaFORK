/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.PalettedContainerExt;
/*    */ import java.util.concurrent.locks.LockSupport;
/*    */ import java.util.concurrent.locks.ReentrantLock;
/*    */ import net.minecraft.class_2841;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_2841.class})
/*    */ public class MixinPalettedContainer
/*    */   implements PalettedContainerExt {
/*    */   @Unique
/* 17 */   private final ReentrantLock lock = new ReentrantLock();
/*    */   @Unique
/*    */   private volatile boolean locked = false;
/*    */   @Unique
/* 21 */   private volatile int acquired = 0;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void axiom$lock() {
/* 27 */     this.locked = true;
/* 28 */     this.lock.lock();
/*    */ 
/*    */ 
/*    */     
/* 32 */     int acquired = this.acquired;
/* 33 */     while (acquired > 0) {
/* 34 */       acquired--;
/* 35 */       LockSupport.parkNanos("waiting for container to not be acquired", 100000L);
/*    */     } 
/* 37 */     this.acquired = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void axiom$unlock() {
/* 42 */     this.lock.unlock();
/* 43 */     this.locked = false;
/*    */   }
/*    */   
/*    */   @Inject(method = {"acquire"}, at = {@At("HEAD")})
/*    */   public void acquire(CallbackInfo ci) {
/* 48 */     if (this.locked) {
/* 49 */       this.acquired = 0;
/* 50 */       this.lock.lock();
/* 51 */       this.acquired = 10000;
/* 52 */       this.lock.unlock();
/*    */     } else {
/* 54 */       this.acquired = 10000;
/*    */     } 
/*    */   }
/*    */   
/*    */   @Inject(method = {"release"}, at = {@At("RETURN")})
/*    */   public void release(CallbackInfo ci) {
/* 60 */     this.acquired = 0;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinPalettedContainer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */