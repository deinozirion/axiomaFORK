/*     */ package com.moulberry.axiom.tools.text;
/*     */ 
/*     */ import com.moulberry.axiom.block_maps.HDVoxelMap;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.MissingResourceException;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3298;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.stb.STBTTAlignedQuad;
/*     */ import org.lwjgl.stb.STBTTFontinfo;
/*     */ import org.lwjgl.stb.STBTTPackContext;
/*     */ import org.lwjgl.stb.STBTTPackedchar;
/*     */ import org.lwjgl.stb.STBTruetype;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TextDrawing
/*     */ {
/*     */   @Nullable
/*     */   private static ByteBuffer loadFont(Path path) {
/*     */     byte[] bytes;
/*  36 */     if (path == null) {
/*  37 */       Optional<class_3298> resource = class_310.method_1551().method_1478().method_14486(class_2960.method_60655("axiom", "inter-medium.ttf"));
/*  38 */       if (resource.isEmpty()) {
/*  39 */         throw new MissingResourceException("Missing font: inter-medium.ttf", "Font", "");
/*     */       }
/*     */       
/*  42 */       try { InputStream is = ((class_3298)resource.get()).method_14482(); 
/*  43 */         try { bytes = is.readAllBytes();
/*  44 */           if (is != null) is.close();  } catch (Throwable throwable) { if (is != null) try { is.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/*  45 */       { e.printStackTrace();
/*  46 */         return null; }
/*     */     
/*     */     } else {
/*  49 */       if (!Files.exists(path, new java.nio.file.LinkOption[0])) return null; 
/*     */       try {
/*  51 */         bytes = Files.readAllBytes(path);
/*  52 */       } catch (IOException e) {
/*  53 */         e.printStackTrace();
/*  54 */         return null;
/*     */       } 
/*     */     } 
/*     */     
/*  58 */     ByteBuffer data = BufferUtils.createByteBuffer(bytes.length);
/*  59 */     data.put(bytes);
/*  60 */     data.flip();
/*  61 */     return data;
/*     */   }
/*     */   
/*     */   public static void drawSimple(ChunkedBlockRegion chunkedBlockRegion, Path path, class_2680 blockState, String text, int direction, float pixelHeight) {
/*  65 */     if (pixelHeight > 256.0F) pixelHeight = 256.0F; 
/*  66 */     if (pixelHeight < 8.0F) pixelHeight = 8.0F;
/*     */     
/*  68 */     ByteBuffer data = loadFont(path);
/*  69 */     if (data == null)
/*     */       return; 
/*  71 */     STBTTFontinfo info = STBTTFontinfo.malloc();
/*  72 */     STBTruetype.stbtt_InitFont(info, data);
/*     */     
/*  74 */     data.rewind();
/*     */     static final class CharacterData extends Record { private final STBTTPackedchar.Buffer chardata; private final ByteBuffer bitmap;
/*  76 */       CharacterData(STBTTPackedchar.Buffer chardata, ByteBuffer bitmap) { this.chardata = chardata; this.bitmap = bitmap; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #76	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*  76 */         //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData; } public STBTTPackedchar.Buffer chardata() { return this.chardata; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData;)I
/*     */         //   6: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #76	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData; } public final boolean equals(Object o) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #76	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$1CharacterData;
/*  76 */         //   0	8	1	o	Ljava/lang/Object; } public ByteBuffer bitmap() { return this.bitmap; } };
/*  77 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*     */     
/*  79 */     ByteBuffer currentBitmap = BufferUtils.createByteBuffer(1048576);
/*     */     
/*  81 */     STBTTPackContext packContext = STBTTPackContext.malloc();
/*  82 */     STBTruetype.stbtt_PackBegin(packContext, currentBitmap, 1024, 1024, 0, 1, 0L);
/*     */ 
/*     */     
/*  85 */     int[] codepoint = { 0 };
/*  86 */     for (int i = 0; i < text.length(); ) {
/*  87 */       i += getCodepoint(text, i, codepoint);
/*     */       
/*  89 */       if (!int2ObjectOpenHashMap.containsKey(codepoint[0])) {
/*  90 */         STBTTPackedchar.Buffer packedchar = STBTTPackedchar.malloc(1);
/*  91 */         if (STBTruetype.stbtt_PackFontRange(packContext, data, 0, pixelHeight, codepoint[0], packedchar)) {
/*  92 */           int2ObjectOpenHashMap.put(codepoint[0], new CharacterData(packedchar, currentBitmap));
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/*  97 */         currentBitmap = BufferUtils.createByteBuffer(1048576);
/*     */ 
/*     */         
/* 100 */         STBTruetype.stbtt_PackEnd(packContext);
/* 101 */         packContext.free();
/*     */ 
/*     */         
/* 104 */         packContext = STBTTPackContext.malloc();
/* 105 */         STBTruetype.stbtt_PackBegin(packContext, currentBitmap, 1024, 1024, 0, 1, 0L);
/*     */ 
/*     */         
/* 108 */         if (STBTruetype.stbtt_PackFontRange(packContext, data, 0, pixelHeight, codepoint[0], packedchar)) {
/* 109 */           int2ObjectOpenHashMap.put(codepoint[0], new CharacterData(packedchar, currentBitmap));
/*     */           
/*     */           continue;
/*     */         } 
/* 113 */         throw new Error("Failed to allocate a second time");
/*     */       } 
/*     */     } 
/*     */     
/* 117 */     STBTruetype.stbtt_PackEnd(packContext);
/* 118 */     packContext.free();
/*     */     
/* 120 */     STBTTAlignedQuad quad = STBTTAlignedQuad.malloc();
/*     */     
/* 122 */     float scale = STBTruetype.stbtt_ScaleForPixelHeight(info, pixelHeight);
/*     */     
/* 124 */     float[] locx = { 0.0F };
/* 125 */     float[] locy = { 0.0F };
/*     */     
/* 127 */     for (int j = 0; j < text.length(); ) {
/* 128 */       j += getCodepoint(text, j, codepoint);
/*     */       
/* 130 */       CharacterData charData = (CharacterData)int2ObjectOpenHashMap.get(codepoint[0]);
/* 131 */       if (charData == null) throw new FaultyImplementationError();
/*     */       
/* 133 */       STBTruetype.stbtt_GetPackedQuad(charData.chardata, 1024, 1024, 0, locx, locy, quad, true);
/* 134 */       if (j < text.length()) {
/*     */         
/* 136 */         int currentCodepoint = codepoint[0];
/* 137 */         getCodepoint(text, j, codepoint);
/* 138 */         locx[0] = locx[0] + STBTruetype.stbtt_GetCodepointKernAdvance(info, currentCodepoint, codepoint[0]) * scale;
/*     */       } 
/*     */ 
/*     */       
/* 142 */       for (int x = (int)quad.x0(); x < (int)quad.x1(); x++) {
/* 143 */         for (int y = (int)quad.y0(); y < (int)quad.y1(); y++) {
/* 144 */           float value = lookup(charData.bitmap, quad, x, y);
/* 145 */           if (value > 0.5D) {
/* 146 */             switch (direction) { default:
/* 147 */                 chunkedBlockRegion.addBlock(x, -y, 0, blockState); break;
/* 148 */               case 1: chunkedBlockRegion.addBlock(0, -y, x, blockState); break;
/* 149 */               case 2: chunkedBlockRegion.addBlock(-x, -y, 0, blockState); break;
/* 150 */               case 3: chunkedBlockRegion.addBlock(0, -y, -x, blockState);
/*     */                 break; }
/*     */ 
/*     */           
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 158 */     quad.free();
/* 159 */     info.free();
/* 160 */     for (ObjectIterator<CharacterData> objectIterator = int2ObjectOpenHashMap.values().iterator(); objectIterator.hasNext(); ) { CharacterData value = objectIterator.next();
/* 161 */       value.chardata.free(); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void drawFancy(ChunkedBlockRegion chunkedBlockRegion, Path path, HDVoxelMap.HDVoxelBaseBlocks blocks, String text, int direction, float pixelHeight) {
/* 166 */     if (pixelHeight > 256.0F) pixelHeight = 256.0F; 
/* 167 */     if (pixelHeight < 8.0F) pixelHeight = 8.0F;
/*     */     
/* 169 */     ByteBuffer data = loadFont(path);
/* 170 */     if (data == null)
/*     */       return; 
/* 172 */     STBTTFontinfo info = STBTTFontinfo.malloc();
/* 173 */     STBTruetype.stbtt_InitFont(info, data);
/*     */     
/* 175 */     data.rewind();
/*     */     static final class CharacterData extends Record { private final STBTTPackedchar.Buffer chardata; private final ByteBuffer bitmap;
/* 177 */       CharacterData(STBTTPackedchar.Buffer chardata, ByteBuffer bitmap) { this.chardata = chardata; this.bitmap = bitmap; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #177	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/* 177 */         //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData; } public STBTTPackedchar.Buffer chardata() { return this.chardata; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData;)I
/*     */         //   6: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #177	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData; } public final boolean equals(Object o) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #177	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$2CharacterData;
/* 177 */         //   0	8	1	o	Ljava/lang/Object; } public ByteBuffer bitmap() { return this.bitmap; } };
/* 178 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*     */     
/* 180 */     ByteBuffer currentBitmap = BufferUtils.createByteBuffer(1048576);
/*     */     
/* 182 */     STBTTPackContext packContext = STBTTPackContext.malloc();
/* 183 */     STBTruetype.stbtt_PackBegin(packContext, currentBitmap, 1024, 1024, 0, 1, 0L);
/*     */ 
/*     */     
/* 186 */     int[] codepoint = { 0 };
/* 187 */     for (int i = 0; i < text.length(); ) {
/* 188 */       i += getCodepoint(text, i, codepoint);
/*     */       
/* 190 */       if (!int2ObjectOpenHashMap.containsKey(codepoint[0])) {
/* 191 */         STBTTPackedchar.Buffer packedchar = STBTTPackedchar.malloc(1);
/* 192 */         if (STBTruetype.stbtt_PackFontRange(packContext, data, 0, pixelHeight, codepoint[0], packedchar)) {
/* 193 */           int2ObjectOpenHashMap.put(codepoint[0], new CharacterData(packedchar, currentBitmap));
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 198 */         currentBitmap = BufferUtils.createByteBuffer(1048576);
/*     */ 
/*     */         
/* 201 */         STBTruetype.stbtt_PackEnd(packContext);
/* 202 */         packContext.free();
/*     */ 
/*     */         
/* 205 */         packContext = STBTTPackContext.malloc();
/* 206 */         STBTruetype.stbtt_PackBegin(packContext, currentBitmap, 1024, 1024, 0, 1, 0L);
/*     */ 
/*     */         
/* 209 */         if (STBTruetype.stbtt_PackFontRange(packContext, data, 0, pixelHeight, codepoint[0], packedchar)) {
/* 210 */           int2ObjectOpenHashMap.put(codepoint[0], new CharacterData(packedchar, currentBitmap));
/*     */           
/*     */           continue;
/*     */         } 
/* 214 */         throw new Error("Failed to allocate a second time");
/*     */       } 
/*     */     } 
/*     */     
/* 218 */     STBTruetype.stbtt_PackEnd(packContext);
/* 219 */     packContext.free();
/*     */     
/* 221 */     STBTTAlignedQuad quad = STBTTAlignedQuad.malloc();
/*     */     
/* 223 */     float scale = STBTruetype.stbtt_ScaleForPixelHeight(info, pixelHeight);
/*     */     
/* 225 */     float[] locx = { 0.0F };
/* 226 */     float[] locy = { 0.0F };
/*     */     
/* 228 */     int lastXEnd = 0;
/* 229 */     for (int j = 0; j < text.length(); ) {
/* 230 */       j += getCodepoint(text, j, codepoint);
/*     */       
/* 232 */       float lastLocX = locx[0];
/* 233 */       CharacterData charData = (CharacterData)int2ObjectOpenHashMap.get(codepoint[0]);
/* 234 */       if (charData == null) throw new FaultyImplementationError();
/*     */       
/* 236 */       STBTruetype.stbtt_GetPackedQuad(charData.chardata, 1024, 1024, 0, locx, locy, quad, true);
/* 237 */       if (j < text.length()) {
/*     */         
/* 239 */         int currentCodepoint = codepoint[0];
/* 240 */         getCodepoint(text, j, codepoint);
/* 241 */         locx[0] = locx[0] + STBTruetype.stbtt_GetCodepointKernAdvance(info, currentCodepoint, codepoint[0]) * scale;
/*     */       } 
/*     */       
/* 244 */       RenderedGlyph first = renderFancy(charData.bitmap, blocks, quad, 0);
/* 245 */       RenderedGlyph second = renderFancy(charData.bitmap, blocks, quad, 1);
/*     */       
/* 247 */       RenderedGlyph renderedGlyph = first;
/* 248 */       if (second.error < first.error) {
/* 249 */         renderedGlyph = second;
/*     */       }
/*     */       
/* 252 */       int x0 = (int)quad.x0();
/* 253 */       int y0 = (int)quad.y0();
/* 254 */       int width = (int)Math.ceil(((quad.x1() - quad.x0()) / 2.0F));
/* 255 */       int height = (int)Math.ceil((((int)quad.y1() - quad.y0()) / 2.0F));
/*     */       
/* 257 */       if (lastLocX < locx[0] && x0 / 2 <= lastXEnd + 1) {
/* 258 */         x0 += 2;
/* 259 */         locx[0] = locx[0] + 2.0F;
/*     */       } 
/*     */       
/* 262 */       for (int x = 0; x < width; x++) {
/* 263 */         for (int y = 0; y < height; y++) {
/* 264 */           class_2680 block = renderedGlyph.blockStates()[x + y * width];
/* 265 */           if (block != null) {
/* 266 */             switch (direction) { default:
/* 267 */                 chunkedBlockRegion.addBlock(x + x0 / 2, -(y + y0 / 2), 0, block); break;
/* 268 */               case 1: chunkedBlockRegion.addBlock(0, -(y + y0 / 2), x + x0 / 2, BlockHelper.rotate(block, class_2470.field_11463)); break;
/* 269 */               case 2: chunkedBlockRegion.addBlock(-(x + x0 / 2), -(y + y0 / 2), 0, BlockHelper.rotate(block, class_2470.field_11464)); break;
/* 270 */               case 3: chunkedBlockRegion.addBlock(0, -(y + y0 / 2), -(x + x0 / 2), BlockHelper.rotate(block, class_2470.field_11465));
/*     */                 break; }
/*     */             
/* 273 */             lastXEnd = x + x0 / 2;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 279 */     quad.free();
/* 280 */     info.free();
/* 281 */     for (ObjectIterator<CharacterData> objectIterator = int2ObjectOpenHashMap.values().iterator(); objectIterator.hasNext(); ) { CharacterData value = objectIterator.next();
/* 282 */       value.chardata.free(); }
/*     */   
/*     */   }
/*     */   private static final class RenderedGlyph extends Record { private final float error;
/*     */     private final class_2680[] blockStates;
/*     */     
/* 288 */     private RenderedGlyph(float error, class_2680[] blockStates) { this.error = error; this.blockStates = blockStates; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #288	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #288	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #288	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph;
/* 288 */       //   0	8	1	o	Ljava/lang/Object; } public float error() { return this.error; } public class_2680[] blockStates() { return this.blockStates; }
/*     */      }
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
/*     */   private static RenderedGlyph renderFancy(ByteBuffer bitmap, HDVoxelMap.HDVoxelBaseBlocks blocks, STBTTAlignedQuad quad, int xOffset) {
/*     */     // Byte code:
/*     */     //   0: aload_2
/*     */     //   1: invokevirtual x0 : ()F
/*     */     //   4: f2i
/*     */     //   5: iload_3
/*     */     //   6: iadd
/*     */     //   7: istore #4
/*     */     //   9: aload_2
/*     */     //   10: invokevirtual y0 : ()F
/*     */     //   13: f2i
/*     */     //   14: istore #5
/*     */     //   16: aload_2
/*     */     //   17: invokevirtual x1 : ()F
/*     */     //   20: aload_2
/*     */     //   21: invokevirtual x0 : ()F
/*     */     //   24: fsub
/*     */     //   25: fconst_2
/*     */     //   26: fdiv
/*     */     //   27: f2d
/*     */     //   28: invokestatic ceil : (D)D
/*     */     //   31: d2i
/*     */     //   32: istore #6
/*     */     //   34: aload_2
/*     */     //   35: invokevirtual y1 : ()F
/*     */     //   38: f2i
/*     */     //   39: i2f
/*     */     //   40: aload_2
/*     */     //   41: invokevirtual y0 : ()F
/*     */     //   44: fsub
/*     */     //   45: fconst_2
/*     */     //   46: fdiv
/*     */     //   47: f2d
/*     */     //   48: invokestatic ceil : (D)D
/*     */     //   51: d2i
/*     */     //   52: istore #7
/*     */     //   54: iload #6
/*     */     //   56: iload #7
/*     */     //   58: imul
/*     */     //   59: iconst_4
/*     */     //   60: imul
/*     */     //   61: newarray float
/*     */     //   63: astore #8
/*     */     //   65: iload #6
/*     */     //   67: iload #7
/*     */     //   69: imul
/*     */     //   70: iconst_4
/*     */     //   71: imul
/*     */     //   72: newarray boolean
/*     */     //   74: astore #9
/*     */     //   76: iconst_0
/*     */     //   77: istore #10
/*     */     //   79: iload #10
/*     */     //   81: iload #6
/*     */     //   83: if_icmpge -> 847
/*     */     //   86: iconst_0
/*     */     //   87: istore #11
/*     */     //   89: iload #11
/*     */     //   91: iload #7
/*     */     //   93: if_icmpge -> 841
/*     */     //   96: aload_0
/*     */     //   97: aload_2
/*     */     //   98: iload #10
/*     */     //   100: iconst_2
/*     */     //   101: imul
/*     */     //   102: iload #4
/*     */     //   104: iadd
/*     */     //   105: iload #11
/*     */     //   107: iconst_2
/*     */     //   108: imul
/*     */     //   109: iload #5
/*     */     //   111: iadd
/*     */     //   112: invokestatic lookup : (Ljava/nio/ByteBuffer;Lorg/lwjgl/stb/STBTTAlignedQuad;II)F
/*     */     //   115: fstore #12
/*     */     //   117: aload_0
/*     */     //   118: aload_2
/*     */     //   119: iload #10
/*     */     //   121: iconst_2
/*     */     //   122: imul
/*     */     //   123: iload #4
/*     */     //   125: iadd
/*     */     //   126: iconst_1
/*     */     //   127: iadd
/*     */     //   128: iload #11
/*     */     //   130: iconst_2
/*     */     //   131: imul
/*     */     //   132: iload #5
/*     */     //   134: iadd
/*     */     //   135: invokestatic lookup : (Ljava/nio/ByteBuffer;Lorg/lwjgl/stb/STBTTAlignedQuad;II)F
/*     */     //   138: fstore #13
/*     */     //   140: aload_0
/*     */     //   141: aload_2
/*     */     //   142: iload #10
/*     */     //   144: iconst_2
/*     */     //   145: imul
/*     */     //   146: iload #4
/*     */     //   148: iadd
/*     */     //   149: iload #11
/*     */     //   151: iconst_2
/*     */     //   152: imul
/*     */     //   153: iload #5
/*     */     //   155: iadd
/*     */     //   156: iconst_1
/*     */     //   157: iadd
/*     */     //   158: invokestatic lookup : (Ljava/nio/ByteBuffer;Lorg/lwjgl/stb/STBTTAlignedQuad;II)F
/*     */     //   161: fstore #14
/*     */     //   163: aload_0
/*     */     //   164: aload_2
/*     */     //   165: iload #10
/*     */     //   167: iconst_2
/*     */     //   168: imul
/*     */     //   169: iload #4
/*     */     //   171: iadd
/*     */     //   172: iconst_1
/*     */     //   173: iadd
/*     */     //   174: iload #11
/*     */     //   176: iconst_2
/*     */     //   177: imul
/*     */     //   178: iload #5
/*     */     //   180: iadd
/*     */     //   181: iconst_1
/*     */     //   182: iadd
/*     */     //   183: invokestatic lookup : (Ljava/nio/ByteBuffer;Lorg/lwjgl/stb/STBTTAlignedQuad;II)F
/*     */     //   186: fstore #15
/*     */     //   188: fload #12
/*     */     //   190: f2d
/*     */     //   191: ldc2_w 0.5
/*     */     //   194: dcmpl
/*     */     //   195: ifle -> 201
/*     */     //   198: fconst_1
/*     */     //   199: fstore #12
/*     */     //   201: fload #13
/*     */     //   203: f2d
/*     */     //   204: ldc2_w 0.5
/*     */     //   207: dcmpl
/*     */     //   208: ifle -> 214
/*     */     //   211: fconst_1
/*     */     //   212: fstore #13
/*     */     //   214: fload #14
/*     */     //   216: f2d
/*     */     //   217: ldc2_w 0.5
/*     */     //   220: dcmpl
/*     */     //   221: ifle -> 227
/*     */     //   224: fconst_1
/*     */     //   225: fstore #14
/*     */     //   227: fload #15
/*     */     //   229: f2d
/*     */     //   230: ldc2_w 0.5
/*     */     //   233: dcmpl
/*     */     //   234: ifle -> 240
/*     */     //   237: fconst_1
/*     */     //   238: fstore #15
/*     */     //   240: fload #12
/*     */     //   242: fload #12
/*     */     //   244: fmul
/*     */     //   245: fload #13
/*     */     //   247: fload #13
/*     */     //   249: fmul
/*     */     //   250: fadd
/*     */     //   251: fload #14
/*     */     //   253: fload #14
/*     */     //   255: fmul
/*     */     //   256: fadd
/*     */     //   257: fload #15
/*     */     //   259: fload #15
/*     */     //   261: fmul
/*     */     //   262: fadd
/*     */     //   263: fstore #16
/*     */     //   265: iconst_0
/*     */     //   266: istore #17
/*     */     //   268: fconst_1
/*     */     //   269: fload #12
/*     */     //   271: fsub
/*     */     //   272: fconst_1
/*     */     //   273: fload #12
/*     */     //   275: fsub
/*     */     //   276: fmul
/*     */     //   277: fconst_1
/*     */     //   278: fload #13
/*     */     //   280: fsub
/*     */     //   281: fconst_1
/*     */     //   282: fload #13
/*     */     //   284: fsub
/*     */     //   285: fmul
/*     */     //   286: fadd
/*     */     //   287: fconst_1
/*     */     //   288: fload #14
/*     */     //   290: fsub
/*     */     //   291: fconst_1
/*     */     //   292: fload #14
/*     */     //   294: fsub
/*     */     //   295: fmul
/*     */     //   296: fadd
/*     */     //   297: fconst_1
/*     */     //   298: fload #15
/*     */     //   300: fsub
/*     */     //   301: fconst_1
/*     */     //   302: fload #15
/*     */     //   304: fsub
/*     */     //   305: fmul
/*     */     //   306: fadd
/*     */     //   307: fstore #18
/*     */     //   309: fload #18
/*     */     //   311: fload #16
/*     */     //   313: fcmpg
/*     */     //   314: ifge -> 325
/*     */     //   317: fload #18
/*     */     //   319: fstore #16
/*     */     //   321: bipush #15
/*     */     //   323: istore #17
/*     */     //   325: fconst_1
/*     */     //   326: fload #12
/*     */     //   328: fsub
/*     */     //   329: fconst_1
/*     */     //   330: fload #12
/*     */     //   332: fsub
/*     */     //   333: fmul
/*     */     //   334: fconst_1
/*     */     //   335: fload #13
/*     */     //   337: fsub
/*     */     //   338: fconst_1
/*     */     //   339: fload #13
/*     */     //   341: fsub
/*     */     //   342: fmul
/*     */     //   343: fadd
/*     */     //   344: fload #14
/*     */     //   346: fload #14
/*     */     //   348: fmul
/*     */     //   349: fadd
/*     */     //   350: fload #15
/*     */     //   352: fload #15
/*     */     //   354: fmul
/*     */     //   355: fadd
/*     */     //   356: fstore #19
/*     */     //   358: fload #19
/*     */     //   360: fload #16
/*     */     //   362: fcmpg
/*     */     //   363: ifge -> 374
/*     */     //   366: fload #19
/*     */     //   368: fstore #16
/*     */     //   370: bipush #12
/*     */     //   372: istore #17
/*     */     //   374: fconst_1
/*     */     //   375: fload #14
/*     */     //   377: fsub
/*     */     //   378: fconst_1
/*     */     //   379: fload #14
/*     */     //   381: fsub
/*     */     //   382: fmul
/*     */     //   383: fconst_1
/*     */     //   384: fload #15
/*     */     //   386: fsub
/*     */     //   387: fconst_1
/*     */     //   388: fload #15
/*     */     //   390: fsub
/*     */     //   391: fmul
/*     */     //   392: fadd
/*     */     //   393: fload #12
/*     */     //   395: fload #12
/*     */     //   397: fmul
/*     */     //   398: fadd
/*     */     //   399: fload #13
/*     */     //   401: fload #13
/*     */     //   403: fmul
/*     */     //   404: fadd
/*     */     //   405: fstore #20
/*     */     //   407: fload #20
/*     */     //   409: fload #16
/*     */     //   411: fcmpg
/*     */     //   412: ifge -> 422
/*     */     //   415: fload #20
/*     */     //   417: fstore #16
/*     */     //   419: iconst_3
/*     */     //   420: istore #17
/*     */     //   422: fconst_1
/*     */     //   423: fload #12
/*     */     //   425: fsub
/*     */     //   426: fconst_1
/*     */     //   427: fload #12
/*     */     //   429: fsub
/*     */     //   430: fmul
/*     */     //   431: fconst_1
/*     */     //   432: fload #13
/*     */     //   434: fsub
/*     */     //   435: fconst_1
/*     */     //   436: fload #13
/*     */     //   438: fsub
/*     */     //   439: fmul
/*     */     //   440: fadd
/*     */     //   441: fconst_1
/*     */     //   442: fload #14
/*     */     //   444: fsub
/*     */     //   445: fconst_1
/*     */     //   446: fload #14
/*     */     //   448: fsub
/*     */     //   449: fmul
/*     */     //   450: fadd
/*     */     //   451: fload #15
/*     */     //   453: fload #15
/*     */     //   455: fmul
/*     */     //   456: fadd
/*     */     //   457: fstore #21
/*     */     //   459: fload #21
/*     */     //   461: fload #16
/*     */     //   463: fcmpg
/*     */     //   464: ifge -> 475
/*     */     //   467: fload #21
/*     */     //   469: fstore #16
/*     */     //   471: bipush #14
/*     */     //   473: istore #17
/*     */     //   475: fconst_1
/*     */     //   476: fload #12
/*     */     //   478: fsub
/*     */     //   479: fconst_1
/*     */     //   480: fload #12
/*     */     //   482: fsub
/*     */     //   483: fmul
/*     */     //   484: fconst_1
/*     */     //   485: fload #14
/*     */     //   487: fsub
/*     */     //   488: fconst_1
/*     */     //   489: fload #14
/*     */     //   491: fsub
/*     */     //   492: fmul
/*     */     //   493: fadd
/*     */     //   494: fconst_1
/*     */     //   495: fload #15
/*     */     //   497: fsub
/*     */     //   498: fconst_1
/*     */     //   499: fload #15
/*     */     //   501: fsub
/*     */     //   502: fmul
/*     */     //   503: fadd
/*     */     //   504: fload #13
/*     */     //   506: fload #13
/*     */     //   508: fmul
/*     */     //   509: fadd
/*     */     //   510: fstore #22
/*     */     //   512: fload #22
/*     */     //   514: fload #16
/*     */     //   516: fcmpg
/*     */     //   517: ifge -> 528
/*     */     //   520: fload #22
/*     */     //   522: fstore #16
/*     */     //   524: bipush #11
/*     */     //   526: istore #17
/*     */     //   528: fconst_1
/*     */     //   529: fload #12
/*     */     //   531: fsub
/*     */     //   532: fconst_1
/*     */     //   533: fload #12
/*     */     //   535: fsub
/*     */     //   536: fmul
/*     */     //   537: fconst_1
/*     */     //   538: fload #13
/*     */     //   540: fsub
/*     */     //   541: fconst_1
/*     */     //   542: fload #13
/*     */     //   544: fsub
/*     */     //   545: fmul
/*     */     //   546: fadd
/*     */     //   547: fconst_1
/*     */     //   548: fload #15
/*     */     //   550: fsub
/*     */     //   551: fconst_1
/*     */     //   552: fload #15
/*     */     //   554: fsub
/*     */     //   555: fmul
/*     */     //   556: fadd
/*     */     //   557: fload #14
/*     */     //   559: fload #14
/*     */     //   561: fmul
/*     */     //   562: fadd
/*     */     //   563: fstore #23
/*     */     //   565: fload #23
/*     */     //   567: fload #16
/*     */     //   569: fcmpg
/*     */     //   570: ifge -> 581
/*     */     //   573: fload #23
/*     */     //   575: fstore #16
/*     */     //   577: bipush #13
/*     */     //   579: istore #17
/*     */     //   581: fconst_1
/*     */     //   582: fload #13
/*     */     //   584: fsub
/*     */     //   585: fconst_1
/*     */     //   586: fload #13
/*     */     //   588: fsub
/*     */     //   589: fmul
/*     */     //   590: fconst_1
/*     */     //   591: fload #14
/*     */     //   593: fsub
/*     */     //   594: fconst_1
/*     */     //   595: fload #14
/*     */     //   597: fsub
/*     */     //   598: fmul
/*     */     //   599: fadd
/*     */     //   600: fconst_1
/*     */     //   601: fload #15
/*     */     //   603: fsub
/*     */     //   604: fconst_1
/*     */     //   605: fload #15
/*     */     //   607: fsub
/*     */     //   608: fmul
/*     */     //   609: fadd
/*     */     //   610: fload #12
/*     */     //   612: fload #12
/*     */     //   614: fmul
/*     */     //   615: fadd
/*     */     //   616: fstore #24
/*     */     //   618: fload #24
/*     */     //   620: fload #16
/*     */     //   622: fcmpg
/*     */     //   623: ifge -> 634
/*     */     //   626: fload #24
/*     */     //   628: fstore #16
/*     */     //   630: bipush #7
/*     */     //   632: istore #17
/*     */     //   634: iload #10
/*     */     //   636: iconst_2
/*     */     //   637: imul
/*     */     //   638: iload #11
/*     */     //   640: iconst_2
/*     */     //   641: imul
/*     */     //   642: iload #6
/*     */     //   644: imul
/*     */     //   645: iconst_2
/*     */     //   646: imul
/*     */     //   647: iadd
/*     */     //   648: istore #25
/*     */     //   650: iload #17
/*     */     //   652: bipush #8
/*     */     //   654: iand
/*     */     //   655: ifeq -> 676
/*     */     //   658: aload #9
/*     */     //   660: iload #25
/*     */     //   662: iconst_1
/*     */     //   663: bastore
/*     */     //   664: aload #8
/*     */     //   666: iload #25
/*     */     //   668: fconst_1
/*     */     //   669: fload #12
/*     */     //   671: fsub
/*     */     //   672: fastore
/*     */     //   673: goto -> 683
/*     */     //   676: aload #8
/*     */     //   678: iload #25
/*     */     //   680: fload #12
/*     */     //   682: fastore
/*     */     //   683: iload #10
/*     */     //   685: iconst_2
/*     */     //   686: imul
/*     */     //   687: iconst_1
/*     */     //   688: iadd
/*     */     //   689: iload #11
/*     */     //   691: iconst_2
/*     */     //   692: imul
/*     */     //   693: iload #6
/*     */     //   695: imul
/*     */     //   696: iconst_2
/*     */     //   697: imul
/*     */     //   698: iadd
/*     */     //   699: istore #26
/*     */     //   701: iload #17
/*     */     //   703: iconst_4
/*     */     //   704: iand
/*     */     //   705: ifeq -> 726
/*     */     //   708: aload #9
/*     */     //   710: iload #26
/*     */     //   712: iconst_1
/*     */     //   713: bastore
/*     */     //   714: aload #8
/*     */     //   716: iload #26
/*     */     //   718: fconst_1
/*     */     //   719: fload #13
/*     */     //   721: fsub
/*     */     //   722: fastore
/*     */     //   723: goto -> 733
/*     */     //   726: aload #8
/*     */     //   728: iload #26
/*     */     //   730: fload #13
/*     */     //   732: fastore
/*     */     //   733: iload #10
/*     */     //   735: iconst_2
/*     */     //   736: imul
/*     */     //   737: iload #11
/*     */     //   739: iconst_2
/*     */     //   740: imul
/*     */     //   741: iconst_1
/*     */     //   742: iadd
/*     */     //   743: iload #6
/*     */     //   745: imul
/*     */     //   746: iconst_2
/*     */     //   747: imul
/*     */     //   748: iadd
/*     */     //   749: istore #27
/*     */     //   751: iload #17
/*     */     //   753: iconst_2
/*     */     //   754: iand
/*     */     //   755: ifeq -> 776
/*     */     //   758: aload #9
/*     */     //   760: iload #27
/*     */     //   762: iconst_1
/*     */     //   763: bastore
/*     */     //   764: aload #8
/*     */     //   766: iload #27
/*     */     //   768: fconst_1
/*     */     //   769: fload #14
/*     */     //   771: fsub
/*     */     //   772: fastore
/*     */     //   773: goto -> 783
/*     */     //   776: aload #8
/*     */     //   778: iload #27
/*     */     //   780: fload #14
/*     */     //   782: fastore
/*     */     //   783: iload #10
/*     */     //   785: iconst_2
/*     */     //   786: imul
/*     */     //   787: iconst_1
/*     */     //   788: iadd
/*     */     //   789: iload #11
/*     */     //   791: iconst_2
/*     */     //   792: imul
/*     */     //   793: iconst_1
/*     */     //   794: iadd
/*     */     //   795: iload #6
/*     */     //   797: imul
/*     */     //   798: iconst_2
/*     */     //   799: imul
/*     */     //   800: iadd
/*     */     //   801: istore #28
/*     */     //   803: iload #17
/*     */     //   805: iconst_1
/*     */     //   806: iand
/*     */     //   807: ifeq -> 828
/*     */     //   810: aload #9
/*     */     //   812: iload #28
/*     */     //   814: iconst_1
/*     */     //   815: bastore
/*     */     //   816: aload #8
/*     */     //   818: iload #28
/*     */     //   820: fconst_1
/*     */     //   821: fload #15
/*     */     //   823: fsub
/*     */     //   824: fastore
/*     */     //   825: goto -> 835
/*     */     //   828: aload #8
/*     */     //   830: iload #28
/*     */     //   832: fload #15
/*     */     //   834: fastore
/*     */     //   835: iinc #11, 1
/*     */     //   838: goto -> 89
/*     */     //   841: iinc #10, 1
/*     */     //   844: goto -> 79
/*     */     //   847: iconst_0
/*     */     //   848: istore #10
/*     */     //   850: iload #10
/*     */     //   852: iload #6
/*     */     //   854: iconst_2
/*     */     //   855: imul
/*     */     //   856: if_icmpge -> 1268
/*     */     //   859: iconst_2
/*     */     //   860: istore #11
/*     */     //   862: iload #11
/*     */     //   864: iload #7
/*     */     //   866: iconst_2
/*     */     //   867: imul
/*     */     //   868: iconst_2
/*     */     //   869: isub
/*     */     //   870: if_icmpge -> 1262
/*     */     //   873: iconst_1
/*     */     //   874: iload #10
/*     */     //   876: iconst_2
/*     */     //   877: irem
/*     */     //   878: iconst_2
/*     */     //   879: imul
/*     */     //   880: isub
/*     */     //   881: istore #12
/*     */     //   883: aload #9
/*     */     //   885: iload #10
/*     */     //   887: iload #11
/*     */     //   889: iload #6
/*     */     //   891: imul
/*     */     //   892: iconst_2
/*     */     //   893: imul
/*     */     //   894: iadd
/*     */     //   895: baload
/*     */     //   896: istore #13
/*     */     //   898: aload #9
/*     */     //   900: iload #10
/*     */     //   902: iload #11
/*     */     //   904: iconst_1
/*     */     //   905: iadd
/*     */     //   906: iload #6
/*     */     //   908: imul
/*     */     //   909: iconst_2
/*     */     //   910: imul
/*     */     //   911: iadd
/*     */     //   912: baload
/*     */     //   913: istore #14
/*     */     //   915: iload #13
/*     */     //   917: iload #14
/*     */     //   919: if_icmpeq -> 1256
/*     */     //   922: aload #8
/*     */     //   924: iload #10
/*     */     //   926: iload #11
/*     */     //   928: iload #6
/*     */     //   930: imul
/*     */     //   931: iconst_2
/*     */     //   932: imul
/*     */     //   933: iadd
/*     */     //   934: faload
/*     */     //   935: fconst_1
/*     */     //   936: aload #8
/*     */     //   938: iload #10
/*     */     //   940: iload #11
/*     */     //   942: iconst_1
/*     */     //   943: iadd
/*     */     //   944: iload #6
/*     */     //   946: imul
/*     */     //   947: iconst_2
/*     */     //   948: imul
/*     */     //   949: iadd
/*     */     //   950: faload
/*     */     //   951: fsub
/*     */     //   952: fcmpl
/*     */     //   953: ifne -> 1256
/*     */     //   956: aload #9
/*     */     //   958: iload #10
/*     */     //   960: iload #12
/*     */     //   962: iadd
/*     */     //   963: iload #11
/*     */     //   965: iload #6
/*     */     //   967: imul
/*     */     //   968: iconst_2
/*     */     //   969: imul
/*     */     //   970: iadd
/*     */     //   971: baload
/*     */     //   972: ifeq -> 1256
/*     */     //   975: aload #9
/*     */     //   977: iload #10
/*     */     //   979: iload #12
/*     */     //   981: iadd
/*     */     //   982: iload #11
/*     */     //   984: iconst_1
/*     */     //   985: iadd
/*     */     //   986: iload #6
/*     */     //   988: imul
/*     */     //   989: iconst_2
/*     */     //   990: imul
/*     */     //   991: iadd
/*     */     //   992: baload
/*     */     //   993: ifeq -> 1256
/*     */     //   996: aload #9
/*     */     //   998: iload #10
/*     */     //   1000: iload #12
/*     */     //   1002: iadd
/*     */     //   1003: iload #11
/*     */     //   1005: iconst_1
/*     */     //   1006: isub
/*     */     //   1007: iload #6
/*     */     //   1009: imul
/*     */     //   1010: iconst_2
/*     */     //   1011: imul
/*     */     //   1012: iadd
/*     */     //   1013: baload
/*     */     //   1014: ifne -> 1039
/*     */     //   1017: aload #9
/*     */     //   1019: iload #10
/*     */     //   1021: iload #11
/*     */     //   1023: iconst_1
/*     */     //   1024: isub
/*     */     //   1025: iload #6
/*     */     //   1027: imul
/*     */     //   1028: iconst_2
/*     */     //   1029: imul
/*     */     //   1030: iadd
/*     */     //   1031: baload
/*     */     //   1032: ifne -> 1039
/*     */     //   1035: iconst_1
/*     */     //   1036: goto -> 1040
/*     */     //   1039: iconst_0
/*     */     //   1040: istore #15
/*     */     //   1042: aload #9
/*     */     //   1044: iload #10
/*     */     //   1046: iload #12
/*     */     //   1048: iadd
/*     */     //   1049: iload #11
/*     */     //   1051: iconst_2
/*     */     //   1052: iadd
/*     */     //   1053: iload #6
/*     */     //   1055: imul
/*     */     //   1056: iconst_2
/*     */     //   1057: imul
/*     */     //   1058: iadd
/*     */     //   1059: baload
/*     */     //   1060: ifne -> 1085
/*     */     //   1063: aload #9
/*     */     //   1065: iload #10
/*     */     //   1067: iload #11
/*     */     //   1069: iconst_2
/*     */     //   1070: iadd
/*     */     //   1071: iload #6
/*     */     //   1073: imul
/*     */     //   1074: iconst_2
/*     */     //   1075: imul
/*     */     //   1076: iadd
/*     */     //   1077: baload
/*     */     //   1078: ifne -> 1085
/*     */     //   1081: iconst_1
/*     */     //   1082: goto -> 1086
/*     */     //   1085: iconst_0
/*     */     //   1086: istore #16
/*     */     //   1088: iload #15
/*     */     //   1090: ifne -> 1098
/*     */     //   1093: iload #16
/*     */     //   1095: ifeq -> 1256
/*     */     //   1098: iload #15
/*     */     //   1100: ifeq -> 1127
/*     */     //   1103: iload #16
/*     */     //   1105: ifeq -> 1127
/*     */     //   1108: iload #11
/*     */     //   1110: iload #7
/*     */     //   1112: iconst_2
/*     */     //   1113: idiv
/*     */     //   1114: if_icmple -> 1121
/*     */     //   1117: iconst_1
/*     */     //   1118: goto -> 1122
/*     */     //   1121: iconst_0
/*     */     //   1122: istore #17
/*     */     //   1124: goto -> 1141
/*     */     //   1127: iload #15
/*     */     //   1129: ifeq -> 1138
/*     */     //   1132: iconst_0
/*     */     //   1133: istore #17
/*     */     //   1135: goto -> 1141
/*     */     //   1138: iconst_1
/*     */     //   1139: istore #17
/*     */     //   1141: iload #17
/*     */     //   1143: iload #13
/*     */     //   1145: if_icmpeq -> 1256
/*     */     //   1148: aload #9
/*     */     //   1150: iload #10
/*     */     //   1152: iload #11
/*     */     //   1154: iload #6
/*     */     //   1156: imul
/*     */     //   1157: iconst_2
/*     */     //   1158: imul
/*     */     //   1159: iadd
/*     */     //   1160: iload #13
/*     */     //   1162: ifne -> 1169
/*     */     //   1165: iconst_1
/*     */     //   1166: goto -> 1170
/*     */     //   1169: iconst_0
/*     */     //   1170: bastore
/*     */     //   1171: aload #8
/*     */     //   1173: iload #10
/*     */     //   1175: iload #11
/*     */     //   1177: iload #6
/*     */     //   1179: imul
/*     */     //   1180: iconst_2
/*     */     //   1181: imul
/*     */     //   1182: iadd
/*     */     //   1183: fconst_1
/*     */     //   1184: aload #8
/*     */     //   1186: iload #10
/*     */     //   1188: iload #11
/*     */     //   1190: iload #6
/*     */     //   1192: imul
/*     */     //   1193: iconst_2
/*     */     //   1194: imul
/*     */     //   1195: iadd
/*     */     //   1196: faload
/*     */     //   1197: fsub
/*     */     //   1198: fastore
/*     */     //   1199: aload #9
/*     */     //   1201: iload #10
/*     */     //   1203: iload #11
/*     */     //   1205: iconst_1
/*     */     //   1206: iadd
/*     */     //   1207: iload #6
/*     */     //   1209: imul
/*     */     //   1210: iconst_2
/*     */     //   1211: imul
/*     */     //   1212: iadd
/*     */     //   1213: iload #14
/*     */     //   1215: ifne -> 1222
/*     */     //   1218: iconst_1
/*     */     //   1219: goto -> 1223
/*     */     //   1222: iconst_0
/*     */     //   1223: bastore
/*     */     //   1224: aload #8
/*     */     //   1226: iload #10
/*     */     //   1228: iload #11
/*     */     //   1230: iconst_1
/*     */     //   1231: iadd
/*     */     //   1232: iload #6
/*     */     //   1234: imul
/*     */     //   1235: iconst_2
/*     */     //   1236: imul
/*     */     //   1237: iadd
/*     */     //   1238: fconst_1
/*     */     //   1239: aload #8
/*     */     //   1241: iload #10
/*     */     //   1243: iload #11
/*     */     //   1245: iconst_1
/*     */     //   1246: iadd
/*     */     //   1247: iload #6
/*     */     //   1249: imul
/*     */     //   1250: iconst_2
/*     */     //   1251: imul
/*     */     //   1252: iadd
/*     */     //   1253: faload
/*     */     //   1254: fsub
/*     */     //   1255: fastore
/*     */     //   1256: iinc #11, 2
/*     */     //   1259: goto -> 862
/*     */     //   1262: iinc #10, 1
/*     */     //   1265: goto -> 850
/*     */     //   1268: iconst_0
/*     */     //   1269: istore #10
/*     */     //   1271: iload #10
/*     */     //   1273: iload #6
/*     */     //   1275: iconst_2
/*     */     //   1276: imul
/*     */     //   1277: if_icmpge -> 1506
/*     */     //   1280: iconst_0
/*     */     //   1281: istore #11
/*     */     //   1283: iload #11
/*     */     //   1285: iload #7
/*     */     //   1287: iconst_2
/*     */     //   1288: imul
/*     */     //   1289: iconst_2
/*     */     //   1290: isub
/*     */     //   1291: if_icmpge -> 1500
/*     */     //   1294: iload #10
/*     */     //   1296: ifle -> 1319
/*     */     //   1299: aload #9
/*     */     //   1301: iload #10
/*     */     //   1303: iconst_1
/*     */     //   1304: isub
/*     */     //   1305: iload #11
/*     */     //   1307: iconst_1
/*     */     //   1308: iadd
/*     */     //   1309: iload #6
/*     */     //   1311: imul
/*     */     //   1312: iconst_2
/*     */     //   1313: imul
/*     */     //   1314: iadd
/*     */     //   1315: baload
/*     */     //   1316: ifne -> 1350
/*     */     //   1319: iload #10
/*     */     //   1321: iload #6
/*     */     //   1323: iconst_2
/*     */     //   1324: imul
/*     */     //   1325: iconst_1
/*     */     //   1326: isub
/*     */     //   1327: if_icmpge -> 1494
/*     */     //   1330: aload #9
/*     */     //   1332: iload #10
/*     */     //   1334: iconst_1
/*     */     //   1335: iadd
/*     */     //   1336: iload #11
/*     */     //   1338: iconst_1
/*     */     //   1339: iadd
/*     */     //   1340: iload #6
/*     */     //   1342: imul
/*     */     //   1343: iconst_2
/*     */     //   1344: imul
/*     */     //   1345: iadd
/*     */     //   1346: baload
/*     */     //   1347: ifeq -> 1494
/*     */     //   1350: aload #9
/*     */     //   1352: iload #10
/*     */     //   1354: iload #11
/*     */     //   1356: iload #6
/*     */     //   1358: imul
/*     */     //   1359: iconst_2
/*     */     //   1360: imul
/*     */     //   1361: iadd
/*     */     //   1362: baload
/*     */     //   1363: ifeq -> 1494
/*     */     //   1366: aload #9
/*     */     //   1368: iload #10
/*     */     //   1370: iload #11
/*     */     //   1372: iconst_1
/*     */     //   1373: iadd
/*     */     //   1374: iload #6
/*     */     //   1376: imul
/*     */     //   1377: iconst_2
/*     */     //   1378: imul
/*     */     //   1379: iadd
/*     */     //   1380: baload
/*     */     //   1381: ifne -> 1494
/*     */     //   1384: aload #9
/*     */     //   1386: iload #10
/*     */     //   1388: iload #11
/*     */     //   1390: iconst_2
/*     */     //   1391: iadd
/*     */     //   1392: iload #6
/*     */     //   1394: imul
/*     */     //   1395: iconst_2
/*     */     //   1396: imul
/*     */     //   1397: iadd
/*     */     //   1398: baload
/*     */     //   1399: ifeq -> 1494
/*     */     //   1402: aload #8
/*     */     //   1404: iload #10
/*     */     //   1406: iload #11
/*     */     //   1408: iload #6
/*     */     //   1410: imul
/*     */     //   1411: iconst_2
/*     */     //   1412: imul
/*     */     //   1413: iadd
/*     */     //   1414: faload
/*     */     //   1415: f2d
/*     */     //   1416: ldc2_w 0.5
/*     */     //   1419: dcmpl
/*     */     //   1420: ifge -> 1446
/*     */     //   1423: aload #8
/*     */     //   1425: iload #10
/*     */     //   1427: iload #11
/*     */     //   1429: iconst_2
/*     */     //   1430: iadd
/*     */     //   1431: iload #6
/*     */     //   1433: imul
/*     */     //   1434: iconst_2
/*     */     //   1435: imul
/*     */     //   1436: iadd
/*     */     //   1437: faload
/*     */     //   1438: f2d
/*     */     //   1439: ldc2_w 0.5
/*     */     //   1442: dcmpl
/*     */     //   1443: iflt -> 1494
/*     */     //   1446: aload #9
/*     */     //   1448: iload #10
/*     */     //   1450: iload #11
/*     */     //   1452: iconst_1
/*     */     //   1453: iadd
/*     */     //   1454: iload #6
/*     */     //   1456: imul
/*     */     //   1457: iconst_2
/*     */     //   1458: imul
/*     */     //   1459: iadd
/*     */     //   1460: iconst_1
/*     */     //   1461: bastore
/*     */     //   1462: aload #8
/*     */     //   1464: iload #10
/*     */     //   1466: iload #11
/*     */     //   1468: iconst_1
/*     */     //   1469: iadd
/*     */     //   1470: iload #6
/*     */     //   1472: imul
/*     */     //   1473: iconst_2
/*     */     //   1474: imul
/*     */     //   1475: iadd
/*     */     //   1476: fconst_1
/*     */     //   1477: aload #8
/*     */     //   1479: iload #10
/*     */     //   1481: iload #11
/*     */     //   1483: iconst_1
/*     */     //   1484: iadd
/*     */     //   1485: iload #6
/*     */     //   1487: imul
/*     */     //   1488: iconst_2
/*     */     //   1489: imul
/*     */     //   1490: iadd
/*     */     //   1491: faload
/*     */     //   1492: fsub
/*     */     //   1493: fastore
/*     */     //   1494: iinc #11, 1
/*     */     //   1497: goto -> 1283
/*     */     //   1500: iinc #10, 1
/*     */     //   1503: goto -> 1271
/*     */     //   1506: iload #6
/*     */     //   1508: iload #7
/*     */     //   1510: imul
/*     */     //   1511: anewarray net/minecraft/class_2680
/*     */     //   1514: astore #10
/*     */     //   1516: fconst_0
/*     */     //   1517: fstore #11
/*     */     //   1519: iconst_0
/*     */     //   1520: istore #12
/*     */     //   1522: iload #12
/*     */     //   1524: iload #6
/*     */     //   1526: if_icmpge -> 2142
/*     */     //   1529: iconst_0
/*     */     //   1530: istore #13
/*     */     //   1532: iload #13
/*     */     //   1534: iload #7
/*     */     //   1536: if_icmpge -> 2136
/*     */     //   1539: fload #11
/*     */     //   1541: aload #8
/*     */     //   1543: iload #12
/*     */     //   1545: iconst_2
/*     */     //   1546: imul
/*     */     //   1547: iload #13
/*     */     //   1549: iconst_2
/*     */     //   1550: imul
/*     */     //   1551: iload #6
/*     */     //   1553: imul
/*     */     //   1554: iconst_2
/*     */     //   1555: imul
/*     */     //   1556: iadd
/*     */     //   1557: faload
/*     */     //   1558: aload #8
/*     */     //   1560: iload #12
/*     */     //   1562: iconst_2
/*     */     //   1563: imul
/*     */     //   1564: iload #13
/*     */     //   1566: iconst_2
/*     */     //   1567: imul
/*     */     //   1568: iload #6
/*     */     //   1570: imul
/*     */     //   1571: iconst_2
/*     */     //   1572: imul
/*     */     //   1573: iadd
/*     */     //   1574: faload
/*     */     //   1575: fmul
/*     */     //   1576: fadd
/*     */     //   1577: fstore #11
/*     */     //   1579: fload #11
/*     */     //   1581: aload #8
/*     */     //   1583: iload #12
/*     */     //   1585: iconst_2
/*     */     //   1586: imul
/*     */     //   1587: iconst_1
/*     */     //   1588: iadd
/*     */     //   1589: iload #13
/*     */     //   1591: iconst_2
/*     */     //   1592: imul
/*     */     //   1593: iload #6
/*     */     //   1595: imul
/*     */     //   1596: iconst_2
/*     */     //   1597: imul
/*     */     //   1598: iadd
/*     */     //   1599: faload
/*     */     //   1600: aload #8
/*     */     //   1602: iload #12
/*     */     //   1604: iconst_2
/*     */     //   1605: imul
/*     */     //   1606: iconst_1
/*     */     //   1607: iadd
/*     */     //   1608: iload #13
/*     */     //   1610: iconst_2
/*     */     //   1611: imul
/*     */     //   1612: iload #6
/*     */     //   1614: imul
/*     */     //   1615: iconst_2
/*     */     //   1616: imul
/*     */     //   1617: iadd
/*     */     //   1618: faload
/*     */     //   1619: fmul
/*     */     //   1620: fadd
/*     */     //   1621: fstore #11
/*     */     //   1623: fload #11
/*     */     //   1625: aload #8
/*     */     //   1627: iload #12
/*     */     //   1629: iconst_2
/*     */     //   1630: imul
/*     */     //   1631: iload #13
/*     */     //   1633: iconst_2
/*     */     //   1634: imul
/*     */     //   1635: iconst_1
/*     */     //   1636: iadd
/*     */     //   1637: iload #6
/*     */     //   1639: imul
/*     */     //   1640: iconst_2
/*     */     //   1641: imul
/*     */     //   1642: iadd
/*     */     //   1643: faload
/*     */     //   1644: aload #8
/*     */     //   1646: iload #12
/*     */     //   1648: iconst_2
/*     */     //   1649: imul
/*     */     //   1650: iload #13
/*     */     //   1652: iconst_2
/*     */     //   1653: imul
/*     */     //   1654: iconst_1
/*     */     //   1655: iadd
/*     */     //   1656: iload #6
/*     */     //   1658: imul
/*     */     //   1659: iconst_2
/*     */     //   1660: imul
/*     */     //   1661: iadd
/*     */     //   1662: faload
/*     */     //   1663: fmul
/*     */     //   1664: fadd
/*     */     //   1665: fstore #11
/*     */     //   1667: fload #11
/*     */     //   1669: aload #8
/*     */     //   1671: iload #12
/*     */     //   1673: iconst_2
/*     */     //   1674: imul
/*     */     //   1675: iconst_1
/*     */     //   1676: iadd
/*     */     //   1677: iload #13
/*     */     //   1679: iconst_2
/*     */     //   1680: imul
/*     */     //   1681: iconst_1
/*     */     //   1682: iadd
/*     */     //   1683: iload #6
/*     */     //   1685: imul
/*     */     //   1686: iconst_2
/*     */     //   1687: imul
/*     */     //   1688: iadd
/*     */     //   1689: faload
/*     */     //   1690: aload #8
/*     */     //   1692: iload #12
/*     */     //   1694: iconst_2
/*     */     //   1695: imul
/*     */     //   1696: iconst_1
/*     */     //   1697: iadd
/*     */     //   1698: iload #13
/*     */     //   1700: iconst_2
/*     */     //   1701: imul
/*     */     //   1702: iconst_1
/*     */     //   1703: iadd
/*     */     //   1704: iload #6
/*     */     //   1706: imul
/*     */     //   1707: iconst_2
/*     */     //   1708: imul
/*     */     //   1709: iadd
/*     */     //   1710: faload
/*     */     //   1711: fmul
/*     */     //   1712: fadd
/*     */     //   1713: fstore #11
/*     */     //   1715: iconst_0
/*     */     //   1716: istore #14
/*     */     //   1718: aload #9
/*     */     //   1720: iload #12
/*     */     //   1722: iconst_2
/*     */     //   1723: imul
/*     */     //   1724: iload #13
/*     */     //   1726: iconst_2
/*     */     //   1727: imul
/*     */     //   1728: iload #6
/*     */     //   1730: imul
/*     */     //   1731: iconst_2
/*     */     //   1732: imul
/*     */     //   1733: iadd
/*     */     //   1734: baload
/*     */     //   1735: ifeq -> 1745
/*     */     //   1738: iload #14
/*     */     //   1740: bipush #8
/*     */     //   1742: ior
/*     */     //   1743: istore #14
/*     */     //   1745: aload #9
/*     */     //   1747: iload #12
/*     */     //   1749: iconst_2
/*     */     //   1750: imul
/*     */     //   1751: iconst_1
/*     */     //   1752: iadd
/*     */     //   1753: iload #13
/*     */     //   1755: iconst_2
/*     */     //   1756: imul
/*     */     //   1757: iload #6
/*     */     //   1759: imul
/*     */     //   1760: iconst_2
/*     */     //   1761: imul
/*     */     //   1762: iadd
/*     */     //   1763: baload
/*     */     //   1764: ifeq -> 1773
/*     */     //   1767: iload #14
/*     */     //   1769: iconst_4
/*     */     //   1770: ior
/*     */     //   1771: istore #14
/*     */     //   1773: aload #9
/*     */     //   1775: iload #12
/*     */     //   1777: iconst_2
/*     */     //   1778: imul
/*     */     //   1779: iload #13
/*     */     //   1781: iconst_2
/*     */     //   1782: imul
/*     */     //   1783: iconst_1
/*     */     //   1784: iadd
/*     */     //   1785: iload #6
/*     */     //   1787: imul
/*     */     //   1788: iconst_2
/*     */     //   1789: imul
/*     */     //   1790: iadd
/*     */     //   1791: baload
/*     */     //   1792: ifeq -> 1801
/*     */     //   1795: iload #14
/*     */     //   1797: iconst_2
/*     */     //   1798: ior
/*     */     //   1799: istore #14
/*     */     //   1801: aload #9
/*     */     //   1803: iload #12
/*     */     //   1805: iconst_2
/*     */     //   1806: imul
/*     */     //   1807: iconst_1
/*     */     //   1808: iadd
/*     */     //   1809: iload #13
/*     */     //   1811: iconst_2
/*     */     //   1812: imul
/*     */     //   1813: iconst_1
/*     */     //   1814: iadd
/*     */     //   1815: iload #6
/*     */     //   1817: imul
/*     */     //   1818: iconst_2
/*     */     //   1819: imul
/*     */     //   1820: iadd
/*     */     //   1821: baload
/*     */     //   1822: ifeq -> 1831
/*     */     //   1825: iload #14
/*     */     //   1827: iconst_1
/*     */     //   1828: ior
/*     */     //   1829: istore #14
/*     */     //   1831: aload #10
/*     */     //   1833: iload #12
/*     */     //   1835: iload #13
/*     */     //   1837: iload #6
/*     */     //   1839: imul
/*     */     //   1840: iadd
/*     */     //   1841: iload #14
/*     */     //   1843: tableswitch default -> 2114, 0 -> 1920, 1 -> 2114, 2 -> 2114, 3 -> 1956, 4 -> 2114, 5 -> 2114, 6 -> 2114, 7 -> 2080, 8 -> 2114, 9 -> 2114, 10 -> 2114, 11 -> 2012, 12 -> 1934, 13 -> 2046, 14 -> 1978, 15 -> 1924
/*     */     //   1920: aconst_null
/*     */     //   1921: goto -> 2129
/*     */     //   1924: aload_1
/*     */     //   1925: invokevirtual full : ()Lnet/minecraft/class_2248;
/*     */     //   1928: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   1931: goto -> 2129
/*     */     //   1934: aload_1
/*     */     //   1935: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*     */     //   1938: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   1941: getstatic net/minecraft/class_2482.field_11501 : Lnet/minecraft/class_2754;
/*     */     //   1944: getstatic net/minecraft/class_2771.field_12679 : Lnet/minecraft/class_2771;
/*     */     //   1947: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   1950: checkcast net/minecraft/class_2680
/*     */     //   1953: goto -> 2129
/*     */     //   1956: aload_1
/*     */     //   1957: invokevirtual slab : ()Lnet/minecraft/class_2248;
/*     */     //   1960: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   1963: getstatic net/minecraft/class_2482.field_11501 : Lnet/minecraft/class_2754;
/*     */     //   1966: getstatic net/minecraft/class_2771.field_12681 : Lnet/minecraft/class_2771;
/*     */     //   1969: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   1972: checkcast net/minecraft/class_2680
/*     */     //   1975: goto -> 2129
/*     */     //   1978: aload_1
/*     */     //   1979: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*     */     //   1982: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   1985: getstatic net/minecraft/class_2510.field_11571 : Lnet/minecraft/class_2754;
/*     */     //   1988: getstatic net/minecraft/class_2350.field_11039 : Lnet/minecraft/class_2350;
/*     */     //   1991: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   1994: checkcast net/minecraft/class_2680
/*     */     //   1997: getstatic net/minecraft/class_2510.field_11572 : Lnet/minecraft/class_2754;
/*     */     //   2000: getstatic net/minecraft/class_2760.field_12619 : Lnet/minecraft/class_2760;
/*     */     //   2003: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2006: checkcast net/minecraft/class_2680
/*     */     //   2009: goto -> 2129
/*     */     //   2012: aload_1
/*     */     //   2013: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*     */     //   2016: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   2019: getstatic net/minecraft/class_2510.field_11571 : Lnet/minecraft/class_2754;
/*     */     //   2022: getstatic net/minecraft/class_2350.field_11039 : Lnet/minecraft/class_2350;
/*     */     //   2025: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2028: checkcast net/minecraft/class_2680
/*     */     //   2031: getstatic net/minecraft/class_2510.field_11572 : Lnet/minecraft/class_2754;
/*     */     //   2034: getstatic net/minecraft/class_2760.field_12617 : Lnet/minecraft/class_2760;
/*     */     //   2037: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2040: checkcast net/minecraft/class_2680
/*     */     //   2043: goto -> 2129
/*     */     //   2046: aload_1
/*     */     //   2047: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*     */     //   2050: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   2053: getstatic net/minecraft/class_2510.field_11571 : Lnet/minecraft/class_2754;
/*     */     //   2056: getstatic net/minecraft/class_2350.field_11034 : Lnet/minecraft/class_2350;
/*     */     //   2059: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2062: checkcast net/minecraft/class_2680
/*     */     //   2065: getstatic net/minecraft/class_2510.field_11572 : Lnet/minecraft/class_2754;
/*     */     //   2068: getstatic net/minecraft/class_2760.field_12619 : Lnet/minecraft/class_2760;
/*     */     //   2071: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2074: checkcast net/minecraft/class_2680
/*     */     //   2077: goto -> 2129
/*     */     //   2080: aload_1
/*     */     //   2081: invokevirtual stair : ()Lnet/minecraft/class_2248;
/*     */     //   2084: invokevirtual method_9564 : ()Lnet/minecraft/class_2680;
/*     */     //   2087: getstatic net/minecraft/class_2510.field_11571 : Lnet/minecraft/class_2754;
/*     */     //   2090: getstatic net/minecraft/class_2350.field_11034 : Lnet/minecraft/class_2350;
/*     */     //   2093: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2096: checkcast net/minecraft/class_2680
/*     */     //   2099: getstatic net/minecraft/class_2510.field_11572 : Lnet/minecraft/class_2754;
/*     */     //   2102: getstatic net/minecraft/class_2760.field_12617 : Lnet/minecraft/class_2760;
/*     */     //   2105: invokevirtual method_11657 : (Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;
/*     */     //   2108: checkcast net/minecraft/class_2680
/*     */     //   2111: goto -> 2129
/*     */     //   2114: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   2117: dup
/*     */     //   2118: iload #14
/*     */     //   2120: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
/*     */     //   2125: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2128: athrow
/*     */     //   2129: aastore
/*     */     //   2130: iinc #13, 1
/*     */     //   2133: goto -> 1532
/*     */     //   2136: iinc #12, 1
/*     */     //   2139: goto -> 1522
/*     */     //   2142: new com/moulberry/axiom/tools/text/TextDrawing$RenderedGlyph
/*     */     //   2145: dup
/*     */     //   2146: fload #11
/*     */     //   2148: aload #10
/*     */     //   2150: invokespecial <init> : (F[Lnet/minecraft/class_2680;)V
/*     */     //   2153: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #291	-> 0
/*     */     //   #292	-> 9
/*     */     //   #294	-> 16
/*     */     //   #295	-> 34
/*     */     //   #297	-> 54
/*     */     //   #298	-> 65
/*     */     //   #300	-> 76
/*     */     //   #301	-> 86
/*     */     //   #302	-> 96
/*     */     //   #303	-> 117
/*     */     //   #304	-> 140
/*     */     //   #305	-> 163
/*     */     //   #307	-> 188
/*     */     //   #308	-> 201
/*     */     //   #309	-> 214
/*     */     //   #310	-> 227
/*     */     //   #312	-> 240
/*     */     //   #314	-> 265
/*     */     //   #323	-> 268
/*     */     //   #324	-> 309
/*     */     //   #325	-> 317
/*     */     //   #327	-> 321
/*     */     //   #330	-> 325
/*     */     //   #331	-> 358
/*     */     //   #332	-> 366
/*     */     //   #334	-> 370
/*     */     //   #337	-> 374
/*     */     //   #338	-> 407
/*     */     //   #339	-> 415
/*     */     //   #341	-> 419
/*     */     //   #344	-> 422
/*     */     //   #345	-> 459
/*     */     //   #346	-> 467
/*     */     //   #349	-> 471
/*     */     //   #352	-> 475
/*     */     //   #353	-> 512
/*     */     //   #354	-> 520
/*     */     //   #357	-> 524
/*     */     //   #360	-> 528
/*     */     //   #361	-> 565
/*     */     //   #362	-> 573
/*     */     //   #365	-> 577
/*     */     //   #368	-> 581
/*     */     //   #369	-> 618
/*     */     //   #370	-> 626
/*     */     //   #373	-> 630
/*     */     //   #376	-> 634
/*     */     //   #377	-> 650
/*     */     //   #378	-> 658
/*     */     //   #379	-> 664
/*     */     //   #381	-> 676
/*     */     //   #383	-> 683
/*     */     //   #384	-> 701
/*     */     //   #385	-> 708
/*     */     //   #386	-> 714
/*     */     //   #388	-> 726
/*     */     //   #390	-> 733
/*     */     //   #391	-> 751
/*     */     //   #392	-> 758
/*     */     //   #393	-> 764
/*     */     //   #395	-> 776
/*     */     //   #397	-> 783
/*     */     //   #398	-> 803
/*     */     //   #399	-> 810
/*     */     //   #400	-> 816
/*     */     //   #402	-> 828
/*     */     //   #301	-> 835
/*     */     //   #300	-> 841
/*     */     //   #407	-> 847
/*     */     //   #408	-> 859
/*     */     //   #409	-> 873
/*     */     //   #410	-> 883
/*     */     //   #411	-> 898
/*     */     //   #414	-> 915
/*     */     //   #416	-> 956
/*     */     //   #417	-> 996
/*     */     //   #418	-> 1042
/*     */     //   #420	-> 1088
/*     */     //   #422	-> 1098
/*     */     //   #423	-> 1108
/*     */     //   #424	-> 1127
/*     */     //   #425	-> 1132
/*     */     //   #427	-> 1138
/*     */     //   #430	-> 1141
/*     */     //   #431	-> 1148
/*     */     //   #432	-> 1171
/*     */     //   #433	-> 1199
/*     */     //   #434	-> 1224
/*     */     //   #408	-> 1256
/*     */     //   #407	-> 1262
/*     */     //   #443	-> 1268
/*     */     //   #444	-> 1280
/*     */     //   #445	-> 1294
/*     */     //   #446	-> 1350
/*     */     //   #447	-> 1446
/*     */     //   #448	-> 1462
/*     */     //   #444	-> 1494
/*     */     //   #443	-> 1500
/*     */     //   #454	-> 1506
/*     */     //   #456	-> 1516
/*     */     //   #457	-> 1519
/*     */     //   #458	-> 1529
/*     */     //   #460	-> 1539
/*     */     //   #461	-> 1579
/*     */     //   #462	-> 1623
/*     */     //   #463	-> 1667
/*     */     //   #465	-> 1715
/*     */     //   #466	-> 1718
/*     */     //   #467	-> 1745
/*     */     //   #468	-> 1773
/*     */     //   #469	-> 1801
/*     */     //   #471	-> 1831
/*     */     //   #472	-> 1920
/*     */     //   #473	-> 1924
/*     */     //   #474	-> 1934
/*     */     //   #475	-> 1956
/*     */     //   #476	-> 1978
/*     */     //   #477	-> 1991
/*     */     //   #478	-> 2012
/*     */     //   #479	-> 2025
/*     */     //   #480	-> 2046
/*     */     //   #481	-> 2059
/*     */     //   #482	-> 2080
/*     */     //   #483	-> 2093
/*     */     //   #484	-> 2114
/*     */     //   #458	-> 2130
/*     */     //   #457	-> 2136
/*     */     //   #489	-> 2142
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   117	718	12	one	F
/*     */     //   140	695	13	two	F
/*     */     //   163	672	14	three	F
/*     */     //   188	647	15	four	F
/*     */     //   265	570	16	lowestError	F
/*     */     //   268	567	17	lowestErrorPixels	I
/*     */     //   309	526	18	fullBlockError	F
/*     */     //   358	477	19	topSlabError	F
/*     */     //   407	428	20	bottomSlabError	F
/*     */     //   459	376	21	topWestStairError	F
/*     */     //   512	323	22	botWestStairError	F
/*     */     //   565	270	23	topEastStairError	F
/*     */     //   618	217	24	botEastStairError	F
/*     */     //   650	185	25	oneIdx	I
/*     */     //   701	134	26	twoIdx	I
/*     */     //   751	84	27	threeIdx	I
/*     */     //   803	32	28	fourIdx	I
/*     */     //   89	752	11	y	I
/*     */     //   79	768	10	x	I
/*     */     //   1124	3	17	halfTop	Z
/*     */     //   1135	3	17	halfTop	Z
/*     */     //   1141	115	17	halfTop	Z
/*     */     //   1042	214	15	topEmpty	Z
/*     */     //   1088	168	16	bottomEmpty	Z
/*     */     //   883	373	12	otherSideOffsetX	I
/*     */     //   898	358	13	top	Z
/*     */     //   915	341	14	bottom	Z
/*     */     //   862	400	11	y	I
/*     */     //   850	418	10	x	I
/*     */     //   1283	217	11	y	I
/*     */     //   1271	235	10	x	I
/*     */     //   1718	412	14	b	I
/*     */     //   1532	604	13	y	I
/*     */     //   1522	620	12	x	I
/*     */     //   0	2154	0	bitmap	Ljava/nio/ByteBuffer;
/*     */     //   0	2154	1	blocks	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*     */     //   0	2154	2	quad	Lorg/lwjgl/stb/STBTTAlignedQuad;
/*     */     //   0	2154	3	xOffset	I
/*     */     //   9	2145	4	x0	I
/*     */     //   16	2138	5	y0	I
/*     */     //   34	2120	6	width	I
/*     */     //   54	2100	7	height	I
/*     */     //   65	2089	8	errors	[F
/*     */     //   76	2078	9	pixels	[Z
/*     */     //   1516	638	10	blockArray	[Lnet/minecraft/class_2680;
/*     */     //   1519	635	11	totalError	F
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
/*     */   private static float lookup(ByteBuffer bitmap, STBTTAlignedQuad quad, int x, int y) {
/* 493 */     if (x >= quad.x1()) return 0.0F; 
/* 494 */     if (y >= quad.y1()) return 0.0F; 
/* 495 */     if (x < quad.x0()) return 0.0F; 
/* 496 */     if (y < quad.y0()) return 0.0F;
/*     */     
/* 498 */     float sf = (quad.x1() - x) / (quad.x1() - quad.x0());
/* 499 */     float s = (quad.s0() * sf + quad.s1() * (1.0F - sf)) * 1023.0F;
/* 500 */     float tf = (quad.y1() - y) / (quad.y1() - quad.y0());
/* 501 */     float t = (quad.t0() * tf + quad.t1() * (1.0F - tf)) * 1023.0F;
/*     */     
/* 503 */     float sFrac = s - (float)Math.floor(s);
/* 504 */     float tFrac = t - (float)Math.floor(t);
/*     */     
/* 506 */     float total = 0.0F;
/* 507 */     total += (bitmap.get((int)Math.floor(s) + (int)Math.floor(t) * 1024) & 0xFF) * (1.0F - sFrac) * (1.0F - tFrac);
/* 508 */     total += (bitmap.get((int)Math.floor(s) + (int)Math.ceil(t) * 1024) & 0xFF) * (1.0F - sFrac) * tFrac;
/* 509 */     total += (bitmap.get((int)Math.ceil(s) + (int)Math.floor(t) * 1024) & 0xFF) * sFrac * (1.0F - tFrac);
/* 510 */     total += (bitmap.get((int)Math.ceil(s) + (int)Math.ceil(t) * 1024) & 0xFF) * sFrac * tFrac;
/* 511 */     return total / 255.0F;
/*     */   }
/*     */   
/*     */   private static int getCodepoint(String text, int i, int[] out) {
/* 515 */     char c1 = text.charAt(i);
/* 516 */     if (Character.isHighSurrogate(c1) && i + 1 < text.length()) {
/* 517 */       char c2 = text.charAt(i + 1);
/* 518 */       if (Character.isLowSurrogate(c2)) {
/* 519 */         out[0] = Character.toCodePoint(c1, c2);
/* 520 */         return 2;
/*     */       } 
/*     */     } 
/* 523 */     out[0] = c1;
/* 524 */     return 1;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\text\TextDrawing.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */