/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import io.netty.buffer.Unpooled;
/*    */ import java.io.InputStream;
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.class_2540;
/*    */ 
/*    */ 
/*    */ public class BlueNoiseArray
/*    */ {
/* 11 */   public static float[] NOISE = new float[32768];
/*    */   static {
/* 13 */     InputStream inputStream = BlueNoiseArray.class.getClassLoader().getResourceAsStream("bluenoise.bin");
/*    */     try {
/* 15 */       byte[] bytes = inputStream.readAllBytes();
/* 16 */       class_2540 friendlyByteBuf = new class_2540(Unpooled.wrappedBuffer(bytes));
/* 17 */       for (int i = 0; i < NOISE.length; i++) {
/* 18 */         NOISE[i] = friendlyByteBuf.readFloat();
/* 19 */         if (NOISE[i] < 0.0F || NOISE[i] > 1.0F) {
/* 20 */           throw new RuntimeException();
/*    */         }
/*    */       } 
/* 23 */     } catch (Exception e) {
/* 24 */       Arrays.fill(NOISE, 0.5F);
/* 25 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\BlueNoiseArray.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */