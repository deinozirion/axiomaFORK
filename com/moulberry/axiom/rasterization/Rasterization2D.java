/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntConsumer;
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntFunction;
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntFloatConsumer;
/*     */ import java.util.Arrays;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Vector2f;
/*     */ import org.joml.Vector2i;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Rasterization2D
/*     */ {
/*     */   public static void triangle(Vector2i one, Vector2i two, Vector2i three, BiIntConsumer consumer) {
/*  19 */     triangle(one.x, one.y, two.x, two.y, three.x, three.y, consumer);
/*     */   }
/*     */   
/*     */   public static void triangle(int x1, int y1, int x2, int y2, int x3, int y3, BiIntConsumer consumer) {
/*  23 */     Vector2i[] extremeIfColinear = getExtremePointsIfColinear(x1, y1, x2, y2, x3, y3);
/*  24 */     if (extremeIfColinear != null) {
/*     */       
/*  26 */       bresenham(extremeIfColinear[0], extremeIfColinear[1], consumer);
/*     */       
/*     */       return;
/*     */     } 
/*  30 */     int minY = Math.min(y1, Math.min(y2, y3));
/*  31 */     int maxY = Math.max(y1, Math.max(y2, y3));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  36 */     if (((new Vector3f((x2 - x1), (y2 - y1), 0.0F)).cross((x3 - x1), (y3 - y1), 0.0F)).z < 0.0F) {
/*     */       
/*  38 */       int temp = x2;
/*  39 */       x2 = x3;
/*  40 */       x3 = temp;
/*  41 */       temp = y2;
/*  42 */       y2 = y3;
/*  43 */       y3 = temp;
/*     */     } 
/*     */     
/*  46 */     Vector2f center = new Vector2f((x1 + x2 + x3) / 3.0F + 0.5F, (y1 + y2 + y3) / 3.0F + 0.5F);
/*     */     
/*  48 */     int[] leftx = new int[maxY - minY + 1];
/*  49 */     Arrays.fill(leftx, 2147483647);
/*  50 */     int[] rightx = new int[maxY - minY + 1];
/*  51 */     Arrays.fill(rightx, -2147483648);
/*     */ 
/*     */ 
/*     */     
/*  55 */     BiIntConsumer bresenhamConsumer = (x, y) -> {
/*     */         if (x < leftx[y - minY])
/*     */           leftx[y - minY] = x;  if (x > rightx[y - minY])
/*     */           rightx[y - minY] = x; 
/*     */       };
/*  60 */     bresenham(new Vector2i(x1, y1), new Vector2i(x2, y2), bresenhamConsumer, 
/*  61 */         bresenhamBias(new Vector2i(x1, y1), new Vector2i(x2, y2), center));
/*  62 */     bresenham(new Vector2i(x2, y2), new Vector2i(x3, y3), bresenhamConsumer, 
/*  63 */         bresenhamBias(new Vector2i(x2, y2), new Vector2i(x3, y3), center));
/*  64 */     bresenham(new Vector2i(x3, y3), new Vector2i(x1, y1), bresenhamConsumer, 
/*  65 */         bresenhamBias(new Vector2i(x3, y3), new Vector2i(x1, y1), center));
/*     */     
/*  67 */     for (int y = minY; y <= maxY; y++) {
/*  68 */       int left = leftx[y - minY];
/*  69 */       int right = rightx[y - minY];
/*  70 */       for (int x = left; x <= right; x++)
/*  71 */         consumer.accept(x, y); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Vector2i[] getExtremePointsIfColinear(int x1, int y1, int x2, int y2, int x3, int y3) {
/*     */     int firstX, firstY, secondX, secondY;
/*  77 */     boolean colinear = ((x2 - x1) * (y3 - y1) == (x3 - x1) * (y2 - y1));
/*  78 */     if (!colinear) return null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     if (x1 != x2 || x2 != x3) {
/*  87 */       if (x1 <= x2 && x1 <= x3) {
/*  88 */         firstX = x1;
/*  89 */         firstY = y1;
/*  90 */         if (x2 >= x3) {
/*  91 */           secondX = x2;
/*  92 */           secondY = y2;
/*     */         } else {
/*  94 */           secondX = x3;
/*  95 */           secondY = y3;
/*     */         } 
/*  97 */       } else if (x2 <= x3) {
/*  98 */         if (x1 >= x3) {
/*  99 */           firstX = x1;
/* 100 */           firstY = y1;
/* 101 */           secondX = x2;
/* 102 */           secondY = y2;
/*     */         } else {
/* 104 */           firstX = x2;
/* 105 */           firstY = y2;
/* 106 */           secondX = x3;
/* 107 */           secondY = y3;
/*     */         } 
/*     */       } else {
/* 110 */         secondX = x3;
/* 111 */         secondY = y3;
/* 112 */         if (x1 >= x2) {
/* 113 */           firstX = x1;
/* 114 */           firstY = y1;
/*     */         } else {
/* 116 */           firstX = x2;
/* 117 */           firstY = y2;
/*     */         }
/*     */       
/*     */       } 
/* 121 */     } else if (y1 <= y2 && y1 <= y3) {
/* 122 */       firstX = x1;
/* 123 */       firstY = y1;
/* 124 */       if (y2 >= y3) {
/* 125 */         secondX = x2;
/* 126 */         secondY = y2;
/*     */       } else {
/* 128 */         secondX = x3;
/* 129 */         secondY = y3;
/*     */       } 
/* 131 */     } else if (y2 <= y3) {
/* 132 */       if (y1 >= y3) {
/* 133 */         firstX = x1;
/* 134 */         firstY = y1;
/* 135 */         secondX = x2;
/* 136 */         secondY = y2;
/*     */       } else {
/* 138 */         firstX = x2;
/* 139 */         firstY = y2;
/* 140 */         secondX = x3;
/* 141 */         secondY = y3;
/*     */       } 
/*     */     } else {
/* 144 */       secondX = x3;
/* 145 */       secondY = y3;
/* 146 */       if (y1 >= y2) {
/* 147 */         firstX = x1;
/* 148 */         firstY = y1;
/*     */       } else {
/* 150 */         firstX = x2;
/* 151 */         firstY = y2;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 156 */     return new Vector2i[] { new Vector2i(firstX, firstY), new Vector2i(secondX, secondY) };
/*     */   }
/*     */   
/*     */   public static void ddaCircle(int radius, BiIntConsumer consumer) {
/* 160 */     int x = radius;
/* 161 */     int y = 0;
/* 162 */     int dy = -2;
/* 163 */     int dx = 4 * radius - 4;
/* 164 */     int d = 2 * radius - 1;
/*     */     
/* 166 */     while (y <= x) {
/* 167 */       consumer.accept(x, y);
/* 168 */       consumer.accept(-x, y);
/* 169 */       consumer.accept(x, -y);
/* 170 */       consumer.accept(-x, -y);
/* 171 */       consumer.accept(y, x);
/* 172 */       consumer.accept(-y, x);
/* 173 */       consumer.accept(y, -x);
/* 174 */       consumer.accept(-y, -x);
/*     */       
/* 176 */       d += dy;
/* 177 */       dy -= 4;
/* 178 */       y++;
/*     */       
/* 180 */       if (d < 0) {
/* 181 */         if (y <= x) {
/* 182 */           consumer.accept(x, y);
/* 183 */           consumer.accept(-x, y);
/* 184 */           consumer.accept(x, -y);
/* 185 */           consumer.accept(-x, -y);
/* 186 */           consumer.accept(y, x);
/* 187 */           consumer.accept(-y, x);
/* 188 */           consumer.accept(y, -x);
/* 189 */           consumer.accept(-y, -x);
/*     */         } 
/*     */         
/* 192 */         d += dx;
/* 193 */         dx -= 4;
/* 194 */         x--;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean bresenhamBias(Vector2i from, Vector2i to, Vector2f biasTowards) {
/* 200 */     boolean bias = ((to.x - from.x) * (biasTowards.y - from.y + 0.5D) - (to.y - from.y) * (biasTowards.x - from.x + 0.5D) > 0.0D);
/* 201 */     if (to.x < from.x) bias = !bias; 
/* 202 */     if (to.y < from.y) bias = !bias; 
/* 203 */     if (Math.abs(to.y - from.y) < Math.abs(to.x - from.x)) bias = !bias; 
/* 204 */     return bias;
/*     */   }
/*     */   
/*     */   public static void bresenham(Vector2i from, Vector2i to, BiIntConsumer consumer) {
/* 208 */     bresenham(from, to, consumer, false);
/*     */   }
/*     */   
/*     */   public static void bresenham(Vector2i from, Vector2i to, BiIntConsumer consumer, boolean bias) {
/* 212 */     consumer.accept(from.x, from.y);
/* 213 */     bresenhamSkipFrom(from, to, consumer, bias);
/*     */   }
/*     */   
/*     */   public static void bresenhamSkipFrom(Vector2i from, Vector2i to, BiIntConsumer consumer, boolean bias) {
/* 217 */     if (to.equals(from)) {
/*     */       return;
/*     */     }
/*     */     
/* 221 */     int x = from.x;
/* 222 */     int y = from.y;
/*     */     
/* 224 */     int dx = Math.abs(to.x - x);
/* 225 */     int dy = Math.abs(to.y - y);
/*     */     
/* 227 */     int xs = (to.x > x) ? 1 : -1;
/* 228 */     int ys = (to.y > y) ? 1 : -1;
/* 229 */     int threshold = bias ? 1 : 0;
/*     */     
/* 231 */     if (dx >= dy) {
/*     */       
/* 233 */       int p1 = 2 * dy - dx;
/* 234 */       while (x != to.x) {
/* 235 */         x += xs;
/* 236 */         if (p1 >= threshold) {
/* 237 */           y += ys;
/* 238 */           p1 -= 2 * dx;
/*     */         } 
/* 240 */         p1 += 2 * dy;
/* 241 */         consumer.accept(x, y);
/*     */       } 
/*     */     } else {
/*     */       
/* 245 */       int p1 = 2 * dx - dy;
/* 246 */       while (y != to.y) {
/* 247 */         y += ys;
/* 248 */         if (p1 >= threshold) {
/* 249 */           x += xs;
/* 250 */           p1 -= 2 * dy;
/*     */         } 
/* 252 */         p1 += 2 * dx;
/* 253 */         consumer.accept(x, y);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   @Nullable
/*     */   public static <T> T bresenhamReturn(Vector2i from, Vector2i to, BiIntFunction<T> consumer) {
/* 259 */     T initial = (T)consumer.apply(from.x, from.y);
/* 260 */     if (initial != null) {
/* 261 */       return initial;
/*     */     }
/*     */     
/* 264 */     if (to.equals(from)) {
/* 265 */       return null;
/*     */     }
/*     */     
/* 268 */     int x = from.x;
/* 269 */     int y = from.y;
/*     */     
/* 271 */     int dx = Math.abs(to.x - x);
/* 272 */     int dy = Math.abs(to.y - y);
/*     */     
/* 274 */     int xs = (to.x > x) ? 1 : -1;
/* 275 */     int ys = (to.y > y) ? 1 : -1;
/* 276 */     int threshold = 0;
/*     */     
/* 278 */     if (dx >= dy) {
/*     */       
/* 280 */       int p1 = 2 * dy - dx;
/* 281 */       while (x != to.x) {
/* 282 */         x += xs;
/* 283 */         if (p1 >= threshold) {
/* 284 */           y += ys;
/* 285 */           p1 -= 2 * dx;
/*     */         } 
/* 287 */         p1 += 2 * dy;
/*     */         
/* 289 */         T value = (T)consumer.apply(x, y);
/* 290 */         if (value != null) {
/* 291 */           return value;
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 296 */       int p1 = 2 * dx - dy;
/* 297 */       while (y != to.y) {
/* 298 */         y += ys;
/* 299 */         if (p1 >= threshold) {
/* 300 */           x += xs;
/* 301 */           p1 -= 2 * dy;
/*     */         } 
/* 303 */         p1 += 2 * dx;
/*     */         
/* 305 */         T value = (T)consumer.apply(x, y);
/* 306 */         if (value != null) {
/* 307 */           return value;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 312 */     return null;
/*     */   }
/*     */   
/*     */   private static float fpart(float f) {
/* 316 */     return f - (float)Math.floor(f);
/*     */   }
/*     */   
/*     */   private static float rfpart(float f) {
/* 320 */     return 1.0F - fpart(f);
/*     */   }
/*     */   
/*     */   public static void xiaolinWu(Vector2f from, Vector2f to, IntIntFloatConsumer consumer) {
/* 324 */     float x0 = from.x - 0.5F;
/* 325 */     float y0 = from.y - 0.5F;
/* 326 */     float x1 = to.x - 0.5F;
/* 327 */     float y1 = to.y - 0.5F;
/*     */     
/* 329 */     int bx0 = Math.round(x0);
/* 330 */     int by0 = Math.round(y0);
/* 331 */     int bx1 = Math.round(x1);
/* 332 */     int by1 = Math.round(y1);
/*     */     
/* 334 */     if (bx0 == bx1 && by0 == by1) {
/* 335 */       consumer.accept(bx0, by0, Math.max(Math.abs(x0 - x1), Math.abs(y0 - y1)));
/*     */       return;
/*     */     } 
/* 338 */     boolean steep = (Math.abs(by0 - by1) > Math.abs(bx0 - bx1));
/*     */     
/* 340 */     if (steep) {
/*     */       
/* 342 */       float temp = x0;
/* 343 */       x0 = y0;
/* 344 */       y0 = temp;
/* 345 */       temp = x1;
/* 346 */       x1 = y1;
/* 347 */       y1 = temp;
/*     */     } 
/*     */     
/* 350 */     if (x0 > x1) {
/*     */       
/* 352 */       float temp = x0;
/* 353 */       x0 = x1;
/* 354 */       x1 = temp;
/* 355 */       temp = y0;
/* 356 */       y0 = y1;
/* 357 */       y1 = temp;
/*     */     } 
/*     */     
/* 360 */     bx0 = Math.round(x0);
/* 361 */     bx1 = Math.round(x1);
/*     */     
/* 363 */     if (bx0 == bx1) {
/* 364 */       by0 = Math.round(y0);
/* 365 */       if (steep) {
/* 366 */         consumer.accept(by0, bx0, Math.abs(x0 - x1));
/*     */       } else {
/* 368 */         consumer.accept(bx0, by0, Math.abs(x0 - x1));
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/* 373 */     float dx = x1 - x0;
/* 374 */     float dy = y1 - y0;
/*     */     
/* 376 */     float gradient = 1.0F;
/* 377 */     if (dx != 0.0D) {
/* 378 */       gradient = dy / dx;
/*     */     }
/*     */ 
/*     */     
/* 382 */     float xgap = rfpart(x0 + 0.5F);
/* 383 */     float yend = y0 + gradient * (bx0 - x0);
/* 384 */     int ypxl1 = (int)Math.floor(yend);
/* 385 */     if (steep) {
/* 386 */       consumer.accept(ypxl1, bx0, rfpart(yend) * xgap);
/* 387 */       consumer.accept(ypxl1 + 1, bx0, fpart(yend) * xgap);
/*     */     } else {
/* 389 */       consumer.accept(bx0, ypxl1, rfpart(yend) * xgap);
/* 390 */       consumer.accept(bx0, ypxl1 + 1, fpart(yend) * xgap);
/*     */     } 
/* 392 */     float intery = yend + gradient;
/*     */ 
/*     */     
/* 395 */     xgap = fpart(x1 + 0.5F);
/* 396 */     yend = y1 + gradient * (bx1 - x1);
/* 397 */     int ypxl2 = (int)Math.floor(yend);
/* 398 */     if (steep) {
/* 399 */       consumer.accept(ypxl2, bx1, rfpart(yend) * xgap);
/* 400 */       consumer.accept(ypxl2 + 1, bx1, fpart(yend) * xgap);
/*     */     } else {
/* 402 */       consumer.accept(bx1, ypxl2, rfpart(yend) * xgap);
/* 403 */       consumer.accept(bx1, ypxl2 + 1, fpart(yend) * xgap);
/*     */     } 
/*     */ 
/*     */     
/* 407 */     if (steep) {
/* 408 */       for (int x = bx0 + 1; x <= bx1 - 1; x++) {
/* 409 */         int y = (int)Math.floor(intery);
/* 410 */         consumer.accept(y, x, rfpart(intery));
/* 411 */         consumer.accept(y + 1, x, fpart(intery));
/* 412 */         intery += gradient;
/*     */       } 
/*     */     } else {
/* 415 */       for (int x = bx0 + 1; x <= bx1 - 1; x++) {
/* 416 */         int y = (int)Math.floor(intery);
/* 417 */         consumer.accept(x, y, rfpart(intery));
/* 418 */         consumer.accept(x, y + 1, fpart(intery));
/* 419 */         intery += gradient;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dda(Vector2i from, Vector2i to, BiIntConsumer consumer) {
/* 425 */     consumer.accept(from.x, from.y);
/*     */     
/* 427 */     if (to.equals(from)) {
/*     */       return;
/*     */     }
/*     */     
/* 431 */     Vector2f ray = (new Vector2f((to.x - from.x), (to.y - from.y))).normalize();
/*     */ 
/*     */     
/* 434 */     int mapX = from.x;
/* 435 */     int mapY = from.y;
/*     */ 
/*     */     
/* 438 */     double deltaDistX = Math.abs(1.0F / ray.x);
/* 439 */     double deltaDistY = Math.abs(1.0F / ray.y);
/*     */ 
/*     */     
/* 442 */     int stepX = (ray.x < 0.0F) ? -1 : 1;
/* 443 */     int stepY = (ray.y < 0.0F) ? -1 : 1;
/*     */ 
/*     */     
/* 446 */     double sideDistX = 0.5D * deltaDistX;
/* 447 */     double sideDistY = 0.5D * deltaDistY;
/*     */     
/* 449 */     int limit = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     do {
/* 458 */       if (sideDistX < sideDistY) {
/* 459 */         sideDistX += deltaDistX;
/* 460 */         mapX += stepX;
/*     */       } else {
/* 462 */         sideDistY += deltaDistY;
/* 463 */         mapY += stepY;
/*     */       } 
/*     */       
/* 466 */       consumer.accept(mapX, mapY);
/*     */     }
/* 468 */     while (mapX != to.x || mapY != to.y);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\Rasterization2D.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */