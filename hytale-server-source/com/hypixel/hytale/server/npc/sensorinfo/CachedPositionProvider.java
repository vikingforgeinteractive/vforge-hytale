/*    */ package com.hypixel.hytale.server.npc.sensorinfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CachedPositionProvider
/*    */   extends PositionProvider
/*    */ {
/*    */   private boolean fromCache;
/*    */   
/*    */   public void setIsFromCache(boolean status) {
/* 16 */     this.fromCache = status;
/*    */   }
/*    */   
/*    */   public boolean isFromCache() {
/* 20 */     return this.fromCache;
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\npc\sensorinfo\CachedPositionProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */