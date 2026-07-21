/*     */ package org.antlr.axiom.v4.runtime;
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
/*     */ public class RuntimeMetaData
/*     */ {
/*     */   public static final String VERSION = "4.7.1";
/*     */   
/*     */   public static String getRuntimeVersion() {
/*  83 */     return "4.7.1";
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
/*     */   public static void checkVersion(String generatingToolVersion, String compileTimeVersion) {
/* 145 */     String runtimeVersion = "4.7.1";
/* 146 */     boolean runtimeConflictsWithGeneratingTool = false;
/* 147 */     boolean runtimeConflictsWithCompileTimeTool = false;
/*     */     
/* 149 */     if (generatingToolVersion != null)
/*     */     {
/*     */       
/* 152 */       runtimeConflictsWithGeneratingTool = (!runtimeVersion.equals(generatingToolVersion) && !getMajorMinorVersion(runtimeVersion).equals(getMajorMinorVersion(generatingToolVersion)));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 157 */     runtimeConflictsWithCompileTimeTool = (!runtimeVersion.equals(compileTimeVersion) && !getMajorMinorVersion(runtimeVersion).equals(getMajorMinorVersion(compileTimeVersion)));
/*     */     
/* 159 */     if (runtimeConflictsWithGeneratingTool) {
/* 160 */       System.err.printf("ANTLR Tool version %s used for code generation does not match the current runtime version %s", new Object[] { generatingToolVersion, runtimeVersion });
/*     */     }
/*     */     
/* 163 */     if (runtimeConflictsWithCompileTimeTool) {
/* 164 */       System.err.printf("ANTLR Runtime version %s used for parser compilation does not match the current runtime version %s", new Object[] { compileTimeVersion, runtimeVersion });
/*     */     }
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
/*     */   public static String getMajorMinorVersion(String version) {
/* 179 */     int firstDot = version.indexOf('.');
/* 180 */     int secondDot = (firstDot >= 0) ? version.indexOf('.', firstDot + 1) : -1;
/* 181 */     int firstDash = version.indexOf('-');
/* 182 */     int referenceLength = version.length();
/* 183 */     if (secondDot >= 0) {
/* 184 */       referenceLength = Math.min(referenceLength, secondDot);
/*     */     }
/*     */     
/* 187 */     if (firstDash >= 0) {
/* 188 */       referenceLength = Math.min(referenceLength, firstDash);
/*     */     }
/*     */     
/* 191 */     return version.substring(0, referenceLength);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\RuntimeMetaData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */