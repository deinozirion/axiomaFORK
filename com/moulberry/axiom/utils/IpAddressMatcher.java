/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import java.net.InetAddress;
/*    */ import java.net.UnknownHostException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class IpAddressMatcher
/*    */ {
/*    */   private final int nMaskBits;
/*    */   private final InetAddress requiredAddress;
/*    */   
/*    */   public IpAddressMatcher(String ipAddress) {
/* 48 */     if (ipAddress.indexOf('/') > 0) {
/* 49 */       String[] addressAndMask = ipAddress.split("/");
/* 50 */       ipAddress = addressAndMask[0];
/* 51 */       this.nMaskBits = Integer.parseInt(addressAndMask[1]);
/*    */     } else {
/*    */       
/* 54 */       this.nMaskBits = -1;
/*    */     } 
/* 56 */     this.requiredAddress = parseAddress(ipAddress);
/* 57 */     assert (this.requiredAddress.getAddress()).length * 8 >= this.nMaskBits : 
/* 58 */       String.format("IP address %s is too short for bitmask of length %d", new Object[] {
/* 59 */           ipAddress, Integer.valueOf(this.nMaskBits) });
/*    */   }
/*    */   
/*    */   public boolean matches(String address) {
/* 63 */     InetAddress remoteAddress = parseAddress(address);
/*    */     
/* 65 */     if (!this.requiredAddress.getClass().equals(remoteAddress.getClass())) {
/* 66 */       return false;
/*    */     }
/*    */     
/* 69 */     if (this.nMaskBits < 0) {
/* 70 */       return remoteAddress.equals(this.requiredAddress);
/*    */     }
/*    */     
/* 73 */     byte[] remAddr = remoteAddress.getAddress();
/* 74 */     byte[] reqAddr = this.requiredAddress.getAddress();
/*    */     
/* 76 */     int nMaskFullBytes = this.nMaskBits / 8;
/* 77 */     byte finalByte = (byte)(65280 >> (this.nMaskBits & 0x7));
/*    */     
/* 79 */     for (int i = 0; i < nMaskFullBytes; i++) {
/* 80 */       if (remAddr[i] != reqAddr[i]) {
/* 81 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 85 */     if (finalByte != 0) {
/* 86 */       return ((remAddr[nMaskFullBytes] & finalByte) == (reqAddr[nMaskFullBytes] & finalByte));
/*    */     }
/*    */     
/* 89 */     return true;
/*    */   }
/*    */   
/*    */   private InetAddress parseAddress(String address) {
/*    */     try {
/* 94 */       return InetAddress.getByName(address);
/*    */     }
/* 96 */     catch (UnknownHostException e) {
/* 97 */       throw new IllegalArgumentException("Failed to parse address" + address, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\IpAddressMatcher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */