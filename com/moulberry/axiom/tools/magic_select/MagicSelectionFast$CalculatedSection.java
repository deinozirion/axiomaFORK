package com.moulberry.axiom.tools.magic_select;

import com.moulberry.axiom.collections.PositionSet;
import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
import com.moulberry.axiom.utils.IntWrapper;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.shorts.ShortArrayFIFOQueue;

interface CalculatedSection {
  void check(ChunkedBooleanRegion paramChunkedBooleanRegion, IntWrapper paramIntWrapper, int paramInt1, int paramInt2, int paramInt3, PositionSet paramPositionSet, LongArrayFIFOQueue paramLongArrayFIFOQueue, ShortArrayFIFOQueue paramShortArrayFIFOQueue);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionFast$CalculatedSection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */