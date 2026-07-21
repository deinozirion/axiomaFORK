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
/*     */ public abstract class BlueprintOrDirectory
/*     */ {
/*     */   BlueprintOrDirectory prevNode;
/*     */   BlueprintOrDirectory nextNode;
/*     */   BlueprintOrDirectory prevSearchNode;
/*     */   BlueprintOrDirectory nextSearchNode;
/*     */   
/*     */   public void unlink() {
/*  21 */     if (this.prevNode != null) this.prevNode.nextNode = this.nextNode; 
/*  22 */     if (this.nextNode != null) this.nextNode.prevNode = this.prevNode; 
/*  23 */     if (this.prevSearchNode != null) this.prevSearchNode.nextSearchNode = this.nextSearchNode; 
/*  24 */     if (this.nextSearchNode != null) this.nextSearchNode.prevSearchNode = this.prevSearchNode; 
/*  25 */     this.prevNode = null;
/*  26 */     this.nextNode = null;
/*  27 */     this.prevSearchNode = null;
/*  28 */     this.nextSearchNode = null;
/*     */   }
/*     */   
/*     */   public abstract PathWrapper path();
/*     */   
/*     */   public abstract void path(Path paramPath);
/*     */   
/*     */   public abstract boolean nameContainsLower(String paramString);
/*     */   
/*     */   public abstract boolean containsAllTags(Collection<String> paramCollection);
/*     */   
/*     */   public static final class Dir extends BlueprintOrDirectory { public Dir(BlueprintDirectory blueprintDirectory) {
/*  40 */       this.blueprintDirectory = blueprintDirectory;
/*     */     }
/*     */     public final BlueprintDirectory blueprintDirectory;
/*     */     
/*     */     public PathWrapper path() {
/*  45 */       return this.blueprintDirectory.path();
/*     */     }
/*     */ 
/*     */     
/*     */     public void path(Path path) {
/*  50 */       this.blueprintDirectory.setPath(new PathWrapper(path, null));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean nameContainsLower(String string) {
/*  55 */       return this.blueprintDirectory.path().getFileName().toLowerCase(Locale.ROOT).contains(string);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean containsAllTags(Collection<String> tags) {
/*  60 */       return this.blueprintDirectory.tags().containsAll(tags);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/*  65 */       if (this == o) return true; 
/*  66 */       if (o == null || getClass() != o.getClass()) return false; 
/*  67 */       Dir dir = (Dir)o;
/*  68 */       return this.blueprintDirectory.equals(dir.blueprintDirectory);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  73 */       return this.blueprintDirectory.hashCode();
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class Bp extends BlueprintOrDirectory {
/*     */     private PathWrapper path;
/*     */     public final BlueprintHeader blueprint;
/*     */     
/*     */     public Bp(PathWrapper path, BlueprintHeader blueprint) {
/*  82 */       this.path = path;
/*  83 */       this.blueprint = blueprint;
/*     */     }
/*     */ 
/*     */     
/*     */     public PathWrapper path() {
/*  88 */       return this.path;
/*     */     }
/*     */ 
/*     */     
/*     */     public void path(Path path) {
/*  93 */       this.path = new PathWrapper(path, null);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean nameContainsLower(String string) {
/*  98 */       return this.blueprint.name().toLowerCase(Locale.ROOT).contains(string);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean containsAllTags(Collection<String> tags) {
/* 103 */       return (new HashSet(this.blueprint.tags())).containsAll(tags);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 108 */       if (obj == this) return true; 
/* 109 */       if (obj == null || obj.getClass() != getClass()) return false; 
/* 110 */       Bp that = (Bp)obj;
/* 111 */       return Objects.equals(this.path, that.path);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 116 */       return this.path.hashCode();
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintOrDirectory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */