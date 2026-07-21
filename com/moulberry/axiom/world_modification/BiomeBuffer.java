/*    */ package com.moulberry.axiom.world_modification;
/*    */ 
/*    */ import com.moulberry.axiom.collections.Position2ByteMap;
/*    */ import com.moulberry.axiom.collections.PositionConsumer;
/*    */ import it.unimi.dsi.fastutil.objects.Object2ByteMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2ByteOpenHashMap;
/*    */ import net.minecraft.class_1959;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_5321;
/*    */ import net.minecraft.class_7924;
/*    */ 
/*    */ public class BiomeBuffer
/*    */   implements BlockOrBiomeBuffer {
/*    */   public final Position2ByteMap map;
/*    */   public final class_5321<class_1959>[] palette;
/*    */   private final Object2ByteMap<class_5321<class_1959>> paletteReverse;
/* 17 */   public int paletteSize = 0;
/*    */   
/*    */   public BiomeBuffer() {
/* 20 */     this.map = new Position2ByteMap();
/* 21 */     this.palette = (class_5321<class_1959>[])new class_5321[255];
/* 22 */     this.paletteReverse = (Object2ByteMap<class_5321<class_1959>>)new Object2ByteOpenHashMap();
/*    */   }
/*    */   
/*    */   private BiomeBuffer(Position2ByteMap map, class_5321<class_1959>[] palette, Object2ByteMap<class_5321<class_1959>> paletteReverse) {
/* 26 */     this.map = map;
/* 27 */     this.palette = palette;
/* 28 */     this.paletteReverse = paletteReverse;
/* 29 */     this.paletteSize = this.paletteReverse.size();
/*    */   }
/*    */   
/*    */   public void save(class_2540 friendlyByteBuf) {
/* 33 */     friendlyByteBuf.method_52997(this.paletteSize);
/* 34 */     for (int i = 0; i < this.paletteSize; i++) {
/* 35 */       friendlyByteBuf.method_44116(this.palette[i]);
/*    */     }
/* 37 */     this.map.save(friendlyByteBuf);
/*    */   }
/*    */   
/*    */   public static BiomeBuffer load(class_2540 friendlyByteBuf) {
/* 41 */     int paletteSize = friendlyByteBuf.readByte();
/* 42 */     class_5321[] arrayOfClass_5321 = new class_5321[255];
/* 43 */     Object2ByteOpenHashMap object2ByteOpenHashMap = new Object2ByteOpenHashMap();
/* 44 */     for (int i = 0; i < paletteSize; i++) {
/* 45 */       class_5321<class_1959> key = friendlyByteBuf.method_44112(class_7924.field_41236);
/* 46 */       arrayOfClass_5321[i] = key;
/* 47 */       object2ByteOpenHashMap.put(key, (byte)(i + 1));
/*    */     } 
/* 49 */     Position2ByteMap map = Position2ByteMap.load(friendlyByteBuf);
/* 50 */     return new BiomeBuffer(map, (class_5321<class_1959>[])arrayOfClass_5321, (Object2ByteMap<class_5321<class_1959>>)object2ByteOpenHashMap);
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 55 */     this.map.clear();
/*    */   }
/*    */   
/*    */   public void forEachEntry(PositionConsumer<class_5321<class_1959>> consumer) {
/* 59 */     this.map.forEachEntry((x, y, z, v) -> {
/*    */           if (v != 0)
/*    */             consumer.accept(x, y, z, this.palette[(v & 0xFF) - 1]); 
/*    */         });
/*    */   }
/*    */   public class_5321<class_1959> get(int quartX, int quartY, int quartZ) {
/* 65 */     int index = this.map.get(quartX, quartY, quartZ) & 0xFF;
/* 66 */     if (index == 0) return null; 
/* 67 */     return this.palette[index - 1];
/*    */   }
/*    */   
/*    */   private int getPaletteIndex(class_5321<class_1959> biome) {
/* 71 */     int index = this.paletteReverse.getOrDefault(biome, (byte)0) & 0xFF;
/* 72 */     if (index != 0) return index;
/*    */     
/* 74 */     index = this.paletteSize;
/* 75 */     if (index >= this.palette.length) {
/* 76 */       throw new UnsupportedOperationException("Too many biomes! :(");
/*    */     }
/*    */     
/* 79 */     this.palette[index] = biome;
/* 80 */     this.paletteReverse.put(biome, (byte)(index + 1));
/*    */     
/* 82 */     this.paletteSize++;
/* 83 */     return index + 1;
/*    */   }
/*    */   
/*    */   public void set(int quartX, int quartY, int quartZ, class_5321<class_1959> biome) {
/* 87 */     this.map.put(quartX, quartY, quartZ, (byte)getPaletteIndex(biome));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\BiomeBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */