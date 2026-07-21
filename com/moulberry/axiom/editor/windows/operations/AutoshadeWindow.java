/*     */ package com.moulberry.axiom.editor.windows.operations;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.operations.AutoshadeOperation;
/*     */ import com.moulberry.axiom.operations.AutoshadeShading;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.utils.BlockWithFloat;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImFloat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ public class AutoshadeWindow
/*     */ {
/*     */   private static boolean sunShade = true;
/*  45 */   private static final int[] sunShadePositionType = new int[] { 0 };
/*  46 */   private static final List<ImFloat> customSunPositions = new ArrayList<>();
/*  47 */   private static final float[] sunYawRadians = new float[] { 0.7853982F };
/*  48 */   private static final float[] sunPitchRadians = new float[] { 0.7853982F };
/*     */   
/*     */   private static boolean ambientShade = true;
/*     */   
/*  52 */   private static final float[] globalIllumination = new float[] { 0.5F };
/*  53 */   private static final float[] dither = new float[] { 0.1F };
/*     */   
/*  55 */   private static int paletteFlags = BlockColourMap.FLAG_SOLID | BlockColourMap.FLAG_OPAQUE | BlockColourMap.FLAG_FULL_CUBE | BlockColourMap.FLAG_NO_TILE_ENTITIES;
/*     */   
/*  57 */   private static final int[] paletteMode = new int[] { 0 };
/*     */   
/*  59 */   private static final List<BlockWithFloat> blockPercentages = new ArrayList<>();
/*  60 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*  62 */   private static final PresetWidget presetWidget = new PresetWidget(AutoshadeWindow::loadSettings, AutoshadeWindow::writeSettings, "autoshade");
/*     */ 
/*     */   
/*     */   static {
/*  66 */     blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_37576.method_9564(), new float[] { 25.0F }, null));
/*  67 */     blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_28888.method_9564(), new float[] { 25.0F }, null));
/*  68 */     blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_27165.method_9564(), new float[] { 25.0F }, null));
/*  69 */     blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10115.method_9564(), new float[] { 25.0F }, null));
/*     */   }
/*     */   
/*     */   public static void render() {
/*  73 */     if (!EditorWindowType.AUTOSHADE.isOpen()) {
/*     */       return;
/*     */     }
/*     */     
/*  77 */     if (EditorWindowType.AUTOSHADE.begin("###Autoshade", true)) {
/*  78 */       boolean changed = false;
/*     */       
/*  80 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.window.autoshade.sun_shading"));
/*  81 */       if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.sun"), sunShade)) {
/*  82 */         sunShade = !sunShade;
/*  83 */         changed = true;
/*     */       } 
/*  85 */       if (sunShade) {
/*  86 */         changed |= ImGuiHelper.combo("From", sunShadePositionType, new String[] { "Player Position", "Custom Positions", "Sun Angle" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  92 */         if (sunShadePositionType[0] == 1) {
/*  93 */           if (customSunPositions.isEmpty()) {
/*  94 */             class_1297 camera = class_310.method_1551().method_1560();
/*  95 */             if (camera != null) {
/*  96 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23317() * 10.0D) / 10.0F));
/*  97 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23318() * 10.0D) / 10.0F));
/*  98 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23321() * 10.0D) / 10.0F));
/*  99 */               customSunPositions.add(new ImFloat(1.0F));
/*     */             } 
/*     */           } 
/*     */           
/* 103 */           if (ImGui.beginTable("##CustomSunPositionsTable", 5, 32768)) {
/* 104 */             ImGui.tableNextColumn();
/* 105 */             ImGui.text("X");
/* 106 */             ImGui.tableNextColumn();
/* 107 */             ImGui.text("Y");
/* 108 */             ImGui.tableNextColumn();
/* 109 */             ImGui.text("Z");
/* 110 */             ImGui.tableNextColumn();
/* 111 */             ImGui.text("Intensity");
/* 112 */             ImGui.tableNextColumn();
/*     */             
/* 114 */             int removeIndex = -1;
/*     */             
/* 116 */             for (int i = 0; i < customSunPositions.size(); i += 4) {
/* 117 */               ImGui.tableNextColumn();
/* 118 */               ImGui.setNextItemWidth(-1.0F);
/* 119 */               ImGui.inputFloat("##CustomPosition" + i, customSunPositions.get(i), 0.0F, 0.0F, "%.2f", 0);
/*     */               
/* 121 */               ImGui.tableNextColumn();
/* 122 */               ImGui.setNextItemWidth(-1.0F);
/* 123 */               ImGui.inputFloat("##CustomPosition" + i + 1, customSunPositions.get(i + 1), 0.0F, 0.0F, "%.2f", 0);
/*     */               
/* 125 */               ImGui.tableNextColumn();
/* 126 */               ImGui.setNextItemWidth(-1.0F);
/* 127 */               ImGui.inputFloat("##CustomPosition" + i + 2, customSunPositions.get(i + 2), 0.0F, 0.0F, "%.2f", 0);
/*     */               
/* 129 */               ImGui.tableNextColumn();
/* 130 */               ImGui.setNextItemWidth(-1.0F);
/* 131 */               ImGui.inputFloat("##CustomPosition" + i + 3, customSunPositions.get(i + 3), 0.0F, 0.0F, "%.2f", 0);
/*     */               
/* 133 */               ImGui.tableNextColumn();
/* 134 */               if (ImGui.button("X##Remove" + i)) {
/* 135 */                 removeIndex = i;
/*     */               }
/*     */             } 
/*     */             
/* 139 */             if (removeIndex >= 0) {
/* 140 */               customSunPositions.remove(removeIndex);
/* 141 */               customSunPositions.remove(removeIndex);
/* 142 */               customSunPositions.remove(removeIndex);
/* 143 */               customSunPositions.remove(removeIndex);
/*     */             } 
/*     */             
/* 146 */             ImGui.endTable();
/*     */           } 
/*     */           
/* 149 */           if (ImGui.button("Add Position")) {
/* 150 */             class_1297 camera = class_310.method_1551().method_1560();
/* 151 */             if (camera != null) {
/* 152 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23317() * 10.0D) / 10.0F));
/* 153 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23318() * 10.0D) / 10.0F));
/* 154 */               customSunPositions.add(new ImFloat((float)Math.round(camera.method_23321() * 10.0D) / 10.0F));
/* 155 */               customSunPositions.add(new ImFloat(1.0F));
/*     */             } 
/*     */           } 
/* 158 */         } else if (sunShadePositionType[0] == 2) {
/* 159 */           changed |= ImGui.sliderAngle(AxiomI18n.get("axiom.window.autoshade.sun_yaw"), sunYawRadians);
/* 160 */           changed |= ImGui.sliderAngle(AxiomI18n.get("axiom.window.autoshade.sun_pitch"), sunPitchRadians);
/*     */         } 
/*     */       } 
/*     */       
/* 164 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.window.autoshade.ambient_occlusion_shading"));
/* 165 */       if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.ambient_occlusion"), ambientShade)) {
/* 166 */         ambientShade = !ambientShade;
/* 167 */         changed = true;
/*     */       } 
/*     */       
/* 170 */       if (paletteMode[0] == 0) {
/* 171 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.window.autoshade.global_illumination"));
/* 172 */         changed |= ImGui.sliderFloat("##GlobalIllumination", globalIllumination, 0.0F, 1.0F);
/*     */       } 
/*     */       
/* 175 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.window.autoshade.dither"));
/* 176 */       changed |= ImGui.sliderFloat("##Dither", dither, 0.0F, 1.0F);
/*     */       
/* 178 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.window.autoshade.palette_options"));
/*     */       
/* 180 */       ImGuiHelper.combo(AxiomI18n.get("axiom.window.autoshade.palette_type"), paletteMode, new String[] {
/* 181 */             AxiomI18n.get("axiom.window.autoshade.palette_type.automatic"), 
/* 182 */             AxiomI18n.get("axiom.window.autoshade.palette_type.custom")
/*     */           });
/*     */       
/* 185 */       if (paletteMode[0] == 0) {
/* 186 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_solid"), ((paletteFlags & BlockColourMap.FLAG_SOLID) != 0))) {
/* 187 */           paletteFlags ^= BlockColourMap.FLAG_SOLID;
/* 188 */           changed = true;
/*     */         } 
/* 190 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_opaque"), ((paletteFlags & BlockColourMap.FLAG_OPAQUE) != 0))) {
/* 191 */           paletteFlags ^= BlockColourMap.FLAG_OPAQUE;
/* 192 */           changed = true;
/*     */         } 
/* 194 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_full_cube"), ((paletteFlags & BlockColourMap.FLAG_FULL_CUBE) != 0))) {
/* 195 */           paletteFlags ^= BlockColourMap.FLAG_FULL_CUBE;
/* 196 */           changed = true;
/*     */         } 
/* 198 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_same_texture"), ((paletteFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0))) {
/* 199 */           paletteFlags ^= BlockColourMap.FLAG_SAME_TEXTURE;
/* 200 */           changed = true;
/*     */         } 
/* 202 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_no_ores"), ((paletteFlags & BlockColourMap.FLAG_NO_ORES) != 0))) {
/* 203 */           paletteFlags ^= BlockColourMap.FLAG_NO_ORES;
/* 204 */           changed = true;
/*     */         } 
/* 206 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_no_glazed_terracotta"), ((paletteFlags & BlockColourMap.FLAG_NO_GLAZED_TERRACOTTA) != 0))) {
/* 207 */           paletteFlags ^= BlockColourMap.FLAG_NO_GLAZED_TERRACOTTA;
/* 208 */           changed = true;
/*     */         } 
/* 210 */         if (ImGui.checkbox(AxiomI18n.get("axiom.window.autoshade.palette_no_tile_entities"), ((paletteFlags & BlockColourMap.FLAG_NO_TILE_ENTITIES) != 0))) {
/* 211 */           paletteFlags ^= BlockColourMap.FLAG_NO_TILE_ENTITIES;
/* 212 */           changed = true;
/*     */         } 
/*     */       } else {
/* 215 */         changed |= BlockWithFloat.renderList(blockPercentages, selectBlockWidget, BlockWithFloat.ExtraRenderType.PERCENTAGE, 1, true);
/*     */       } 
/*     */       
/* 218 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 219 */       presetWidget.displayImgui(changed);
/*     */       
/* 221 */       ImGui.separator();
/*     */       
/* 223 */       boolean disable = (Selection.getSelectionBuffer().isEmpty() || (!sunShade && !ambientShade));
/* 224 */       if (disable) ImGui.beginDisabled(); 
/* 225 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.autoshade.do_autoshade"))) {
/* 226 */         List<class_243> vectors = new ArrayList<>();
/* 227 */         List<AutoshadeShading.PositionWithIntensity> positions = new ArrayList<>();
/*     */         
/* 229 */         if (sunShadePositionType[0] == 0) {
/* 230 */           class_1297 camera = class_310.method_1551().method_1560();
/* 231 */           if (camera != null) {
/* 232 */             positions.add(new AutoshadeShading.PositionWithIntensity((float)camera.method_23317(), (float)camera.method_23318(), (float)camera.method_23321(), 1.0F));
/*     */           }
/* 234 */         } else if (sunShadePositionType[0] == 1) {
/* 235 */           for (int i = 0; i < customSunPositions.size(); i += 4) {
/* 236 */             positions.add(new AutoshadeShading.PositionWithIntensity(((ImFloat)customSunPositions
/* 237 */                   .get(i)).get(), ((ImFloat)customSunPositions
/* 238 */                   .get(i + 1)).get(), ((ImFloat)customSunPositions
/* 239 */                   .get(i + 2)).get(), ((ImFloat)customSunPositions
/* 240 */                   .get(i + 3)).get()));
/*     */           }
/*     */         }
/* 243 */         else if (sunShadePositionType[0] == 2) {
/* 244 */           float yawRadians = -sunYawRadians[0];
/* 245 */           float pitchRadians = -sunPitchRadians[0];
/* 246 */           float cosYaw = class_3532.method_15362(yawRadians);
/* 247 */           float sinYaw = class_3532.method_15374(yawRadians);
/* 248 */           float cosPitch = class_3532.method_15362(pitchRadians);
/* 249 */           float sinPitch = class_3532.method_15374(pitchRadians);
/* 250 */           vectors.add(new class_243((sinYaw * cosPitch), -sinPitch, (cosYaw * cosPitch)));
/*     */         } 
/*     */         
/* 253 */         if (!vectors.isEmpty() || !positions.isEmpty()) {
/* 254 */           List<BlockWithFloat> customPalette = (paletteMode[0] == 0) ? null : blockPercentages;
/* 255 */           float globalIlluminationFloat = (paletteMode[0] == 0) ? globalIllumination[0] : 0.0F;
/*     */           
/* 257 */           AutoshadeShading shading = new AutoshadeShading(vectors, positions);
/* 258 */           AutoshadeOperation.autoshade(sunShade, ambientShade, shading, globalIlluminationFloat, dither[0], customPalette, paletteFlags);
/*     */         } 
/*     */       } 
/*     */       
/* 262 */       if (disable) ImGui.endDisabled();
/*     */     
/*     */     } 
/* 265 */     EditorWindowType.AUTOSHADE.end();
/*     */   }
/*     */   
/*     */   public static void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/* 269 */     if (!EditorWindowType.AUTOSHADE.isOpen() || !EditorUI.isActive() || customSunPositions.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 273 */     matrices.method_22903();
/* 274 */     matrices.method_22904(-(camera.method_19326()).field_1352, -(camera.method_19326()).field_1351, -(camera.method_19326()).field_1350);
/*     */     
/* 276 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*     */     
/* 278 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27379, class_290.field_1576);
/*     */     
/* 280 */     for (int i = 0; i < customSunPositions.size(); i += 4) {
/* 281 */       float x = ((ImFloat)customSunPositions.get(i)).get();
/* 282 */       float y = ((ImFloat)customSunPositions.get(i + 1)).get();
/* 283 */       float z = ((ImFloat)customSunPositions.get(i + 2)).get();
/*     */       
/* 285 */       matrices.method_22903();
/*     */       
/* 287 */       matrices.method_22904(x - 0.1D, y - 0.1D, z - 0.1D);
/* 288 */       Shapes.shadedBoxTriangles(bufferBuilder, matrices.method_23760().method_23761(), 0.2F, 0.2F, 0.2F, -2130706688);
/* 289 */       matrices.method_22904(-0.1D, -0.1D, -0.1D);
/* 290 */       Shapes.shadedBoxTriangles(bufferBuilder, matrices.method_23760().method_23761(), 0.4F, 0.4F, 0.4F, -2130706688);
/* 291 */       matrices.method_22904(-0.1D, -0.1D, -0.1D);
/* 292 */       Shapes.shadedBoxTriangles(bufferBuilder, matrices.method_23760().method_23761(), 0.6F, 0.6F, 0.6F, 1090518784);
/*     */       
/* 294 */       matrices.method_22909();
/*     */     } 
/*     */     
/* 297 */     AxiomRenderPipelines.POSITION_COLOR.render(class_310.method_1551().method_1522(), provider.build());
/*     */     
/* 299 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   private static void loadSettings(class_2487 tag) {
/* 303 */     sunShade = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "DoSunShading", true);
/* 304 */     sunYawRadians[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SunYawRadians", 0.7853982F);
/* 305 */     sunPitchRadians[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SunPitchRadians", 0.7853982F);
/* 306 */     ambientShade = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "DoAmbientShading", true);
/* 307 */     globalIllumination[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "GlobalIllumination", 0.5F);
/* 308 */     dither[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Dither", 0.5F);
/* 309 */     paletteFlags = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PaletteFlags", BlockColourMap.FLAG_SOLID | BlockColourMap.FLAG_OPAQUE | BlockColourMap.FLAG_FULL_CUBE | BlockColourMap.FLAG_NO_TILE_ENTITIES);
/* 310 */     paletteMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PaletteMode", 0);
/*     */     
/* 312 */     blockPercentages.clear();
/* 313 */     class_2499 blockPercentagesList = NbtHelper.getList(tag, "BlockPercentages", 10);
/* 314 */     for (class_2520 blockPercentageTag : blockPercentagesList) {
/* 315 */       class_2487 blockPercentage = (class_2487)blockPercentageTag;
/* 316 */       String block = VersionUtilsNbt.helperCompoundTagGetString(blockPercentage, "Block").get();
/* 317 */       float percentage = ((Float)VersionUtilsNbt.helperCompoundTagGetFloat(blockPercentage, "Percentage").get()).floatValue();
/*     */       
/* 319 */       blockPercentages.add(new BlockWithFloat(
/* 320 */             (CustomBlockState)Objects.requireNonNullElse(ServerCustomBlocks.deserialize(block), class_2246.field_10340.method_9564()), new float[] { percentage }, null));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 326 */     if (blockPercentages.isEmpty()) {
/* 327 */       BlockWithFloat.addNew(blockPercentages, (CustomBlockState)class_2246.field_37576.method_9564());
/* 328 */       BlockWithFloat.addNew(blockPercentages, (CustomBlockState)class_2246.field_28888.method_9564());
/* 329 */       BlockWithFloat.addNew(blockPercentages, (CustomBlockState)class_2246.field_27165.method_9564());
/* 330 */       BlockWithFloat.addNew(blockPercentages, (CustomBlockState)class_2246.field_10115.method_9564());
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void writeSettings(class_2487 tag) {
/* 335 */     tag.method_10556("DoSunShading", sunShade);
/* 336 */     tag.method_10548("SunYawRadians", sunYawRadians[0]);
/* 337 */     tag.method_10548("SunPitchRadians", sunPitchRadians[0]);
/* 338 */     tag.method_10556("DoAmbientShading", ambientShade);
/* 339 */     tag.method_10548("GlobalIllumination", globalIllumination[0]);
/* 340 */     tag.method_10548("Dither", dither[0]);
/* 341 */     tag.method_10569("PaletteFlags", paletteFlags);
/* 342 */     tag.method_10569("PaletteMode", paletteMode[0]);
/*     */     
/* 344 */     class_2499 blockPercentagesList = new class_2499();
/* 345 */     for (BlockWithFloat blockWithFloat : blockPercentages) {
/* 346 */       class_2487 blockWithFloatTag = new class_2487();
/* 347 */       blockWithFloatTag.method_10582("Block", ServerCustomBlocks.serialize(blockWithFloat.blockState()));
/* 348 */       blockWithFloatTag.method_10548("Percentage", blockWithFloat.percentage()[0]);
/* 349 */       blockPercentagesList.add(blockWithFloatTag);
/*     */     } 
/* 351 */     tag.method_10566("BlockPercentages", (class_2520)blockPercentagesList);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\AutoshadeWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */