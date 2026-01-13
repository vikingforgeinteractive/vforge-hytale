package com.hypixel.hytale.server.core.universe.world.chunk.section.palette;

import io.netty.buffer.ByteBuf;

@FunctionalInterface
public interface KeySerializer {
  void serialize(ByteBuf paramByteBuf, int paramInt);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\cor\\universe\world\chunk\section\palette\ISectionPalette$KeySerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */