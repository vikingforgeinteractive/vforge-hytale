package com.hypixel.hytale.server.core.meta;

@FunctionalInterface
public interface MetaEntryConsumer {
  <T> void accept(MetaKey<T> paramMetaKey, T paramT);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\meta\IMetaRegistry$MetaEntryConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */