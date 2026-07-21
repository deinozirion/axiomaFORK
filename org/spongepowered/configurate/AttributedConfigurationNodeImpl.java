/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import org.spongepowered.configurate.util.UnmodifiableCollections;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AttributedConfigurationNodeImpl
/*     */   extends AbstractCommentedConfigurationNode<AttributedConfigurationNode, AttributedConfigurationNodeImpl>
/*     */   implements AttributedConfigurationNode
/*     */ {
/*     */   private String tagName;
/*  34 */   private final Map<String, String> attributes = new LinkedHashMap<>();
/*     */ 
/*     */   
/*     */   protected AttributedConfigurationNodeImpl(String tagName, Object path, AttributedConfigurationNodeImpl parent, ConfigurationOptions options) {
/*  38 */     super(path, parent, options);
/*  39 */     this.tagName = Objects.<String>requireNonNull(tagName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AttributedConfigurationNodeImpl(String tagName, AttributedConfigurationNodeImpl parent, AttributedConfigurationNodeImpl copyOf) {
/*  44 */     super(parent, copyOf);
/*  45 */     this.tagName = Objects.<String>requireNonNull(tagName);
/*     */   }
/*     */ 
/*     */   
/*     */   public String tagName() {
/*  50 */     return this.tagName;
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNodeImpl tagName(String tagName) {
/*  55 */     if (((String)Objects.<String>requireNonNull(tagName, "tag name")).isEmpty()) {
/*  56 */       throw new IllegalArgumentException("Tag name cannot be null/empty");
/*     */     }
/*     */     
/*  59 */     this.tagName = tagName;
/*  60 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNodeImpl addAttribute(String name, String value) {
/*  65 */     if (((String)Objects.<String>requireNonNull(name, "name")).isEmpty()) {
/*  66 */       throw new IllegalArgumentException("Attribute name cannot be null/empty");
/*     */     }
/*  68 */     attachIfNecessary();
/*  69 */     this.attributes.put(name, value);
/*  70 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNodeImpl removeAttribute(String name) {
/*  75 */     this.attributes.remove(name);
/*  76 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNodeImpl attributes(Map<String, String> attributes) {
/*  81 */     for (String name : attributes.keySet()) {
/*  82 */       if (((String)Objects.<String>requireNonNull(name, "name")).isEmpty()) {
/*  83 */         throw new IllegalArgumentException("Attribute name cannot be null/empty");
/*     */       }
/*     */     } 
/*  86 */     this.attributes.clear();
/*  87 */     if (!attributes.isEmpty()) {
/*  88 */       attachIfNecessary();
/*  89 */       this.attributes.putAll(attributes);
/*     */     } 
/*  91 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, String> attributes() {
/*  96 */     return UnmodifiableCollections.copyOf(this.attributes);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasAttributes() {
/* 101 */     return !this.attributes.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public String attribute(String name) {
/* 106 */     return this.attributes.get(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean empty() {
/* 111 */     return (super.empty() && this.attributes.isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AttributedConfigurationNodeImpl createNode(Object path) {
/* 118 */     return new AttributedConfigurationNodeImpl("element", path, this, options());
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNode from(ConfigurationNode that) {
/* 123 */     if (that instanceof AttributedConfigurationNode) {
/* 124 */       AttributedConfigurationNode node = (AttributedConfigurationNode)that;
/* 125 */       tagName(node.tagName());
/* 126 */       attributes(node.attributes());
/*     */     } 
/* 128 */     return super.from(that);
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNode mergeFrom(ConfigurationNode other) {
/* 133 */     if (other instanceof AttributedConfigurationNode) {
/* 134 */       AttributedConfigurationNode node = (AttributedConfigurationNode)other;
/* 135 */       tagName(node.tagName());
/* 136 */       for (Map.Entry<String, String> attribute : node.attributes().entrySet()) {
/* 137 */         addAttribute(attribute.getKey(), attribute.getValue());
/*     */       }
/*     */     } 
/* 140 */     return super.mergeFrom(other);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AttributedConfigurationNodeImpl copy(AttributedConfigurationNodeImpl parent) {
/* 145 */     AttributedConfigurationNodeImpl copy = new AttributedConfigurationNodeImpl(this.tagName, parent, this);
/* 146 */     copy.attributes.putAll(this.attributes);
/* 147 */     COMMENT_UPDATER.set(copy, this.comment);
/* 148 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public AttributedConfigurationNodeImpl self() {
/* 153 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   protected AttributedConfigurationNodeImpl implSelf() {
/* 158 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 163 */     if (this == o) {
/* 164 */       return true;
/*     */     }
/*     */     
/* 167 */     if (!(o instanceof AttributedConfigurationNodeImpl)) {
/* 168 */       return false;
/*     */     }
/*     */     
/* 171 */     if (!super.equals(o)) {
/* 172 */       return false;
/*     */     }
/*     */     
/* 175 */     AttributedConfigurationNodeImpl that = (AttributedConfigurationNodeImpl)o;
/* 176 */     return (this.tagName.equals(that.tagName) && this.attributes.equals(that.attributes));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 181 */     int result = super.hashCode();
/* 182 */     result = 31 * result + this.tagName.hashCode();
/* 183 */     result = 31 * result + this.attributes.hashCode();
/* 184 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 189 */     return "AttributedConfigurationNodeImpl{super=" + super
/* 190 */       .toString() + ", comment=" + this.comment + ", tagName=" + this.tagName + ", attributes=" + this.attributes + '}';
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AttributedConfigurationNodeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */