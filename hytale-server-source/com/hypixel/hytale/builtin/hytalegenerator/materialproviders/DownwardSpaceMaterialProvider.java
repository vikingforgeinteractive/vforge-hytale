/*    */ package com.hypixel.hytale.builtin.hytalegenerator.materialproviders;
/*    */ 
/*    */ import javax.annotation.Nonnull;
/*    */ import javax.annotation.Nullable;
/*    */ 
/*    */ public class DownwardSpaceMaterialProvider<V> extends MaterialProvider<V> {
/*    */   @Nonnull
/*    */   private final MaterialProvider<V> materialProvider;
/*    */   private final int space;
/*    */   
/*    */   public DownwardSpaceMaterialProvider(@Nonnull MaterialProvider<V> materialProvider, int space) {
/* 12 */     this.materialProvider = materialProvider;
/* 13 */     this.space = space;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public V getVoxelTypeAt(@Nonnull MaterialProvider.Context context) {
/* 19 */     if (this.space != context.spaceBelowCeiling) return null; 
/* 20 */     return this.materialProvider.getVoxelTypeAt(context);
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\builtin\hytalegenerator\materialproviders\DownwardSpaceMaterialProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */