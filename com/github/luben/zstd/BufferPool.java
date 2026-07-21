package com.github.luben.zstd;

import java.nio.ByteBuffer;

public interface BufferPool {
  ByteBuffer get(int paramInt);
  
  void release(ByteBuffer paramByteBuffer);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\BufferPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */