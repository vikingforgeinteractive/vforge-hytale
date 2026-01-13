/*    */ package com.hypixel.hytale.component.system;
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
/*    */ 
/*    */ 
/*    */ public abstract class CancellableEcsEvent
/*    */   extends EcsEvent
/*    */   implements ICancellableEcsEvent
/*    */ {
/*    */   private boolean cancelled = false;
/*    */   
/*    */   public final boolean isCancelled() {
/* 22 */     return this.cancelled;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void setCancelled(boolean cancelled) {
/* 32 */     this.cancelled = cancelled;
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\component\system\CancellableEcsEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */