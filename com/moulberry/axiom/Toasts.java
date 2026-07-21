/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_5481;
/*     */ 
/*     */ public class Toasts {
/*     */   public static final class Toast extends Record { private final class_2561 text;
/*     */     private final class_2960 icon;
/*     */     private final int stripARGB;
/*     */     private final int toastId;
/*     */     private final int iconTexX;
/*     */     private final int iconTexY;
/*     */     private final int iconTexW;
/*     */     private final int iconTexH;
/*     */     
/*  19 */     public Toast(class_2561 text, class_2960 icon, int stripARGB, int toastId, int iconTexX, int iconTexY, int iconTexW, int iconTexH) { this.text = text; this.icon = icon; this.stripARGB = stripARGB; this.toastId = toastId; this.iconTexX = iconTexX; this.iconTexY = iconTexY; this.iconTexW = iconTexW; this.iconTexH = iconTexH; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/Toasts$Toast;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #19	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  19 */       //   0	7	0	this	Lcom/moulberry/axiom/Toasts$Toast; } public class_2561 text() { return this.text; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/Toasts$Toast;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #19	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/Toasts$Toast; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/Toasts$Toast;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #19	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/Toasts$Toast;
/*  19 */       //   0	8	1	o	Ljava/lang/Object; } public class_2960 icon() { return this.icon; } public int stripARGB() { return this.stripARGB; } public int toastId() { return this.toastId; } public int iconTexX() { return this.iconTexX; } public int iconTexY() { return this.iconTexY; } public int iconTexW() { return this.iconTexW; } public int iconTexH() { return this.iconTexH; }
/*     */      }
/*     */   
/*     */   public static final class RenderingToast {
/*     */     private Toasts.Toast toast;
/*     */     private int ticks;
/*     */     
/*     */     private RenderingToast(Toasts.Toast toast, int ticks) {
/*  27 */       this.toast = toast;
/*  28 */       this.ticks = ticks;
/*     */     }
/*     */   }
/*     */   
/*  32 */   private static final List<RenderingToast> renderingToasts = new ArrayList<>();
/*     */   
/*     */   public static void addToast(Toast toast) {
/*  35 */     if (toast.toastId >= 0) {
/*  36 */       for (RenderingToast renderingToast : renderingToasts) {
/*  37 */         if (renderingToast.toast.toastId == toast.toastId) {
/*  38 */           renderingToast.toast = toast;
/*  39 */           if (renderingToast.ticks < 10) {
/*  40 */             renderingToast.ticks = 60 - renderingToast.ticks;
/*  41 */           } else if (renderingToast.ticks < 50) {
/*  42 */             renderingToast.ticks = 50;
/*     */           } 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*  49 */     renderingToasts.add(new RenderingToast(toast, 60));
/*     */   }
/*     */   
/*     */   public static void tick() {
/*  53 */     if (renderingToasts.isEmpty())
/*     */       return; 
/*  55 */     RenderingToast renderingToast = renderingToasts.get(0);
/*  56 */     int speed = Math.min(renderingToast.ticks, renderingToasts.size());
/*  57 */     renderingToast.ticks -= speed;
/*  58 */     if (renderingToast.ticks <= 0) {
/*  59 */       renderingToasts.remove(0);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isRenderingToast() {
/*  64 */     return !renderingToasts.isEmpty();
/*     */   }
/*     */   
/*     */   public static void render(class_332 guiGraphics, int scaledWidth, int scaledHeight, float tickDelta) {
/*  68 */     if (renderingToasts.isEmpty())
/*  69 */       return;  RenderingToast toast = renderingToasts.get(0);
/*  70 */     class_310 mc = class_310.method_1551();
/*     */     
/*  72 */     class_1041 window = class_310.method_1551().method_22683();
/*  73 */     double otherScale = 4.0D / window.method_4495();
/*     */     
/*  75 */     int toastWidth = 160;
/*  76 */     int toastHeight = 40;
/*  77 */     int toastIconWidth = 32;
/*  78 */     int toastPadding = 8;
/*  79 */     int textWidth = 104;
/*     */     
/*  81 */     int x = scaledWidth - 160;
/*  82 */     int speed = Math.min(toast.ticks, renderingToasts.size());
/*  83 */     float toastAnimation = toast.ticks - tickDelta * speed;
/*     */     
/*  85 */     if (toastAnimation > 50.0F) {
/*  86 */       float amount = (toastAnimation - 50.0F) / 10.0F;
/*  87 */       amount = (float)Math.pow(amount, 4.0D);
/*  88 */       x = class_3532.method_48781(amount, x, scaledWidth + 3);
/*  89 */     } else if (toastAnimation < 10.0F) {
/*  90 */       float amount = toastAnimation / 10.0F;
/*  91 */       amount = 1.0F - (float)Math.pow((1.0F - amount), 4.0D);
/*  92 */       x = class_3532.method_48781(amount, scaledWidth + 3, x);
/*     */     } 
/*     */     
/*  95 */     Objects.requireNonNull(mc.field_1772); int y = scaledHeight - (int)(9.0D * otherScale) - 40 - 30;
/*  96 */     guiGraphics.method_25294(x, y, scaledWidth, y + 40, -1728053248);
/*  97 */     guiGraphics.method_25294(x - 2, y, x, y + 40, toast.toast.stripARGB);
/*     */     
/*  99 */     class_327 font = (class_310.method_1551()).field_1772;
/* 100 */     List<class_5481> split = font.method_1728((class_5348)toast.toast.text, 104);
/* 101 */     int lineCount = split.size();
/* 102 */     Objects.requireNonNull(font); int textY = y + 20 - 9 * lineCount / 2;
/*     */     
/* 104 */     for (class_5481 formattedCharSequence : split) {
/* 105 */       guiGraphics.method_51430(font, formattedCharSequence, x + 16 + 32, textY, -1, false);
/*     */       
/* 107 */       Objects.requireNonNull(font); textY += 9;
/*     */     } 
/*     */     
/* 110 */     Toast actualToast = toast.toast;
/* 111 */     class_2960 icon = actualToast.icon;
/* 112 */     float iconTexX = actualToast.iconTexX;
/* 113 */     float iconTexY = actualToast.iconTexY;
/* 114 */     int iconTexW = actualToast.iconTexW;
/* 115 */     int iconTexH = actualToast.iconTexH;
/*     */     
/* 117 */     guiGraphics.method_25302(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), icon, x + 8, y + 4, iconTexX, iconTexY, 32, 32, 16, 16, iconTexW, iconTexH);
/* 118 */     RenderHelper.tryFlush(guiGraphics);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\Toasts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */