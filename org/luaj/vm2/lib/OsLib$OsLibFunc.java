/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import org.luaj.vm2.LuaTable;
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
/*     */ class OsLibFunc
/*     */   extends VarArgFunction
/*     */ {
/*     */   public OsLibFunc(int opcode, String name) {
/* 153 */     this.opcode = opcode;
/* 154 */     this.name = name; } public Varargs invoke(Varargs args) {
/*     */     try {
/*     */       String str1;
/*     */       String val;
/*     */       String s;
/*     */       long t;
/* 160 */       switch (this.opcode) {
/*     */         case 0:
/* 162 */           return (Varargs)valueOf(OsLib.this.clock());
/*     */         case 1:
/* 164 */           str1 = args.optjstring(1, "%c");
/* 165 */           t = args.isnumber(2) ? args.tolong(2) : OsLib.this.time(null);
/* 166 */           if (str1.equals("*t")) {
/* 167 */             Calendar d = Calendar.getInstance();
/* 168 */             d.setTime(new Date(t * 1000L));
/* 169 */             LuaTable tbl = LuaValue.tableOf();
/* 170 */             tbl.set("year", (LuaValue)LuaValue.valueOf(d.get(1)));
/* 171 */             tbl.set("month", (LuaValue)LuaValue.valueOf(d.get(2) + 1));
/* 172 */             tbl.set("day", (LuaValue)LuaValue.valueOf(d.get(5)));
/* 173 */             tbl.set("hour", (LuaValue)LuaValue.valueOf(d.get(11)));
/* 174 */             tbl.set("min", (LuaValue)LuaValue.valueOf(d.get(12)));
/* 175 */             tbl.set("sec", (LuaValue)LuaValue.valueOf(d.get(13)));
/* 176 */             tbl.set("wday", (LuaValue)LuaValue.valueOf(d.get(7)));
/* 177 */             tbl.set("yday", (LuaValue)LuaValue.valueOf(d.get(6)));
/* 178 */             tbl.set("isdst", (LuaValue)LuaValue.valueOf(OsLib.this.isDaylightSavingsTime(d)));
/* 179 */             return (Varargs)tbl;
/*     */           } 
/* 181 */           return (Varargs)valueOf(OsLib.date(str1, (t == -1L) ? OsLib.this.time(null) : t));
/*     */         
/*     */         case 2:
/* 184 */           return (Varargs)valueOf(OsLib.this.difftime(args.checkdouble(1), args.checkdouble(2)));
/*     */         case 3:
/* 186 */           return OsLib.this.execute(args.optjstring(1, null));
/*     */         case 4:
/* 188 */           OsLib.this.exit(args.optint(1, 0));
/* 189 */           return (Varargs)NONE;
/*     */         case 5:
/* 191 */           val = OsLib.this.getenv(args.checkjstring(1));
/* 192 */           return (val != null) ? (Varargs)valueOf(val) : (Varargs)NIL;
/*     */         
/*     */         case 6:
/* 195 */           OsLib.this.remove(args.checkjstring(1));
/* 196 */           return (Varargs)LuaValue.TRUE;
/*     */         case 7:
/* 198 */           OsLib.this.rename(args.checkjstring(1), args.checkjstring(2));
/* 199 */           return (Varargs)LuaValue.TRUE;
/*     */         case 8:
/* 201 */           s = OsLib.this.setlocale(args.optjstring(1, null), args.optjstring(2, "all"));
/* 202 */           return (s != null) ? (Varargs)valueOf(s) : (Varargs)NIL;
/*     */         
/*     */         case 9:
/* 205 */           return (Varargs)valueOf(OsLib.this.time(args.opttable(1, null)));
/*     */         case 10:
/* 207 */           return (Varargs)valueOf(OsLib.this.tmpname());
/*     */       } 
/* 209 */       return (Varargs)NONE;
/* 210 */     } catch (IOException e) {
/* 211 */       return varargsOf(NIL, (Varargs)valueOf(e.getMessage()));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\OsLib$OsLibFunc.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */