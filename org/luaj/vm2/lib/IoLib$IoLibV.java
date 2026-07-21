/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import java.io.IOException;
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
/*     */ final class IoLibV
/*     */   extends VarArgFunction
/*     */ {
/*     */   private IoLib.File f;
/*     */   public IoLib iolib;
/*     */   private boolean toclose;
/*     */   private Varargs args;
/*     */   
/*     */   public IoLibV() {}
/*     */   
/*     */   public IoLibV(IoLib.File f, String name, int opcode, IoLib iolib, boolean toclose, Varargs args) {
/* 313 */     this(f, name, opcode, iolib);
/* 314 */     this.toclose = toclose;
/* 315 */     this.args = args.dealias();
/*     */   }
/*     */   
/*     */   public IoLibV(IoLib.File f, String name, int opcode, IoLib iolib) {
/* 319 */     this.f = f;
/* 320 */     this.name = name;
/* 321 */     this.opcode = opcode;
/* 322 */     this.iolib = iolib;
/*     */   }
/*     */ 
/*     */   
/*     */   public Varargs invoke(Varargs args) {
/*     */     try {
/* 328 */       switch (this.opcode) {
/*     */         case 1:
/* 330 */           return this.iolib._io_flush();
/*     */         case 8:
/* 332 */           return this.iolib._io_tmpfile();
/*     */         case 0:
/* 334 */           return this.iolib._io_close(args.arg1());
/*     */         case 2:
/* 336 */           return this.iolib._io_input(args.arg1());
/*     */         case 5:
/* 338 */           return this.iolib._io_output(args.arg1());
/*     */         case 9:
/* 340 */           return this.iolib._io_type(args.arg1());
/*     */         case 6:
/* 342 */           return this.iolib._io_popen(args.checkjstring(1), args.optjstring(2, "r"));
/*     */         case 4:
/* 344 */           return this.iolib._io_open(args.checkjstring(1), args.optjstring(2, "r"));
/*     */         case 3:
/* 346 */           return this.iolib._io_lines(args);
/*     */         case 7:
/* 348 */           return this.iolib._io_read(args);
/*     */         case 10:
/* 350 */           return this.iolib._io_write(args);
/*     */         
/*     */         case 11:
/* 353 */           return this.iolib._file_close(args.arg1());
/*     */         case 12:
/* 355 */           return this.iolib._file_flush(args.arg1());
/*     */         case 16:
/* 357 */           return this.iolib._file_setvbuf(args.arg1(), args.checkjstring(2), args.optint(3, 8192));
/*     */         case 13:
/* 359 */           return this.iolib._file_lines(args);
/*     */         case 14:
/* 361 */           return this.iolib._file_read(args.arg1(), args.subargs(2));
/*     */         case 15:
/* 363 */           return this.iolib._file_seek(args.arg1(), args.optjstring(2, "cur"), args.optint(3, 0));
/*     */         case 17:
/* 365 */           return this.iolib._file_write(args.arg1(), args.subargs(2));
/*     */         
/*     */         case 18:
/* 368 */           return this.iolib._io_index(args.arg(2));
/*     */         case 19:
/* 370 */           return this.iolib._lines_iter(this.f, this.toclose, this.args);
/*     */       } 
/* 372 */     } catch (IOException ioe) {
/* 373 */       if (this.opcode == 19) {
/* 374 */         String s = ioe.getMessage();
/* 375 */         error((s != null) ? s : ioe.toString());
/*     */       } 
/* 377 */       return IoLib.errorresult(ioe);
/*     */     } 
/* 379 */     return (Varargs)NONE;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\IoLib$IoLibV.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */