/*    */ package com.hypixel.hytale.server.npc.instructions;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface BodyMotion
/*    */   extends Motion
/*    */ {
/*    */   @Nullable
/*    */   default BodyMotion getSteeringMotion() {
/* 20 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\npc\instructions\BodyMotion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */