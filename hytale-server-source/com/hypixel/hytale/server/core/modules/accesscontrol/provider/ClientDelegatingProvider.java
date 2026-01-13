/*    */ package com.hypixel.hytale.server.core.modules.accesscontrol.provider;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import javax.annotation.Nonnull;
/*    */ 
/*    */ public class ClientDelegatingProvider
/*    */   implements AccessProvider
/*    */ {
/*    */   @Nonnull
/*    */   public CompletableFuture<Optional<String>> getDisconnectReason(UUID uuid) {
/* 13 */     return CompletableFuture.completedFuture(Optional.empty());
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\modules\accesscontrol\provider\ClientDelegatingProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */