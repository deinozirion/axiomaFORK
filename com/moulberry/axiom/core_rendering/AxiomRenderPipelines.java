/*     */ package com.moulberry.axiom.core_rendering;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import net.minecraft.class_3673;
/*     */ 
/*     */ 
/*     */ public class AxiomRenderPipelines
/*     */ {
/*   9 */   public static Class<?>[] INIT_CLASSES = new Class[] { GlStateManager.class, class_3673.class };
/*     */   
/*  11 */   public static AxiomRenderPipeline BLIT = new AxiomRenderPipeline("blit", AxiomShader.BLIT_SCREEN_OLD);
/*     */   static {
/*  13 */     BLIT.depthTest = false;
/*  14 */     BLIT.cull = false;
/*     */   }
/*     */   
/*  17 */   public static AxiomRenderPipeline BLIT_NO_BLEND = new AxiomRenderPipeline("blit_no_blend", AxiomShader.BLIT_SCREEN_OLD);
/*     */   static {
/*  19 */     BLIT_NO_BLEND.depthTest = false;
/*  20 */     BLIT_NO_BLEND.cull = false;
/*  21 */     BLIT_NO_BLEND.blend = false;
/*     */   }
/*     */   
/*  24 */   public static AxiomRenderPipeline BLIT_ONE_ONE_MINUS_SRC_ALPHA = new AxiomRenderPipeline("blit_one_one_minus_src_alpha", AxiomShader.BLIT_SCREEN_OLD);
/*     */   static {
/*  26 */     BLIT_ONE_ONE_MINUS_SRC_ALPHA.depthTest = false;
/*  27 */     BLIT_ONE_ONE_MINUS_SRC_ALPHA.cull = false;
/*  28 */     BLIT_ONE_ONE_MINUS_SRC_ALPHA.blendFunction = AxiomBlending.ONE_ONE_MINUS_SRC_ALPHA;
/*     */   }
/*     */   
/*  31 */   public static AxiomRenderPipeline LINES_IGNORE_DEPTH = new AxiomRenderPipeline("lines_ignore_depth", AxiomShader.LINES);
/*     */   static {
/*  33 */     LINES_IGNORE_DEPTH.depthTest = false;
/*  34 */     LINES_IGNORE_DEPTH.cull = false;
/*  35 */     LINES_IGNORE_DEPTH.lineWidth = 2.0F;
/*     */   }
/*     */   
/*  38 */   public static AxiomRenderPipeline LINES_WITHOUT_WRITE_DEPTH = new AxiomRenderPipeline("lines_without_write_depth", AxiomShader.LINES);
/*     */   static {
/*  40 */     LINES_WITHOUT_WRITE_DEPTH.lineWidth = 2.0F;
/*  41 */     LINES_WITHOUT_WRITE_DEPTH.cull = false;
/*  42 */     LINES_WITHOUT_WRITE_DEPTH.depthWrite = false;
/*     */   }
/*     */   
/*  45 */   public static AxiomRenderPipeline LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET = new AxiomRenderPipeline("lines_without_write_depth_with_offset", AxiomShader.LINES);
/*     */   static {
/*  47 */     LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET.lineWidth = 2.0F;
/*  48 */     LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET.cull = false;
/*  49 */     LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET.depthWrite = false;
/*  50 */     LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET.polygonOffset = -2.0F;
/*     */   }
/*     */   
/*  53 */   public static AxiomRenderPipeline LINES_IGNORE_DEPTH_WITH_CUSTOM_WIDTH = new AxiomRenderPipeline("lines_ignore_depth_with_custom_width", AxiomShader.LINES);
/*     */   static {
/*  55 */     LINES_IGNORE_DEPTH_WITH_CUSTOM_WIDTH.depthTest = false;
/*  56 */     LINES_IGNORE_DEPTH_WITH_CUSTOM_WIDTH.cull = false;
/*     */   }
/*     */   
/*  59 */   public static AxiomRenderPipeline LINES_WITH_CUSTOM_WIDTH = new AxiomRenderPipeline("lines_with_custom_width", AxiomShader.LINES);
/*     */   static {
/*  61 */     LINES_WITH_CUSTOM_WIDTH.depthWrite = false;
/*  62 */     LINES_WITH_CUSTOM_WIDTH.cull = false;
/*     */   }
/*     */   
/*  65 */   public static AxiomRenderPipeline POSITION_COLOR = new AxiomRenderPipeline("position_color", AxiomShader.POSITION_COLOR);
/*  66 */   public static AxiomRenderPipeline POSITION_TEX = new AxiomRenderPipeline("position_tex", AxiomShader.POSITION_TEX);
/*     */   
/*  68 */   public static AxiomRenderPipeline POSITION_COLOR_POLYGON_OFFSET = new AxiomRenderPipeline("position_color_polygon_offset", AxiomShader.POSITION_COLOR);
/*     */   static {
/*  70 */     POSITION_COLOR_POLYGON_OFFSET.polygonOffset = -1.0F;
/*     */   }
/*     */   
/*  73 */   public static AxiomRenderPipeline POSITION_TEX_COLOR = new AxiomRenderPipeline("position_tex_color", AxiomShader.POSITION_TEX_COLOR);
/*     */   
/*  75 */   public static AxiomRenderPipeline AXIOM_BLOCK = new AxiomRenderPipeline("axiom_block", AxiomShader.AXIOM_BLOCK);
/*     */   
/*  77 */   public static AxiomRenderPipeline AXIOM_BLOCK_WITH_OFFSET = new AxiomRenderPipeline("axiom_block_with_offset", AxiomShader.AXIOM_BLOCK);
/*     */   static {
/*  79 */     AXIOM_BLOCK_WITH_OFFSET.polygonOffset = -2.0F;
/*     */   }
/*     */   
/*  82 */   public static AxiomRenderPipeline POSITION_COLOR_IGNORE_DEPTH = new AxiomRenderPipeline("position_color_ignore_depth", AxiomShader.POSITION_COLOR);
/*     */   static {
/*  84 */     POSITION_COLOR_IGNORE_DEPTH.depthTest = false;
/*     */   }
/*     */   
/*  87 */   public static AxiomRenderPipeline POSITION_COLOR_WITHOUT_WRITE_DEPTH = new AxiomRenderPipeline("position_color_without_write_depth", AxiomShader.POSITION_COLOR);
/*     */   static {
/*  89 */     POSITION_COLOR_WITHOUT_WRITE_DEPTH.depthWrite = false;
/*     */   }
/*     */   
/*  92 */   public static AxiomRenderPipeline IMAGE_ANNOTATION_PIPELINE = new AxiomRenderPipeline("image_annotation_pipeline", AxiomShader.POSITION_TEX);
/*     */   static {
/*  94 */     IMAGE_ANNOTATION_PIPELINE.cull = false;
/*  95 */     IMAGE_ANNOTATION_PIPELINE.polygonOffset = -1.0F;
/*  96 */     IMAGE_ANNOTATION_PIPELINE.disableFog = true;
/*     */   }
/*     */   
/*  99 */   public static AxiomRenderPipeline LINE_ANNOTATION_PIPELINE = new AxiomRenderPipeline("line_annotation_pipeline", AxiomShader.LINES);
/*     */   static {
/* 101 */     LINE_ANNOTATION_PIPELINE.cull = false;
/* 102 */     LINE_ANNOTATION_PIPELINE.polygonOffset = -1.0F;
/* 103 */     LINE_ANNOTATION_PIPELINE.disableFog = true;
/*     */   }
/*     */   
/* 106 */   public static AxiomRenderPipeline GIZMO_LINES = new AxiomRenderPipeline("gizmo_lines", AxiomShader.LINES);
/*     */   static {
/* 108 */     GIZMO_LINES.blendFunction = AxiomBlending.ONE_ZERO;
/* 109 */     GIZMO_LINES.depthFunc = 519;
/* 110 */     GIZMO_LINES.cull = false;
/* 111 */     GIZMO_LINES.disableFog = true;
/*     */   }
/*     */   
/* 114 */   public static AxiomRenderPipeline GIZMO_POSITION_COLOR = new AxiomRenderPipeline("gizmo_position_color", AxiomShader.POSITION_COLOR);
/*     */   static {
/* 116 */     GIZMO_POSITION_COLOR.blendFunction = AxiomBlending.ONE_ZERO;
/* 117 */     GIZMO_POSITION_COLOR.depthFunc = 519;
/* 118 */     GIZMO_POSITION_COLOR.cull = false;
/* 119 */     GIZMO_POSITION_COLOR.disableFog = true;
/*     */   }
/*     */   
/* 122 */   public static AxiomRenderPipeline GIZMO_POSITION_COLOR_WITH_BLENDING = new AxiomRenderPipeline("gizmo_position_color_with_blending", AxiomShader.POSITION_COLOR);
/*     */   static {
/* 124 */     GIZMO_POSITION_COLOR_WITH_BLENDING.depthFunc = 519;
/* 125 */     GIZMO_POSITION_COLOR_WITH_BLENDING.disableFog = true;
/*     */   }
/*     */   
/* 128 */   public static AxiomRenderPipeline BIOME_OVERLAY_PIPELINE = new AxiomRenderPipeline("biome_overlay_pipeline", AxiomShader.BIOME_OVERLAY);
/*     */   static {
/* 130 */     BIOME_OVERLAY_PIPELINE.blendFunction = AxiomBlending.ONE_ZERO;
/*     */   }
/*     */   
/* 133 */   public static AxiomRenderPipeline COLLISION_MESH_OVERLAY_PIPELINE = new AxiomRenderPipeline("collision_mesh_overlay_pipeline", AxiomShader.COLLISION_MESH_OVERLAY);
/*     */   static {
/* 135 */     COLLISION_MESH_OVERLAY_PIPELINE.blendFunction = AxiomBlending.ONE_ZERO;
/*     */   }
/*     */   
/* 138 */   public static AxiomRenderPipeline BRIGHTEN_LIGHT_TEXTURE_PIPELINE = new AxiomRenderPipeline("brighten_light_texture_pipeline", AxiomShader.BRIGHTEN_LIGHT_TEXTURE);
/*     */   static {
/* 140 */     BRIGHTEN_LIGHT_TEXTURE_PIPELINE.depthTest = false;
/* 141 */     BRIGHTEN_LIGHT_TEXTURE_PIPELINE.cull = false;
/*     */   }
/*     */   
/* 144 */   public static AxiomRenderPipeline EFFECT_RENDERER_NORMAL_PIPELINE = new AxiomRenderPipeline("effect_renderer_depth_pipeline", AxiomShader.POSITION_COLOR);
/*     */   static {
/* 146 */     EFFECT_RENDERER_NORMAL_PIPELINE.polygonOffset = -4.0F;
/*     */   }
/*     */   
/* 149 */   public static AxiomRenderPipeline EFFECT_RENDERER_RED_INVERSE_DEPTH = new AxiomRenderPipeline("effect_renderer_red_inverse_depth", AxiomShader.POSITION_COLOR);
/*     */   static {
/* 151 */     EFFECT_RENDERER_RED_INVERSE_DEPTH.polygonOffset = -4.0F;
/* 152 */     EFFECT_RENDERER_RED_INVERSE_DEPTH.depthWrite = false;
/* 153 */     EFFECT_RENDERER_RED_INVERSE_DEPTH.cullFace = 1028;
/* 154 */     EFFECT_RENDERER_RED_INVERSE_DEPTH.depthFunc = 516;
/*     */   }
/*     */   
/* 157 */   public static AxiomRenderPipeline EFFECT_RENDERER_BLUE_BACK = new AxiomRenderPipeline("effect_renderer_blue_back", AxiomShader.POSITION_COLOR);
/*     */   static {
/* 159 */     EFFECT_RENDERER_BLUE_BACK.polygonOffset = -4.0F;
/* 160 */     EFFECT_RENDERER_BLUE_BACK.cullFace = 1028;
/*     */   }
/*     */   
/* 163 */   public static AxiomRenderPipeline EFFECT_RENDERER_OUTLINE = new AxiomRenderPipeline("effect_renderer_outline", AxiomShader.POSITION_COLOR_NO_VERTEX_COLOR);
/*     */   static {
/* 165 */     EFFECT_RENDERER_OUTLINE.polygonOffset = -4.0F;
/* 166 */     EFFECT_RENDERER_OUTLINE.depthTest = false;
/*     */   }
/*     */   
/* 169 */   public static AxiomRenderPipeline OUTLINE_WITH_DEPTH = new AxiomRenderPipeline("outline_with_depth", AxiomShader.POSITION_COLOR_NO_VERTEX_COLOR);
/*     */   static {
/* 171 */     OUTLINE_WITH_DEPTH.polygonOffset = -4.0F;
/*     */   }
/*     */   
/* 174 */   public static AxiomRenderPipeline TERRAIN_SOLID_PIPELINE = new AxiomRenderPipeline("terrain_solid_pipeline", AxiomShader.TERRAIN_SOLID);
/*     */   static {
/* 176 */     TERRAIN_SOLID_PIPELINE.blend = false;
/* 177 */     TERRAIN_SOLID_PIPELINE.useLightLayer = true;
/*     */   }
/*     */   
/* 180 */   public static AxiomRenderPipeline TERRAIN_CUTOUT_MIPPED_PIPELINE = new AxiomRenderPipeline("terrain_cutout_mipped_pipeline", AxiomShader.TERRAIN_CUTOUT_MIPPED);
/*     */   static {
/* 182 */     TERRAIN_CUTOUT_MIPPED_PIPELINE.alphaCutout = 0.5F;
/* 183 */     TERRAIN_CUTOUT_MIPPED_PIPELINE.blend = false;
/* 184 */     TERRAIN_CUTOUT_MIPPED_PIPELINE.useLightLayer = true;
/*     */   }
/*     */   
/* 187 */   public static AxiomRenderPipeline TERRAIN_CUTOUT_PIPELINE = new AxiomRenderPipeline("terrain_cutout_pipeline", AxiomShader.TERRAIN_CUTOUT);
/*     */   static {
/* 189 */     TERRAIN_CUTOUT_PIPELINE.alphaCutout = 0.1F;
/* 190 */     TERRAIN_CUTOUT_PIPELINE.blend = false;
/* 191 */     TERRAIN_CUTOUT_PIPELINE.useLightLayer = true;
/*     */   }
/*     */   
/* 194 */   public static AxiomRenderPipeline TERRAIN_TRANSLUCENT_PIPELINE = new AxiomRenderPipeline("terrain_translucent_pipeline", AxiomShader.TERRAIN_TRANSLUCENT);
/*     */   static {
/* 196 */     TERRAIN_TRANSLUCENT_PIPELINE.useLightLayer = true;
/*     */   }
/*     */   
/* 199 */   public static AxiomRenderPipeline TERRAIN_TRIPWIRE_PIPELINE = new AxiomRenderPipeline("terrain_tripwire_pipeline", AxiomShader.TERRAIN_TRIPWIRE);
/*     */   static {
/* 201 */     TERRAIN_TRIPWIRE_PIPELINE.alphaCutout = 0.1F;
/* 202 */     TERRAIN_TRIPWIRE_PIPELINE.useLightLayer = true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomRenderPipelines.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */