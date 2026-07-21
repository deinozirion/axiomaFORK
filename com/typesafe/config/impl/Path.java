/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Path
/*     */ {
/*     */   private final String first;
/*     */   private final Path remainder;
/*     */   
/*     */   Path(String first, Path remainder) {
/*  16 */     this.first = first;
/*  17 */     this.remainder = remainder;
/*     */   }
/*     */   
/*     */   Path(String... elements) {
/*  21 */     if (elements.length == 0)
/*  22 */       throw new ConfigException.BugOrBroken("empty path"); 
/*  23 */     this.first = elements[0];
/*  24 */     if (elements.length > 1) {
/*  25 */       PathBuilder pb = new PathBuilder();
/*  26 */       for (int i = 1; i < elements.length; i++) {
/*  27 */         pb.appendKey(elements[i]);
/*     */       }
/*  29 */       this.remainder = pb.result();
/*     */     } else {
/*  31 */       this.remainder = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   Path(List<Path> pathsToConcat) {
/*  37 */     this(pathsToConcat.iterator());
/*     */   }
/*     */ 
/*     */   
/*     */   Path(Iterator<Path> i) {
/*  42 */     if (!i.hasNext()) {
/*  43 */       throw new ConfigException.BugOrBroken("empty path");
/*     */     }
/*  45 */     Path firstPath = i.next();
/*  46 */     this.first = firstPath.first;
/*     */     
/*  48 */     PathBuilder pb = new PathBuilder();
/*  49 */     if (firstPath.remainder != null) {
/*  50 */       pb.appendPath(firstPath.remainder);
/*     */     }
/*  52 */     while (i.hasNext()) {
/*  53 */       pb.appendPath(i.next());
/*     */     }
/*  55 */     this.remainder = pb.result();
/*     */   }
/*     */   
/*     */   String first() {
/*  59 */     return this.first;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Path remainder() {
/*  67 */     return this.remainder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Path parent() {
/*  75 */     if (this.remainder == null) {
/*  76 */       return null;
/*     */     }
/*  78 */     PathBuilder pb = new PathBuilder();
/*  79 */     Path p = this;
/*  80 */     while (p.remainder != null) {
/*  81 */       pb.appendKey(p.first);
/*  82 */       p = p.remainder;
/*     */     } 
/*  84 */     return pb.result();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String last() {
/*  92 */     Path p = this;
/*  93 */     while (p.remainder != null) {
/*  94 */       p = p.remainder;
/*     */     }
/*  96 */     return p.first;
/*     */   }
/*     */   
/*     */   Path prepend(Path toPrepend) {
/* 100 */     PathBuilder pb = new PathBuilder();
/* 101 */     pb.appendPath(toPrepend);
/* 102 */     pb.appendPath(this);
/* 103 */     return pb.result();
/*     */   }
/*     */   
/*     */   int length() {
/* 107 */     int count = 1;
/* 108 */     Path p = this.remainder;
/* 109 */     while (p != null) {
/* 110 */       count++;
/* 111 */       p = p.remainder;
/*     */     } 
/* 113 */     return count;
/*     */   }
/*     */   
/*     */   Path subPath(int removeFromFront) {
/* 117 */     int count = removeFromFront;
/* 118 */     Path p = this;
/* 119 */     while (p != null && count > 0) {
/* 120 */       count--;
/* 121 */       p = p.remainder;
/*     */     } 
/* 123 */     return p;
/*     */   }
/*     */   
/*     */   Path subPath(int firstIndex, int lastIndex) {
/* 127 */     if (lastIndex < firstIndex) {
/* 128 */       throw new ConfigException.BugOrBroken("bad call to subPath");
/*     */     }
/* 130 */     Path from = subPath(firstIndex);
/* 131 */     PathBuilder pb = new PathBuilder();
/* 132 */     int count = lastIndex - firstIndex;
/* 133 */     while (count > 0) {
/* 134 */       count--;
/* 135 */       pb.appendKey(from.first());
/* 136 */       from = from.remainder();
/* 137 */       if (from == null)
/* 138 */         throw new ConfigException.BugOrBroken("subPath lastIndex out of range " + lastIndex); 
/*     */     } 
/* 140 */     return pb.result();
/*     */   }
/*     */   
/*     */   boolean startsWith(Path other) {
/* 144 */     Path myRemainder = this;
/* 145 */     Path otherRemainder = other;
/* 146 */     if (otherRemainder.length() <= myRemainder.length()) {
/* 147 */       while (otherRemainder != null) {
/* 148 */         if (!otherRemainder.first().equals(myRemainder.first()))
/* 149 */           return false; 
/* 150 */         myRemainder = myRemainder.remainder();
/* 151 */         otherRemainder = otherRemainder.remainder();
/*     */       } 
/* 153 */       return true;
/*     */     } 
/* 155 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 160 */     if (other instanceof Path) {
/* 161 */       Path that = (Path)other;
/* 162 */       return (this.first.equals(that.first) && 
/* 163 */         ConfigImplUtil.equalsHandlingNull(this.remainder, that.remainder));
/*     */     } 
/*     */     
/* 166 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 172 */     return 41 * (41 + this.first.hashCode()) + ((this.remainder == null) ? 0 : this.remainder
/* 173 */       .hashCode());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean hasFunkyChars(String s) {
/* 179 */     int length = s.length();
/*     */     
/* 181 */     if (length == 0) {
/* 182 */       return false;
/*     */     }
/* 184 */     for (int i = 0; i < length; ) {
/* 185 */       char c = s.charAt(i);
/*     */       
/* 187 */       if (Character.isLetterOrDigit(c) || c == '-' || c == '_') {
/*     */         i++; continue;
/*     */       } 
/* 190 */       return true;
/*     */     } 
/* 192 */     return false;
/*     */   }
/*     */   
/*     */   private void appendToStringBuilder(StringBuilder sb) {
/* 196 */     if (hasFunkyChars(this.first) || this.first.isEmpty()) {
/* 197 */       sb.append(ConfigImplUtil.renderJsonString(this.first));
/*     */     } else {
/* 199 */       sb.append(this.first);
/* 200 */     }  if (this.remainder != null) {
/* 201 */       sb.append(".");
/* 202 */       this.remainder.appendToStringBuilder(sb);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 208 */     StringBuilder sb = new StringBuilder();
/* 209 */     sb.append("Path(");
/* 210 */     appendToStringBuilder(sb);
/* 211 */     sb.append(")");
/* 212 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String render() {
/* 220 */     StringBuilder sb = new StringBuilder();
/* 221 */     appendToStringBuilder(sb);
/* 222 */     return sb.toString();
/*     */   }
/*     */   
/*     */   static Path newKey(String key) {
/* 226 */     return new Path(key, null);
/*     */   }
/*     */   
/*     */   static Path newPath(String path) {
/* 230 */     return PathParser.parsePath(path);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Path.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */