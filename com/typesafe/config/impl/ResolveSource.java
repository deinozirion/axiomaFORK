/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ResolveSource
/*     */ {
/*     */   final AbstractConfigObject root;
/*     */   final Node<Container> pathFromRoot;
/*     */   
/*     */   ResolveSource(AbstractConfigObject root, Node<Container> pathFromRoot) {
/*  18 */     this.root = root;
/*  19 */     this.pathFromRoot = pathFromRoot;
/*     */   }
/*     */   
/*     */   ResolveSource(AbstractConfigObject root) {
/*  23 */     this.root = root;
/*  24 */     this.pathFromRoot = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private AbstractConfigObject rootMustBeObj(Container value) {
/*  30 */     if (value instanceof AbstractConfigObject) {
/*  31 */       return (AbstractConfigObject)value;
/*     */     }
/*  33 */     return SimpleConfigObject.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ResultWithPath findInObject(AbstractConfigObject obj, ResolveContext context, Path path) throws AbstractConfigValue.NotPossibleToResolve {
/*  44 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*  45 */       ConfigImpl.trace("*** finding '" + path + "' in " + obj); 
/*  46 */     Path restriction = context.restrictToChild();
/*  47 */     ResolveResult<? extends AbstractConfigValue> partiallyResolved = context.restrict(path).resolve(obj, new ResolveSource(obj));
/*     */     
/*  49 */     ResolveContext newContext = partiallyResolved.context.restrict(restriction);
/*  50 */     if (partiallyResolved.value instanceof AbstractConfigObject) {
/*  51 */       ValueWithPath pair = findInObject((AbstractConfigObject)partiallyResolved.value, path);
/*  52 */       return new ResultWithPath(ResolveResult.make(newContext, pair.value), pair.pathFromRoot);
/*     */     } 
/*  54 */     throw new ConfigException.BugOrBroken("resolved object to non-object " + obj + " to " + partiallyResolved);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ValueWithPath findInObject(AbstractConfigObject obj, Path path) {
/*     */     try {
/*  62 */       return findInObject(obj, path, (Node<Container>)null);
/*  63 */     } catch (com.typesafe.config.ConfigException.NotResolved e) {
/*  64 */       throw ConfigImpl.improveNotResolved(path, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static ValueWithPath findInObject(AbstractConfigObject obj, Path path, Node<Container> parents) {
/*  69 */     String key = path.first();
/*  70 */     Path next = path.remainder();
/*  71 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*  72 */       ConfigImpl.trace("*** looking up '" + key + "' in " + obj); 
/*  73 */     AbstractConfigValue v = obj.attemptPeekWithPartialResolve(key);
/*  74 */     Node<Container> newParents = (parents == null) ? new Node<>(obj) : parents.prepend(obj);
/*     */     
/*  76 */     if (next == null) {
/*  77 */       return new ValueWithPath(v, newParents);
/*     */     }
/*  79 */     if (v instanceof AbstractConfigObject) {
/*  80 */       return findInObject((AbstractConfigObject)v, next, newParents);
/*     */     }
/*  82 */     return new ValueWithPath(null, newParents);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResultWithPath lookupSubst(ResolveContext context, SubstitutionExpression subst, int prefixLength) throws AbstractConfigValue.NotPossibleToResolve {
/*  90 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  91 */       ConfigImpl.trace(context.depth(), "searching for " + subst);
/*     */     }
/*  93 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  94 */       ConfigImpl.trace(context.depth(), subst + " - looking up relative to file it occurred in");
/*     */     }
/*     */     
/*  97 */     ResultWithPath result = findInObject(this.root, context, subst.path());
/*     */     
/*  99 */     if (result.result.value == null) {
/*     */ 
/*     */ 
/*     */       
/* 103 */       Path unprefixed = subst.path().subPath(prefixLength);
/*     */       
/* 105 */       if (prefixLength > 0) {
/* 106 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 107 */           ConfigImpl.trace(result.result.context.depth(), unprefixed + " - looking up relative to parent file");
/*     */         }
/* 109 */         result = findInObject(this.root, result.result.context, unprefixed);
/*     */       } 
/*     */       
/* 112 */       if (result.result.value == null && result.result.context.options().getUseSystemEnvironment()) {
/* 113 */         if (ConfigImpl.traceSubstitutionsEnabled())
/* 114 */           ConfigImpl.trace(result.result.context.depth(), unprefixed + " - looking up in system environment"); 
/* 115 */         result = findInObject(ConfigImpl.envVariablesAsConfigObject(), context, unprefixed);
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 120 */       ConfigImpl.trace(result.result.context.depth(), "resolved to " + result);
/*     */     }
/* 122 */     return result;
/*     */   }
/*     */   
/*     */   ResolveSource pushParent(Container parent) {
/* 126 */     if (parent == null) {
/* 127 */       throw new ConfigException.BugOrBroken("can't push null parent");
/*     */     }
/* 129 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 130 */       ConfigImpl.trace("pushing parent " + parent + " ==root " + ((parent == this.root) ? 1 : 0) + " onto " + this);
/*     */     }
/* 132 */     if (this.pathFromRoot == null) {
/* 133 */       if (parent == this.root) {
/* 134 */         return new ResolveSource(this.root, new Node<>(parent));
/*     */       }
/* 136 */       if (ConfigImpl.traceSubstitutionsEnabled())
/*     */       {
/*     */         
/* 139 */         if (this.root.hasDescendant((AbstractConfigValue)parent)) {
/* 140 */           ConfigImpl.trace("***** BUG ***** tried to push parent " + parent + " without having a path to it in " + this);
/*     */         }
/*     */       }
/*     */ 
/*     */       
/* 145 */       return this;
/*     */     } 
/*     */     
/* 148 */     Container parentParent = this.pathFromRoot.head();
/* 149 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*     */     {
/*     */       
/* 152 */       if (parentParent != null && !parentParent.hasDescendant((AbstractConfigValue)parent)) {
/* 153 */         ConfigImpl.trace("***** BUG ***** trying to push non-child of " + parentParent + ", non-child was " + parent);
/*     */       }
/*     */     }
/*     */     
/* 157 */     return new ResolveSource(this.root, this.pathFromRoot.prepend(parent));
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveSource resetParents() {
/* 162 */     if (this.pathFromRoot == null) {
/* 163 */       return this;
/*     */     }
/* 165 */     return new ResolveSource(this.root);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Node<Container> replace(Node<Container> list, Container old, AbstractConfigValue replacement) {
/* 170 */     Container child = list.head();
/* 171 */     if (child != old) {
/* 172 */       throw new ConfigException.BugOrBroken("Can only replace() the top node we're resolving; had " + child + " on top and tried to replace " + old + " overall list was " + list);
/*     */     }
/* 174 */     Container parent = (list.tail() == null) ? null : list.tail().head();
/* 175 */     if (replacement == null || !(replacement instanceof Container)) {
/* 176 */       if (parent == null) {
/* 177 */         return null;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 183 */       AbstractConfigValue abstractConfigValue = parent.replaceChild((AbstractConfigValue)old, null);
/*     */       
/* 185 */       return replace(list.tail(), parent, abstractConfigValue);
/*     */     } 
/*     */ 
/*     */     
/* 189 */     if (parent == null) {
/* 190 */       return new Node<>((Container)replacement);
/*     */     }
/* 192 */     AbstractConfigValue newParent = parent.replaceChild((AbstractConfigValue)old, replacement);
/* 193 */     Node<Container> newTail = replace(list.tail(), parent, newParent);
/* 194 */     if (newTail != null) {
/* 195 */       return newTail.prepend((Container)replacement);
/*     */     }
/* 197 */     return new Node<>((Container)replacement);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveSource replaceCurrentParent(Container old, Container replacement) {
/* 203 */     if (ConfigImpl.traceSubstitutionsEnabled())
/* 204 */       ConfigImpl.trace("replaceCurrentParent old " + old + "@" + System.identityHashCode(old) + " replacement " + replacement + "@" + 
/* 205 */           System.identityHashCode(old) + " in " + this); 
/* 206 */     if (old == replacement)
/* 207 */       return this; 
/* 208 */     if (this.pathFromRoot != null) {
/* 209 */       Node<Container> newPath = replace(this.pathFromRoot, old, (AbstractConfigValue)replacement);
/* 210 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 211 */         ConfigImpl.trace("replaced " + old + " with " + replacement + " in " + this);
/* 212 */         ConfigImpl.trace("path was: " + this.pathFromRoot + " is now " + newPath);
/*     */       } 
/*     */ 
/*     */       
/* 216 */       if (newPath != null) {
/* 217 */         return new ResolveSource((AbstractConfigObject)newPath.last(), newPath);
/*     */       }
/* 219 */       return new ResolveSource(SimpleConfigObject.empty());
/*     */     } 
/* 221 */     if (old == this.root) {
/* 222 */       return new ResolveSource(rootMustBeObj(replacement));
/*     */     }
/* 224 */     throw new ConfigException.BugOrBroken("attempt to replace root " + this.root + " with " + replacement);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveSource replaceWithinCurrentParent(AbstractConfigValue old, AbstractConfigValue replacement) {
/* 232 */     if (ConfigImpl.traceSubstitutionsEnabled())
/* 233 */       ConfigImpl.trace("replaceWithinCurrentParent old " + old + "@" + System.identityHashCode(old) + " replacement " + replacement + "@" + 
/* 234 */           System.identityHashCode(old) + " in " + this); 
/* 235 */     if (old == replacement)
/* 236 */       return this; 
/* 237 */     if (this.pathFromRoot != null) {
/* 238 */       Container parent = this.pathFromRoot.head();
/* 239 */       AbstractConfigValue newParent = parent.replaceChild(old, replacement);
/* 240 */       return replaceCurrentParent(parent, (newParent instanceof Container) ? (Container)newParent : null);
/*     */     } 
/* 242 */     if (old == this.root && replacement instanceof Container) {
/* 243 */       return new ResolveSource(rootMustBeObj((Container)replacement));
/*     */     }
/* 245 */     throw new ConfigException.BugOrBroken("replace in parent not possible " + old + " with " + replacement + " in " + this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 254 */     return "ResolveSource(root=" + this.root + ", pathFromRoot=" + this.pathFromRoot + ")";
/*     */   }
/*     */   
/*     */   static final class Node<T>
/*     */   {
/*     */     final T value;
/*     */     final Node<T> next;
/*     */     
/*     */     Node(T value, Node<T> next) {
/* 263 */       this.value = value;
/* 264 */       this.next = next;
/*     */     }
/*     */     
/*     */     Node(T value) {
/* 268 */       this(value, null);
/*     */     }
/*     */     
/*     */     Node<T> prepend(T value) {
/* 272 */       return new Node(value, this);
/*     */     }
/*     */     
/*     */     T head() {
/* 276 */       return this.value;
/*     */     }
/*     */     
/*     */     Node<T> tail() {
/* 280 */       return this.next;
/*     */     }
/*     */     
/*     */     T last() {
/* 284 */       Node<T> i = this;
/* 285 */       while (i.next != null)
/* 286 */         i = i.next; 
/* 287 */       return i.value;
/*     */     }
/*     */     
/*     */     Node<T> reverse() {
/* 291 */       if (this.next == null) {
/* 292 */         return this;
/*     */       }
/* 294 */       Node<T> reversed = new Node(this.value);
/* 295 */       Node<T> i = this.next;
/* 296 */       while (i != null) {
/* 297 */         reversed = reversed.prepend(i.value);
/* 298 */         i = i.next;
/*     */       } 
/* 300 */       return reversed;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 306 */       StringBuffer sb = new StringBuffer();
/* 307 */       sb.append("[");
/* 308 */       Node<T> toAppendValue = reverse();
/* 309 */       while (toAppendValue != null) {
/* 310 */         sb.append(toAppendValue.value.toString());
/* 311 */         if (toAppendValue.next != null)
/* 312 */           sb.append(" <= "); 
/* 313 */         toAppendValue = toAppendValue.next;
/*     */       } 
/* 315 */       sb.append("]");
/* 316 */       return sb.toString();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class ValueWithPath
/*     */   {
/*     */     final AbstractConfigValue value;
/*     */     final ResolveSource.Node<Container> pathFromRoot;
/*     */     
/*     */     ValueWithPath(AbstractConfigValue value, ResolveSource.Node<Container> pathFromRoot) {
/* 326 */       this.value = value;
/* 327 */       this.pathFromRoot = pathFromRoot;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 332 */       return "ValueWithPath(value=" + this.value + ", pathFromRoot=" + this.pathFromRoot + ")";
/*     */     }
/*     */   }
/*     */   
/*     */   static final class ResultWithPath {
/*     */     final ResolveResult<? extends AbstractConfigValue> result;
/*     */     final ResolveSource.Node<Container> pathFromRoot;
/*     */     
/*     */     ResultWithPath(ResolveResult<? extends AbstractConfigValue> result, ResolveSource.Node<Container> pathFromRoot) {
/* 341 */       this.result = result;
/* 342 */       this.pathFromRoot = pathFromRoot;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 347 */       return "ResultWithPath(result=" + this.result + ", pathFromRoot=" + this.pathFromRoot + ")";
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ResolveSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */