/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigList;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.io.ObjectStreamException;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SimpleConfigList
/*     */   extends AbstractConfigValue
/*     */   implements ConfigList, Container, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 2L;
/*     */   private final List<AbstractConfigValue> value;
/*     */   private final boolean resolved;
/*     */   
/*     */   SimpleConfigList(ConfigOrigin origin, List<AbstractConfigValue> value) {
/*  29 */     this(origin, value, 
/*  30 */         ResolveStatus.fromValues(value));
/*     */   }
/*     */ 
/*     */   
/*     */   SimpleConfigList(ConfigOrigin origin, List<AbstractConfigValue> value, ResolveStatus status) {
/*  35 */     super(origin);
/*  36 */     this.value = value;
/*  37 */     this.resolved = (status == ResolveStatus.RESOLVED);
/*     */ 
/*     */     
/*  40 */     if (status != ResolveStatus.fromValues(value)) {
/*  41 */       throw new ConfigException.BugOrBroken("SimpleConfigList created with wrong resolve status: " + this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/*  47 */     return ConfigValueType.LIST;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Object> unwrapped() {
/*  52 */     List<Object> list = new ArrayList();
/*  53 */     for (AbstractConfigValue v : this.value) {
/*  54 */       list.add(v.unwrapped());
/*     */     }
/*  56 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/*  61 */     return ResolveStatus.fromBoolean(this.resolved);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigList replaceChild(AbstractConfigValue child, AbstractConfigValue replacement) {
/*  66 */     List<AbstractConfigValue> newList = replaceChildInList(this.value, child, replacement);
/*  67 */     if (newList == null) {
/*  68 */       return null;
/*     */     }
/*     */ 
/*     */     
/*  72 */     return new SimpleConfigList(origin(), newList);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasDescendant(AbstractConfigValue descendant) {
/*  78 */     return hasDescendantInList(this.value, descendant);
/*     */   }
/*     */   
/*     */   private SimpleConfigList modify(AbstractConfigValue.NoExceptionsModifier modifier, ResolveStatus newResolveStatus) {
/*     */     try {
/*  83 */       return modifyMayThrow(modifier, newResolveStatus);
/*  84 */     } catch (RuntimeException e) {
/*  85 */       throw e;
/*  86 */     } catch (Exception e) {
/*  87 */       throw new ConfigException.BugOrBroken("unexpected checked exception", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private SimpleConfigList modifyMayThrow(AbstractConfigValue.Modifier modifier, ResolveStatus newResolveStatus) throws Exception {
/*  94 */     List<AbstractConfigValue> changed = null;
/*  95 */     int i = 0;
/*  96 */     for (AbstractConfigValue v : this.value) {
/*  97 */       AbstractConfigValue modified = modifier.modifyChildMayThrow(null, v);
/*     */ 
/*     */       
/* 100 */       if (changed == null && modified != v) {
/* 101 */         changed = new ArrayList<>();
/* 102 */         for (int j = 0; j < i; j++) {
/* 103 */           changed.add(this.value.get(j));
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 110 */       if (changed != null && modified != null) {
/* 111 */         changed.add(modified);
/*     */       }
/*     */       
/* 114 */       i++;
/*     */     } 
/*     */     
/* 117 */     if (changed != null) {
/* 118 */       if (newResolveStatus != null) {
/* 119 */         return new SimpleConfigList(origin(), changed, newResolveStatus);
/*     */       }
/* 121 */       return new SimpleConfigList(origin(), changed);
/*     */     } 
/*     */     
/* 124 */     return this;
/*     */   }
/*     */   
/*     */   private static class ResolveModifier implements AbstractConfigValue.Modifier {
/*     */     ResolveContext context;
/*     */     final ResolveSource source;
/*     */     
/*     */     ResolveModifier(ResolveContext context, ResolveSource source) {
/* 132 */       this.context = context;
/* 133 */       this.source = source;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public AbstractConfigValue modifyChildMayThrow(String key, AbstractConfigValue v) throws AbstractConfigValue.NotPossibleToResolve {
/* 139 */       ResolveResult<? extends AbstractConfigValue> result = this.context.resolve(v, this.source);
/* 140 */       this.context = result.context;
/* 141 */       return (AbstractConfigValue)result.value;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends SimpleConfigList> resolveSubstitutions(ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/* 148 */     if (this.resolved) {
/* 149 */       return ResolveResult.make(context, this);
/*     */     }
/* 151 */     if (context.isRestrictedToChild())
/*     */     {
/*     */       
/* 154 */       return ResolveResult.make(context, this);
/*     */     }
/*     */     try {
/* 157 */       ResolveModifier modifier = new ResolveModifier(context, source.pushParent(this));
/* 158 */       SimpleConfigList value = modifyMayThrow(modifier, context.options().getAllowUnresolved() ? null : ResolveStatus.RESOLVED);
/* 159 */       return ResolveResult.make(modifier.context, value);
/* 160 */     } catch (NotPossibleToResolve e) {
/* 161 */       throw e;
/* 162 */     } catch (RuntimeException e) {
/* 163 */       throw e;
/* 164 */     } catch (Exception e) {
/* 165 */       throw new ConfigException.BugOrBroken("unexpected checked exception", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigList relativized(final Path prefix) {
/* 172 */     return modify(new AbstractConfigValue.NoExceptionsModifier()
/*     */         {
/*     */           public AbstractConfigValue modifyChild(String key, AbstractConfigValue v) {
/* 175 */             return v.relativized(prefix);
/*     */           }
/*     */         }, 
/* 178 */         resolveStatus());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 183 */     return other instanceof SimpleConfigList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 189 */     if (other instanceof SimpleConfigList)
/*     */     {
/* 191 */       return (canEqual(other) && (this.value == ((SimpleConfigList)other).value || this.value
/* 192 */         .equals(((SimpleConfigList)other).value)));
/*     */     }
/* 194 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 201 */     return this.value.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 206 */     if (this.value.isEmpty()) {
/* 207 */       sb.append("[]");
/*     */     } else {
/* 209 */       sb.append("[");
/* 210 */       if (options.getFormatted())
/* 211 */         sb.append('\n'); 
/* 212 */       for (AbstractConfigValue v : this.value) {
/* 213 */         if (options.getOriginComments()) {
/* 214 */           String[] lines = v.origin().description().split("\n");
/* 215 */           for (String l : lines) {
/* 216 */             indent(sb, indent + 1, options);
/* 217 */             sb.append('#');
/* 218 */             if (!l.isEmpty())
/* 219 */               sb.append(' '); 
/* 220 */             sb.append(l);
/* 221 */             sb.append("\n");
/*     */           } 
/*     */         } 
/* 224 */         if (options.getComments()) {
/* 225 */           for (String comment : v.origin().comments()) {
/* 226 */             indent(sb, indent + 1, options);
/* 227 */             sb.append("# ");
/* 228 */             sb.append(comment);
/* 229 */             sb.append("\n");
/*     */           } 
/*     */         }
/* 232 */         indent(sb, indent + 1, options);
/*     */         
/* 234 */         v.render(sb, indent + 1, atRoot, options);
/* 235 */         sb.append(",");
/* 236 */         if (options.getFormatted())
/* 237 */           sb.append('\n'); 
/*     */       } 
/* 239 */       sb.setLength(sb.length() - 1);
/* 240 */       if (options.getFormatted()) {
/* 241 */         sb.setLength(sb.length() - 1);
/* 242 */         sb.append('\n');
/* 243 */         indent(sb, indent, options);
/*     */       } 
/* 245 */       sb.append("]");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(Object o) {
/* 251 */     return this.value.contains(o);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsAll(Collection<?> c) {
/* 256 */     return this.value.containsAll(c);
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue get(int index) {
/* 261 */     return this.value.get(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int indexOf(Object o) {
/* 266 */     return this.value.indexOf(o);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 271 */     return this.value.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<ConfigValue> iterator() {
/* 276 */     final Iterator<AbstractConfigValue> i = this.value.iterator();
/*     */     
/* 278 */     return new Iterator<ConfigValue>()
/*     */       {
/*     */         public boolean hasNext() {
/* 281 */           return i.hasNext();
/*     */         }
/*     */ 
/*     */         
/*     */         public ConfigValue next() {
/* 286 */           return i.next();
/*     */         }
/*     */ 
/*     */         
/*     */         public void remove() {
/* 291 */           throw SimpleConfigList.weAreImmutable("iterator().remove");
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int lastIndexOf(Object o) {
/* 298 */     return this.value.lastIndexOf(o);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ListIterator<ConfigValue> wrapListIterator(final ListIterator<AbstractConfigValue> i) {
/* 303 */     return new ListIterator<ConfigValue>()
/*     */       {
/*     */         public boolean hasNext() {
/* 306 */           return i.hasNext();
/*     */         }
/*     */ 
/*     */         
/*     */         public ConfigValue next() {
/* 311 */           return i.next();
/*     */         }
/*     */ 
/*     */         
/*     */         public void remove() {
/* 316 */           throw SimpleConfigList.weAreImmutable("listIterator().remove");
/*     */         }
/*     */ 
/*     */         
/*     */         public void add(ConfigValue arg0) {
/* 321 */           throw SimpleConfigList.weAreImmutable("listIterator().add");
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean hasPrevious() {
/* 326 */           return i.hasPrevious();
/*     */         }
/*     */ 
/*     */         
/*     */         public int nextIndex() {
/* 331 */           return i.nextIndex();
/*     */         }
/*     */ 
/*     */         
/*     */         public ConfigValue previous() {
/* 336 */           return i.previous();
/*     */         }
/*     */ 
/*     */         
/*     */         public int previousIndex() {
/* 341 */           return i.previousIndex();
/*     */         }
/*     */ 
/*     */         
/*     */         public void set(ConfigValue arg0) {
/* 346 */           throw SimpleConfigList.weAreImmutable("listIterator().set");
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public ListIterator<ConfigValue> listIterator() {
/* 353 */     return wrapListIterator(this.value.listIterator());
/*     */   }
/*     */ 
/*     */   
/*     */   public ListIterator<ConfigValue> listIterator(int index) {
/* 358 */     return wrapListIterator(this.value.listIterator(index));
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 363 */     return this.value.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ConfigValue> subList(int fromIndex, int toIndex) {
/* 368 */     List<ConfigValue> list = new ArrayList<>();
/*     */     
/* 370 */     for (AbstractConfigValue v : this.value.subList(fromIndex, toIndex)) {
/* 371 */       list.add(v);
/*     */     }
/* 373 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object[] toArray() {
/* 378 */     return this.value.toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T[] toArray(T[] a) {
/* 383 */     return this.value.toArray(a);
/*     */   }
/*     */   
/*     */   private static UnsupportedOperationException weAreImmutable(String method) {
/* 387 */     return new UnsupportedOperationException("ConfigList is immutable, you can't call List.'" + method + "'");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean add(ConfigValue e) {
/* 393 */     throw weAreImmutable("add");
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(int index, ConfigValue element) {
/* 398 */     throw weAreImmutable("add");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addAll(Collection<? extends ConfigValue> c) {
/* 403 */     throw weAreImmutable("addAll");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addAll(int index, Collection<? extends ConfigValue> c) {
/* 408 */     throw weAreImmutable("addAll");
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 413 */     throw weAreImmutable("clear");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(Object o) {
/* 418 */     throw weAreImmutable("remove");
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValue remove(int index) {
/* 423 */     throw weAreImmutable("remove");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeAll(Collection<?> c) {
/* 428 */     throw weAreImmutable("removeAll");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean retainAll(Collection<?> c) {
/* 433 */     throw weAreImmutable("retainAll");
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValue set(int index, ConfigValue element) {
/* 438 */     throw weAreImmutable("set");
/*     */   }
/*     */ 
/*     */   
/*     */   protected SimpleConfigList newCopy(ConfigOrigin newOrigin) {
/* 443 */     return new SimpleConfigList(newOrigin, this.value);
/*     */   }
/*     */   
/*     */   final SimpleConfigList concatenate(SimpleConfigList other) {
/* 447 */     ConfigOrigin combinedOrigin = SimpleConfigOrigin.mergeOrigins(origin(), other.origin());
/*     */     
/* 449 */     List<AbstractConfigValue> combined = new ArrayList<>(this.value.size() + other.value.size());
/* 450 */     combined.addAll(this.value);
/* 451 */     combined.addAll(other.value);
/* 452 */     return new SimpleConfigList(combinedOrigin, combined);
/*     */   }
/*     */ 
/*     */   
/*     */   private Object writeReplace() throws ObjectStreamException {
/* 457 */     return new SerializedConfigValue(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigList withOrigin(ConfigOrigin origin) {
/* 462 */     return (SimpleConfigList)super.withOrigin(origin);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleConfigList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */