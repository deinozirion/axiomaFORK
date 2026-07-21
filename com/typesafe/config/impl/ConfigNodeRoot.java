/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ import com.typesafe.config.ConfigOrigin;
/*    */ import com.typesafe.config.ConfigSyntax;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ 
/*    */ final class ConfigNodeRoot
/*    */   extends ConfigNodeComplexValue {
/*    */   private final ConfigOrigin origin;
/*    */   
/*    */   ConfigNodeRoot(Collection<AbstractConfigNode> children, ConfigOrigin origin) {
/* 14 */     super(children);
/* 15 */     this.origin = origin;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ConfigNodeRoot newNode(Collection<AbstractConfigNode> nodes) {
/* 20 */     throw new ConfigException.BugOrBroken("Tried to indent the root object");
/*    */   }
/*    */   
/*    */   protected ConfigNodeComplexValue value() {
/* 24 */     for (AbstractConfigNode node : this.children) {
/* 25 */       if (node instanceof ConfigNodeComplexValue) {
/* 26 */         return (ConfigNodeComplexValue)node;
/*    */       }
/*    */     } 
/* 29 */     throw new ConfigException.BugOrBroken("ConfigNodeRoot did not contain a value");
/*    */   }
/*    */   
/*    */   protected ConfigNodeRoot setValue(String desiredPath, AbstractConfigNodeValue value, ConfigSyntax flavor) {
/* 33 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/* 34 */     for (int i = 0; i < childrenCopy.size(); i++) {
/* 35 */       AbstractConfigNode node = childrenCopy.get(i);
/* 36 */       if (node instanceof ConfigNodeComplexValue) {
/* 37 */         if (node instanceof ConfigNodeArray)
/* 38 */           throw new ConfigException.WrongType(this.origin, "The ConfigDocument had an array at the root level, and values cannot be modified inside an array."); 
/* 39 */         if (node instanceof ConfigNodeObject) {
/* 40 */           if (value == null) {
/* 41 */             childrenCopy.set(i, ((ConfigNodeObject)node).removeValueOnPath(desiredPath, flavor));
/*    */           } else {
/* 43 */             childrenCopy.set(i, ((ConfigNodeObject)node).setValueOnPath(desiredPath, value, flavor));
/*    */           } 
/* 45 */           return new ConfigNodeRoot(childrenCopy, this.origin);
/*    */         } 
/*    */       } 
/*    */     } 
/* 49 */     throw new ConfigException.BugOrBroken("ConfigNodeRoot did not contain a value");
/*    */   }
/*    */   
/*    */   protected boolean hasValue(String desiredPath) {
/* 53 */     Path path = PathParser.parsePath(desiredPath);
/* 54 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/* 55 */     for (int i = 0; i < childrenCopy.size(); i++) {
/* 56 */       AbstractConfigNode node = childrenCopy.get(i);
/* 57 */       if (node instanceof ConfigNodeComplexValue) {
/* 58 */         if (node instanceof ConfigNodeArray)
/* 59 */           throw new ConfigException.WrongType(this.origin, "The ConfigDocument had an array at the root level, and values cannot be modified inside an array."); 
/* 60 */         if (node instanceof ConfigNodeObject) {
/* 61 */           return ((ConfigNodeObject)node).hasValue(path);
/*    */         }
/*    */       } 
/*    */     } 
/* 65 */     throw new ConfigException.BugOrBroken("ConfigNodeRoot did not contain a value");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeRoot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */