/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigList;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.Externalizable;
/*     */ import java.io.IOException;
/*     */ import java.io.NotSerializableException;
/*     */ import java.io.ObjectInput;
/*     */ import java.io.ObjectOutput;
/*     */ import java.io.ObjectStreamException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumMap;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SerializedConfigValue
/*     */   extends AbstractConfigValue
/*     */   implements Externalizable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private ConfigValue value;
/*     */   private boolean wasConfig;
/*     */   
/*     */   enum SerializedField
/*     */   {
/*  49 */     UNKNOWN,
/*     */ 
/*     */     
/*  52 */     END_MARKER,
/*     */ 
/*     */     
/*  55 */     ROOT_VALUE,
/*  56 */     ROOT_WAS_CONFIG,
/*     */ 
/*     */     
/*  59 */     VALUE_DATA,
/*  60 */     VALUE_ORIGIN,
/*     */ 
/*     */     
/*  63 */     ORIGIN_DESCRIPTION,
/*  64 */     ORIGIN_LINE_NUMBER,
/*  65 */     ORIGIN_END_LINE_NUMBER,
/*  66 */     ORIGIN_TYPE,
/*  67 */     ORIGIN_URL,
/*  68 */     ORIGIN_COMMENTS,
/*  69 */     ORIGIN_NULL_URL,
/*  70 */     ORIGIN_NULL_COMMENTS,
/*  71 */     ORIGIN_RESOURCE,
/*  72 */     ORIGIN_NULL_RESOURCE;
/*     */     
/*     */     static SerializedField forInt(int b) {
/*  75 */       if (b < (values()).length) {
/*  76 */         return values()[b];
/*     */       }
/*  78 */       return UNKNOWN;
/*     */     }
/*     */   }
/*     */   
/*     */   private enum SerializedValueType
/*     */   {
/*  84 */     NULL((String)ConfigValueType.NULL),
/*  85 */     BOOLEAN((String)ConfigValueType.BOOLEAN),
/*  86 */     INT((String)ConfigValueType.NUMBER),
/*  87 */     LONG((String)ConfigValueType.NUMBER),
/*  88 */     DOUBLE((String)ConfigValueType.NUMBER),
/*  89 */     STRING((String)ConfigValueType.STRING),
/*  90 */     LIST((String)ConfigValueType.LIST),
/*  91 */     OBJECT((String)ConfigValueType.OBJECT);
/*     */     
/*     */     ConfigValueType configType;
/*     */     
/*     */     SerializedValueType(ConfigValueType configType) {
/*  96 */       this.configType = configType;
/*     */     }
/*     */     
/*     */     static SerializedValueType forInt(int b) {
/* 100 */       if (b < (values()).length) {
/* 101 */         return values()[b];
/*     */       }
/* 103 */       return null;
/*     */     }
/*     */     
/*     */     static SerializedValueType forValue(ConfigValue value) {
/* 107 */       ConfigValueType t = value.valueType();
/* 108 */       if (t == ConfigValueType.NUMBER) {
/* 109 */         if (value instanceof ConfigInt)
/* 110 */           return INT; 
/* 111 */         if (value instanceof ConfigLong)
/* 112 */           return LONG; 
/* 113 */         if (value instanceof ConfigDouble)
/* 114 */           return DOUBLE; 
/*     */       } else {
/* 116 */         for (SerializedValueType st : values()) {
/* 117 */           if (st.configType == t) {
/* 118 */             return st;
/*     */           }
/*     */         } 
/*     */       } 
/* 122 */       throw new ConfigException.BugOrBroken("don't know how to serialize " + value);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SerializedConfigValue() {
/* 131 */     super(null);
/*     */   }
/*     */   
/*     */   SerializedConfigValue(ConfigValue value) {
/* 135 */     this();
/* 136 */     this.value = value;
/* 137 */     this.wasConfig = false;
/*     */   }
/*     */   
/*     */   SerializedConfigValue(Config conf) {
/* 141 */     this((ConfigValue)conf.root());
/* 142 */     this.wasConfig = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Object readResolve() throws ObjectStreamException {
/* 148 */     if (this.wasConfig) {
/* 149 */       return ((ConfigObject)this.value).toConfig();
/*     */     }
/* 151 */     return this.value;
/*     */   }
/*     */   
/*     */   private static class FieldOut {
/*     */     final SerializedConfigValue.SerializedField code;
/*     */     final ByteArrayOutputStream bytes;
/*     */     final DataOutput data;
/*     */     
/*     */     FieldOut(SerializedConfigValue.SerializedField code) {
/* 160 */       this.code = code;
/* 161 */       this.bytes = new ByteArrayOutputStream();
/* 162 */       this.data = new DataOutputStream(this.bytes);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void writeOriginField(DataOutput out, SerializedField code, Object v) throws IOException {
/*     */     List<String> list;
/*     */     int size;
/* 170 */     switch (code) {
/*     */       case BOOLEAN:
/* 172 */         out.writeUTF((String)v);
/*     */       
/*     */       case NULL:
/* 175 */         out.writeInt(((Integer)v).intValue());
/*     */       
/*     */       case INT:
/* 178 */         out.writeInt(((Integer)v).intValue());
/*     */       
/*     */       case LONG:
/* 181 */         out.writeByte(((Integer)v).intValue());
/*     */       
/*     */       case DOUBLE:
/* 184 */         out.writeUTF((String)v);
/*     */       
/*     */       case STRING:
/* 187 */         out.writeUTF((String)v);
/*     */ 
/*     */       
/*     */       case LIST:
/* 191 */         list = (List<String>)v;
/* 192 */         size = list.size();
/* 193 */         out.writeInt(size);
/* 194 */         for (String s : list) {
/* 195 */           out.writeUTF(s);
/*     */         }
/*     */       
/*     */       case OBJECT:
/*     */       case null:
/*     */       case null:
/*     */         return;
/*     */     } 
/*     */     
/* 204 */     throw new IOException("Unhandled field from origin: " + code);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void writeOrigin(DataOutput out, SimpleConfigOrigin origin, SimpleConfigOrigin baseOrigin) throws IOException {
/*     */     Map<SerializedField, Object> m;
/* 213 */     if (origin != null) {
/* 214 */       m = origin.toFieldsDelta(baseOrigin);
/*     */     } else {
/* 216 */       m = Collections.emptyMap();
/* 217 */     }  for (Map.Entry<SerializedField, Object> e : m.entrySet()) {
/* 218 */       FieldOut field = new FieldOut(e.getKey());
/* 219 */       Object v = e.getValue();
/* 220 */       writeOriginField(field.data, field.code, v);
/* 221 */       writeField(out, field);
/*     */     } 
/* 223 */     writeEndMarker(out);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static SimpleConfigOrigin readOrigin(DataInput in, SimpleConfigOrigin baseOrigin) throws IOException {
/* 229 */     Map<SerializedField, Object> m = new EnumMap<>(SerializedField.class); while (true) {
/*     */       int size; List<String> list; int i;
/* 231 */       Object<String> v = null;
/* 232 */       SerializedField field = readCode(in);
/* 233 */       switch (field) {
/*     */         case null:
/* 235 */           return SimpleConfigOrigin.fromBase(baseOrigin, m);
/*     */         case BOOLEAN:
/* 237 */           in.readInt();
/* 238 */           v = (Object<String>)in.readUTF();
/*     */           break;
/*     */         case NULL:
/* 241 */           in.readInt();
/* 242 */           v = (Object<String>)Integer.valueOf(in.readInt());
/*     */           break;
/*     */         case INT:
/* 245 */           in.readInt();
/* 246 */           v = (Object<String>)Integer.valueOf(in.readInt());
/*     */           break;
/*     */         case LONG:
/* 249 */           in.readInt();
/* 250 */           v = (Object<String>)Integer.valueOf(in.readUnsignedByte());
/*     */           break;
/*     */         case DOUBLE:
/* 253 */           in.readInt();
/* 254 */           v = (Object<String>)in.readUTF();
/*     */           break;
/*     */         case STRING:
/* 257 */           in.readInt();
/* 258 */           v = (Object<String>)in.readUTF();
/*     */           break;
/*     */         case LIST:
/* 261 */           in.readInt();
/* 262 */           size = in.readInt();
/* 263 */           list = new ArrayList<>(size);
/* 264 */           for (i = 0; i < size; i++) {
/* 265 */             list.add(in.readUTF());
/*     */           }
/* 267 */           v = (Object<String>)list;
/*     */           break;
/*     */         
/*     */         case OBJECT:
/*     */         case null:
/*     */         case null:
/* 273 */           in.readInt();
/* 274 */           v = (Object<String>)"";
/*     */           break;
/*     */         case null:
/*     */         case null:
/*     */         case null:
/*     */         case null:
/* 280 */           throw new IOException("Not expecting this field here: " + field);
/*     */         
/*     */         case null:
/* 283 */           skipField(in);
/*     */           break;
/*     */       } 
/* 286 */       if (v != null)
/* 287 */         m.put(field, v); 
/*     */     } 
/*     */   }
/*     */   private static void writeValueData(DataOutput out, ConfigValue value) throws IOException { ConfigList list;
/*     */     ConfigObject obj;
/* 292 */     SerializedValueType st = SerializedValueType.forValue(value);
/* 293 */     out.writeByte(st.ordinal());
/* 294 */     switch (st) {
/*     */       case BOOLEAN:
/* 296 */         out.writeBoolean(((ConfigBoolean)value).unwrapped().booleanValue());
/*     */         break;
/*     */ 
/*     */ 
/*     */       
/*     */       case INT:
/* 302 */         out.writeInt(((ConfigInt)value).unwrapped().intValue());
/* 303 */         out.writeUTF(((ConfigNumber)value).transformToString());
/*     */         break;
/*     */       case LONG:
/* 306 */         out.writeLong(((ConfigLong)value).unwrapped().longValue());
/* 307 */         out.writeUTF(((ConfigNumber)value).transformToString());
/*     */         break;
/*     */       case DOUBLE:
/* 310 */         out.writeDouble(((ConfigDouble)value).unwrapped().doubleValue());
/* 311 */         out.writeUTF(((ConfigNumber)value).transformToString());
/*     */         break;
/*     */       case STRING:
/* 314 */         out.writeUTF(((ConfigString)value).unwrapped());
/*     */         break;
/*     */       case LIST:
/* 317 */         list = (ConfigList)value;
/* 318 */         out.writeInt(list.size());
/* 319 */         for (ConfigValue v : list) {
/* 320 */           writeValue(out, v, (SimpleConfigOrigin)list.origin());
/*     */         }
/*     */         break;
/*     */       case OBJECT:
/* 324 */         obj = (ConfigObject)value;
/* 325 */         out.writeInt(obj.size());
/* 326 */         for (Map.Entry<String, ConfigValue> e : (Iterable<Map.Entry<String, ConfigValue>>)obj.entrySet()) {
/* 327 */           out.writeUTF(e.getKey());
/* 328 */           writeValue(out, e.getValue(), (SimpleConfigOrigin)obj.origin());
/*     */         }  break;
/*     */     }  } private static AbstractConfigValue readValueData(DataInput in, SimpleConfigOrigin origin) throws IOException { int vi; String si; long vl; String sl; double vd;
/*     */     String sd;
/*     */     int listSize;
/*     */     List<AbstractConfigValue> list;
/*     */     int i, mapSize;
/*     */     Map<String, AbstractConfigValue> map;
/* 336 */     int j, stb = in.readUnsignedByte();
/* 337 */     SerializedValueType st = SerializedValueType.forInt(stb);
/* 338 */     if (st == null)
/* 339 */       throw new IOException("Unknown serialized value type: " + stb); 
/* 340 */     switch (st) {
/*     */       case BOOLEAN:
/* 342 */         return new ConfigBoolean(origin, in.readBoolean());
/*     */       case NULL:
/* 344 */         return new ConfigNull(origin);
/*     */       case INT:
/* 346 */         vi = in.readInt();
/* 347 */         si = in.readUTF();
/* 348 */         return new ConfigInt(origin, vi, si);
/*     */       case LONG:
/* 350 */         vl = in.readLong();
/* 351 */         sl = in.readUTF();
/* 352 */         return new ConfigLong(origin, vl, sl);
/*     */       case DOUBLE:
/* 354 */         vd = in.readDouble();
/* 355 */         sd = in.readUTF();
/* 356 */         return new ConfigDouble(origin, vd, sd);
/*     */       case STRING:
/* 358 */         return new ConfigString.Quoted(origin, in.readUTF());
/*     */       case LIST:
/* 360 */         listSize = in.readInt();
/* 361 */         list = new ArrayList<>(listSize);
/* 362 */         for (i = 0; i < listSize; i++) {
/* 363 */           AbstractConfigValue v = readValue(in, origin);
/* 364 */           list.add(v);
/*     */         } 
/* 366 */         return new SimpleConfigList(origin, list);
/*     */       case OBJECT:
/* 368 */         mapSize = in.readInt();
/* 369 */         map = new HashMap<>(mapSize);
/* 370 */         for (j = 0; j < mapSize; j++) {
/* 371 */           String key = in.readUTF();
/* 372 */           AbstractConfigValue v = readValue(in, origin);
/* 373 */           map.put(key, v);
/*     */         } 
/* 375 */         return new SimpleConfigObject(origin, map);
/*     */     } 
/* 377 */     throw new IOException("Unhandled serialized value type: " + st); }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void writeValue(DataOutput out, ConfigValue value, SimpleConfigOrigin baseOrigin) throws IOException {
/* 382 */     FieldOut origin = new FieldOut(SerializedField.VALUE_ORIGIN);
/* 383 */     writeOrigin(origin.data, (SimpleConfigOrigin)value.origin(), baseOrigin);
/*     */     
/* 385 */     writeField(out, origin);
/*     */     
/* 387 */     FieldOut data = new FieldOut(SerializedField.VALUE_DATA);
/* 388 */     writeValueData(data.data, value);
/* 389 */     writeField(out, data);
/*     */     
/* 391 */     writeEndMarker(out);
/*     */   }
/*     */ 
/*     */   
/*     */   private static AbstractConfigValue readValue(DataInput in, SimpleConfigOrigin baseOrigin) throws IOException {
/* 396 */     AbstractConfigValue value = null;
/* 397 */     SimpleConfigOrigin origin = null;
/*     */     while (true) {
/* 399 */       SerializedField code = readCode(in);
/* 400 */       if (code == SerializedField.END_MARKER) {
/* 401 */         if (value == null)
/* 402 */           throw new IOException("No value data found in serialization of value"); 
/* 403 */         return value;
/* 404 */       }  if (code == SerializedField.VALUE_DATA) {
/* 405 */         if (origin == null)
/* 406 */           throw new IOException("Origin must be stored before value data"); 
/* 407 */         in.readInt();
/* 408 */         value = readValueData(in, origin); continue;
/* 409 */       }  if (code == SerializedField.VALUE_ORIGIN) {
/* 410 */         in.readInt();
/* 411 */         origin = readOrigin(in, baseOrigin);
/*     */         continue;
/*     */       } 
/* 414 */       skipField(in);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void writeField(DataOutput out, FieldOut field) throws IOException {
/* 420 */     byte[] bytes = field.bytes.toByteArray();
/* 421 */     out.writeByte(field.code.ordinal());
/* 422 */     out.writeInt(bytes.length);
/* 423 */     out.write(bytes);
/*     */   }
/*     */   
/*     */   private static void writeEndMarker(DataOutput out) throws IOException {
/* 427 */     out.writeByte(SerializedField.END_MARKER.ordinal());
/*     */   }
/*     */   
/*     */   private static SerializedField readCode(DataInput in) throws IOException {
/* 431 */     int c = in.readUnsignedByte();
/* 432 */     if (c == SerializedField.UNKNOWN.ordinal())
/* 433 */       throw new IOException("field code " + c + " is not supposed to be on the wire"); 
/* 434 */     return SerializedField.forInt(c);
/*     */   }
/*     */   
/*     */   private static void skipField(DataInput in) throws IOException {
/* 438 */     int len = in.readInt();
/*     */     
/* 440 */     int skipped = in.skipBytes(len);
/* 441 */     if (skipped < len) {
/*     */       
/* 443 */       byte[] bytes = new byte[len - skipped];
/* 444 */       in.readFully(bytes);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeExternal(ObjectOutput out) throws IOException {
/* 450 */     if (((AbstractConfigValue)this.value).resolveStatus() != ResolveStatus.RESOLVED) {
/* 451 */       throw new NotSerializableException("tried to serialize a value with unresolved substitutions, need to Config#resolve() first, see API docs");
/*     */     }
/* 453 */     FieldOut field = new FieldOut(SerializedField.ROOT_VALUE);
/* 454 */     writeValue(field.data, this.value, null);
/* 455 */     writeField(out, field);
/*     */     
/* 457 */     field = new FieldOut(SerializedField.ROOT_WAS_CONFIG);
/* 458 */     field.data.writeBoolean(this.wasConfig);
/* 459 */     writeField(out, field);
/*     */     
/* 461 */     writeEndMarker(out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
/*     */     while (true) {
/* 467 */       SerializedField code = readCode(in);
/* 468 */       if (code == SerializedField.END_MARKER) {
/*     */         return;
/*     */       }
/*     */       
/* 472 */       DataInput input = fieldIn(in);
/* 473 */       if (code == SerializedField.ROOT_VALUE) {
/* 474 */         this.value = readValue(input, null); continue;
/* 475 */       }  if (code == SerializedField.ROOT_WAS_CONFIG) {
/* 476 */         this.wasConfig = input.readBoolean();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private DataInput fieldIn(ObjectInput in) throws IOException {
/* 482 */     byte[] bytes = new byte[in.readInt()];
/* 483 */     in.readFully(bytes);
/* 484 */     return new DataInputStream(new ByteArrayInputStream(bytes));
/*     */   }
/*     */   
/*     */   private static ConfigException shouldNotBeUsed() {
/* 488 */     return (ConfigException)new ConfigException.BugOrBroken(SerializedConfigValue.class.getName() + " should not exist outside of serialization");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/* 494 */     throw shouldNotBeUsed();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object unwrapped() {
/* 499 */     throw shouldNotBeUsed();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SerializedConfigValue newCopy(ConfigOrigin origin) {
/* 504 */     throw shouldNotBeUsed();
/*     */   }
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 509 */     return getClass().getSimpleName() + "(value=" + this.value + ",wasConfig=" + this.wasConfig + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 519 */     if (other instanceof SerializedConfigValue) {
/* 520 */       return (canEqual(other) && this.wasConfig == ((SerializedConfigValue)other).wasConfig && this.value
/*     */         
/* 522 */         .equals(((SerializedConfigValue)other).value));
/*     */     }
/* 524 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 530 */     int h = 41 * (41 + this.value.hashCode());
/* 531 */     h = 41 * (h + (this.wasConfig ? 1 : 0));
/* 532 */     return h;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SerializedConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */