/*     */ package com.moulberry.axiom.capabilities;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.buildertools.MirrorBuilderTool;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_9801;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BuildSymmetry
/*     */ {
/*  36 */   private static class_2338 symmetryPoint = null;
/*     */   private static boolean flipX = false;
/*     */   private static boolean flipY = false;
/*     */   private static boolean flipZ = false;
/*     */   private static boolean rotY = false;
/*     */   
/*     */   public static boolean isActive() {
/*  43 */     return (symmetryPoint != null && BuilderToolManager.selectedToolIs(MirrorBuilderTool.class));
/*     */   }
/*     */   
/*     */   public static void clear() {
/*  47 */     symmetryPoint = null;
/*  48 */     flipX = flipY = flipZ = rotY = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setSymmetryPoint(class_243 vec) {
/*  55 */     symmetryPoint = new class_2338((int)Math.round(vec.field_1352 * 2.0D), (int)Math.round(vec.field_1351 * 2.0D), (int)Math.round(vec.field_1350 * 2.0D));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static class_243 getSymmetryPoint() {
/*  61 */     if (symmetryPoint == null) return null; 
/*  62 */     return new class_243((symmetryPoint
/*  63 */         .method_10263() * 0.5F), (symmetryPoint
/*  64 */         .method_10264() * 0.5F), (symmetryPoint
/*  65 */         .method_10260() * 0.5F));
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean toggleRotY() {
/*  70 */     rotY = !rotY;
/*  71 */     return rotY;
/*     */   }
/*     */   
/*     */   public static boolean toggleFlipX() {
/*  75 */     flipX = !flipX;
/*  76 */     return flipX;
/*     */   }
/*     */   
/*     */   public static boolean toggleFlipY() {
/*  80 */     flipY = !flipY;
/*  81 */     return flipY;
/*     */   }
/*     */   
/*     */   public static boolean toggleFlipZ() {
/*  85 */     flipZ = !flipZ;
/*  86 */     return flipZ;
/*     */   }
/*     */   
/*     */   public static Map<class_2338, class_2680> applySymmetry(Map<class_2338, class_2680> original) {
/*  90 */     if (!isActive()) return original;
/*     */     
/*  92 */     Map<class_2338, class_2680> mirrored = new LinkedHashMap<>();
/*     */     
/*  94 */     if (!flipX && !flipY && !flipZ && !rotY) {
/*  95 */       return original;
/*     */     }
/*     */     
/*  98 */     boolean doFlipX = flipX;
/*  99 */     boolean doFlipY = flipY;
/* 100 */     boolean doFlipZ = flipZ;
/*     */     
/* 102 */     int symmX = symmetryPoint.method_10263();
/* 103 */     int symmY = symmetryPoint.method_10264();
/* 104 */     int symmZ = symmetryPoint.method_10260();
/*     */     
/* 106 */     if (rotY) {
/* 107 */       if (doFlipX && doFlipZ) {
/* 108 */         doFlipZ = false;
/*     */       }
/*     */ 
/*     */       
/* 112 */       if ((symmX + symmZ & 0x1) != 0) {
/* 113 */         if (Math.abs(symmZ) > Math.abs(symmX)) {
/* 114 */           symmZ = (int)(symmZ - Math.signum(symmZ));
/* 115 */         } else if (symmX != 0) {
/* 116 */           symmX = (int)(symmX - Math.signum(symmX));
/*     */         } 
/*     */       }
/*     */       
/* 120 */       for (Map.Entry<class_2338, class_2680> entry : original.entrySet()) {
/* 121 */         class_2338 pos = entry.getKey();
/*     */         
/* 123 */         int x = pos.method_10263();
/* 124 */         int z = pos.method_10260();
/*     */ 
/*     */         
/* 127 */         int newX = -Math.floorDiv(-(z * 2 - symmZ + symmX), 2);
/* 128 */         int newZ = Math.floorDiv(symmX + symmZ - x * 2 - 2, 2);
/* 129 */         if (newX != x || newZ != z) {
/* 130 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 131 */             mirrored.put(new class_2338(newX, pos.method_10264(), newZ), class_2246.field_10124.method_9564());
/*     */           } else {
/* 133 */             mirrored.putIfAbsent(new class_2338(newX, pos.method_10264(), newZ), BlockHelper.rotate(entry.getValue(), class_2470.field_11465));
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 138 */         newX = symmX - x - 1;
/* 139 */         newZ = symmZ - z - 1;
/* 140 */         if (newX != x || newZ != z) {
/* 141 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 142 */             mirrored.put(new class_2338(newX, pos.method_10264(), newZ), class_2246.field_10124.method_9564());
/*     */           } else {
/* 144 */             mirrored.putIfAbsent(new class_2338(newX, pos.method_10264(), newZ), BlockHelper.rotate(entry.getValue(), class_2470.field_11464));
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 149 */         newX = Math.floorDiv(symmZ + symmX - z * 2 - 2, 2);
/* 150 */         newZ = -Math.floorDiv(-(x * 2 - symmX + symmZ), 2);
/* 151 */         if (newX != x || newZ != z) {
/* 152 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 153 */             mirrored.put(new class_2338(newX, pos.method_10264(), newZ), class_2246.field_10124.method_9564()); continue;
/*     */           } 
/* 155 */           mirrored.putIfAbsent(new class_2338(newX, pos.method_10264(), newZ), BlockHelper.rotate(entry.getValue(), class_2470.field_11463));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 160 */     if (doFlipX) {
/* 161 */       if (!mirrored.isEmpty()) {
/* 162 */         mirrored.putAll(original);
/* 163 */         original = mirrored;
/* 164 */         mirrored = new LinkedHashMap<>();
/*     */       } 
/*     */       
/* 167 */       for (Map.Entry<class_2338, class_2680> entry : original.entrySet()) {
/* 168 */         class_2338 pos = entry.getKey();
/*     */         
/* 170 */         int x = pos.method_10263();
/* 171 */         int newX = symmX - x - 1;
/* 172 */         if (newX != x) {
/* 173 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 174 */             mirrored.put(new class_2338(newX, pos.method_10264(), pos.method_10260()), class_2246.field_10124.method_9564()); continue;
/*     */           } 
/* 176 */           mirrored.putIfAbsent(new class_2338(newX, pos.method_10264(), pos.method_10260()), BlockHelper.flipX(entry.getValue()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 181 */     if (doFlipZ) {
/* 182 */       if (!mirrored.isEmpty()) {
/* 183 */         mirrored.putAll(original);
/* 184 */         original = mirrored;
/* 185 */         mirrored = new LinkedHashMap<>();
/*     */       } 
/*     */       
/* 188 */       for (Map.Entry<class_2338, class_2680> entry : original.entrySet()) {
/* 189 */         class_2338 pos = entry.getKey();
/*     */         
/* 191 */         int z = pos.method_10260();
/* 192 */         int newZ = symmZ - z - 1;
/* 193 */         if (newZ != z) {
/* 194 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 195 */             mirrored.put(new class_2338(pos.method_10263(), pos.method_10264(), newZ), class_2246.field_10124.method_9564()); continue;
/*     */           } 
/* 197 */           mirrored.putIfAbsent(new class_2338(pos.method_10263(), pos.method_10264(), newZ), BlockHelper.flipZ(entry.getValue()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     if (doFlipY) {
/* 203 */       if (!mirrored.isEmpty()) {
/* 204 */         mirrored.putAll(original);
/* 205 */         original = mirrored;
/* 206 */         mirrored = new LinkedHashMap<>();
/*     */       } 
/*     */       
/* 209 */       for (Map.Entry<class_2338, class_2680> entry : original.entrySet()) {
/* 210 */         class_2338 pos = entry.getKey();
/*     */         
/* 212 */         int y = pos.method_10264();
/* 213 */         int newY = symmY - y - 1;
/* 214 */         if (newY != y) {
/* 215 */           if (((class_2680)entry.getValue()).method_26215()) {
/* 216 */             mirrored.put(new class_2338(pos.method_10263(), newY, pos.method_10260()), class_2246.field_10124.method_9564()); continue;
/*     */           } 
/* 218 */           mirrored.putIfAbsent(new class_2338(pos.method_10263(), newY, pos.method_10260()), BlockHelper.flipY(entry.getValue()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 224 */     mirrored.putAll(original);
/* 225 */     return mirrored;
/*     */   }
/*     */   
/*     */   public static void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/* 229 */     if (symmetryPoint != null && isActive()) {
/* 230 */       class_746 player = (class_310.method_1551()).field_1724;
/* 231 */       if (player == null) {
/* 232 */         clear();
/*     */         
/*     */         return;
/*     */       } 
/* 236 */       int symmetryRange = Axiom.configuration.builderTools.symmetryRange;
/* 237 */       if (player.method_5649((symmetryPoint.method_10263() * 0.5F), player.method_23318(), (symmetryPoint.method_10260() * 0.5F)) > (symmetryRange * symmetryRange)) {
/* 238 */         ChatUtils.warning("Build Symmetry disabled due to travelling more than " + symmetryRange + " blocks away");
/* 239 */         clear();
/*     */         
/*     */         return;
/*     */       } 
/* 243 */       if ((class_310.method_1551()).field_1690.field_1842)
/*     */         return; 
/* 245 */       matrices.method_22903();
/* 246 */       matrices.method_22904(symmetryPoint
/* 247 */           .method_10263() * 0.5D - 0.1D - (camera.method_19326()).field_1352, symmetryPoint
/* 248 */           .method_10264() * 0.5D - 0.1D - (camera.method_19326()).field_1351, symmetryPoint
/* 249 */           .method_10260() * 0.5D - 0.1D - (camera.method_19326()).field_1350);
/*     */       
/* 251 */       RenderHelper.tryApplyModelViewMatrix();
/*     */       
/* 253 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*     */       
/* 255 */       Matrix4f pose = matrices.method_23760().method_23761();
/*     */       
/* 257 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27379, class_290.field_1576);
/*     */       
/* 259 */       if (!flipX && !flipY && !flipZ && !rotY) {
/* 260 */         Shapes.shadedBoxTriangles(bufferBuilder, pose, 0.2F, 0.2F, 0.2F, -6250336);
/*     */       } else {
/* 262 */         Shapes.shadedBoxTriangles(bufferBuilder, pose, 0.2F, 0.2F, 0.2F, -256);
/*     */       } 
/*     */       
/* 265 */       if (flipX) {
/* 266 */         class_243 base = new class_243(0.5D, 0.10000000149011612D, 0.10000000149011612D);
/* 267 */         class_243 tip = new class_243(0.800000011920929D, 0.10000000149011612D, 0.10000000149011612D);
/* 268 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 0, 0.2F, -65536);
/*     */         
/* 270 */         base = new class_243(-0.30000001192092896D, 0.10000000149011612D, 0.10000000149011612D);
/* 271 */         tip = new class_243(-0.6000000238418579D, 0.10000000149011612D, 0.10000000149011612D);
/* 272 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 0, 0.2F, -65536);
/*     */       } 
/*     */       
/* 275 */       if (flipY) {
/* 276 */         class_243 base = new class_243(0.10000000149011612D, 0.5D, 0.10000000149011612D);
/* 277 */         class_243 tip = new class_243(0.10000000149011612D, 0.800000011920929D, 0.10000000149011612D);
/* 278 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 1, 0.2F, -16711936);
/*     */         
/* 280 */         base = new class_243(0.10000000149011612D, -0.30000001192092896D, 0.10000000149011612D);
/* 281 */         tip = new class_243(0.10000000149011612D, -0.6000000238418579D, 0.10000000149011612D);
/* 282 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 1, 0.2F, -16711936);
/*     */       } 
/*     */       
/* 285 */       if (flipZ) {
/* 286 */         class_243 base = new class_243(0.10000000149011612D, 0.10000000149011612D, 0.5D);
/* 287 */         class_243 tip = new class_243(0.10000000149011612D, 0.10000000149011612D, 0.800000011920929D);
/* 288 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 2, 0.2F, -16776961);
/*     */         
/* 290 */         base = new class_243(0.10000000149011612D, 0.10000000149011612D, -0.30000001192092896D);
/* 291 */         tip = new class_243(0.10000000149011612D, 0.10000000149011612D, -0.6000000238418579D);
/* 292 */         Shapes.shadedCone(bufferBuilder, pose, base, tip, 2, 0.2F, -16776961);
/*     */       } 
/*     */       
/* 295 */       AxiomRenderer.setShaderColour(0.8F, 0.8F, 0.8F, 0.5F);
/* 296 */       class_9801 box = bufferBuilder.method_60794();
/* 297 */       AxiomRenderer.renderPipeline(AxiomRenderPipelines.POSITION_COLOR_IGNORE_DEPTH, null, box, false);
/*     */       
/* 299 */       if (rotY) {
/* 300 */         bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 301 */         RenderSystem.lineWidth(2.0F);
/*     */         
/* 303 */         float lastX = 0.0F;
/* 304 */         float lastZ = 0.0F;
/* 305 */         for (int i = 0; i <= 36; i++) {
/* 306 */           double angle = Math.toRadians((i * 10));
/* 307 */           double sin = Math.sin(angle);
/* 308 */           double cos = Math.cos(angle);
/* 309 */           float x = (float)sin * 0.35F;
/* 310 */           float z = (float)cos * 0.35F;
/*     */           
/* 312 */           if (i > 0) {
/* 313 */             float nx = x - lastX;
/* 314 */             float nz = z - lastZ;
/* 315 */             float norm = 1.0F / (float)Math.sqrt((nx * nx + nz * nz));
/* 316 */             nx *= norm;
/* 317 */             nz *= norm;
/*     */             
/* 319 */             bufferBuilder.method_22918(pose, lastX + 0.1F, 0.1F, lastZ + 0.1F).method_39415(-16711936)
/* 320 */               .method_60831(matrices.method_23760(), nx, 0.0F, nz);
/* 321 */             bufferBuilder.method_22918(pose, x + 0.1F, 0.1F, z + 0.1F).method_39415(-16711936)
/* 322 */               .method_60831(matrices.method_23760(), nx, 0.0F, nz);
/*     */             
/* 324 */             bufferBuilder.method_22918(pose, lastX * 0.8F + 0.1F, 0.1F, lastZ * 0.8F + 0.1F).method_39415(-16711936)
/* 325 */               .method_60831(matrices.method_23760(), nx, 0.0F, nz);
/* 326 */             bufferBuilder.method_22918(pose, x * 0.8F + 0.1F, 0.1F, z * 0.8F + 0.1F).method_39415(-16711936)
/* 327 */               .method_60831(matrices.method_23760(), nx, 0.0F, nz);
/*     */           } 
/*     */           
/* 330 */           lastX = x;
/* 331 */           lastZ = z;
/*     */         } 
/*     */         
/* 334 */         class_9801 meshData = bufferBuilder.method_60794();
/*     */         
/* 336 */         AxiomRenderer.setShaderColour(0.8F, 0.8F, 0.8F, 0.5F);
/* 337 */         AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/* 338 */         AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 339 */         AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, true);
/*     */       } 
/*     */ 
/*     */       
/* 343 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 344 */       AxiomRenderer.renderPipeline(AxiomRenderPipelines.POSITION_COLOR, null, box, true);
/*     */       
/* 346 */       matrices.method_22909();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\BuildSymmetry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */