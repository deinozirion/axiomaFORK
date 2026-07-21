/*     */ package com.moulberry.axiom.brush_shapes;
/*     */ 
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public interface SphereBrushShape
/*     */   extends BrushShape {
/*     */   static SphereBrushShape create(int radius) {
/*  10 */     return new SimpleSphereBrushShape(radius);
/*     */   }
/*     */   
/*     */   static SphereBrushShape create(int radiusX, int radiusY, int radiusZ) {
/*  14 */     if (radiusX == radiusY && radiusX == radiusZ) {
/*  15 */       return create(radiusX);
/*     */     }
/*  17 */     return new SeparateSphereBrushShape(radiusX, radiusY, radiusZ);
/*     */   }
/*     */ 
/*     */   
/*     */   static SphereBrushShape create(int radiusX, int radiusY, int radiusZ, Quaternionf quaternionf) {
/*  22 */     if (radiusX == radiusY && radiusX == radiusZ)
/*  23 */       return create(radiusX); 
/*  24 */     if (BrushShape.isQuaternionIdentity(quaternionf)) {
/*  25 */       return create(radiusX, radiusY, radiusZ);
/*     */     }
/*  27 */     return new RotatedSphereBrushShape(radiusX, radiusY, radiusZ, quaternionf);
/*     */   }
/*     */   
/*     */   public static final class SimpleSphereBrushShape
/*     */     implements SphereBrushShape {
/*     */     private final int maxRadiusSq;
/*     */     private final float invMaxRadiusSq;
/*     */     private final Box boundingBox;
/*     */     
/*     */     public SimpleSphereBrushShape(int radius) {
/*  37 */       this.maxRadiusSq = radius * radius + radius;
/*  38 */       this.invMaxRadiusSq = 1.0F / this.maxRadiusSq;
/*  39 */       this.boundingBox = new Box(-radius, -radius, -radius, radius, radius, radius);
/*     */     }
/*     */ 
/*     */     
/*     */     public Box boundingBox() {
/*  44 */       return this.boundingBox;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInsideShape(int x, int y, int z) {
/*  49 */       return (x * x + y * y + z * z <= this.maxRadiusSq);
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdfSq(int x, int y, int z) {
/*  54 */       return (x * x + y * y + z * z) * this.invMaxRadiusSq;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/*  59 */       if (this == o) return true; 
/*  60 */       if (o == null || getClass() != o.getClass()) return false;
/*     */       
/*  62 */       SimpleSphereBrushShape that = (SimpleSphereBrushShape)o;
/*  63 */       return (this.maxRadiusSq == that.maxRadiusSq);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  68 */       return this.maxRadiusSq;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class SeparateSphereBrushShape implements SphereBrushShape {
/*     */     private final float invMaxRadiusSqX;
/*     */     private final float invMaxRadiusSqY;
/*     */     private final float invMaxRadiusSqZ;
/*     */     private final Box boundingBox;
/*     */     
/*     */     public SeparateSphereBrushShape(int radiusX, int radiusY, int radiusZ) {
/*  79 */       this.boundingBox = new Box(-radiusX, -radiusY, -radiusZ, radiusX, radiusY, radiusZ);
/*     */       
/*  81 */       float invMaxRadiusSqX = 1.0F / (radiusX * radiusX + radiusX);
/*  82 */       float invMaxRadiusSqY = 1.0F / (radiusY * radiusY + radiusY);
/*  83 */       float invMaxRadiusSqZ = 1.0F / (radiusZ * radiusZ + radiusZ);
/*  84 */       if (!Float.isFinite(invMaxRadiusSqX)) invMaxRadiusSqX = Float.MAX_VALUE; 
/*  85 */       if (!Float.isFinite(invMaxRadiusSqY)) invMaxRadiusSqY = Float.MAX_VALUE; 
/*  86 */       if (!Float.isFinite(invMaxRadiusSqZ)) invMaxRadiusSqZ = Float.MAX_VALUE; 
/*  87 */       this.invMaxRadiusSqX = invMaxRadiusSqX;
/*  88 */       this.invMaxRadiusSqY = invMaxRadiusSqY;
/*  89 */       this.invMaxRadiusSqZ = invMaxRadiusSqZ;
/*     */     }
/*     */ 
/*     */     
/*     */     public Box boundingBox() {
/*  94 */       return this.boundingBox;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInsideShape(int x, int y, int z) {
/*  99 */       return ((x * x) * this.invMaxRadiusSqX + (y * y) * this.invMaxRadiusSqY + (z * z) * this.invMaxRadiusSqZ <= 1.0F);
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdfSq(int x, int y, int z) {
/* 104 */       return (x * x) * this.invMaxRadiusSqX + (y * y) * this.invMaxRadiusSqY + (z * z) * this.invMaxRadiusSqZ;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/* 109 */       if (this == o) return true; 
/* 110 */       if (o == null || getClass() != o.getClass()) return false;
/*     */       
/* 112 */       SeparateSphereBrushShape that = (SeparateSphereBrushShape)o;
/*     */       
/* 114 */       if (Float.compare(that.invMaxRadiusSqX, this.invMaxRadiusSqX) != 0) return false; 
/* 115 */       if (Float.compare(that.invMaxRadiusSqY, this.invMaxRadiusSqY) != 0) return false; 
/* 116 */       return (Float.compare(that.invMaxRadiusSqZ, this.invMaxRadiusSqZ) == 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 121 */       int result = (this.invMaxRadiusSqX != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqX) : 0;
/* 122 */       result = 31 * result + ((this.invMaxRadiusSqY != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqY) : 0);
/* 123 */       result = 31 * result + ((this.invMaxRadiusSqZ != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqZ) : 0);
/* 124 */       return result;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class RotatedSphereBrushShape implements SphereBrushShape {
/*     */     private final float invRadiusSqX;
/*     */     private final float invRadiusSqY;
/*     */     private final float invRadiusSqZ;
/*     */     private final Box boundingBox;
/*     */     private final Quaternionf quaternionf;
/* 134 */     private final Vector3f tempVector = new Vector3f();
/*     */     
/*     */     public RotatedSphereBrushShape(int radiusX, int radiusY, int radiusZ, Quaternionf quaternionf) {
/* 137 */       int minX = 0;
/* 138 */       int minY = 0;
/* 139 */       int minZ = 0;
/* 140 */       int maxX = 0;
/* 141 */       int maxY = 0;
/* 142 */       int maxZ = 0;
/*     */       
/* 144 */       Vector3f vector3f = new Vector3f();
/* 145 */       for (int x = -1; x <= 1; x += 2) {
/* 146 */         for (int y = -1; y <= 1; y += 2) {
/* 147 */           for (int z = -1; z <= 1; z += 2) {
/* 148 */             vector3f.set((radiusX * x), (radiusY * y), (radiusZ * z));
/* 149 */             quaternionf.transformInverse(vector3f);
/*     */             
/* 151 */             if (vector3f.x < 0.0F) {
/* 152 */               minX = Math.min(minX, (int)Math.floor(vector3f.x));
/*     */             } else {
/* 154 */               maxX = Math.max(maxX, (int)Math.ceil(vector3f.x));
/*     */             } 
/* 156 */             if (vector3f.y < 0.0F) {
/* 157 */               minY = Math.min(minY, (int)Math.floor(vector3f.y));
/*     */             } else {
/* 159 */               maxY = Math.max(maxY, (int)Math.ceil(vector3f.y));
/*     */             } 
/* 161 */             if (vector3f.z < 0.0F) {
/* 162 */               minZ = Math.min(minZ, (int)Math.floor(vector3f.z));
/*     */             } else {
/* 164 */               maxZ = Math.max(maxZ, (int)Math.ceil(vector3f.z));
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 170 */       this.boundingBox = new Box(minX, minY, minZ, maxX, maxY, maxZ);
/* 171 */       this.quaternionf = quaternionf;
/*     */       
/* 173 */       float invRadiusSqX = 1.0F / (radiusX * radiusX + radiusX);
/* 174 */       float invRadiusSqY = 1.0F / (radiusY * radiusY + radiusY);
/* 175 */       float invRadiusSqZ = 1.0F / (radiusZ * radiusZ + radiusZ);
/* 176 */       if (!Float.isFinite(invRadiusSqX)) invRadiusSqX = Float.MAX_VALUE; 
/* 177 */       if (!Float.isFinite(invRadiusSqY)) invRadiusSqY = Float.MAX_VALUE; 
/* 178 */       if (!Float.isFinite(invRadiusSqZ)) invRadiusSqZ = Float.MAX_VALUE; 
/* 179 */       this.invRadiusSqX = invRadiusSqX;
/* 180 */       this.invRadiusSqY = invRadiusSqY;
/* 181 */       this.invRadiusSqZ = invRadiusSqZ;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Box boundingBox() {
/* 187 */       return this.boundingBox;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInsideShape(int x, int y, int z) {
/* 192 */       this.tempVector.set(x, y, z);
/* 193 */       this.quaternionf.transform(this.tempVector);
/*     */       
/* 195 */       float rx = this.tempVector.x;
/* 196 */       float ry = this.tempVector.y;
/* 197 */       float rz = this.tempVector.z;
/*     */       
/* 199 */       return (rx * rx * this.invRadiusSqX + ry * ry * this.invRadiusSqY + rz * rz * this.invRadiusSqZ <= 1.0F);
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdfSq(int x, int y, int z) {
/* 204 */       this.tempVector.set(x, y, z);
/* 205 */       this.quaternionf.transform(this.tempVector);
/*     */       
/* 207 */       float rx = this.tempVector.x;
/* 208 */       float ry = this.tempVector.y;
/* 209 */       float rz = this.tempVector.z;
/*     */       
/* 211 */       return rx * rx * this.invRadiusSqX + ry * ry * this.invRadiusSqY + rz * rz * this.invRadiusSqZ;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/* 216 */       if (this == o) return true; 
/* 217 */       if (o == null || getClass() != o.getClass()) return false;
/*     */       
/* 219 */       RotatedSphereBrushShape that = (RotatedSphereBrushShape)o;
/*     */       
/* 221 */       if (Float.compare(that.invRadiusSqX, this.invRadiusSqX) != 0) return false; 
/* 222 */       if (Float.compare(that.invRadiusSqY, this.invRadiusSqY) != 0) return false; 
/* 223 */       if (Float.compare(that.invRadiusSqZ, this.invRadiusSqZ) != 0) return false; 
/* 224 */       return this.quaternionf.equals(that.quaternionf);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 229 */       int result = (this.invRadiusSqX != 0.0F) ? Float.floatToIntBits(this.invRadiusSqX) : 0;
/* 230 */       result = 31 * result + ((this.invRadiusSqY != 0.0F) ? Float.floatToIntBits(this.invRadiusSqY) : 0);
/* 231 */       result = 31 * result + ((this.invRadiusSqZ != 0.0F) ? Float.floatToIntBits(this.invRadiusSqZ) : 0);
/* 232 */       result = 31 * result + this.quaternionf.hashCode();
/* 233 */       return result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\SphereBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */