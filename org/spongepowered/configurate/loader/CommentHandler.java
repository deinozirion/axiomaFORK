package org.spongepowered.configurate.loader;

import com.google.errorprone.annotations.Immutable;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.stream.Stream;

@Immutable
public interface CommentHandler {
  String extractHeader(BufferedReader paramBufferedReader) throws IOException;
  
  Stream<String> toComment(Stream<String> paramStream);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\loader\CommentHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */