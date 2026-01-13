/*    */ package com.hypixel.hytale.component;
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
/*    */ public interface Resource<ECS_TYPE>
/*    */   extends Cloneable
/*    */ {
/* 16 */   public static final Resource[] EMPTY_ARRAY = new Resource[0];
/*    */   
/*    */   @Nullable
/*    */   Resource<ECS_TYPE> clone();
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\component\Resource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */