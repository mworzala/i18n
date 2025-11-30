package net.hollowcube.i18n;

import java.util.Map;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

/** Provides messages for a given locale. */
public interface MessageLoader {

  @NotNull
  Stream<Map.Entry<String, String>> load();
}
