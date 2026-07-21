/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.BufferedImageOp;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.IntrospectionException;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.lang.reflect.Method;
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
/*     */ public class TransitionFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  31 */   private float transition = 0.0F;
/*     */   private BufferedImage destination;
/*     */   protected BufferedImageOp filter;
/*     */   private String property;
/*     */   private Method method;
/*     */   protected float minValue;
/*     */   protected float maxValue;
/*     */   
/*     */   private TransitionFilter() {}
/*     */   
/*     */   public TransitionFilter(BufferedImageOp filter, String property, float minValue, float maxValue) {
/*  42 */     this.filter = filter;
/*  43 */     this.property = property;
/*  44 */     this.minValue = minValue;
/*  45 */     this.maxValue = maxValue;
/*     */     try {
/*  47 */       BeanInfo info = Introspector.getBeanInfo(filter.getClass());
/*  48 */       PropertyDescriptor[] pds = info.getPropertyDescriptors();
/*  49 */       for (int i = 0; i < pds.length; i++) {
/*  50 */         PropertyDescriptor pd = pds[i];
/*  51 */         if (property.equals(pd.getName())) {
/*  52 */           this.method = pd.getWriteMethod();
/*     */           break;
/*     */         } 
/*     */       } 
/*  56 */       if (this.method == null) {
/*  57 */         throw new IllegalArgumentException("No such property in object: " + property);
/*     */       }
/*  59 */     } catch (IntrospectionException e) {
/*  60 */       throw new IllegalArgumentException(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTransition(float transition) {
/*  69 */     this.transition = transition;
/*     */   }
/*     */   
/*     */   public float getTransition() {
/*  73 */     return this.transition;
/*     */   }
/*     */   
/*     */   public void setDestination(BufferedImage destination) {
/*  77 */     this.destination = destination;
/*     */   }
/*     */   
/*     */   public BufferedImage getDestination() {
/*  81 */     return this.destination;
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
/*     */   public void prepareFilter(float transition) {
/*     */     try {
/*  96 */       this.method.invoke(this.filter, new Object[] { new Float(transition) });
/*     */     }
/*  98 */     catch (Exception e) {
/*  99 */       throw new IllegalArgumentException("Error setting value for property: " + this.property);
/*     */     } 
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 104 */     if (dst == null)
/* 105 */       dst = createCompatibleDestImage(src, null); 
/* 106 */     if (this.destination == null) {
/* 107 */       return dst;
/*     */     }
/* 109 */     float itransition = 1.0F - this.transition;
/*     */     
/* 111 */     Graphics2D g = dst.createGraphics();
/* 112 */     if (this.transition != 1.0F) {
/* 113 */       float t = this.minValue + this.transition * (this.maxValue - this.minValue);
/* 114 */       prepareFilter(t);
/* 115 */       g.drawImage(src, this.filter, 0, 0);
/*     */     } 
/* 117 */     if (this.transition != 0.0F) {
/* 118 */       g.setComposite(AlphaComposite.getInstance(3, this.transition));
/* 119 */       float t = this.minValue + itransition * (this.maxValue - this.minValue);
/* 120 */       prepareFilter(t);
/* 121 */       g.drawImage(this.destination, this.filter, 0, 0);
/*     */     } 
/* 123 */     g.dispose();
/*     */     
/* 125 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 129 */     return "Transitions/Transition...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\TransitionFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */