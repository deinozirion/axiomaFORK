/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import com.moulberry.axiom.HotbarManager;
/*    */ import com.moulberry.axiom.ServerConfig;
/*    */ import com.moulberry.axiom.editor.views.ViewManager;
/*    */ import com.moulberry.axiom.utils.BlockHelper;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.fabricmc.fabric.api.util.TriState;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundEnable
/*    */   implements AxiomClientboundPacket {
/* 20 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:enable");
/*    */   
/*    */   private boolean enabled;
/*    */   private ServerConfig config;
/* 24 */   public static ServerConfig lastReadServerConfig = null;
/*    */   
/*    */   public AxiomClientboundEnable() {
/* 27 */     this(true, ServerConfig.createDefault());
/*    */   }
/*    */   
/*    */   public AxiomClientboundEnable(boolean enabled, ServerConfig config) {
/* 31 */     this.enabled = enabled;
/* 32 */     this.config = config;
/*    */   }
/*    */   
/*    */   public AxiomClientboundEnable(class_2540 friendlyByteBuf) {
/*    */     try {
/* 37 */       this.enabled = friendlyByteBuf.readBoolean();
/* 38 */       if (this.enabled) {
/* 39 */         this.config = ServerConfig.read(friendlyByteBuf);
/* 40 */         if (this.config.setBufferMaxSize() < 30000) {
/* 41 */           throw new RuntimeException("Max Buffer Size is too low, got " + this.config.setBufferMaxSize() + ", minimum 30000");
/*    */         }
/* 43 */         lastReadServerConfig = this.config;
/*    */       } else {
/* 45 */         this.config = null;
/*    */       } 
/* 47 */     } catch (Exception e) {
/* 48 */       Axiom.LOGGER.error("Error while reading AxiomClientboundEnable", e);
/* 49 */       this.enabled = false;
/* 50 */       this.config = null;
/*    */     } 
/*    */ 
/*    */     
/* 54 */     if (friendlyByteBuf.readerIndex() < friendlyByteBuf.writerIndex()) {
/* 55 */       friendlyByteBuf.method_52988(friendlyByteBuf.writerIndex());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 61 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 66 */     friendlyByteBuf.method_52964(this.enabled);
/* 67 */     if (this.enabled) {
/* 68 */       this.config.write(friendlyByteBuf);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 74 */     boolean wasNotEnabled = ((Axiom.getInstance()).serverConfig == null);
/* 75 */     (Axiom.getInstance()).serverConfig = this.config;
/* 76 */     if (wasNotEnabled && this.config != null) {
/* 77 */       AxiomClient.onAxiomEnabled(client);
/*    */     }
/* 79 */     if (this.config != null) {
/* 80 */       BlockHelper.ignoreRotation = this.config.ignoreRotationSet();
/*    */     } else {
/* 82 */       BlockHelper.ignoreRotation = Set.of();
/*    */     } 
/* 84 */     ClientEvents.setNoPhysicalTrigger = TriState.DEFAULT;
/* 85 */     HotbarManager.updateLocation();
/* 86 */     ViewManager.updateLocation();
/*    */   }
/*    */   
/*    */   public static void register() {
/* 90 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundEnable::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundEnable.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */