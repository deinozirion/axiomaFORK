/*     */ package com.moulberry.axiom.editor.windows.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.blueprint.BlueprintHeader;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Bp
/*     */   extends BlueprintOrDirectory
/*     */ {
/*     */   private PathWrapper path;
/*     */   public final BlueprintHeader blueprint;
/*     */   
/*     */   public Bp(PathWrapper path, BlueprintHeader blueprint) {
/*  82 */     this.path = path;
/*  83 */     this.blueprint = blueprint;
/*     */   }
/*     */ 
/*     */   
/*     */   public PathWrapper path() {
/*  88 */     return this.path;
/*     */   }
/*     */ 
/*     */   
/*     */   public void path(Path path) {
/*  93 */     this.path = new PathWrapper(path, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean nameContainsLower(String string) {
/*  98 */     return this.blueprint.name().toLowerCase(Locale.ROOT).contains(string);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsAllTags(Collection<String> tags) {
/* 103 */     return (new HashSet(this.blueprint.tags())).containsAll(tags);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 108 */     if (obj == this) return true; 
/* 109 */     if (obj == null || obj.getClass() != getClass()) return false; 
/* 110 */     Bp that = (Bp)obj;
/* 111 */     return Objects.equals(this.path, that.path);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 116 */     return this.path.hashCode();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintOrDirectory$Bp.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */