/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.NativeImageExt;
/*    */ import java.io.ByteArrayOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.nio.channels.Channels;
/*    */ import java.nio.channels.WritableByteChannel;
/*    */ import net.minecraft.class_1011;
/*    */ import org.lwjgl.stb.STBImage;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ @Mixin({class_1011.class})
/*    */ public abstract class MixinNativeImage implements NativeImageExt {
/*    */   @Shadow
/*    */   protected abstract boolean method_24032(WritableByteChannel paramWritableByteChannel) throws IOException;
/*    */   
/*    */   public byte[] axiom$asByteArray() {
/*    */     
/* 20 */     try { ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(); 
/* 21 */       try { WritableByteChannel writableByteChannel = Channels.newChannel(byteArrayOutputStream); 
/* 22 */         try { if (!method_24032(writableByteChannel)) {
/* 23 */             throw new IOException("Could not write image to byte array: " + STBImage.stbi_failure_reason());
/*    */           }
/* 25 */           byte[] arrayOfByte = byteArrayOutputStream.toByteArray();
/* 26 */           if (writableByteChannel != null) writableByteChannel.close();
/*    */ 
/*    */           
/* 29 */           byteArrayOutputStream.close(); return arrayOfByte; } catch (Throwable throwable) { if (writableByteChannel != null) try { writableByteChannel.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e) { throw new RuntimeException(e); } catch (Throwable throwable) { try { byteArrayOutputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Exception e)
/* 30 */     { throw new RuntimeException(e); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinNativeImage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */