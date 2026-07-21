/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.apache.bcel.classfile.AnnotationEntry;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.classfile.ElementValuePair;
/*     */ import org.apache.bcel.classfile.RuntimeInvisibleAnnotations;
/*     */ import org.apache.bcel.classfile.RuntimeInvisibleParameterAnnotations;
/*     */ import org.apache.bcel.classfile.RuntimeVisibleAnnotations;
/*     */ import org.apache.bcel.classfile.RuntimeVisibleParameterAnnotations;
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
/*     */ public class AnnotationEntryGen
/*     */ {
/*  42 */   static final AnnotationEntryGen[] EMPTY_ARRAY = new AnnotationEntryGen[0];
/*     */   
/*     */   private int typeIndex;
/*     */   
/*     */   private List<ElementValuePairGen> evs;
/*     */   private final ConstantPoolGen cpool;
/*     */   private boolean isRuntimeVisible;
/*     */   
/*     */   static Attribute[] getAnnotationAttributes(ConstantPoolGen cp, AnnotationEntryGen[] annotationEntryGens) {
/*  51 */     if (annotationEntryGens.length == 0) {
/*  52 */       return Attribute.EMPTY_ARRAY;
/*     */     }
/*     */     
/*     */     try {
/*  56 */       int countVisible = 0;
/*  57 */       int countInvisible = 0;
/*     */ 
/*     */       
/*  60 */       for (AnnotationEntryGen a : annotationEntryGens) {
/*  61 */         if (a.isRuntimeVisible()) {
/*  62 */           countVisible++;
/*     */         } else {
/*  64 */           countInvisible++;
/*     */         } 
/*     */       } 
/*     */       
/*  68 */       ByteArrayOutputStream rvaBytes = new ByteArrayOutputStream();
/*  69 */       ByteArrayOutputStream riaBytes = new ByteArrayOutputStream();
/*  70 */       try(DataOutputStream rvaDos = new DataOutputStream(rvaBytes); DataOutputStream riaDos = new DataOutputStream(riaBytes)) {
/*     */         
/*  72 */         rvaDos.writeShort(countVisible);
/*  73 */         riaDos.writeShort(countInvisible);
/*     */ 
/*     */         
/*  76 */         for (AnnotationEntryGen a : annotationEntryGens) {
/*  77 */           if (a.isRuntimeVisible()) {
/*  78 */             a.dump(rvaDos);
/*     */           } else {
/*  80 */             a.dump(riaDos);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/*  85 */       byte[] rvaData = rvaBytes.toByteArray();
/*  86 */       byte[] riaData = riaBytes.toByteArray();
/*     */       
/*  88 */       int rvaIndex = -1;
/*  89 */       int riaIndex = -1;
/*     */       
/*  91 */       if (rvaData.length > 2) {
/*  92 */         rvaIndex = cp.addUtf8("RuntimeVisibleAnnotations");
/*     */       }
/*  94 */       if (riaData.length > 2) {
/*  95 */         riaIndex = cp.addUtf8("RuntimeInvisibleAnnotations");
/*     */       }
/*     */       
/*  98 */       List<Attribute> newAttributes = new ArrayList<>();
/*  99 */       if (rvaData.length > 2) {
/* 100 */         newAttributes
/* 101 */           .add(new RuntimeVisibleAnnotations(rvaIndex, rvaData.length, new DataInputStream(new ByteArrayInputStream(rvaData)), cp.getConstantPool()));
/*     */       }
/* 103 */       if (riaData.length > 2) {
/* 104 */         newAttributes.add(new RuntimeInvisibleAnnotations(riaIndex, riaData.length, new DataInputStream(new ByteArrayInputStream(riaData)), cp
/* 105 */               .getConstantPool()));
/*     */       }
/*     */       
/* 108 */       return newAttributes.<Attribute>toArray(Attribute.EMPTY_ARRAY);
/* 109 */     } catch (IOException e) {
/* 110 */       System.err.println("IOException whilst processing annotations");
/* 111 */       e.printStackTrace();
/*     */       
/* 113 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Attribute[] getParameterAnnotationAttributes(ConstantPoolGen cp, List<AnnotationEntryGen>[] vec) {
/* 122 */     int[] visCount = new int[vec.length];
/* 123 */     int totalVisCount = 0;
/* 124 */     int[] invisCount = new int[vec.length];
/* 125 */     int totalInvisCount = 0;
/*     */     try {
/* 127 */       for (int i = 0; i < vec.length; i++) {
/* 128 */         if (vec[i] != null) {
/* 129 */           for (AnnotationEntryGen element : vec[i]) {
/* 130 */             if (element.isRuntimeVisible()) {
/* 131 */               visCount[i] = visCount[i] + 1;
/* 132 */               totalVisCount++; continue;
/*     */             } 
/* 134 */             invisCount[i] = invisCount[i] + 1;
/* 135 */             totalInvisCount++;
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 141 */       ByteArrayOutputStream rvaBytes = new ByteArrayOutputStream();
/* 142 */       try (DataOutputStream rvaDos = new DataOutputStream(rvaBytes)) {
/* 143 */         rvaDos.writeByte(vec.length);
/* 144 */         for (int j = 0; j < vec.length; j++) {
/* 145 */           rvaDos.writeShort(visCount[j]);
/* 146 */           if (visCount[j] > 0) {
/* 147 */             for (AnnotationEntryGen element : vec[j]) {
/* 148 */               if (element.isRuntimeVisible()) {
/* 149 */                 element.dump(rvaDos);
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 156 */       ByteArrayOutputStream riaBytes = new ByteArrayOutputStream();
/* 157 */       try (DataOutputStream riaDos = new DataOutputStream(riaBytes)) {
/* 158 */         riaDos.writeByte(vec.length);
/* 159 */         for (int j = 0; j < vec.length; j++) {
/* 160 */           riaDos.writeShort(invisCount[j]);
/* 161 */           if (invisCount[j] > 0) {
/* 162 */             for (AnnotationEntryGen element : vec[j]) {
/* 163 */               if (!element.isRuntimeVisible()) {
/* 164 */                 element.dump(riaDos);
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/* 170 */       byte[] rvaData = rvaBytes.toByteArray();
/* 171 */       byte[] riaData = riaBytes.toByteArray();
/* 172 */       int rvaIndex = -1;
/* 173 */       int riaIndex = -1;
/* 174 */       if (totalVisCount > 0) {
/* 175 */         rvaIndex = cp.addUtf8("RuntimeVisibleParameterAnnotations");
/*     */       }
/* 177 */       if (totalInvisCount > 0) {
/* 178 */         riaIndex = cp.addUtf8("RuntimeInvisibleParameterAnnotations");
/*     */       }
/* 180 */       List<Attribute> newAttributes = new ArrayList<>();
/* 181 */       if (totalVisCount > 0) {
/* 182 */         newAttributes.add(new RuntimeVisibleParameterAnnotations(rvaIndex, rvaData.length, new DataInputStream(new ByteArrayInputStream(rvaData)), cp
/* 183 */               .getConstantPool()));
/*     */       }
/* 185 */       if (totalInvisCount > 0) {
/* 186 */         newAttributes.add(new RuntimeInvisibleParameterAnnotations(riaIndex, riaData.length, new DataInputStream(new ByteArrayInputStream(riaData)), cp
/* 187 */               .getConstantPool()));
/*     */       }
/* 189 */       return newAttributes.<Attribute>toArray(Attribute.EMPTY_ARRAY);
/* 190 */     } catch (IOException e) {
/* 191 */       System.err.println("IOException whilst processing parameter annotations");
/* 192 */       e.printStackTrace();
/*     */       
/* 194 */       return null;
/*     */     } 
/*     */   }
/*     */   public static AnnotationEntryGen read(DataInput dis, ConstantPoolGen cpool, boolean b) throws IOException {
/* 198 */     AnnotationEntryGen a = new AnnotationEntryGen(cpool);
/* 199 */     a.typeIndex = dis.readUnsignedShort();
/* 200 */     int elemValuePairCount = dis.readUnsignedShort();
/* 201 */     for (int i = 0; i < elemValuePairCount; i++) {
/* 202 */       int nidx = dis.readUnsignedShort();
/* 203 */       a.addElementNameValuePair(new ElementValuePairGen(nidx, ElementValueGen.readElementValue(dis, cpool), cpool));
/*     */     } 
/* 205 */     a.isRuntimeVisible(b);
/* 206 */     return a;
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
/*     */   public AnnotationEntryGen(AnnotationEntry a, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 224 */     this.cpool = cpool;
/* 225 */     if (copyPoolEntries) {
/* 226 */       this.typeIndex = cpool.addUtf8(a.getAnnotationType());
/*     */     } else {
/* 228 */       this.typeIndex = a.getAnnotationTypeIndex();
/*     */     } 
/* 230 */     this.isRuntimeVisible = a.isRuntimeVisible();
/* 231 */     this.evs = copyValues(a.getElementValuePairs(), cpool, copyPoolEntries);
/*     */   }
/*     */   
/*     */   private AnnotationEntryGen(ConstantPoolGen cpool) {
/* 235 */     this.cpool = cpool;
/*     */   }
/*     */   
/*     */   public AnnotationEntryGen(ObjectType type, List<ElementValuePairGen> elements, boolean vis, ConstantPoolGen cpool) {
/* 239 */     this.cpool = cpool;
/* 240 */     this.typeIndex = cpool.addUtf8(type.getSignature());
/* 241 */     this.evs = elements;
/* 242 */     this.isRuntimeVisible = vis;
/*     */   }
/*     */   
/*     */   public void addElementNameValuePair(ElementValuePairGen evp) {
/* 246 */     if (this.evs == null) {
/* 247 */       this.evs = new ArrayList<>();
/*     */     }
/* 249 */     this.evs.add(evp);
/*     */   }
/*     */   
/*     */   private List<ElementValuePairGen> copyValues(ElementValuePair[] in, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 253 */     List<ElementValuePairGen> out = new ArrayList<>();
/* 254 */     for (ElementValuePair nvp : in) {
/* 255 */       out.add(new ElementValuePairGen(nvp, cpool, copyPoolEntries));
/*     */     }
/* 257 */     return out;
/*     */   }
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/* 261 */     dos.writeShort(this.typeIndex);
/* 262 */     dos.writeShort(this.evs.size());
/* 263 */     for (ElementValuePairGen envp : this.evs) {
/* 264 */       envp.dump(dos);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotationEntry getAnnotation() {
/* 272 */     AnnotationEntry a = new AnnotationEntry(this.typeIndex, this.cpool.getConstantPool(), this.isRuntimeVisible);
/* 273 */     for (ElementValuePairGen element : this.evs) {
/* 274 */       a.addElementNameValuePair(element.getElementNameValuePair());
/*     */     }
/* 276 */     return a;
/*     */   }
/*     */   
/*     */   public int getTypeIndex() {
/* 280 */     return this.typeIndex;
/*     */   }
/*     */   
/*     */   public final String getTypeName() {
/* 284 */     return getTypeSignature();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getTypeSignature() {
/* 290 */     ConstantUtf8 utf8 = (ConstantUtf8)this.cpool.getConstant(this.typeIndex);
/* 291 */     return utf8.getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ElementValuePairGen> getValues() {
/* 298 */     return this.evs;
/*     */   }
/*     */   
/*     */   public boolean isRuntimeVisible() {
/* 302 */     return this.isRuntimeVisible;
/*     */   }
/*     */   
/*     */   private void isRuntimeVisible(boolean b) {
/* 306 */     this.isRuntimeVisible = b;
/*     */   }
/*     */   
/*     */   public String toShortString() {
/* 310 */     StringBuilder s = new StringBuilder();
/* 311 */     s.append("@").append(getTypeName()).append("(");
/* 312 */     for (int i = 0; i < this.evs.size(); i++) {
/* 313 */       s.append(this.evs.get(i));
/* 314 */       if (i + 1 < this.evs.size()) {
/* 315 */         s.append(",");
/*     */       }
/*     */     } 
/* 318 */     s.append(")");
/* 319 */     return s.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 324 */     StringBuilder s = new StringBuilder(32);
/* 325 */     s.append("AnnotationGen:[").append(getTypeName()).append(" #").append(this.evs.size()).append(" {");
/* 326 */     for (int i = 0; i < this.evs.size(); i++) {
/* 327 */       s.append(this.evs.get(i));
/* 328 */       if (i + 1 < this.evs.size()) {
/* 329 */         s.append(",");
/*     */       }
/*     */     } 
/* 332 */     s.append("}]");
/* 333 */     return s.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\AnnotationEntryGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */