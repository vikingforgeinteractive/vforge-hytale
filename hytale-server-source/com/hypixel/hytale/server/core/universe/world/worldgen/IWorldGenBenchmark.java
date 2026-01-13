package com.hypixel.hytale.server.core.universe.world.worldgen;

import java.util.concurrent.CompletableFuture;

public interface IWorldGenBenchmark {
  void start();
  
  void stop();
  
  CompletableFuture<String> buildReport();
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\cor\\universe\world\worldgen\IWorldGenBenchmark.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */