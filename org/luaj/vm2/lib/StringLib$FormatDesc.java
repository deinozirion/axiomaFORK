/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.Buffer;
/*     */ import org.luaj.vm2.LuaString;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ import org.luaj.vm2.Varargs;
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
/*     */ class FormatDesc
/*     */ {
/*     */   private boolean leftAdjust;
/*     */   private boolean zeroPad;
/*     */   private boolean explicitPlus;
/*     */   private boolean space;
/*     */   private boolean alternateForm;
/*     */   private static final int MAX_FLAGS = 5;
/*     */   private int width;
/*     */   int precision;
/*     */   public final int conversion;
/*     */   public final int length;
/*     */   public final String src;
/*     */   
/*     */   public FormatDesc(Varargs args, LuaString strfrmt, int start) {
/* 379 */     int p = start, n = strfrmt.length();
/* 380 */     int c = 0;
/*     */     
/* 382 */     boolean moreFlags = true;
/* 383 */     while (moreFlags) {
/* 384 */       switch (c = (p < n) ? strfrmt.luaByte(p++) : 0) {
/*     */         case 45:
/* 386 */           this.leftAdjust = true;
/*     */           continue;
/*     */         case 43:
/* 389 */           this.explicitPlus = true;
/*     */           continue;
/*     */         case 32:
/* 392 */           this.space = true;
/*     */           continue;
/*     */         case 35:
/* 395 */           this.alternateForm = true;
/*     */           continue;
/*     */         case 48:
/* 398 */           this.zeroPad = true;
/*     */           continue;
/*     */       } 
/* 401 */       moreFlags = false;
/*     */     } 
/*     */ 
/*     */     
/* 405 */     if (p - start > 5) {
/* 406 */       LuaValue.error("invalid format (repeated flags)");
/*     */     }
/* 408 */     this.width = -1;
/* 409 */     if (Character.isDigit((char)c)) {
/* 410 */       this.width = c - 48;
/* 411 */       c = (p < n) ? strfrmt.luaByte(p++) : 0;
/* 412 */       if (Character.isDigit((char)c)) {
/* 413 */         this.width = this.width * 10 + c - 48;
/* 414 */         c = (p < n) ? strfrmt.luaByte(p++) : 0;
/*     */       } 
/*     */     } 
/*     */     
/* 418 */     this.precision = -1;
/* 419 */     if (c == 46) {
/* 420 */       c = (p < n) ? strfrmt.luaByte(p++) : 0;
/* 421 */       if (Character.isDigit((char)c)) {
/* 422 */         this.precision = c - 48;
/* 423 */         c = (p < n) ? strfrmt.luaByte(p++) : 0;
/* 424 */         if (Character.isDigit((char)c)) {
/* 425 */           this.precision = this.precision * 10 + c - 48;
/* 426 */           c = (p < n) ? strfrmt.luaByte(p++) : 0;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 431 */     if (Character.isDigit((char)c)) {
/* 432 */       LuaValue.error("invalid format (width or precision too long)");
/*     */     }
/* 434 */     this.zeroPad &= !this.leftAdjust ? 1 : 0;
/* 435 */     this.conversion = c;
/* 436 */     this.length = p - start;
/* 437 */     this.src = strfrmt.substring(start - 1, p).tojstring();
/*     */   }
/*     */ 
/*     */   
/*     */   public void format(Buffer buf, byte c) {
/* 442 */     buf.append(c);
/*     */   }
/*     */   
/*     */   public void format(Buffer buf, long number) {
/*     */     String digits;
/*     */     int nzeros;
/* 448 */     if (number == 0L && this.precision == 0) {
/* 449 */       digits = "";
/*     */     } else {
/*     */       int radix;
/* 452 */       switch (this.conversion) {
/*     */         case 88:
/*     */         case 120:
/* 455 */           radix = 16;
/*     */           break;
/*     */         case 111:
/* 458 */           radix = 8;
/*     */           break;
/*     */         default:
/* 461 */           radix = 10;
/*     */           break;
/*     */       } 
/* 464 */       digits = Long.toString(number, radix);
/* 465 */       if (this.conversion == 88) {
/* 466 */         digits = digits.toUpperCase();
/*     */       }
/*     */     } 
/* 469 */     int minwidth = digits.length();
/* 470 */     int ndigits = minwidth;
/*     */ 
/*     */     
/* 473 */     if (number < 0L) {
/* 474 */       ndigits--;
/* 475 */     } else if (this.explicitPlus || this.space) {
/* 476 */       minwidth++;
/*     */     } 
/*     */     
/* 479 */     if (this.precision > ndigits) {
/* 480 */       nzeros = this.precision - ndigits;
/* 481 */     } else if (this.precision == -1 && this.zeroPad && this.width > minwidth) {
/* 482 */       nzeros = this.width - minwidth;
/*     */     } else {
/* 484 */       nzeros = 0;
/*     */     } 
/* 486 */     minwidth += nzeros;
/* 487 */     int nspaces = (this.width > minwidth) ? (this.width - minwidth) : 0;
/*     */     
/* 489 */     if (!this.leftAdjust) {
/* 490 */       pad(buf, ' ', nspaces);
/*     */     }
/* 492 */     if (number < 0L) {
/* 493 */       if (nzeros > 0) {
/* 494 */         buf.append((byte)45);
/* 495 */         digits = digits.substring(1);
/*     */       } 
/* 497 */     } else if (this.explicitPlus) {
/* 498 */       buf.append((byte)43);
/* 499 */     } else if (this.space) {
/* 500 */       buf.append((byte)32);
/*     */     } 
/*     */     
/* 503 */     if (nzeros > 0) {
/* 504 */       pad(buf, '0', nzeros);
/*     */     }
/* 506 */     buf.append(digits);
/*     */     
/* 508 */     if (this.leftAdjust)
/* 509 */       pad(buf, ' ', nspaces); 
/*     */   }
/*     */   
/*     */   public void format(Buffer buf, double x) {
/* 513 */     buf.append(StringLib.this.format(this.src, x));
/*     */   }
/*     */   
/*     */   public void format(Buffer buf, LuaString s) {
/* 517 */     int nullindex = s.indexOf((byte)0, 0);
/* 518 */     if (nullindex != -1)
/* 519 */       s = s.substring(0, nullindex); 
/* 520 */     buf.append(s);
/*     */   }
/*     */   
/*     */   public final void pad(Buffer buf, char c, int n) {
/* 524 */     byte b = (byte)c;
/* 525 */     while (n-- > 0)
/* 526 */       buf.append(b); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\StringLib$FormatDesc.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */