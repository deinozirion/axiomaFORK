package org.apache.bcel.generic;

public interface Visitor {
  void visitAALOAD(AALOAD paramAALOAD);
  
  void visitAASTORE(AASTORE paramAASTORE);
  
  void visitACONST_NULL(ACONST_NULL paramACONST_NULL);
  
  void visitAllocationInstruction(AllocationInstruction paramAllocationInstruction);
  
  void visitALOAD(ALOAD paramALOAD);
  
  void visitANEWARRAY(ANEWARRAY paramANEWARRAY);
  
  void visitARETURN(ARETURN paramARETURN);
  
  void visitArithmeticInstruction(ArithmeticInstruction paramArithmeticInstruction);
  
  void visitArrayInstruction(ArrayInstruction paramArrayInstruction);
  
  void visitARRAYLENGTH(ARRAYLENGTH paramARRAYLENGTH);
  
  void visitASTORE(ASTORE paramASTORE);
  
  void visitATHROW(ATHROW paramATHROW);
  
  void visitBALOAD(BALOAD paramBALOAD);
  
  void visitBASTORE(BASTORE paramBASTORE);
  
  void visitBIPUSH(BIPUSH paramBIPUSH);
  
  void visitBranchInstruction(BranchInstruction paramBranchInstruction);
  
  void visitBREAKPOINT(BREAKPOINT paramBREAKPOINT);
  
  void visitCALOAD(CALOAD paramCALOAD);
  
  void visitCASTORE(CASTORE paramCASTORE);
  
  void visitCHECKCAST(CHECKCAST paramCHECKCAST);
  
  void visitConstantPushInstruction(ConstantPushInstruction paramConstantPushInstruction);
  
  void visitConversionInstruction(ConversionInstruction paramConversionInstruction);
  
  void visitCPInstruction(CPInstruction paramCPInstruction);
  
  void visitD2F(D2F paramD2F);
  
  void visitD2I(D2I paramD2I);
  
  void visitD2L(D2L paramD2L);
  
  void visitDADD(DADD paramDADD);
  
  void visitDALOAD(DALOAD paramDALOAD);
  
  void visitDASTORE(DASTORE paramDASTORE);
  
  void visitDCMPG(DCMPG paramDCMPG);
  
  void visitDCMPL(DCMPL paramDCMPL);
  
  void visitDCONST(DCONST paramDCONST);
  
  void visitDDIV(DDIV paramDDIV);
  
  void visitDLOAD(DLOAD paramDLOAD);
  
  void visitDMUL(DMUL paramDMUL);
  
  void visitDNEG(DNEG paramDNEG);
  
  void visitDREM(DREM paramDREM);
  
  void visitDRETURN(DRETURN paramDRETURN);
  
  void visitDSTORE(DSTORE paramDSTORE);
  
  void visitDSUB(DSUB paramDSUB);
  
  void visitDUP(DUP paramDUP);
  
  void visitDUP_X1(DUP_X1 paramDUP_X1);
  
  void visitDUP_X2(DUP_X2 paramDUP_X2);
  
  void visitDUP2(DUP2 paramDUP2);
  
  void visitDUP2_X1(DUP2_X1 paramDUP2_X1);
  
  void visitDUP2_X2(DUP2_X2 paramDUP2_X2);
  
  void visitExceptionThrower(ExceptionThrower paramExceptionThrower);
  
  void visitF2D(F2D paramF2D);
  
  void visitF2I(F2I paramF2I);
  
  void visitF2L(F2L paramF2L);
  
  void visitFADD(FADD paramFADD);
  
  void visitFALOAD(FALOAD paramFALOAD);
  
  void visitFASTORE(FASTORE paramFASTORE);
  
  void visitFCMPG(FCMPG paramFCMPG);
  
  void visitFCMPL(FCMPL paramFCMPL);
  
  void visitFCONST(FCONST paramFCONST);
  
  void visitFDIV(FDIV paramFDIV);
  
  void visitFieldInstruction(FieldInstruction paramFieldInstruction);
  
  void visitFieldOrMethod(FieldOrMethod paramFieldOrMethod);
  
  void visitFLOAD(FLOAD paramFLOAD);
  
  void visitFMUL(FMUL paramFMUL);
  
  void visitFNEG(FNEG paramFNEG);
  
  void visitFREM(FREM paramFREM);
  
  void visitFRETURN(FRETURN paramFRETURN);
  
  void visitFSTORE(FSTORE paramFSTORE);
  
  void visitFSUB(FSUB paramFSUB);
  
  void visitGETFIELD(GETFIELD paramGETFIELD);
  
  void visitGETSTATIC(GETSTATIC paramGETSTATIC);
  
  void visitGOTO(GOTO paramGOTO);
  
  void visitGOTO_W(GOTO_W paramGOTO_W);
  
  void visitGotoInstruction(GotoInstruction paramGotoInstruction);
  
  void visitI2B(I2B paramI2B);
  
  void visitI2C(I2C paramI2C);
  
  void visitI2D(I2D paramI2D);
  
  void visitI2F(I2F paramI2F);
  
  void visitI2L(I2L paramI2L);
  
  void visitI2S(I2S paramI2S);
  
  void visitIADD(IADD paramIADD);
  
  void visitIALOAD(IALOAD paramIALOAD);
  
  void visitIAND(IAND paramIAND);
  
  void visitIASTORE(IASTORE paramIASTORE);
  
  void visitICONST(ICONST paramICONST);
  
  void visitIDIV(IDIV paramIDIV);
  
  void visitIF_ACMPEQ(IF_ACMPEQ paramIF_ACMPEQ);
  
  void visitIF_ACMPNE(IF_ACMPNE paramIF_ACMPNE);
  
  void visitIF_ICMPEQ(IF_ICMPEQ paramIF_ICMPEQ);
  
  void visitIF_ICMPGE(IF_ICMPGE paramIF_ICMPGE);
  
  void visitIF_ICMPGT(IF_ICMPGT paramIF_ICMPGT);
  
  void visitIF_ICMPLE(IF_ICMPLE paramIF_ICMPLE);
  
  void visitIF_ICMPLT(IF_ICMPLT paramIF_ICMPLT);
  
  void visitIF_ICMPNE(IF_ICMPNE paramIF_ICMPNE);
  
  void visitIFEQ(IFEQ paramIFEQ);
  
  void visitIFGE(IFGE paramIFGE);
  
  void visitIFGT(IFGT paramIFGT);
  
  void visitIfInstruction(IfInstruction paramIfInstruction);
  
  void visitIFLE(IFLE paramIFLE);
  
  void visitIFLT(IFLT paramIFLT);
  
  void visitIFNE(IFNE paramIFNE);
  
  void visitIFNONNULL(IFNONNULL paramIFNONNULL);
  
  void visitIFNULL(IFNULL paramIFNULL);
  
  void visitIINC(IINC paramIINC);
  
  void visitILOAD(ILOAD paramILOAD);
  
  void visitIMPDEP1(IMPDEP1 paramIMPDEP1);
  
  void visitIMPDEP2(IMPDEP2 paramIMPDEP2);
  
  void visitIMUL(IMUL paramIMUL);
  
  void visitINEG(INEG paramINEG);
  
  void visitINSTANCEOF(INSTANCEOF paramINSTANCEOF);
  
  void visitINVOKEDYNAMIC(INVOKEDYNAMIC paramINVOKEDYNAMIC);
  
  void visitInvokeInstruction(InvokeInstruction paramInvokeInstruction);
  
  void visitINVOKEINTERFACE(INVOKEINTERFACE paramINVOKEINTERFACE);
  
  void visitINVOKESPECIAL(INVOKESPECIAL paramINVOKESPECIAL);
  
  void visitINVOKESTATIC(INVOKESTATIC paramINVOKESTATIC);
  
  void visitINVOKEVIRTUAL(INVOKEVIRTUAL paramINVOKEVIRTUAL);
  
  void visitIOR(IOR paramIOR);
  
  void visitIREM(IREM paramIREM);
  
  void visitIRETURN(IRETURN paramIRETURN);
  
  void visitISHL(ISHL paramISHL);
  
  void visitISHR(ISHR paramISHR);
  
  void visitISTORE(ISTORE paramISTORE);
  
  void visitISUB(ISUB paramISUB);
  
  void visitIUSHR(IUSHR paramIUSHR);
  
  void visitIXOR(IXOR paramIXOR);
  
  void visitJSR(JSR paramJSR);
  
  void visitJSR_W(JSR_W paramJSR_W);
  
  void visitJsrInstruction(JsrInstruction paramJsrInstruction);
  
  void visitL2D(L2D paramL2D);
  
  void visitL2F(L2F paramL2F);
  
  void visitL2I(L2I paramL2I);
  
  void visitLADD(LADD paramLADD);
  
  void visitLALOAD(LALOAD paramLALOAD);
  
  void visitLAND(LAND paramLAND);
  
  void visitLASTORE(LASTORE paramLASTORE);
  
  void visitLCMP(LCMP paramLCMP);
  
  void visitLCONST(LCONST paramLCONST);
  
  void visitLDC(LDC paramLDC);
  
  void visitLDC2_W(LDC2_W paramLDC2_W);
  
  void visitLDIV(LDIV paramLDIV);
  
  void visitLLOAD(LLOAD paramLLOAD);
  
  void visitLMUL(LMUL paramLMUL);
  
  void visitLNEG(LNEG paramLNEG);
  
  void visitLoadClass(LoadClass paramLoadClass);
  
  void visitLoadInstruction(LoadInstruction paramLoadInstruction);
  
  void visitLocalVariableInstruction(LocalVariableInstruction paramLocalVariableInstruction);
  
  void visitLOOKUPSWITCH(LOOKUPSWITCH paramLOOKUPSWITCH);
  
  void visitLOR(LOR paramLOR);
  
  void visitLREM(LREM paramLREM);
  
  void visitLRETURN(LRETURN paramLRETURN);
  
  void visitLSHL(LSHL paramLSHL);
  
  void visitLSHR(LSHR paramLSHR);
  
  void visitLSTORE(LSTORE paramLSTORE);
  
  void visitLSUB(LSUB paramLSUB);
  
  void visitLUSHR(LUSHR paramLUSHR);
  
  void visitLXOR(LXOR paramLXOR);
  
  void visitMONITORENTER(MONITORENTER paramMONITORENTER);
  
  void visitMONITOREXIT(MONITOREXIT paramMONITOREXIT);
  
  void visitMULTIANEWARRAY(MULTIANEWARRAY paramMULTIANEWARRAY);
  
  void visitNEW(NEW paramNEW);
  
  void visitNEWARRAY(NEWARRAY paramNEWARRAY);
  
  void visitNOP(NOP paramNOP);
  
  void visitPOP(POP paramPOP);
  
  void visitPOP2(POP2 paramPOP2);
  
  void visitPopInstruction(PopInstruction paramPopInstruction);
  
  void visitPushInstruction(PushInstruction paramPushInstruction);
  
  void visitPUTFIELD(PUTFIELD paramPUTFIELD);
  
  void visitPUTSTATIC(PUTSTATIC paramPUTSTATIC);
  
  void visitRET(RET paramRET);
  
  void visitRETURN(RETURN paramRETURN);
  
  void visitReturnInstruction(ReturnInstruction paramReturnInstruction);
  
  void visitSALOAD(SALOAD paramSALOAD);
  
  void visitSASTORE(SASTORE paramSASTORE);
  
  void visitSelect(Select paramSelect);
  
  void visitSIPUSH(SIPUSH paramSIPUSH);
  
  void visitStackConsumer(StackConsumer paramStackConsumer);
  
  void visitStackInstruction(StackInstruction paramStackInstruction);
  
  void visitStackProducer(StackProducer paramStackProducer);
  
  void visitStoreInstruction(StoreInstruction paramStoreInstruction);
  
  void visitSWAP(SWAP paramSWAP);
  
  void visitTABLESWITCH(TABLESWITCH paramTABLESWITCH);
  
  void visitTypedInstruction(TypedInstruction paramTypedInstruction);
  
  void visitUnconditionalBranch(UnconditionalBranch paramUnconditionalBranch);
  
  void visitVariableLengthInstruction(VariableLengthInstruction paramVariableLengthInstruction);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\Visitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */