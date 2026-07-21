/*    */ package com.moulberry.axiom.mixin.tooltip;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.hooks.BlockItemStatePropertiesExt;
/*    */ import com.moulberry.mixinconstraints.annotations.IfMinecraftVersion;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_124;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_5250;
/*    */ import net.minecraft.class_9275;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @IfMinecraftVersion(minVersion = "1.20.4")
/*    */ @Mixin({class_9275.class})
/*    */ public abstract class MixinBlockItemStateProperties
/*    */   implements BlockItemStatePropertiesExt
/*    */ {
/*    */   @Unique
/* 33 */   private List<class_2561> cachedTooltipLines = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   public abstract Map<String, String> comp_2381();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void axiom$addToTooltip(Consumer<class_2561> consumer, Set<String> ignore) {
/* 46 */     if (!Axiom.configuration.visuals.showBlockStateTooltip) {
/*    */       return;
/*    */     }
/*    */     
/* 50 */     if (this.cachedTooltipLines == null) {
/* 51 */       this.cachedTooltipLines = new ArrayList<>();
/*    */       
/* 53 */       ArrayList<Map.Entry<String, String>> properties = new ArrayList<>(comp_2381().entrySet());
/* 54 */       properties.sort((Comparator)Map.Entry.comparingByKey());
/* 55 */       for (Map.Entry<String, String> entry : properties) {
/* 56 */         if (ignore.contains(entry.getKey())) {
/*    */           continue;
/*    */         }
/*    */         
/* 60 */         String value = entry.getValue();
/* 61 */         if (value.isBlank()) {
/*    */           continue;
/*    */         }
/*    */         
/* 65 */         class_5250 component = class_2561.method_43470((String)entry.getKey() + ": ").method_27692(class_124.field_1080);
/*    */         
/* 67 */         boolean isNumber = true;
/*    */         
/* 69 */         int length = value.length();
/* 70 */         for (int i = 0; i < length; i++) {
/* 71 */           char c = value.charAt(i);
/* 72 */           if (c < '0' || c > '9') {
/* 73 */             isNumber = false;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/* 78 */         if (isNumber) {
/* 79 */           component = component.method_10852((class_2561)class_2561.method_43470(value).method_27692(class_124.field_1078));
/* 80 */           this.cachedTooltipLines.add(component);
/*    */           
/*    */           continue;
/*    */         } 
/* 84 */         String lower = value.toLowerCase(Locale.ROOT);
/* 85 */         if (lower.equals("true")) {
/* 86 */           component = component.method_10852((class_2561)class_2561.method_43470(value).method_27692(class_124.field_1060));
/* 87 */           this.cachedTooltipLines.add(component); continue;
/* 88 */         }  if (lower.equals("false")) {
/* 89 */           component = component.method_10852((class_2561)class_2561.method_43470(value).method_27692(class_124.field_1061));
/* 90 */           this.cachedTooltipLines.add(component); continue;
/*    */         } 
/* 92 */         component = component.method_10852((class_2561)class_2561.method_43470(value).method_27692(class_124.field_1075));
/* 93 */         this.cachedTooltipLines.add(component);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 98 */     this.cachedTooltipLines.forEach(consumer);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\tooltip\MixinBlockItemStateProperties.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */