/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.tools.ServerHeightmaps;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.ByteArrayOutputStream;
/*    */ import java.util.function.Function;
/*    */ import javax.imageio.ImageIO;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundAddServerHeightmap
/*    */   implements AxiomClientboundPacket {
/* 16 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:add_server_heightmap");
/*    */   private final String name;
/*    */   private final BufferedImage bufferedImage;
/*    */   
/*    */   public AxiomClientboundAddServerHeightmap(String name, BufferedImage bufferedImage) {
/* 21 */     this.name = name;
/* 22 */     this.bufferedImage = bufferedImage;
/*    */   }
/*    */   
/*    */   public AxiomClientboundAddServerHeightmap(class_2540 friendlyByteBuf) {
/* 26 */     this.name = friendlyByteBuf.method_19772();
/*    */     
/* 28 */     byte[] pngData = friendlyByteBuf.method_10795();
/*    */     try {
/* 30 */       this.bufferedImage = ImageIO.read(new ByteArrayInputStream(pngData));
/* 31 */     } catch (Exception e) {
/* 32 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 38 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 43 */     friendlyByteBuf.method_10814(this.name);
/*    */     
/*    */     try {
/* 46 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 47 */       ImageIO.write(this.bufferedImage, "PNG", baos);
/*    */       
/* 49 */       friendlyByteBuf.method_10813(baos.toByteArray());
/* 50 */     } catch (Exception e) {
/* 51 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 57 */     ServerHeightmaps.add(this.name, this.bufferedImage);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 61 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundAddServerHeightmap::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundAddServerHeightmap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */