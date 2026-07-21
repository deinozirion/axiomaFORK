/*    */ package com.fasterxml.jackson.axiom.core.json;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.Version;
/*    */ import com.fasterxml.jackson.axiom.core.Versioned;
/*    */ import com.fasterxml.jackson.axiom.core.util.VersionUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class PackageVersion
/*    */   implements Versioned
/*    */ {
/* 13 */   public static final Version VERSION = VersionUtil.parseVersion("2.14.2", "com.fasterxml.jackson.axiom.core", "jackson-core");
/*    */ 
/*    */ 
/*    */   
/*    */   public Version version() {
/* 18 */     return VERSION;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\json\PackageVersion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */