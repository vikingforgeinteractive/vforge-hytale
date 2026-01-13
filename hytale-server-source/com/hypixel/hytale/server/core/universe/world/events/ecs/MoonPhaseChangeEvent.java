/*    */ package com.hypixel.hytale.server.core.universe.world.events.ecs;
/*    */ 
/*    */ import com.hypixel.hytale.component.system.EcsEvent;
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
/*    */ public class MoonPhaseChangeEvent
/*    */   extends EcsEvent
/*    */ {
/*    */   private final int newMoonPhase;
/*    */   
/*    */   public MoonPhaseChangeEvent(int newMoonPhase) {
/* 21 */     this.newMoonPhase = newMoonPhase;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getNewMoonPhase() {
/* 28 */     return this.newMoonPhase;
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\cor\\universe\world\events\ecs\MoonPhaseChangeEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */