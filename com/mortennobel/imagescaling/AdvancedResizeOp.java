/*     */ package com.mortennobel.imagescaling;
/*     */ 
/*     */ import com.jhlabs.image.UnsharpFilter;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.geom.Rectangle2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.BufferedImageOp;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AdvancedResizeOp
/*     */   implements BufferedImageOp
/*     */ {
/*     */   public enum UnsharpenMask
/*     */   {
/*  25 */     None(0.0F),
/*  26 */     Soft(0.15F),
/*  27 */     Normal(0.3F),
/*  28 */     VerySharp(0.45F),
/*  29 */     Oversharpened(0.6F);
/*     */     private final float factor;
/*     */     
/*     */     UnsharpenMask(float factor) {
/*  33 */       this.factor = factor;
/*     */     }
/*     */   }
/*  36 */   private List<ProgressListener> listeners = new ArrayList<ProgressListener>();
/*     */   
/*     */   private final DimensionConstrain dimensionConstrain;
/*  39 */   private UnsharpenMask unsharpenMask = UnsharpenMask.None;
/*     */   
/*     */   public AdvancedResizeOp(DimensionConstrain dimensionConstrain) {
/*  42 */     this.dimensionConstrain = dimensionConstrain;
/*     */   }
/*     */   
/*     */   public UnsharpenMask getUnsharpenMask() {
/*  46 */     return this.unsharpenMask;
/*     */   }
/*     */   
/*     */   public void setUnsharpenMask(UnsharpenMask unsharpenMask) {
/*  50 */     this.unsharpenMask = unsharpenMask;
/*     */   }
/*     */   
/*     */   protected void fireProgressChanged(float fraction) {
/*  54 */     for (ProgressListener progressListener : this.listeners) {
/*  55 */       progressListener.notifyProgress(fraction);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void addProgressListener(ProgressListener progressListener) {
/*  60 */     this.listeners.add(progressListener);
/*     */   }
/*     */   
/*     */   public final boolean removeProgressListener(ProgressListener progressListener) {
/*  64 */     return this.listeners.remove(progressListener);
/*     */   }
/*     */   
/*     */   public final BufferedImage filter(BufferedImage src, BufferedImage dest) {
/*  68 */     Dimension dstDimension = this.dimensionConstrain.getDimension(new Dimension(src.getWidth(), src.getHeight()));
/*  69 */     int dstWidth = dstDimension.width;
/*  70 */     int dstHeight = dstDimension.height;
/*  71 */     BufferedImage bufferedImage = doFilter(src, dest, dstWidth, dstHeight);
/*     */     
/*  73 */     if (this.unsharpenMask != UnsharpenMask.None) {
/*  74 */       UnsharpFilter unsharpFilter = new UnsharpFilter();
/*  75 */       unsharpFilter.setRadius(2.0F);
/*  76 */       unsharpFilter.setAmount(this.unsharpenMask.factor);
/*  77 */       unsharpFilter.setThreshold(10);
/*  78 */       return unsharpFilter.filter(bufferedImage, null);
/*     */     } 
/*     */     
/*  81 */     return bufferedImage;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract BufferedImage doFilter(BufferedImage paramBufferedImage1, BufferedImage paramBufferedImage2, int paramInt1, int paramInt2);
/*     */ 
/*     */   
/*     */   public final Rectangle2D getBounds2D(BufferedImage src) {
/*  90 */     return new Rectangle(0, 0, src.getWidth(), src.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final BufferedImage createCompatibleDestImage(BufferedImage src, ColorModel destCM) {
/*  98 */     if (destCM == null) {
/*  99 */       destCM = src.getColorModel();
/*     */     }
/* 101 */     return new BufferedImage(destCM, destCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), destCM.isAlphaPremultiplied(), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
/* 111 */     return (Point2D)srcPt.clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final RenderingHints getRenderingHints() {
/* 118 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\AdvancedResizeOp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */