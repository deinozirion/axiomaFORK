/*     */ package com.fasterxml.jackson.axiom.databind.deser.std;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*     */ import com.fasterxml.jackson.axiom.core.JsonToken;
/*     */ import com.fasterxml.jackson.axiom.core.StreamReadCapability;
/*     */ import com.fasterxml.jackson.axiom.databind.BeanProperty;
/*     */ import com.fasterxml.jackson.axiom.databind.DeserializationConfig;
/*     */ import com.fasterxml.jackson.axiom.databind.DeserializationContext;
/*     */ import com.fasterxml.jackson.axiom.databind.DeserializationFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonDeserializer;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*     */ import com.fasterxml.jackson.axiom.databind.cfg.DatatypeFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.cfg.JsonNodeFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.deser.ContextualDeserializer;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeDeserializer;
/*     */ import com.fasterxml.jackson.axiom.databind.node.ArrayNode;
/*     */ import com.fasterxml.jackson.axiom.databind.node.BooleanNode;
/*     */ import com.fasterxml.jackson.axiom.databind.node.ContainerNode;
/*     */ import com.fasterxml.jackson.axiom.databind.node.JsonNodeFactory;
/*     */ import com.fasterxml.jackson.axiom.databind.node.NullNode;
/*     */ import com.fasterxml.jackson.axiom.databind.node.ObjectNode;
/*     */ import com.fasterxml.jackson.axiom.databind.node.TextNode;
/*     */ import com.fasterxml.jackson.axiom.databind.type.LogicalType;
/*     */ import com.fasterxml.jackson.axiom.databind.util.RawValue;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class BaseNodeDeserializer<T extends JsonNode>
/*     */   extends StdDeserializer<T>
/*     */   implements ContextualDeserializer
/*     */ {
/*     */   protected final Boolean _supportsUpdates;
/*     */   protected final boolean _mergeArrays;
/*     */   protected final boolean _mergeObjects;
/*     */   
/*     */   public BaseNodeDeserializer(Class<T> vc, Boolean supportsUpdates) {
/* 255 */     super(vc);
/* 256 */     this._supportsUpdates = supportsUpdates;
/* 257 */     this._mergeArrays = true;
/* 258 */     this._mergeObjects = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BaseNodeDeserializer(BaseNodeDeserializer<?> base, boolean mergeArrays, boolean mergeObjects) {
/* 264 */     super(base);
/* 265 */     this._supportsUpdates = base._supportsUpdates;
/* 266 */     this._mergeArrays = mergeArrays;
/* 267 */     this._mergeObjects = mergeObjects;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object deserializeWithType(JsonParser p, DeserializationContext ctxt, TypeDeserializer typeDeserializer) throws IOException {
/* 276 */     return typeDeserializer.deserializeTypedFromAny(p, ctxt);
/*     */   }
/*     */ 
/*     */   
/*     */   public LogicalType logicalType() {
/* 281 */     return LogicalType.Untyped;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCachable() {
/* 288 */     return true;
/*     */   }
/*     */   
/*     */   public Boolean supportsUpdate(DeserializationConfig config) {
/* 292 */     return this._supportsUpdates;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JsonDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) throws JsonMappingException {
/* 302 */     DeserializationConfig cfg = ctxt.getConfig();
/* 303 */     Boolean mergeArr = cfg.getDefaultMergeable(ArrayNode.class);
/* 304 */     Boolean mergeObj = cfg.getDefaultMergeable(ObjectNode.class);
/* 305 */     Boolean mergeNode = cfg.getDefaultMergeable(JsonNode.class);
/*     */     
/* 307 */     boolean mergeArrays = _shouldMerge(mergeArr, mergeNode);
/* 308 */     boolean mergeObjects = _shouldMerge(mergeObj, mergeNode);
/*     */     
/* 310 */     if (mergeArrays != this._mergeArrays || mergeObjects != this._mergeObjects)
/*     */     {
/* 312 */       return _createWithMerge(mergeArrays, mergeObjects);
/*     */     }
/*     */     
/* 315 */     return this;
/*     */   }
/*     */   
/*     */   private static boolean _shouldMerge(Boolean specificMerge, Boolean generalMerge) {
/* 319 */     if (specificMerge != null) {
/* 320 */       return specificMerge.booleanValue();
/*     */     }
/* 322 */     if (generalMerge != null) {
/* 323 */       return generalMerge.booleanValue();
/*     */     }
/* 325 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract JsonDeserializer<?> _createWithMerge(boolean paramBoolean1, boolean paramBoolean2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void _handleDuplicateField(JsonParser p, DeserializationContext ctxt, JsonNodeFactory nodeFactory, String fieldName, ObjectNode objectNode, JsonNode oldValue, JsonNode newValue) throws IOException {
/* 358 */     if (ctxt.isEnabled(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY))
/*     */     {
/*     */ 
/*     */       
/* 362 */       ctxt.reportInputMismatch(JsonNode.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", new Object[] { fieldName });
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 367 */     if (ctxt.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES))
/*     */     {
/*     */       
/* 370 */       if (oldValue.isArray()) {
/* 371 */         ((ArrayNode)oldValue).add(newValue);
/* 372 */         objectNode.replace(fieldName, oldValue);
/*     */       } else {
/* 374 */         ArrayNode arr = nodeFactory.arrayNode();
/* 375 */         arr.add(oldValue);
/* 376 */         arr.add(newValue);
/* 377 */         objectNode.replace(fieldName, (JsonNode)arr);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final ObjectNode _deserializeObjectAtName(JsonParser p, DeserializationContext ctxt, JsonNodeFactory nodeFactory, ContainerStack stack) throws IOException {
/* 395 */     ObjectNode node = nodeFactory.objectNode();
/* 396 */     String key = p.currentName();
/* 397 */     for (; key != null; key = p.nextFieldName()) {
/*     */       ContainerNode<?> containerNode2, containerNode1; JsonNode value;
/* 399 */       JsonToken t = p.nextToken();
/* 400 */       if (t == null) {
/* 401 */         t = JsonToken.NOT_AVAILABLE;
/*     */       }
/* 403 */       switch (t.id()) {
/*     */         case 1:
/* 405 */           containerNode2 = _deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)nodeFactory
/* 406 */               .objectNode());
/*     */           break;
/*     */         case 3:
/* 409 */           containerNode1 = _deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)nodeFactory
/* 410 */               .arrayNode());
/*     */           break;
/*     */         default:
/* 413 */           value = _deserializeAnyScalar(p, ctxt); break;
/*     */       } 
/* 415 */       JsonNode old = node.replace(key, value);
/* 416 */       if (old != null) {
/* 417 */         _handleDuplicateField(p, ctxt, nodeFactory, key, node, old, value);
/*     */       }
/*     */     } 
/*     */     
/* 421 */     return node;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode updateObject(JsonParser p, DeserializationContext ctxt, ObjectNode node, ContainerStack stack) throws IOException {
/* 434 */     if (p.isExpectedStartObjectToken()) {
/* 435 */       str = p.nextFieldName();
/*     */     } else {
/* 437 */       if (!p.hasToken(JsonToken.FIELD_NAME)) {
/* 438 */         return (JsonNode)deserialize(p, ctxt);
/*     */       }
/* 440 */       str = p.currentName();
/*     */     } 
/* 442 */     JsonNodeFactory nodeFactory = ctxt.getNodeFactory(); String str;
/* 443 */     for (; str != null; str = p.nextFieldName()) {
/*     */       ContainerNode<?> containerNode2, containerNode1; TextNode textNode; JsonNode jsonNode1; BooleanNode booleanNode2, booleanNode1; NullNode nullNode; JsonNode value;
/* 445 */       JsonToken t = p.nextToken();
/*     */ 
/*     */       
/* 448 */       JsonNode old = node.get(str);
/* 449 */       if (old != null) {
/* 450 */         if (old instanceof ObjectNode) {
/*     */ 
/*     */           
/* 453 */           if (t == JsonToken.START_OBJECT && this._mergeObjects) {
/* 454 */             JsonNode newValue = updateObject(p, ctxt, (ObjectNode)old, stack);
/* 455 */             if (newValue != old) {
/* 456 */               node.set(str, newValue);
/*     */             }
/*     */             continue;
/*     */           } 
/* 460 */         } else if (old instanceof ArrayNode) {
/*     */ 
/*     */           
/* 463 */           if (t == JsonToken.START_ARRAY && this._mergeArrays) {
/*     */ 
/*     */             
/* 466 */             _deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)old);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/*     */       }
/* 472 */       if (t == null) {
/* 473 */         t = JsonToken.NOT_AVAILABLE;
/*     */       }
/*     */       
/* 476 */       switch (t.id()) {
/*     */         case 1:
/* 478 */           containerNode2 = _deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)nodeFactory
/* 479 */               .objectNode());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 516 */           node.set(str, (JsonNode)containerNode2); break;case 3: containerNode1 = _deserializeContainerNoRecursion(p, ctxt, nodeFactory, stack, (ContainerNode<?>)nodeFactory.arrayNode()); node.set(str, (JsonNode)containerNode1); break;case 6: textNode = nodeFactory.textNode(p.getText()); node.set(str, (JsonNode)textNode); break;case 7: jsonNode1 = _fromInt(p, ctxt, nodeFactory); node.set(str, jsonNode1); break;case 9: booleanNode2 = nodeFactory.booleanNode(true); node.set(str, (JsonNode)booleanNode2); break;case 10: booleanNode1 = nodeFactory.booleanNode(false); node.set(str, (JsonNode)booleanNode1); break;case 11: if (!ctxt.isEnabled((DatatypeFeature)JsonNodeFeature.READ_NULL_PROPERTIES)) break;  nullNode = nodeFactory.nullNode(); node.set(str, (JsonNode)nullNode); break;default: value = _deserializeRareScalar(p, ctxt); node.set(str, value); break;
/*     */       }  continue;
/* 518 */     }  return (JsonNode)node;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final ContainerNode<?> _deserializeContainerNoRecursion(JsonParser p, DeserializationContext ctxt, JsonNodeFactory nodeFactory, ContainerStack stack, ContainerNode<?> root) throws IOException {
/*     */     // Byte code:
/*     */     //   0: aload #5
/*     */     //   2: astore #6
/*     */     //   4: aload_2
/*     */     //   5: invokevirtual getDeserializationFeatures : ()I
/*     */     //   8: getstatic com/fasterxml/jackson/axiom/databind/deser/std/BaseNodeDeserializer.F_MASK_INT_COERCIONS : I
/*     */     //   11: iand
/*     */     //   12: istore #7
/*     */     //   14: aload #6
/*     */     //   16: instanceof com/fasterxml/jackson/axiom/databind/node/ObjectNode
/*     */     //   19: ifeq -> 356
/*     */     //   22: aload #6
/*     */     //   24: checkcast com/fasterxml/jackson/axiom/databind/node/ObjectNode
/*     */     //   27: astore #8
/*     */     //   29: aload_1
/*     */     //   30: invokevirtual nextFieldName : ()Ljava/lang/String;
/*     */     //   33: astore #9
/*     */     //   35: aload #9
/*     */     //   37: ifnull -> 353
/*     */     //   40: aload_1
/*     */     //   41: invokevirtual nextToken : ()Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   44: astore #11
/*     */     //   46: aload #11
/*     */     //   48: ifnonnull -> 56
/*     */     //   51: getstatic com/fasterxml/jackson/axiom/core/JsonToken.NOT_AVAILABLE : Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   54: astore #11
/*     */     //   56: aload #11
/*     */     //   58: invokevirtual id : ()I
/*     */     //   61: tableswitch default -> 305, 1 -> 120, 2 -> 305, 3 -> 174, 4 -> 305, 5 -> 305, 6 -> 225, 7 -> 238, 8 -> 251, 9 -> 263, 10 -> 273, 11 -> 283
/*     */     //   120: aload_3
/*     */     //   121: invokevirtual objectNode : ()Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;
/*     */     //   124: astore #12
/*     */     //   126: aload #8
/*     */     //   128: aload #9
/*     */     //   130: aload #12
/*     */     //   132: invokevirtual replace : (Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   135: astore #13
/*     */     //   137: aload #13
/*     */     //   139: ifnull -> 157
/*     */     //   142: aload_0
/*     */     //   143: aload_1
/*     */     //   144: aload_2
/*     */     //   145: aload_3
/*     */     //   146: aload #9
/*     */     //   148: aload #8
/*     */     //   150: aload #13
/*     */     //   152: aload #12
/*     */     //   154: invokevirtual _handleDuplicateField : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)V
/*     */     //   157: aload #4
/*     */     //   159: aload #6
/*     */     //   161: invokevirtual push : (Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;)V
/*     */     //   164: aload #12
/*     */     //   166: dup
/*     */     //   167: astore #8
/*     */     //   169: astore #6
/*     */     //   171: goto -> 344
/*     */     //   174: aload_3
/*     */     //   175: invokevirtual arrayNode : ()Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   178: astore #12
/*     */     //   180: aload #8
/*     */     //   182: aload #9
/*     */     //   184: aload #12
/*     */     //   186: invokevirtual replace : (Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   189: astore #13
/*     */     //   191: aload #13
/*     */     //   193: ifnull -> 211
/*     */     //   196: aload_0
/*     */     //   197: aload_1
/*     */     //   198: aload_2
/*     */     //   199: aload_3
/*     */     //   200: aload #9
/*     */     //   202: aload #8
/*     */     //   204: aload #13
/*     */     //   206: aload #12
/*     */     //   208: invokevirtual _handleDuplicateField : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)V
/*     */     //   211: aload #4
/*     */     //   213: aload #6
/*     */     //   215: invokevirtual push : (Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;)V
/*     */     //   218: aload #12
/*     */     //   220: astore #6
/*     */     //   222: goto -> 608
/*     */     //   225: aload_3
/*     */     //   226: aload_1
/*     */     //   227: invokevirtual getText : ()Ljava/lang/String;
/*     */     //   230: invokevirtual textNode : (Ljava/lang/String;)Lcom/fasterxml/jackson/axiom/databind/node/TextNode;
/*     */     //   233: astore #10
/*     */     //   235: goto -> 313
/*     */     //   238: aload_0
/*     */     //   239: aload_1
/*     */     //   240: iload #7
/*     */     //   242: aload_3
/*     */     //   243: invokevirtual _fromInt : (Lcom/fasterxml/jackson/axiom/core/JsonParser;ILcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   246: astore #10
/*     */     //   248: goto -> 313
/*     */     //   251: aload_0
/*     */     //   252: aload_1
/*     */     //   253: aload_2
/*     */     //   254: aload_3
/*     */     //   255: invokevirtual _fromFloat : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   258: astore #10
/*     */     //   260: goto -> 313
/*     */     //   263: aload_3
/*     */     //   264: iconst_1
/*     */     //   265: invokevirtual booleanNode : (Z)Lcom/fasterxml/jackson/axiom/databind/node/BooleanNode;
/*     */     //   268: astore #10
/*     */     //   270: goto -> 313
/*     */     //   273: aload_3
/*     */     //   274: iconst_0
/*     */     //   275: invokevirtual booleanNode : (Z)Lcom/fasterxml/jackson/axiom/databind/node/BooleanNode;
/*     */     //   278: astore #10
/*     */     //   280: goto -> 313
/*     */     //   283: aload_2
/*     */     //   284: getstatic com/fasterxml/jackson/axiom/databind/cfg/JsonNodeFeature.READ_NULL_PROPERTIES : Lcom/fasterxml/jackson/axiom/databind/cfg/JsonNodeFeature;
/*     */     //   287: invokevirtual isEnabled : (Lcom/fasterxml/jackson/axiom/databind/cfg/DatatypeFeature;)Z
/*     */     //   290: ifne -> 296
/*     */     //   293: goto -> 344
/*     */     //   296: aload_3
/*     */     //   297: invokevirtual nullNode : ()Lcom/fasterxml/jackson/axiom/databind/node/NullNode;
/*     */     //   300: astore #10
/*     */     //   302: goto -> 313
/*     */     //   305: aload_0
/*     */     //   306: aload_1
/*     */     //   307: aload_2
/*     */     //   308: invokevirtual _deserializeRareScalar : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   311: astore #10
/*     */     //   313: aload #8
/*     */     //   315: aload #9
/*     */     //   317: aload #10
/*     */     //   319: invokevirtual replace : (Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   322: astore #12
/*     */     //   324: aload #12
/*     */     //   326: ifnull -> 344
/*     */     //   329: aload_0
/*     */     //   330: aload_1
/*     */     //   331: aload_2
/*     */     //   332: aload_3
/*     */     //   333: aload #9
/*     */     //   335: aload #8
/*     */     //   337: aload #12
/*     */     //   339: aload #10
/*     */     //   341: invokevirtual _handleDuplicateField : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;Ljava/lang/String;Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;Lcom/fasterxml/jackson/axiom/databind/JsonNode;)V
/*     */     //   344: aload_1
/*     */     //   345: invokevirtual nextFieldName : ()Ljava/lang/String;
/*     */     //   348: astore #9
/*     */     //   350: goto -> 35
/*     */     //   353: goto -> 601
/*     */     //   356: aload #6
/*     */     //   358: checkcast com/fasterxml/jackson/axiom/databind/node/ArrayNode
/*     */     //   361: astore #8
/*     */     //   363: aload_1
/*     */     //   364: invokevirtual nextToken : ()Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   367: astore #9
/*     */     //   369: aload #9
/*     */     //   371: ifnonnull -> 379
/*     */     //   374: getstatic com/fasterxml/jackson/axiom/core/JsonToken.NOT_AVAILABLE : Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   377: astore #9
/*     */     //   379: aload #9
/*     */     //   381: invokevirtual id : ()I
/*     */     //   384: tableswitch default -> 586, 1 -> 444, 2 -> 586, 3 -> 468, 4 -> 492, 5 -> 586, 6 -> 495, 7 -> 512, 8 -> 529, 9 -> 545, 10 -> 559, 11 -> 573
/*     */     //   444: aload #4
/*     */     //   446: aload #6
/*     */     //   448: invokevirtual push : (Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;)V
/*     */     //   451: aload_3
/*     */     //   452: invokevirtual objectNode : ()Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;
/*     */     //   455: astore #6
/*     */     //   457: aload #8
/*     */     //   459: aload #6
/*     */     //   461: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   464: pop
/*     */     //   465: goto -> 608
/*     */     //   468: aload #4
/*     */     //   470: aload #6
/*     */     //   472: invokevirtual push : (Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;)V
/*     */     //   475: aload_3
/*     */     //   476: invokevirtual arrayNode : ()Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   479: astore #6
/*     */     //   481: aload #8
/*     */     //   483: aload #6
/*     */     //   485: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   488: pop
/*     */     //   489: goto -> 608
/*     */     //   492: goto -> 601
/*     */     //   495: aload #8
/*     */     //   497: aload_3
/*     */     //   498: aload_1
/*     */     //   499: invokevirtual getText : ()Ljava/lang/String;
/*     */     //   502: invokevirtual textNode : (Ljava/lang/String;)Lcom/fasterxml/jackson/axiom/databind/node/TextNode;
/*     */     //   505: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   508: pop
/*     */     //   509: goto -> 363
/*     */     //   512: aload #8
/*     */     //   514: aload_0
/*     */     //   515: aload_1
/*     */     //   516: iload #7
/*     */     //   518: aload_3
/*     */     //   519: invokevirtual _fromInt : (Lcom/fasterxml/jackson/axiom/core/JsonParser;ILcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   522: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   525: pop
/*     */     //   526: goto -> 363
/*     */     //   529: aload #8
/*     */     //   531: aload_0
/*     */     //   532: aload_1
/*     */     //   533: aload_2
/*     */     //   534: aload_3
/*     */     //   535: invokevirtual _fromFloat : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   538: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   541: pop
/*     */     //   542: goto -> 363
/*     */     //   545: aload #8
/*     */     //   547: aload_3
/*     */     //   548: iconst_1
/*     */     //   549: invokevirtual booleanNode : (Z)Lcom/fasterxml/jackson/axiom/databind/node/BooleanNode;
/*     */     //   552: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   555: pop
/*     */     //   556: goto -> 363
/*     */     //   559: aload #8
/*     */     //   561: aload_3
/*     */     //   562: iconst_0
/*     */     //   563: invokevirtual booleanNode : (Z)Lcom/fasterxml/jackson/axiom/databind/node/BooleanNode;
/*     */     //   566: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   569: pop
/*     */     //   570: goto -> 363
/*     */     //   573: aload #8
/*     */     //   575: aload_3
/*     */     //   576: invokevirtual nullNode : ()Lcom/fasterxml/jackson/axiom/databind/node/NullNode;
/*     */     //   579: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   582: pop
/*     */     //   583: goto -> 363
/*     */     //   586: aload #8
/*     */     //   588: aload_0
/*     */     //   589: aload_1
/*     */     //   590: aload_2
/*     */     //   591: invokevirtual _deserializeRareScalar : (Lcom/fasterxml/jackson/axiom/core/JsonParser;Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;)Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   594: invokevirtual add : (Lcom/fasterxml/jackson/axiom/databind/JsonNode;)Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   597: pop
/*     */     //   598: goto -> 363
/*     */     //   601: aload #4
/*     */     //   603: invokevirtual popOrNull : ()Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;
/*     */     //   606: astore #6
/*     */     //   608: aload #6
/*     */     //   610: ifnonnull -> 14
/*     */     //   613: aload #5
/*     */     //   615: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #527	-> 0
/*     */     //   #528	-> 4
/*     */     //   #532	-> 14
/*     */     //   #533	-> 22
/*     */     //   #534	-> 29
/*     */     //   #537	-> 35
/*     */     //   #539	-> 40
/*     */     //   #540	-> 46
/*     */     //   #541	-> 51
/*     */     //   #543	-> 56
/*     */     //   #546	-> 120
/*     */     //   #547	-> 126
/*     */     //   #548	-> 137
/*     */     //   #549	-> 142
/*     */     //   #552	-> 157
/*     */     //   #553	-> 164
/*     */     //   #555	-> 171
/*     */     //   #559	-> 174
/*     */     //   #560	-> 180
/*     */     //   #561	-> 191
/*     */     //   #562	-> 196
/*     */     //   #565	-> 211
/*     */     //   #566	-> 218
/*     */     //   #568	-> 222
/*     */     //   #570	-> 225
/*     */     //   #571	-> 235
/*     */     //   #573	-> 238
/*     */     //   #574	-> 248
/*     */     //   #576	-> 251
/*     */     //   #577	-> 260
/*     */     //   #579	-> 263
/*     */     //   #580	-> 270
/*     */     //   #582	-> 273
/*     */     //   #583	-> 280
/*     */     //   #586	-> 283
/*     */     //   #587	-> 293
/*     */     //   #589	-> 296
/*     */     //   #590	-> 302
/*     */     //   #592	-> 305
/*     */     //   #594	-> 313
/*     */     //   #595	-> 324
/*     */     //   #596	-> 329
/*     */     //   #537	-> 344
/*     */     //   #601	-> 353
/*     */     //   #603	-> 356
/*     */     //   #607	-> 363
/*     */     //   #608	-> 369
/*     */     //   #609	-> 374
/*     */     //   #611	-> 379
/*     */     //   #613	-> 444
/*     */     //   #614	-> 451
/*     */     //   #615	-> 457
/*     */     //   #616	-> 465
/*     */     //   #618	-> 468
/*     */     //   #619	-> 475
/*     */     //   #620	-> 481
/*     */     //   #621	-> 489
/*     */     //   #623	-> 492
/*     */     //   #625	-> 495
/*     */     //   #626	-> 509
/*     */     //   #628	-> 512
/*     */     //   #629	-> 526
/*     */     //   #631	-> 529
/*     */     //   #632	-> 542
/*     */     //   #634	-> 545
/*     */     //   #635	-> 556
/*     */     //   #637	-> 559
/*     */     //   #638	-> 570
/*     */     //   #640	-> 573
/*     */     //   #641	-> 583
/*     */     //   #643	-> 586
/*     */     //   #644	-> 598
/*     */     //   #651	-> 601
/*     */     //   #652	-> 608
/*     */     //   #653	-> 613
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   126	48	12	newOb	Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;
/*     */     //   137	37	13	old	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   180	42	12	newOb	Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   191	31	13	old	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   235	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   248	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   260	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   270	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   280	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   302	3	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   313	31	10	value	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   46	298	11	t	Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   324	20	12	old	Lcom/fasterxml/jackson/axiom/databind/JsonNode;
/*     */     //   29	324	8	currObject	Lcom/fasterxml/jackson/axiom/databind/node/ObjectNode;
/*     */     //   35	318	9	propName	Ljava/lang/String;
/*     */     //   369	232	9	t	Lcom/fasterxml/jackson/axiom/core/JsonToken;
/*     */     //   363	238	8	currArray	Lcom/fasterxml/jackson/axiom/databind/node/ArrayNode;
/*     */     //   0	616	0	this	Lcom/fasterxml/jackson/axiom/databind/deser/std/BaseNodeDeserializer;
/*     */     //   0	616	1	p	Lcom/fasterxml/jackson/axiom/core/JsonParser;
/*     */     //   0	616	2	ctxt	Lcom/fasterxml/jackson/axiom/databind/DeserializationContext;
/*     */     //   0	616	3	nodeFactory	Lcom/fasterxml/jackson/axiom/databind/node/JsonNodeFactory;
/*     */     //   0	616	4	stack	Lcom/fasterxml/jackson/axiom/databind/deser/std/BaseNodeDeserializer$ContainerStack;
/*     */     //   0	616	5	root	Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;
/*     */     //   4	612	6	curr	Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode;
/*     */     //   14	602	7	intCoercionFeats	I
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	616	0	this	Lcom/fasterxml/jackson/axiom/databind/deser/std/BaseNodeDeserializer<TT;>;
/*     */     //   0	616	5	root	Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode<*>;
/*     */     //   4	612	6	curr	Lcom/fasterxml/jackson/axiom/databind/node/ContainerNode<*>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _deserializeAnyScalar(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 660 */     JsonNodeFactory nodeF = ctxt.getNodeFactory();
/* 661 */     switch (p.currentTokenId()) {
/*     */       case 2:
/* 663 */         return (JsonNode)nodeF.objectNode();
/*     */       case 6:
/* 665 */         return (JsonNode)nodeF.textNode(p.getText());
/*     */       case 7:
/* 667 */         return _fromInt(p, ctxt, nodeF);
/*     */       case 8:
/* 669 */         return _fromFloat(p, ctxt, nodeF);
/*     */       case 9:
/* 671 */         return (JsonNode)nodeF.booleanNode(true);
/*     */       case 10:
/* 673 */         return (JsonNode)nodeF.booleanNode(false);
/*     */       case 11:
/* 675 */         return (JsonNode)nodeF.nullNode();
/*     */       case 12:
/* 677 */         return _fromEmbedded(p, ctxt);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 682 */     return (JsonNode)ctxt.handleUnexpectedToken(handledType(), p);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _deserializeRareScalar(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 689 */     switch (p.currentTokenId()) {
/*     */       case 2:
/* 691 */         return (JsonNode)ctxt.getNodeFactory().objectNode();
/*     */       case 8:
/* 693 */         return _fromFloat(p, ctxt, ctxt.getNodeFactory());
/*     */       case 12:
/* 695 */         return _fromEmbedded(p, ctxt);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 700 */     return (JsonNode)ctxt.handleUnexpectedToken(handledType(), p);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _fromInt(JsonParser p, int coercionFeatures, JsonNodeFactory nodeFactory) throws IOException {
/* 706 */     if (coercionFeatures != 0) {
/* 707 */       if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(coercionFeatures)) {
/* 708 */         return (JsonNode)nodeFactory.numberNode(p.getBigIntegerValue());
/*     */       }
/* 710 */       return (JsonNode)nodeFactory.numberNode(p.getLongValue());
/*     */     } 
/* 712 */     JsonParser.NumberType nt = p.getNumberType();
/* 713 */     if (nt == JsonParser.NumberType.INT) {
/* 714 */       return (JsonNode)nodeFactory.numberNode(p.getIntValue());
/*     */     }
/* 716 */     if (nt == JsonParser.NumberType.LONG) {
/* 717 */       return (JsonNode)nodeFactory.numberNode(p.getLongValue());
/*     */     }
/* 719 */     return (JsonNode)nodeFactory.numberNode(p.getBigIntegerValue());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _fromInt(JsonParser p, DeserializationContext ctxt, JsonNodeFactory nodeFactory) throws IOException {
/*     */     JsonParser.NumberType nt;
/* 726 */     int feats = ctxt.getDeserializationFeatures();
/* 727 */     if ((feats & F_MASK_INT_COERCIONS) != 0) {
/* 728 */       if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(feats)) {
/* 729 */         nt = JsonParser.NumberType.BIG_INTEGER;
/* 730 */       } else if (DeserializationFeature.USE_LONG_FOR_INTS.enabledIn(feats)) {
/* 731 */         nt = JsonParser.NumberType.LONG;
/*     */       } else {
/* 733 */         nt = p.getNumberType();
/*     */       } 
/*     */     } else {
/* 736 */       nt = p.getNumberType();
/*     */     } 
/* 738 */     if (nt == JsonParser.NumberType.INT) {
/* 739 */       return (JsonNode)nodeFactory.numberNode(p.getIntValue());
/*     */     }
/* 741 */     if (nt == JsonParser.NumberType.LONG) {
/* 742 */       return (JsonNode)nodeFactory.numberNode(p.getLongValue());
/*     */     }
/* 744 */     return (JsonNode)nodeFactory.numberNode(p.getBigIntegerValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _fromFloat(JsonParser p, DeserializationContext ctxt, JsonNodeFactory nodeFactory) throws IOException {
/* 751 */     JsonParser.NumberType nt = p.getNumberType();
/* 752 */     if (nt == JsonParser.NumberType.BIG_DECIMAL) {
/* 753 */       return (JsonNode)nodeFactory.numberNode(p.getDecimalValue());
/*     */     }
/* 755 */     if (ctxt.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
/*     */ 
/*     */       
/* 758 */       if (p.isNaN()) {
/* 759 */         return (JsonNode)nodeFactory.numberNode(p.getDoubleValue());
/*     */       }
/* 761 */       return (JsonNode)nodeFactory.numberNode(p.getDecimalValue());
/*     */     } 
/* 763 */     if (nt == JsonParser.NumberType.FLOAT) {
/* 764 */       return (JsonNode)nodeFactory.numberNode(p.getFloatValue());
/*     */     }
/* 766 */     return (JsonNode)nodeFactory.numberNode(p.getDoubleValue());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final JsonNode _fromEmbedded(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 772 */     JsonNodeFactory nodeF = ctxt.getNodeFactory();
/* 773 */     Object ob = p.getEmbeddedObject();
/*     */     
/* 775 */     if (ob == null) {
/* 776 */       return (JsonNode)nodeF.nullNode();
/*     */     }
/* 778 */     Class<?> type = ob.getClass();
/* 779 */     if (type == byte[].class) {
/* 780 */       return (JsonNode)nodeF.binaryNode((byte[])ob);
/*     */     }
/*     */     
/* 783 */     if (ob instanceof RawValue) {
/* 784 */       return (JsonNode)nodeF.rawValueNode((RawValue)ob);
/*     */     }
/* 786 */     if (ob instanceof JsonNode)
/*     */     {
/* 788 */       return (JsonNode)ob;
/*     */     }
/*     */     
/* 791 */     return (JsonNode)nodeF.pojoNode(ob);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final class ContainerStack
/*     */   {
/*     */     private ContainerNode[] _stack;
/*     */ 
/*     */ 
/*     */     
/*     */     private int _top;
/*     */ 
/*     */ 
/*     */     
/*     */     private int _end;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int size() {
/* 814 */       return this._top;
/*     */     }
/*     */     
/*     */     public void push(ContainerNode node) {
/* 818 */       if (this._top < this._end) {
/* 819 */         this._stack[this._top++] = node;
/*     */         return;
/*     */       } 
/* 822 */       if (this._stack == null) {
/* 823 */         this._end = 10;
/* 824 */         this._stack = new ContainerNode[this._end];
/*     */       } else {
/*     */         
/* 827 */         this._end += Math.min(4000, Math.max(20, this._end >> 1));
/* 828 */         this._stack = Arrays.<ContainerNode>copyOf(this._stack, this._end);
/*     */       } 
/* 830 */       this._stack[this._top++] = node;
/*     */     }
/*     */     
/*     */     public ContainerNode popOrNull() {
/* 834 */       if (this._top == 0) {
/* 835 */         return null;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 840 */       return this._stack[--this._top];
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\deser\std\BaseNodeDeserializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */