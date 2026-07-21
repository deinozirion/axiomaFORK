/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*    */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*    */ import com.moulberry.axiom.marker.MarkerData;
/*    */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_637;
/*    */ import net.minecraft.class_8113;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ 
/*    */ @Mixin({class_637.class})
/*    */ public class MixinClientSuggestionProvider
/*    */ {
/*    */   @ModifyReturnValue(method = {"getSelectedEntities"}, at = {@At("RETURN")})
/*    */   public Collection<String> getSelectedEntities(Collection<String> returnValue) {
/* 20 */     class_8113 activeDisplayEntity = DisplayEntityManipulator.getActiveDisplayEntity();
/* 21 */     if (activeDisplayEntity != null) {
/* 22 */       Collection<String> newCollection = new ArrayList<>(returnValue);
/* 23 */       newCollection.add(activeDisplayEntity.method_5845());
/* 24 */       return newCollection;
/*    */     } 
/* 26 */     MarkerData activeMarker = MarkerEntityManipulator.getActiveMarkerData();
/* 27 */     if (activeMarker != null) {
/* 28 */       Collection<String> newCollection = new ArrayList<>(returnValue);
/* 29 */       newCollection.add(activeMarker.uuid().toString());
/* 30 */       return newCollection;
/*    */     } 
/* 32 */     return returnValue;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinClientSuggestionProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */