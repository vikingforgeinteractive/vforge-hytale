package com.hypixel.hytale.server.core.universe.world.meta.state;

import com.hypixel.hytale.component.ComponentAccessor;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.meta.BlockState;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import javax.annotation.Nonnull;

public interface PlacedByBlockState {
  void placedBy(@Nonnull Ref<EntityStore> paramRef, @Nonnull String paramString, @Nonnull BlockState paramBlockState, @Nonnull ComponentAccessor<EntityStore> paramComponentAccessor);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\cor\\universe\world\meta\state\PlacedByBlockState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */