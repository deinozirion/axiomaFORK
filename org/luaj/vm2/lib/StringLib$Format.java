/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.Buffer;
/*     */ import org.luaj.vm2.LuaString;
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
/*     */ final class Format
/*     */   extends VarArgFunction
/*     */ {
/*     */   public Varargs invoke(Varargs args) {
/* 260 */     LuaString fmt = args.checkstring(1);
/* 261 */     int n = fmt.length();
/* 262 */     Buffer result = new Buffer(n);
/* 263 */     int arg = 1;
/*     */ 
/*     */     
/* 266 */     for (int i = 0; i < n;) {
/* 267 */       switch (c = fmt.luaByte(i++)) {
/*     */         case 10:
/* 269 */           result.append("\n");
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 37:
/* 275 */           if (i < n) {
/* 276 */             LuaString s; if ((c = fmt.luaByte(i)) == 37) {
/* 277 */               i++;
/* 278 */               result.append((byte)37); break;
/*     */             } 
/* 280 */             arg++;
/* 281 */             StringLib.FormatDesc fdsc = new StringLib.FormatDesc(StringLib.this, args, fmt, i);
/* 282 */             i += fdsc.length;
/* 283 */             switch (fdsc.conversion) {
/*     */               case 99:
/* 285 */                 fdsc.format(result, (byte)args.checkint(arg));
/*     */                 break;
/*     */               case 100:
/*     */               case 105:
/* 289 */                 fdsc.format(result, args.checklong(arg));
/*     */                 break;
/*     */               case 88:
/*     */               case 111:
/*     */               case 117:
/*     */               case 120:
/* 295 */                 fdsc.format(result, args.checklong(arg));
/*     */                 break;
/*     */               case 69:
/*     */               case 71:
/*     */               case 101:
/*     */               case 102:
/*     */               case 103:
/* 302 */                 fdsc.format(result, args.checkdouble(arg));
/*     */                 break;
/*     */               case 113:
/* 305 */                 StringLib.addquoted(result, args.checkstring(arg));
/*     */                 break;
/*     */               case 115:
/* 308 */                 s = args.checkstring(arg);
/* 309 */                 if (fdsc.precision == -1 && s.length() >= 100) {
/* 310 */                   result.append(s); break;
/*     */                 } 
/* 312 */                 fdsc.format(result, s);
/*     */                 break;
/*     */             } 
/*     */ 
/*     */             
/* 317 */             error("invalid option '%" + (char)fdsc.conversion + "' to 'format'");
/*     */           } 
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 325 */     return (Varargs)result.tostring();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\StringLib$Format.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */