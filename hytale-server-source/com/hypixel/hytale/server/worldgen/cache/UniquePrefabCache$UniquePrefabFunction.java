package com.hypixel.hytale.server.worldgen.cache;

import com.hypixel.hytale.server.worldgen.container.UniquePrefabContainer;

@FunctionalInterface
public interface UniquePrefabFunction {
  UniquePrefabContainer.UniquePrefabEntry[] get(int paramInt);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\worldgen\cache\UniquePrefabCache$UniquePrefabFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */