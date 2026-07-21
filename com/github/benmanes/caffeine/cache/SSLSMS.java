package com.github.benmanes.caffeine.cache;

class SSLSMS<K, V> extends SSLS<K, V> {
  long maximum;
  
  long weightedSize;
  
  long windowMaximum;
  
  long windowWeightedSize;
  
  long mainProtectedMaximum;
  
  long mainProtectedWeightedSize;
  
  double stepSize;
  
  long adjustment;
  
  int hitsInSample;
  
  int missesInSample;
  
  double previousSampleHitRate;
  
  final FrequencySketch<K> sketch = new FrequencySketch<>();
  
  final AccessOrderDeque<Node<K, V>> accessOrderWindowDeque;
  
  final AccessOrderDeque<Node<K, V>> accessOrderProbationDeque;
  
  final AccessOrderDeque<Node<K, V>> accessOrderProtectedDeque;
  
  SSLSMS(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    if (paramCaffeine.hasInitialCapacity()) {
      long l = Math.min(paramCaffeine.getMaximum(), paramCaffeine.getInitialCapacity());
      this.sketch.ensureCapacity(l);
    } 
    this.accessOrderWindowDeque = (paramCaffeine.evicts() || paramCaffeine.expiresAfterAccess()) ? new AccessOrderDeque<>() : null;
    this.accessOrderProbationDeque = new AccessOrderDeque<>();
    this.accessOrderProtectedDeque = new AccessOrderDeque<>();
  }
  
  protected final boolean evicts() {
    return true;
  }
  
  protected final long maximum() {
    return this.maximum;
  }
  
  protected final void setMaximum(long paramLong) {
    this.maximum = paramLong;
  }
  
  protected final long weightedSize() {
    return this.weightedSize;
  }
  
  protected final void setWeightedSize(long paramLong) {
    this.weightedSize = paramLong;
  }
  
  protected final long windowMaximum() {
    return this.windowMaximum;
  }
  
  protected final void setWindowMaximum(long paramLong) {
    this.windowMaximum = paramLong;
  }
  
  protected final long windowWeightedSize() {
    return this.windowWeightedSize;
  }
  
  protected final void setWindowWeightedSize(long paramLong) {
    this.windowWeightedSize = paramLong;
  }
  
  protected final long mainProtectedMaximum() {
    return this.mainProtectedMaximum;
  }
  
  protected final void setMainProtectedMaximum(long paramLong) {
    this.mainProtectedMaximum = paramLong;
  }
  
  protected final long mainProtectedWeightedSize() {
    return this.mainProtectedWeightedSize;
  }
  
  protected final void setMainProtectedWeightedSize(long paramLong) {
    this.mainProtectedWeightedSize = paramLong;
  }
  
  protected final double stepSize() {
    return this.stepSize;
  }
  
  protected final void setStepSize(double paramDouble) {
    this.stepSize = paramDouble;
  }
  
  protected final long adjustment() {
    return this.adjustment;
  }
  
  protected final void setAdjustment(long paramLong) {
    this.adjustment = paramLong;
  }
  
  protected final int hitsInSample() {
    return this.hitsInSample;
  }
  
  protected final void setHitsInSample(int paramInt) {
    this.hitsInSample = paramInt;
  }
  
  protected final int missesInSample() {
    return this.missesInSample;
  }
  
  protected final void setMissesInSample(int paramInt) {
    this.missesInSample = paramInt;
  }
  
  protected final double previousSampleHitRate() {
    return this.previousSampleHitRate;
  }
  
  protected final void setPreviousSampleHitRate(double paramDouble) {
    this.previousSampleHitRate = paramDouble;
  }
  
  protected final FrequencySketch<K> frequencySketch() {
    return this.sketch;
  }
  
  protected boolean fastpath() {
    return true;
  }
  
  protected final AccessOrderDeque<Node<K, V>> accessOrderWindowDeque() {
    return this.accessOrderWindowDeque;
  }
  
  protected final AccessOrderDeque<Node<K, V>> accessOrderProbationDeque() {
    return this.accessOrderProbationDeque;
  }
  
  protected final AccessOrderDeque<Node<K, V>> accessOrderProtectedDeque() {
    return this.accessOrderProtectedDeque;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SSLSMS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */