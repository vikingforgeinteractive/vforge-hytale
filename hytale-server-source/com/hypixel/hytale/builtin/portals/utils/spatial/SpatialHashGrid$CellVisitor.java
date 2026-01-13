package com.hypixel.hytale.builtin.portals.utils.spatial;

import java.util.List;

interface CellVisitor<T> {
  boolean visit(List<SpatialHashGrid.Entry<T>> paramList);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\builtin\portal\\utils\spatial\SpatialHashGrid$CellVisitor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */