package com.hypixel.hytale.server.worldgen.cache;

import com.hypixel.hytale.server.worldgen.cave.Cave;
import com.hypixel.hytale.server.worldgen.cave.CaveType;

@FunctionalInterface
public interface CaveFunction {
  Cave compute(CaveType paramCaveType, int paramInt1, int paramInt2, int paramInt3);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\worldgen\cache\CaveGeneratorCache$CaveFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */