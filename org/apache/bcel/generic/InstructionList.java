/*      */ package org.apache.bcel.generic;
/*      */ 
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.DataOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.NoSuchElementException;
/*      */ import org.apache.bcel.Const;
/*      */ import org.apache.bcel.classfile.Constant;
/*      */ import org.apache.bcel.util.ByteSequence;
/*      */ import org.apache.commons.lang3.ArrayUtils;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InstructionList
/*      */   implements Iterable<InstructionHandle>
/*      */ {
/*      */   private InstructionHandle start;
/*      */   private InstructionHandle end;
/*      */   private int length;
/*      */   private int[] bytePositions;
/*      */   private List<InstructionListObserver> observers;
/*      */   
/*      */   public static InstructionHandle findHandle(InstructionHandle[] ihs, int[] pos, int count, int target) {
/*   60 */     int l = 0;
/*   61 */     int r = count - 1;
/*      */ 
/*      */ 
/*      */     
/*      */     while (true) {
/*   66 */       int i = l + r >>> 1;
/*   67 */       int j = pos[i];
/*   68 */       if (j == target) {
/*   69 */         return ihs[i];
/*      */       }
/*   71 */       if (target < j) {
/*   72 */         r = i - 1;
/*      */       } else {
/*   74 */         l = i + 1;
/*      */       } 
/*   76 */       if (l > r) {
/*   77 */         return null;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList(BranchInstruction i) {
/*  100 */     append(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList(byte[] code) {
/*      */     int[] pos;
/*      */     InstructionHandle[] ihs;
/*  109 */     int count = 0;
/*      */ 
/*      */     
/*  112 */     try (ByteSequence bytes = new ByteSequence(code)) {
/*  113 */       ihs = new InstructionHandle[code.length];
/*  114 */       pos = new int[code.length];
/*      */ 
/*      */ 
/*      */       
/*  118 */       while (bytes.available() > 0) {
/*      */         InstructionHandle ih;
/*  120 */         int off = bytes.getIndex();
/*  121 */         pos[count] = off;
/*      */ 
/*      */ 
/*      */         
/*  125 */         Instruction instruction = Instruction.readInstruction(bytes);
/*      */         
/*  127 */         if (instruction instanceof BranchInstruction) {
/*  128 */           ih = append((BranchInstruction)instruction);
/*      */         } else {
/*  130 */           ih = append(instruction);
/*      */         } 
/*  132 */         ih.setPosition(off);
/*  133 */         ihs[count] = ih;
/*  134 */         count++;
/*      */       } 
/*  136 */     } catch (IOException e) {
/*  137 */       throw new ClassGenException(e.toString(), e);
/*      */     } 
/*  139 */     this.bytePositions = Arrays.copyOf(pos, count);
/*      */ 
/*      */ 
/*      */     
/*  143 */     for (int i = 0; i < count; i++) {
/*  144 */       if (ihs[i] instanceof BranchHandle) {
/*  145 */         BranchInstruction bi = (BranchInstruction)ihs[i].getInstruction();
/*  146 */         int target = bi.getPosition() + bi.getIndex();
/*      */ 
/*      */ 
/*      */         
/*  150 */         InstructionHandle ih = findHandle(ihs, pos, count, target);
/*  151 */         if (ih == null) {
/*  152 */           throw new ClassGenException("Couldn't find target for branch: " + bi);
/*      */         }
/*  154 */         bi.setTarget(ih);
/*      */         
/*  156 */         if (bi instanceof Select) {
/*  157 */           Select s = (Select)bi;
/*  158 */           int[] indices = s.getIndices();
/*  159 */           for (int j = 0; j < indices.length; j++) {
/*  160 */             target = bi.getPosition() + indices[j];
/*  161 */             ih = findHandle(ihs, pos, count, target);
/*  162 */             if (ih == null) {
/*  163 */               throw new ClassGenException("Couldn't find target for switch: " + bi);
/*      */             }
/*  165 */             s.setTarget(j, ih);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList(CompoundInstruction c) {
/*  178 */     append(c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList(Instruction i) {
/*  187 */     append(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addObserver(InstructionListObserver o) {
/*  194 */     if (this.observers == null) {
/*  195 */       this.observers = new ArrayList<>();
/*      */     }
/*  197 */     this.observers.add(o);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BranchHandle append(BranchInstruction i) {
/*  207 */     BranchHandle ih = BranchHandle.getBranchHandle(i);
/*  208 */     append(ih);
/*  209 */     return ih;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(CompoundInstruction c) {
/*  219 */     return append(c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(Instruction i) {
/*  229 */     InstructionHandle ih = InstructionHandle.getInstructionHandle(i);
/*  230 */     append(ih);
/*  231 */     return ih;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(Instruction i, CompoundInstruction c) {
/*  242 */     return append(i, c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(Instruction i, Instruction j) {
/*  253 */     return append(i, new InstructionList(j));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(Instruction i, InstructionList il) {
/*      */     InstructionHandle ih;
/*  265 */     if ((ih = findInstruction2(i)) == null) {
/*  266 */       throw new ClassGenException("Instruction " + i + " is not contained in this list.");
/*      */     }
/*  268 */     return append(ih, il);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void append(InstructionHandle ih) {
/*  277 */     if (isEmpty()) {
/*  278 */       this.start = this.end = ih;
/*  279 */       ih.setNext(ih.setPrev(null));
/*      */     } else {
/*  281 */       this.end.setNext(ih);
/*  282 */       ih.setPrev(this.end);
/*  283 */       ih.setNext(null);
/*  284 */       this.end = ih;
/*      */     } 
/*  286 */     this.length++;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BranchHandle append(InstructionHandle ih, BranchInstruction i) {
/*  297 */     BranchHandle bh = BranchHandle.getBranchHandle(i);
/*  298 */     InstructionList il = new InstructionList();
/*  299 */     il.append(bh);
/*  300 */     append(ih, il);
/*  301 */     return bh;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(InstructionHandle ih, CompoundInstruction c) {
/*  312 */     return append(ih, c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(InstructionHandle ih, Instruction i) {
/*  323 */     return append(ih, new InstructionList(i));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(InstructionHandle ih, InstructionList il) {
/*  335 */     if (il == null) {
/*  336 */       throw new ClassGenException("Appending null InstructionList");
/*      */     }
/*  338 */     if (il.isEmpty()) {
/*  339 */       return ih;
/*      */     }
/*  341 */     InstructionHandle next = ih.getNext();
/*  342 */     InstructionHandle ret = il.start;
/*  343 */     ih.setNext(il.start);
/*  344 */     il.start.setPrev(ih);
/*  345 */     il.end.setNext(next);
/*  346 */     if (next != null) {
/*  347 */       next.setPrev(il.end);
/*      */     } else {
/*  349 */       this.end = il.end;
/*      */     } 
/*  351 */     this.length += il.length;
/*  352 */     il.clear();
/*  353 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle append(InstructionList il) {
/*  363 */     if (il == null) {
/*  364 */       throw new ClassGenException("Appending null InstructionList");
/*      */     }
/*  366 */     if (il.isEmpty()) {
/*  367 */       return null;
/*      */     }
/*  369 */     if (isEmpty()) {
/*  370 */       this.start = il.start;
/*  371 */       this.end = il.end;
/*  372 */       this.length = il.length;
/*  373 */       il.clear();
/*  374 */       return this.start;
/*      */     } 
/*  376 */     return append(this.end, il);
/*      */   }
/*      */   
/*      */   private void clear() {
/*  380 */     this.start = this.end = null;
/*  381 */     this.length = 0;
/*      */   }
/*      */   
/*      */   public boolean contains(Instruction i) {
/*  385 */     return (findInstruction1(i) != null);
/*      */   }
/*      */   
/*      */   public boolean contains(InstructionHandle i) {
/*  389 */     if (i == null) {
/*  390 */       return false;
/*      */     }
/*  392 */     for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/*  393 */       if (ih == i) {
/*  394 */         return true;
/*      */       }
/*      */     } 
/*  397 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionList copy() {
/*  404 */     Map<InstructionHandle, InstructionHandle> map = new HashMap<>();
/*  405 */     InstructionList il = new InstructionList();
/*      */ 
/*      */     
/*      */     InstructionHandle ih;
/*      */     
/*  410 */     for (ih = this.start; ih != null; ih = ih.getNext()) {
/*  411 */       Instruction i = ih.getInstruction();
/*  412 */       Instruction c = i.copy();
/*  413 */       if (c instanceof BranchInstruction) {
/*  414 */         map.put(ih, il.append((BranchInstruction)c));
/*      */       } else {
/*  416 */         map.put(ih, il.append(c));
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  422 */     ih = this.start;
/*  423 */     InstructionHandle ch = il.start;
/*  424 */     while (ih != null) {
/*  425 */       Instruction i = ih.getInstruction();
/*  426 */       Instruction c = ch.getInstruction();
/*  427 */       if (i instanceof BranchInstruction) {
/*  428 */         BranchInstruction bi = (BranchInstruction)i;
/*  429 */         BranchInstruction bc = (BranchInstruction)c;
/*  430 */         InstructionHandle itarget = bi.getTarget();
/*      */         
/*  432 */         bc.setTarget(map.get(itarget));
/*  433 */         if (bi instanceof Select) {
/*  434 */           InstructionHandle[] itargets = ((Select)bi).getTargets();
/*  435 */           InstructionHandle[] ctargets = ((Select)bc).getTargets();
/*  436 */           for (int j = 0; j < itargets.length; j++) {
/*  437 */             ctargets[j] = map.get(itargets[j]);
/*      */           }
/*      */         } 
/*      */       } 
/*  441 */       ih = ih.getNext();
/*  442 */       ch = ch.getNext();
/*      */     } 
/*  444 */     return il;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void delete(Instruction i) throws TargetLostException {
/*      */     InstructionHandle ih;
/*  454 */     if ((ih = findInstruction1(i)) == null) {
/*  455 */       throw new ClassGenException("Instruction " + i + " is not contained in this list.");
/*      */     }
/*  457 */     delete(ih);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void delete(Instruction from, Instruction to) throws TargetLostException {
/*      */     InstructionHandle fromIh;
/*  470 */     if ((fromIh = findInstruction1(from)) == null)
/*  471 */       throw new ClassGenException("Instruction " + from + " is not contained in this list."); 
/*      */     InstructionHandle toIh;
/*  473 */     if ((toIh = findInstruction2(to)) == null) {
/*  474 */       throw new ClassGenException("Instruction " + to + " is not contained in this list.");
/*      */     }
/*  476 */     delete(fromIh, toIh);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void delete(InstructionHandle ih) throws TargetLostException {
/*  485 */     remove(ih.getPrev(), ih.getNext());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void delete(InstructionHandle from, InstructionHandle to) throws TargetLostException {
/*  496 */     remove(from.getPrev(), to.getNext());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void dispose() {
/*  505 */     for (InstructionHandle ih = this.end; ih != null; ih = ih.getPrev())
/*      */     {
/*      */ 
/*      */       
/*  509 */       ih.dispose();
/*      */     }
/*  511 */     clear();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle findHandle(int pos) {
/*  522 */     int[] positions = this.bytePositions;
/*  523 */     InstructionHandle ih = this.start;
/*  524 */     for (int i = 0; i < this.length; i++) {
/*  525 */       if (positions[i] == pos) {
/*  526 */         return ih;
/*      */       }
/*  528 */       ih = ih.getNext();
/*      */     } 
/*  530 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private InstructionHandle findInstruction1(Instruction i) {
/*  540 */     for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/*  541 */       if (ih.getInstruction() == i) {
/*  542 */         return ih;
/*      */       }
/*      */     } 
/*  545 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private InstructionHandle findInstruction2(Instruction i) {
/*  555 */     for (InstructionHandle ih = this.end; ih != null; ih = ih.getPrev()) {
/*  556 */       if (ih.getInstruction() == i) {
/*  557 */         return ih;
/*      */       }
/*      */     } 
/*  560 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] getByteCode() {
/*  570 */     setPositions();
/*  571 */     ByteArrayOutputStream b = new ByteArrayOutputStream();
/*  572 */     DataOutputStream out = new DataOutputStream(b);
/*      */     try {
/*  574 */       for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/*  575 */         Instruction i = ih.getInstruction();
/*  576 */         i.dump(out);
/*      */       } 
/*  578 */       out.flush();
/*  579 */     } catch (IOException e) {
/*  580 */       System.err.println(e);
/*  581 */       return ArrayUtils.EMPTY_BYTE_ARRAY;
/*      */     } 
/*  583 */     return b.toByteArray();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle getEnd() {
/*  590 */     return this.end;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle[] getInstructionHandles() {
/*  597 */     InstructionHandle[] ihs = new InstructionHandle[this.length];
/*  598 */     InstructionHandle ih = this.start;
/*  599 */     for (int i = 0; i < this.length; i++) {
/*  600 */       ihs[i] = ih;
/*  601 */       ih = ih.getNext();
/*      */     } 
/*  603 */     return ihs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] getInstructionPositions() {
/*  613 */     return this.bytePositions;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Instruction[] getInstructions() {
/*  620 */     List<Instruction> instructions = new ArrayList<>();
/*  621 */     try (ByteSequence bytes = new ByteSequence(getByteCode())) {
/*  622 */       while (bytes.available() > 0) {
/*  623 */         instructions.add(Instruction.readInstruction(bytes));
/*      */       }
/*  625 */     } catch (IOException e) {
/*  626 */       throw new ClassGenException(e.toString(), e);
/*      */     } 
/*  628 */     return instructions.<Instruction>toArray(Instruction.EMPTY_ARRAY);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLength() {
/*  635 */     return this.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle getStart() {
/*  642 */     return this.start;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BranchHandle insert(BranchInstruction i) {
/*  652 */     BranchHandle ih = BranchHandle.getBranchHandle(i);
/*  653 */     insert(ih);
/*  654 */     return ih;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(CompoundInstruction c) {
/*  664 */     return insert(c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(Instruction i) {
/*  674 */     InstructionHandle ih = InstructionHandle.getInstructionHandle(i);
/*  675 */     insert(ih);
/*  676 */     return ih;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(Instruction i, CompoundInstruction c) {
/*  687 */     return insert(i, c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(Instruction i, Instruction j) {
/*  698 */     return insert(i, new InstructionList(j));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(Instruction i, InstructionList il) {
/*      */     InstructionHandle ih;
/*  710 */     if ((ih = findInstruction1(i)) == null) {
/*  711 */       throw new ClassGenException("Instruction " + i + " is not contained in this list.");
/*      */     }
/*  713 */     return insert(ih, il);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void insert(InstructionHandle ih) {
/*  722 */     if (isEmpty()) {
/*  723 */       this.start = this.end = ih;
/*  724 */       ih.setNext(ih.setPrev(null));
/*      */     } else {
/*  726 */       this.start.setPrev(ih);
/*  727 */       ih.setNext(this.start);
/*  728 */       ih.setPrev(null);
/*  729 */       this.start = ih;
/*      */     } 
/*  731 */     this.length++;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BranchHandle insert(InstructionHandle ih, BranchInstruction i) {
/*  742 */     BranchHandle bh = BranchHandle.getBranchHandle(i);
/*  743 */     InstructionList il = new InstructionList();
/*  744 */     il.append(bh);
/*  745 */     insert(ih, il);
/*  746 */     return bh;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(InstructionHandle ih, CompoundInstruction c) {
/*  757 */     return insert(ih, c.getInstructionList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(InstructionHandle ih, Instruction i) {
/*  768 */     return insert(ih, new InstructionList(i));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(InstructionHandle ih, InstructionList il) {
/*  780 */     if (il == null) {
/*  781 */       throw new ClassGenException("Inserting null InstructionList");
/*      */     }
/*  783 */     if (il.isEmpty()) {
/*  784 */       return ih;
/*      */     }
/*  786 */     InstructionHandle prev = ih.getPrev();
/*  787 */     InstructionHandle ret = il.start;
/*  788 */     ih.setPrev(il.end);
/*  789 */     il.end.setNext(ih);
/*  790 */     il.start.setPrev(prev);
/*  791 */     if (prev != null) {
/*  792 */       prev.setNext(il.start);
/*      */     } else {
/*  794 */       this.start = il.start;
/*      */     } 
/*  796 */     this.length += il.length;
/*  797 */     il.clear();
/*  798 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InstructionHandle insert(InstructionList il) {
/*  808 */     if (isEmpty()) {
/*  809 */       append(il);
/*  810 */       return this.start;
/*      */     } 
/*  812 */     return insert(this.start, il);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  819 */     return (this.start == null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Iterator<InstructionHandle> iterator() {
/*  827 */     return new Iterator<InstructionHandle>()
/*      */       {
/*  829 */         private InstructionHandle ih = InstructionList.this.start;
/*      */ 
/*      */         
/*      */         public boolean hasNext() {
/*  833 */           return (this.ih != null);
/*      */         }
/*      */ 
/*      */         
/*      */         public InstructionHandle next() throws NoSuchElementException {
/*  838 */           if (this.ih == null) {
/*  839 */             throw new NoSuchElementException();
/*      */           }
/*  841 */           InstructionHandle i = this.ih;
/*  842 */           this.ih = this.ih.getNext();
/*  843 */           return i;
/*      */         }
/*      */ 
/*      */         
/*      */         public void remove() {
/*  848 */           throw new UnsupportedOperationException();
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void move(InstructionHandle ih, InstructionHandle target) {
/*  860 */     move(ih, ih, target);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void move(InstructionHandle start, InstructionHandle end, InstructionHandle target) {
/*  877 */     if (start == null || end == null) {
/*  878 */       throw new ClassGenException("Invalid null handle: From " + start + " to " + end);
/*      */     }
/*  880 */     if (target == start || target == end) {
/*  881 */       throw new ClassGenException("Invalid range: From " + start + " to " + end + " contains target " + target);
/*      */     }
/*  883 */     for (InstructionHandle ih = start; ih != end.getNext(); ih = ih.getNext()) {
/*  884 */       if (ih == null) {
/*  885 */         throw new ClassGenException("Invalid range: From " + start + " to " + end);
/*      */       }
/*  887 */       if (ih == target) {
/*  888 */         throw new ClassGenException("Invalid range: From " + start + " to " + end + " contains target " + target);
/*      */       }
/*      */     } 
/*      */     
/*  892 */     InstructionHandle prev = start.getPrev();
/*  893 */     InstructionHandle next = end.getNext();
/*  894 */     if (prev != null) {
/*  895 */       prev.setNext(next);
/*      */     } else {
/*  897 */       this.start = next;
/*      */     } 
/*  899 */     if (next != null) {
/*  900 */       next.setPrev(prev);
/*      */     } else {
/*  902 */       this.end = prev;
/*      */     } 
/*  904 */     start.setPrev(end.setNext(null));
/*      */     
/*  906 */     if (target == null) {
/*  907 */       if (this.start != null) {
/*  908 */         this.start.setPrev(end);
/*      */       }
/*  910 */       end.setNext(this.start);
/*  911 */       this.start = start;
/*      */     } else {
/*  913 */       next = target.getNext();
/*  914 */       target.setNext(start);
/*  915 */       start.setPrev(target);
/*  916 */       end.setNext(next);
/*  917 */       if (next != null) {
/*  918 */         next.setPrev(end);
/*      */       } else {
/*  920 */         this.end = end;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void redirectBranches(InstructionHandle oldTarget, InstructionHandle newTarget) {
/*  932 */     for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/*  933 */       Instruction i = ih.getInstruction();
/*  934 */       if (i instanceof BranchInstruction) {
/*  935 */         BranchInstruction b = (BranchInstruction)i;
/*  936 */         InstructionHandle target = b.getTarget();
/*  937 */         if (target == oldTarget) {
/*  938 */           b.setTarget(newTarget);
/*      */         }
/*  940 */         if (b instanceof Select) {
/*  941 */           InstructionHandle[] targets = ((Select)b).getTargets();
/*  942 */           for (int j = 0; j < targets.length; j++) {
/*  943 */             if (targets[j] == oldTarget) {
/*  944 */               ((Select)b).setTarget(j, newTarget);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void redirectExceptionHandlers(CodeExceptionGen[] exceptions, InstructionHandle oldTarget, InstructionHandle newTarget) {
/*  961 */     for (CodeExceptionGen exception : exceptions) {
/*  962 */       if (exception.getStartPC() == oldTarget) {
/*  963 */         exception.setStartPC(newTarget);
/*      */       }
/*  965 */       if (exception.getEndPC() == oldTarget) {
/*  966 */         exception.setEndPC(newTarget);
/*      */       }
/*  968 */       if (exception.getHandlerPC() == oldTarget) {
/*  969 */         exception.setHandlerPC(newTarget);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void redirectLocalVariables(LocalVariableGen[] lg, InstructionHandle oldTarget, InstructionHandle newTarget) {
/*  983 */     for (LocalVariableGen element : lg) {
/*  984 */       InstructionHandle start = element.getStart();
/*  985 */       InstructionHandle end = element.getEnd();
/*  986 */       if (start == oldTarget) {
/*  987 */         element.setStart(newTarget);
/*      */       }
/*  989 */       if (end == oldTarget) {
/*  990 */         element.setEnd(newTarget);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void remove(InstructionHandle prev, InstructionHandle next) throws TargetLostException {
/*      */     InstructionHandle first, last;
/* 1005 */     if (prev == null && next == null) {
/* 1006 */       first = this.start;
/* 1007 */       last = this.end;
/* 1008 */       this.start = this.end = null;
/*      */     } else {
/* 1010 */       if (prev == null) {
/* 1011 */         first = this.start;
/* 1012 */         this.start = next;
/*      */       } else {
/* 1014 */         first = prev.getNext();
/* 1015 */         prev.setNext(next);
/*      */       } 
/* 1017 */       if (next == null) {
/* 1018 */         last = this.end;
/* 1019 */         this.end = prev;
/*      */       } else {
/* 1021 */         last = next.getPrev();
/* 1022 */         next.setPrev(prev);
/*      */       } 
/*      */     } 
/* 1025 */     first.setPrev(null);
/* 1026 */     last.setNext(null);
/* 1027 */     List<InstructionHandle> targetVec = new ArrayList<>();
/* 1028 */     for (InstructionHandle ih = first; ih != null; ih = ih.getNext()) {
/* 1029 */       ih.getInstruction().dispose();
/*      */     }
/* 1031 */     StringBuilder buf = new StringBuilder("{ ");
/* 1032 */     for (InstructionHandle instructionHandle1 = first; instructionHandle1 != null; instructionHandle1 = next) {
/* 1033 */       next = instructionHandle1.getNext();
/* 1034 */       this.length--;
/* 1035 */       if (instructionHandle1.hasTargeters()) {
/* 1036 */         targetVec.add(instructionHandle1);
/* 1037 */         buf.append(instructionHandle1.toString(true)).append(" ");
/* 1038 */         instructionHandle1.setNext(instructionHandle1.setPrev(null));
/*      */       } else {
/* 1040 */         instructionHandle1.dispose();
/*      */       } 
/*      */     } 
/* 1043 */     buf.append("}");
/* 1044 */     if (!targetVec.isEmpty()) {
/* 1045 */       throw new TargetLostException((InstructionHandle[])targetVec.toArray(InstructionHandle.EMPTY_ARRAY), buf.toString());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeObserver(InstructionListObserver o) {
/* 1053 */     if (this.observers != null) {
/* 1054 */       this.observers.remove(o);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void replaceConstantPool(ConstantPoolGen oldCp, ConstantPoolGen newCp) {
/* 1062 */     for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/* 1063 */       Instruction i = ih.getInstruction();
/* 1064 */       if (i instanceof CPInstruction) {
/* 1065 */         CPInstruction ci = (CPInstruction)i;
/* 1066 */         Constant c = oldCp.getConstant(ci.getIndex());
/* 1067 */         ci.setIndex(newCp.addConstant(c, oldCp));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setPositions() {
/* 1073 */     setPositions(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPositions(boolean check) {
/* 1082 */     int maxAdditionalBytes = 0;
/* 1083 */     int additionalBytes = 0;
/* 1084 */     int index = 0;
/* 1085 */     int count = 0;
/* 1086 */     int[] pos = new int[this.length];
/*      */ 
/*      */ 
/*      */     
/* 1090 */     if (check) {
/* 1091 */       for (InstructionHandle instructionHandle = this.start; instructionHandle != null; instructionHandle = instructionHandle.getNext()) {
/* 1092 */         Instruction i = instructionHandle.getInstruction();
/* 1093 */         if (i instanceof BranchInstruction) {
/* 1094 */           Instruction inst = ((BranchInstruction)i).getTarget().getInstruction();
/* 1095 */           if (!contains(inst)) {
/* 1096 */             throw new ClassGenException("Branch target of " + Const.getOpcodeName(i.getOpcode()) + ":" + inst + " not in instruction list");
/*      */           }
/* 1098 */           if (i instanceof Select) {
/* 1099 */             InstructionHandle[] targets = ((Select)i).getTargets();
/* 1100 */             for (InstructionHandle target : targets) {
/* 1101 */               inst = target.getInstruction();
/* 1102 */               if (!contains(inst)) {
/* 1103 */                 throw new ClassGenException("Branch target of " + Const.getOpcodeName(i.getOpcode()) + ":" + inst + " not in instruction list");
/*      */               }
/*      */             } 
/*      */           } 
/* 1107 */           if (!(instructionHandle instanceof BranchHandle)) {
/* 1108 */             throw new ClassGenException("Branch instruction " + 
/* 1109 */                 Const.getOpcodeName(i.getOpcode()) + ":" + inst + " not contained in BranchHandle.");
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*      */     InstructionHandle ih;
/*      */     
/* 1117 */     for (ih = this.start; ih != null; ih = ih.getNext()) {
/* 1118 */       Instruction i = ih.getInstruction();
/* 1119 */       ih.setPosition(index);
/* 1120 */       pos[count++] = index;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1125 */       switch (i.getOpcode()) {
/*      */         case 167:
/*      */         case 168:
/* 1128 */           maxAdditionalBytes += 2;
/*      */           break;
/*      */         case 170:
/*      */         case 171:
/* 1132 */           maxAdditionalBytes += 3;
/*      */           break;
/*      */       } 
/* 1135 */       index += i.getLength();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1141 */     for (ih = this.start; ih != null; ih = ih.getNext()) {
/* 1142 */       additionalBytes += ih.updatePosition(additionalBytes, maxAdditionalBytes);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1147 */     index = count = 0;
/* 1148 */     for (ih = this.start; ih != null; ih = ih.getNext()) {
/* 1149 */       Instruction i = ih.getInstruction();
/* 1150 */       ih.setPosition(index);
/* 1151 */       pos[count++] = index;
/* 1152 */       index += i.getLength();
/*      */     } 
/* 1154 */     this.bytePositions = new int[count];
/* 1155 */     System.arraycopy(pos, 0, this.bytePositions, 0, count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int size() {
/* 1162 */     return this.length;
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString() {
/* 1167 */     return toString(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString(boolean verbose) {
/* 1175 */     StringBuilder buf = new StringBuilder();
/* 1176 */     for (InstructionHandle ih = this.start; ih != null; ih = ih.getNext()) {
/* 1177 */       buf.append(ih.toString(verbose)).append("\n");
/*      */     }
/* 1179 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void update() {
/* 1187 */     if (this.observers != null)
/* 1188 */       for (InstructionListObserver observer : this.observers)
/* 1189 */         observer.notify(this);  
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */