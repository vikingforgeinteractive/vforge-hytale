/*    */ package com.hypixel.hytale.server.core.modules.entity.damage;
/*    */ 
/*    */ import com.hypixel.hytale.component.system.EntityEventSystem;
/*    */ import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class DamageEventSystem
/*    */   extends EntityEventSystem<EntityStore, Damage>
/*    */ {
/*    */   protected DamageEventSystem() {
/* 15 */     super(Damage.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\modules\entity\damage\DamageEventSystem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */