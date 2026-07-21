/*     */ package com.moulberry.axiom.mask;
/*     */ 
/*     */ import com.moulberry.axiom.AsyncChunkProvider;
/*     */ import com.moulberry.axiom.collections.ChunkedPredicateDistanceField;
/*     */ import com.moulberry.axiom.collections.Position2dToIntMap;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntFunction;
/*     */ import com.moulberry.axiom.mask.elements.LuaMaskElement;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_6880;
/*     */ import org.luaj.vm2.Globals;
/*     */ import org.luaj.vm2.LuaError;
/*     */ import org.luaj.vm2.LuaFunction;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ 
/*     */ public class MaskContext {
/*  32 */   public static int frame = 0;
/*  33 */   private int lastFrame = 0;
/*  34 */   private final class_2680[] blocks = new class_2680[27];
/*  35 */   private class_6880<class_1959> biome = null;
/*  36 */   private class_243 angleVector = null;
/*     */   
/*  38 */   private final class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */   
/*     */   private final Function<class_2338, class_2680> blockGetter;
/*     */   private final TriIntFunction<class_6880<class_1959>> biomeGetter;
/*     */   private final ChunkedPredicateDistanceField.SectionProvider sectionGetter;
/*  43 */   private final Position2dToIntMap heightmap = new Position2dToIntMap(-2147483648);
/*     */   
/*     */   private final int maximumY;
/*  46 */   private final Map<BlockCondition, ChunkedPredicateDistanceField> distanceFieldMap = new HashMap<>();
/*     */   private boolean triedToCompileLuaScript = false;
/*  48 */   private LuaFunction loadedScript = null;
/*  49 */   private Globals luaGlobals = null;
/*     */   
/*     */   public MaskContext(class_1937 level) {
/*  52 */     Objects.requireNonNull(level); this.blockGetter = level::method_8320;
/*  53 */     Objects.requireNonNull(level); this.biomeGetter = level::method_16359;
/*  54 */     this.sectionGetter = ((cx, cy, cz) -> {
/*     */         class_2818 chunk = (class_2818)level.method_8402(cx, cz, class_2806.field_12803, false);
/*     */         if (chunk == null) {
/*     */           return null;
/*     */         }
/*     */         int sectionY = chunk.method_31603(cy);
/*     */         if (sectionY < 0 || sectionY >= chunk.method_32890())
/*     */           return null; 
/*     */         class_2826 section = chunk.method_38259(sectionY);
/*     */         return section.method_12265();
/*     */       });
/*  65 */     this.maximumY = level.method_31600();
/*     */   }
/*     */   
/*     */   public MaskContext(AsyncChunkProvider provider) {
/*  69 */     Objects.requireNonNull(provider); this.blockGetter = provider::getBlockState;
/*  70 */     Objects.requireNonNull(provider); this.biomeGetter = provider::getBiome;
/*  71 */     Objects.requireNonNull(provider); this.sectionGetter = provider::getSection;
/*  72 */     this.maximumY = provider.getMaxY();
/*     */   }
/*     */   
/*     */   public MaskContext reset() {
/*  76 */     if (this.lastFrame != frame && this.luaGlobals != null) {
/*  77 */       this.lastFrame = frame;
/*  78 */       LuaHelper.updateExtraVariables(this.luaGlobals);
/*     */     } 
/*  80 */     Arrays.fill((Object[])this.blocks, (Object)null);
/*  81 */     this.biome = null;
/*  82 */     this.angleVector = null;
/*  83 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkedPredicateDistanceField getPredicateDistanceField(BlockCondition blockCondition) {
/*  88 */     return this.distanceFieldMap.computeIfAbsent(blockCondition, cond -> new ChunkedPredicateDistanceField(this.sectionGetter, blockCondition));
/*     */   }
/*     */   
/*     */   public boolean runScript(LuaMaskElement luaMaskElement, int x, int y, int z) {
/*  92 */     if (!this.triedToCompileLuaScript) {
/*  93 */       this.triedToCompileLuaScript = true;
/*     */       
/*  95 */       String script = luaMaskElement.getScript();
/*     */       
/*  97 */       this.luaGlobals = LuaHelper.createSandboxed();
/*  98 */       LuaHelper.initializeMask(this.luaGlobals, this, x, y, z);
/*     */       
/*     */       try {
/* 101 */         this.loadedScript = LuaHelper.compile(script, this.luaGlobals);
/* 102 */         ToolMaskWindow.luaExecutionError = null;
/* 103 */       } catch (LuaError luaError) {
/* 104 */         String message = luaError.getMessage();
/* 105 */         String[] splitMessage = message.split(":");
/* 106 */         ToolMaskWindow.luaExecutionError = splitMessage[splitMessage.length - 1];
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     if (this.loadedScript != null) {
/* 111 */       LuaHelper.setPosition(this.luaGlobals, x, y, z);
/*     */       
/*     */       try {
/* 114 */         LuaValue value = this.loadedScript.call();
/* 115 */         if (value.isboolean()) {
/* 116 */           return value.toboolean();
/*     */         }
/* 118 */         ToolMaskWindow.luaExecutionError = "expected boolean output, got " + value.typename() + " instead";
/* 119 */         this.loadedScript = null;
/*     */       }
/* 121 */       catch (LuaError luaError) {
/* 122 */         String message = luaError.getMessage();
/* 123 */         String[] splitMessage = message.split(":");
/* 124 */         ToolMaskWindow.luaExecutionError = splitMessage[splitMessage.length - 1];
/* 125 */         this.loadedScript = null;
/*     */       } 
/*     */     } 
/*     */     
/* 129 */     return false;
/*     */   }
/*     */   
/*     */   public int getHighestBlock(int x, int z) {
/* 133 */     int currentValue = this.heightmap.get(x, z);
/* 134 */     if (currentValue == Integer.MIN_VALUE) {
/* 135 */       int y = this.maximumY;
/*     */       
/*     */       while (true) {
/* 138 */         class_2680 blockState = this.blockGetter.apply(this.mutableBlockPos.method_10103(x, y, z));
/* 139 */         if (blockState.method_26204() == class_2246.field_10243 || blockState.method_51366()) {
/* 140 */           this.heightmap.put(x, z, y);
/* 141 */           return y;
/*     */         } 
/*     */         
/* 144 */         y--;
/*     */       } 
/*     */     } 
/* 147 */     return currentValue;
/*     */   }
/*     */   
/*     */   public class_243 getAngleVector(int x, int y, int z) {
/* 151 */     if (this.angleVector != null) {
/* 152 */       return this.angleVector;
/*     */     }
/*     */     
/* 155 */     int dirX = 0;
/* 156 */     int dirY = 0;
/* 157 */     int dirZ = 0;
/*     */     
/* 159 */     for (int xo = -2; xo <= 2; xo++) {
/* 160 */       for (int yo = -2; yo <= 2; yo++) {
/* 161 */         for (int zo = -2; zo <= 2; zo++) {
/* 162 */           class_2680 block = this.blockGetter.apply(this.mutableBlockPos.method_10103(x + xo, y + yo, z + zo));
/*     */           
/* 164 */           if (block.method_51366()) {
/* 165 */             dirX -= xo;
/* 166 */             dirY -= yo;
/* 167 */             dirZ -= zo;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 173 */     int dirSq = dirX * dirX + dirY * dirY + dirZ * dirZ;
/* 174 */     if (dirSq == 0) {
/* 175 */       this.angleVector = class_243.field_1353;
/* 176 */       return this.angleVector;
/*     */     } 
/*     */     
/* 179 */     double scale = 1.0D / Math.sqrt(dirSq);
/* 180 */     this.angleVector = new class_243(dirX * scale, dirY * scale, dirZ * scale);
/* 181 */     return this.angleVector;
/*     */   }
/*     */   
/*     */   public class_6880<class_1959> getBiomeAt(int x, int y, int z) {
/* 185 */     if (this.biome != null) return this.biome; 
/* 186 */     this.biome = (class_6880<class_1959>)this.biomeGetter.get(x >> 2, y >> 2, z >> 2);
/* 187 */     return this.biome;
/*     */   }
/*     */   
/*     */   public class_2680 getBlockStateAt(int x, int y, int z) {
/* 191 */     return this.blockGetter.apply(this.mutableBlockPos.method_10103(x, y, z));
/*     */   }
/*     */   
/*     */   public class_2680 getBlockState(int x, int y, int z) {
/* 195 */     class_2680 blockState = this.blocks[13];
/* 196 */     if (blockState == null) {
/* 197 */       this.blocks[13] = blockState = this.blockGetter.apply(this.mutableBlockPos.method_10103(x, y, z));
/*     */     }
/* 199 */     return blockState;
/*     */   }
/*     */   
/*     */   public class_2680 getBlockState(int x, int y, int z, int xo, int yo, int zo) {
/* 203 */     int index = 13 + xo * 9 + yo * 3 + zo;
/* 204 */     class_2680 blockState = this.blocks[index];
/* 205 */     if (blockState == null) {
/* 206 */       this.blocks[index] = blockState = this.blockGetter.apply(this.mutableBlockPos.method_10103(x + xo, y + yo, z + zo));
/*     */     }
/* 208 */     return blockState;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\MaskContext.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */