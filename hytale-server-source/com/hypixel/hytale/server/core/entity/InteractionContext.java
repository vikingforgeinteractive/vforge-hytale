/*     */ package com.hypixel.hytale.server.core.entity;
/*     */ 
/*     */ import com.hypixel.hytale.component.CommandBuffer;
/*     */ import com.hypixel.hytale.component.ComponentAccessor;
/*     */ import com.hypixel.hytale.component.Ref;
/*     */ import com.hypixel.hytale.logger.HytaleLogger;
/*     */ import com.hypixel.hytale.math.vector.Vector4d;
/*     */ import com.hypixel.hytale.protocol.BlockPosition;
/*     */ import com.hypixel.hytale.protocol.ForkedChainId;
/*     */ import com.hypixel.hytale.protocol.GameMode;
/*     */ import com.hypixel.hytale.protocol.InteractionChainData;
/*     */ import com.hypixel.hytale.protocol.InteractionSyncData;
/*     */ import com.hypixel.hytale.protocol.InteractionType;
/*     */ import com.hypixel.hytale.protocol.PrioritySlot;
/*     */ import com.hypixel.hytale.protocol.RootInteractionSettings;
/*     */ import com.hypixel.hytale.protocol.Vector3f;
/*     */ import com.hypixel.hytale.server.core.asset.type.item.config.Item;
/*     */ import com.hypixel.hytale.server.core.entity.entities.Player;
/*     */ import com.hypixel.hytale.server.core.inventory.Inventory;
/*     */ import com.hypixel.hytale.server.core.inventory.ItemContext;
/*     */ import com.hypixel.hytale.server.core.inventory.ItemStack;
/*     */ import com.hypixel.hytale.server.core.inventory.container.ItemContainer;
/*     */ import com.hypixel.hytale.server.core.meta.DynamicMetaStore;
/*     */ import com.hypixel.hytale.server.core.meta.IMetaRegistry;
/*     */ import com.hypixel.hytale.server.core.modules.entity.component.SnapshotBuffer;
/*     */ import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
/*     */ import com.hypixel.hytale.server.core.modules.entity.tracker.NetworkId;
/*     */ import com.hypixel.hytale.server.core.modules.interaction.Interactions;
/*     */ import com.hypixel.hytale.server.core.modules.interaction.interaction.UnarmedInteractions;
/*     */ import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
/*     */ import com.hypixel.hytale.server.core.modules.interaction.interaction.config.RootInteraction;
/*     */ import com.hypixel.hytale.server.core.modules.interaction.interaction.operation.Label;
/*     */ import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
/*     */ import java.util.Arrays;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.logging.Level;
/*     */ import javax.annotation.Nonnull;
/*     */ import javax.annotation.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InteractionContext
/*     */ {
/*     */   @Nonnull
/*  48 */   private static final Function<InteractionContext, Map<String, String>> DEFAULT_VAR_GETTER = InteractionContext::defaultGetVars;
/*     */   
/*  50 */   private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final int heldItemSectionId;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private final ItemContainer heldItemContainer;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final byte heldItemSlot;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private ItemStack heldItem;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private final Item originalItemType;
/*     */ 
/*     */ 
/*     */   
/*  80 */   private Function<InteractionContext, Map<String, String>> interactionVarsGetter = DEFAULT_VAR_GETTER;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private final InteractionManager interactionManager;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private final Ref<EntityStore> owningEntity;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private final Ref<EntityStore> runningForEntity;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private LivingEntity entity;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private InteractionChain chain;
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private InteractionEntry entry;
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Label[] labels;
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private SnapshotProvider snapshotProvider;
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   private final DynamicMetaStore<InteractionContext> metaStore;
/*     */ 
/*     */ 
/*     */   
/*     */   private InteractionContext(@Nullable InteractionManager interactionManager, @Nullable Ref<EntityStore> owningEntity, int heldItemSectionId, @Nullable ItemContainer heldItemContainer, byte heldItemSlot, @Nullable ItemStack heldItem) {
/* 126 */     this(interactionManager, owningEntity, owningEntity, heldItemSectionId, heldItemContainer, heldItemSlot, heldItem);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private InteractionContext(@Nullable InteractionManager interactionManager, @Nullable Ref<EntityStore> owningEntity, @Nullable Ref<EntityStore> runningForEntity, int heldItemSectionId, @Nullable ItemContainer heldItemContainer, byte heldItemSlot, @Nullable ItemStack heldItem) {
/* 136 */     this.interactionManager = interactionManager;
/* 137 */     this.owningEntity = owningEntity;
/* 138 */     this.runningForEntity = runningForEntity;
/* 139 */     this.heldItemSectionId = heldItemSectionId;
/* 140 */     this.heldItemContainer = heldItemContainer;
/* 141 */     this.heldItemSlot = heldItemSlot;
/* 142 */     this.heldItem = heldItem;
/* 143 */     this.originalItemType = (heldItem != null) ? heldItem.getItem() : null;
/* 144 */     this.metaStore = new DynamicMetaStore(this, (IMetaRegistry)Interaction.CONTEXT_META_REGISTRY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public InteractionChain fork(@Nonnull InteractionContext context, @Nonnull RootInteraction rootInteraction, boolean predicted) {
/* 162 */     assert this.chain != null;
/* 163 */     return fork(this.chain.getType(), context, rootInteraction, predicted);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public InteractionChain fork(@Nonnull InteractionType type, @Nonnull InteractionContext context, @Nonnull RootInteraction rootInteraction, boolean predicted) {
/* 216 */     InteractionChainData data = new InteractionChainData(this.chain.getChainData());
/* 217 */     return fork(data, type, context, rootInteraction, predicted);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public InteractionChain fork(@Nonnull InteractionChainData data, @Nonnull InteractionType type, @Nonnull InteractionContext context, @Nonnull RootInteraction rootInteraction, boolean predicted) {
/* 226 */     if (context == this) throw new IllegalArgumentException("Cannot use current context");
/*     */ 
/*     */ 
/*     */     
/* 230 */     Integer slot = (Integer)context.metaStore.getMetaObject(Interaction.TARGET_SLOT);
/*     */ 
/*     */     
/* 233 */     if (slot == null) {
/* 234 */       slot = (Integer)this.metaStore.getMetaObject(Interaction.TARGET_SLOT);
/* 235 */       context.metaStore.putMetaObject(Interaction.TARGET_SLOT, slot);
/*     */     } 
/* 237 */     if (slot != null) data.targetSlot = slot.intValue();
/*     */     
/* 239 */     Ref<EntityStore> targetEntity = (Ref<EntityStore>)context.metaStore.getIfPresentMetaObject(Interaction.TARGET_ENTITY);
/* 240 */     if (targetEntity != null && targetEntity.isValid()) {
/* 241 */       CommandBuffer<EntityStore> commandBuffer = getCommandBuffer();
/* 242 */       assert commandBuffer != null;
/* 243 */       NetworkId networkComponent = (NetworkId)commandBuffer.getComponent(targetEntity, NetworkId.getComponentType());
/* 244 */       if (networkComponent != null) data.entityId = networkComponent.getId();
/*     */     
/*     */     } 
/* 247 */     Vector4d hitLocation = (Vector4d)context.metaStore.getIfPresentMetaObject(Interaction.HIT_LOCATION);
/* 248 */     if (hitLocation != null) {
/* 249 */       data.hitLocation = new Vector3f((float)hitLocation.x, (float)hitLocation.y, (float)hitLocation.z);
/*     */     }
/*     */     
/* 252 */     String hitDetail = (String)context.metaStore.getIfPresentMetaObject(Interaction.HIT_DETAIL);
/* 253 */     if (hitDetail != null) {
/* 254 */       data.hitDetail = hitDetail;
/*     */     }
/*     */     
/* 257 */     BlockPosition targetBlock = (BlockPosition)context.metaStore.getIfPresentMetaObject(Interaction.TARGET_BLOCK_RAW);
/* 258 */     if (targetBlock != null) {
/* 259 */       data.blockPosition = targetBlock;
/*     */     }
/*     */     
/* 262 */     int index = this.chain.getChainId();
/* 263 */     ForkedChainId forkedChainId = this.chain.getForkedChainId();
/* 264 */     ForkedChainId newChainId = new ForkedChainId(this.entry.getIndex(), this.entry.nextForkId(), null);
/* 265 */     if (forkedChainId != null) {
/*     */ 
/*     */       
/* 268 */       ForkedChainId root = forkedChainId = new ForkedChainId(forkedChainId);
/* 269 */       while (root.forkedId != null) {
/* 270 */         root = root.forkedId;
/*     */       }
/* 272 */       root.forkedId = newChainId;
/*     */     } else {
/* 274 */       forkedChainId = newChainId;
/*     */     } 
/*     */     
/* 277 */     InteractionChain forkChain = new InteractionChain(forkedChainId, newChainId, type, context, data, rootInteraction, null, true);
/* 278 */     forkChain.setChainId(index);
/* 279 */     forkChain.setBaseType(this.chain.getBaseType());
/* 280 */     forkChain.setPredicted(predicted);
/* 281 */     forkChain.skipChainOnClick = allowSkipChainOnClick();
/* 282 */     forkChain.setTimeShift(this.chain.getTimeShift());
/*     */     
/* 284 */     this.chain.putForkedChain(newChainId, forkChain);
/* 285 */     InteractionChain.TempChain tempData = this.chain.removeTempForkedChain(newChainId, forkChain);
/* 286 */     if (tempData != null) {
/* 287 */       LOGGER.at(Level.FINEST).log("Loading temp chain data for fork %s", newChainId);
/*     */       
/* 289 */       forkChain.copyTempFrom(tempData);
/*     */     } 
/*     */     
/* 292 */     return forkChain;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public InteractionContext duplicate() {
/* 305 */     InteractionContext ctx = new InteractionContext(this.interactionManager, this.owningEntity, this.runningForEntity, this.heldItemSectionId, this.heldItemContainer, this.heldItemSlot, this.heldItem);
/* 306 */     ctx.interactionVarsGetter = this.interactionVarsGetter;
/* 307 */     ctx.metaStore.copyFrom(this.metaStore);
/* 308 */     return ctx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public Ref<EntityStore> getEntity() {
/* 316 */     return this.runningForEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public Ref<EntityStore> getOwningEntity() {
/* 324 */     return this.owningEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(@Nonnull RootInteraction nextInteraction) {
/* 338 */     (this.chain.getContext().getState()).enteredRootInteraction = RootInteraction.getAssetMap().getIndex(nextInteraction.getId());
/* 339 */     this.chain.pushRoot(nextInteraction, this.entry.isUseSimulationState());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InteractionChain getChain() {
/* 347 */     return this.chain;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InteractionEntry getEntry() {
/* 355 */     return this.entry;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOperationCounter() {
/* 365 */     return this.entry.isUseSimulationState() ? this.chain.getSimulatedOperationCounter() : this.chain.getOperationCounter();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOperationCounter(int operationCounter) {
/* 377 */     if (this.entry.isUseSimulationState()) {
/* 378 */       this.chain.setSimulatedOperationCounter(operationCounter);
/*     */     } else {
/* 380 */       this.chain.setOperationCounter(operationCounter);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void jump(@Nonnull Label label) {
/* 391 */     setOperationCounter(label.getIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Item getOriginalItemType() {
/* 399 */     return this.originalItemType;
/*     */   }
/*     */   
/*     */   public int getHeldItemSectionId() {
/* 403 */     return this.heldItemSectionId;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ItemContainer getHeldItemContainer() {
/* 408 */     return this.heldItemContainer;
/*     */   }
/*     */   
/*     */   public byte getHeldItemSlot() {
/* 412 */     return this.heldItemSlot;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ItemStack getHeldItem() {
/* 417 */     return this.heldItem;
/*     */   }
/*     */   
/*     */   public void setHeldItem(@Nullable ItemStack heldItem) {
/* 421 */     this.heldItem = heldItem;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ItemContext createHeldItemContext() {
/* 429 */     if (this.heldItemContainer == null || this.heldItem == null) {
/* 430 */       return null;
/*     */     }
/*     */     
/* 433 */     return new ItemContext(this.heldItemContainer, (short)this.heldItemSlot, this.heldItem);
/*     */   }
/*     */   
/*     */   public Function<InteractionContext, Map<String, String>> getInteractionVarsGetter() {
/* 437 */     return this.interactionVarsGetter;
/*     */   }
/*     */   
/*     */   public Map<String, String> getInteractionVars() {
/* 441 */     return this.interactionVarsGetter.apply(this);
/*     */   }
/*     */   
/*     */   public void setInteractionVarsGetter(Function<InteractionContext, Map<String, String>> interactionVarsGetter) {
/* 445 */     this.interactionVarsGetter = interactionVarsGetter;
/*     */   }
/*     */   
/*     */   public InteractionManager getInteractionManager() {
/* 449 */     return this.interactionManager;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Ref<EntityStore> getTargetEntity() {
/* 454 */     return (Ref<EntityStore>)this.metaStore.getIfPresentMetaObject(Interaction.TARGET_ENTITY);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPosition getTargetBlock() {
/* 459 */     return (BlockPosition)this.metaStore.getIfPresentMetaObject(Interaction.TARGET_BLOCK);
/*     */   }
/*     */   
/*     */   @Nonnull
/*     */   public DynamicMetaStore<InteractionContext> getMetaStore() {
/* 464 */     return this.metaStore;
/*     */   }
/*     */   
/*     */   @Nonnull
/*     */   public InteractionSyncData getState() {
/* 469 */     return this.entry.getState();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public InteractionSyncData getClientState() {
/* 474 */     return this.entry.getClientState();
/*     */   }
/*     */   
/*     */   @Nonnull
/*     */   public InteractionSyncData getServerState() {
/* 479 */     return this.entry.getServerState();
/*     */   }
/*     */   
/*     */   @Nonnull
/*     */   public DynamicMetaStore<Interaction> getInstanceStore() {
/* 484 */     return this.entry.getMetaStore();
/*     */   }
/*     */   
/*     */   public boolean allowSkipChainOnClick() {
/* 488 */     return this.chain.skipChainOnClick;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLabels(Label[] labels) {
/* 497 */     this.labels = labels;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasLabels() {
/* 506 */     return (this.labels != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Label getLabel(int index) {
/* 516 */     return this.labels[index];
/*     */   }
/*     */   
/*     */   public EntitySnapshot getSnapshot(@Nonnull Ref<EntityStore> ref, @Nonnull ComponentAccessor<EntityStore> componentAccessor) {
/* 520 */     NetworkId networkIdComponent = (NetworkId)componentAccessor.getComponent(ref, NetworkId.getComponentType());
/* 521 */     assert networkIdComponent != null;
/* 522 */     int networkId = networkIdComponent.getId();
/*     */     
/* 524 */     if (this.snapshotProvider != null) {
/* 525 */       return this.snapshotProvider.getSnapshot(getCommandBuffer(), this.runningForEntity, networkId);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 530 */     SnapshotBuffer snapshotBufferComponent = (SnapshotBuffer)componentAccessor.getComponent(ref, SnapshotBuffer.getComponentType());
/* 531 */     assert snapshotBufferComponent != null;
/*     */     
/* 533 */     EntitySnapshot snapshot = snapshotBufferComponent.getSnapshot(snapshotBufferComponent.getCurrentTickIndex());
/* 534 */     if (snapshot != null) {
/* 535 */       return snapshot;
/*     */     }
/*     */     
/* 538 */     TransformComponent transformComponent = (TransformComponent)componentAccessor.getComponent(ref, TransformComponent.getComponentType());
/* 539 */     assert transformComponent != null;
/*     */     
/* 541 */     return new EntitySnapshot(transformComponent
/* 542 */         .getPosition(), transformComponent
/* 543 */         .getRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSnapshotProvider(@Nullable SnapshotProvider snapshotProvider) {
/* 548 */     this.snapshotProvider = snapshotProvider;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeShift(float shift) {
/* 555 */     if (this.entry.isUseSimulationState()) {
/*     */       return;
/*     */     }
/*     */     
/* 559 */     this.chain.setTimeShift(shift);
/*     */ 
/*     */ 
/*     */     
/* 563 */     if (this.chain.getForkedChainId() == null) {
/* 564 */       this.interactionManager.setGlobalTimeShift(this.chain.getType(), shift);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public CommandBuffer<EntityStore> getCommandBuffer() {
/* 576 */     return this.interactionManager.commandBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public String getRootInteractionId(@Nonnull InteractionType type) {
/*     */     String interactionIds;
/* 590 */     if (this.runningForEntity != null) {
/* 591 */       Interactions interactions = (Interactions)this.runningForEntity.getStore().getComponent(this.runningForEntity, Interactions.getComponentType());
/* 592 */       if (interactions != null) {
/* 593 */         String interactionId = interactions.getInteractionId(type);
/* 594 */         if (interactionId != null) return interactionId;
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 599 */     Item heldItem = this.originalItemType;
/* 600 */     if (heldItem == null) {
/* 601 */       UnarmedInteractions unarmedInteraction = (UnarmedInteractions)UnarmedInteractions.getAssetMap().getAsset("Empty");
/* 602 */       interactionIds = (unarmedInteraction != null) ? (String)unarmedInteraction.getInteractions().get(type) : null;
/*     */     } else {
/* 604 */       interactionIds = (String)heldItem.getInteractions().get(type);
/*     */     } 
/* 606 */     return interactionIds;
/*     */   }
/*     */   
/*     */   void initEntry(@Nonnull InteractionChain chain, InteractionEntry entry, @Nullable LivingEntity entity) {
/* 610 */     CommandBuffer<EntityStore> commandBuffer = getCommandBuffer();
/* 611 */     assert commandBuffer != null;
/*     */     
/* 613 */     this.chain = chain;
/* 614 */     this.entry = entry;
/* 615 */     this.entity = entity;
/* 616 */     this.labels = null;
/*     */     
/* 618 */     Player playerComponent = null;
/* 619 */     if (entity != null) {
/* 620 */       playerComponent = (Player)commandBuffer.getComponent(entity.getReference(), Player.getComponentType());
/*     */     }
/*     */     
/* 623 */     GameMode gameMode = (playerComponent != null) ? playerComponent.getGameMode() : GameMode.Adventure;
/* 624 */     RootInteractionSettings settings = (RootInteractionSettings)chain.getRootInteraction().getSettings().get(gameMode);
/*     */     
/* 626 */     chain.skipChainOnClick |= (settings != null && settings.allowSkipChainOnClick) ? 1 : 0;
/*     */   }
/*     */   
/*     */   void deinitEntry(InteractionChain chain, InteractionEntry entry, LivingEntity entity) {
/* 630 */     this.chain = null;
/* 631 */     this.entry = null;
/* 632 */     this.entity = null;
/* 633 */     this.labels = null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public String toString() {
/* 639 */     return "InteractionContext{heldItemSectionId=" + this.heldItemSectionId + ", heldItemContainer=" + String.valueOf(this.heldItemContainer) + ", heldItemSlot=" + this.heldItemSlot + ", heldItem=" + String.valueOf(this.heldItem) + ", originalItemType=" + String.valueOf(this.originalItemType) + ", interactionVarsGetter=" + String.valueOf(this.interactionVarsGetter) + ", entity=" + String.valueOf(this.entity) + ", labels=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 647 */       Arrays.toString((Object[])this.labels) + ", snapshotProvider=" + String.valueOf(this.snapshotProvider) + ", metaStore=" + String.valueOf(this.metaStore) + "}";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public static InteractionContext forProxyEntity(InteractionManager manager, @Nonnull LivingEntity entity, Ref<EntityStore> runningForEntity) {
/* 655 */     Inventory entityInventory = entity.getInventory();
/* 656 */     return new InteractionContext(manager, entity
/*     */         
/* 658 */         .getReference(), runningForEntity, -1, entityInventory
/*     */ 
/*     */         
/* 661 */         .getHotbar(), entityInventory
/* 662 */         .getActiveHotbarSlot(), entityInventory
/* 663 */         .getItemInHand());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public static InteractionContext forInteraction(@Nonnull InteractionManager manager, @Nonnull Ref<EntityStore> ref, @Nonnull InteractionType type, @Nonnull ComponentAccessor<EntityStore> componentAccessor) {
/* 678 */     if (type == InteractionType.Equipped) {
/* 679 */       throw new IllegalArgumentException("Equipped interaction type requires a slot set");
/*     */     }
/* 681 */     return forInteraction(manager, ref, type, 0, componentAccessor);
/*     */   } @Nonnull
/*     */   public static InteractionContext forInteraction(@Nonnull InteractionManager manager, @Nonnull Ref<EntityStore> ref, @Nonnull InteractionType type, int equipSlot, @Nonnull ComponentAccessor<EntityStore> componentAccessor) {
/*     */     ItemStack primary, secondary;
/*     */     int selectedInventory;
/* 686 */     LivingEntity entity = (LivingEntity)EntityUtils.getEntity(ref, componentAccessor);
/* 687 */     Inventory entityInventory = entity.getInventory();
/* 688 */     switch (type) {
/*     */       case Equipped:
/* 690 */         return new InteractionContext(manager, ref, -3, entityInventory
/*     */ 
/*     */ 
/*     */             
/* 694 */             .getArmor(), (byte)equipSlot, entityInventory
/*     */             
/* 696 */             .getArmor().getItemStack((short)equipSlot));
/*     */       
/*     */       case HeldOffhand:
/* 699 */         return new InteractionContext(manager, ref, -5, entityInventory
/*     */ 
/*     */ 
/*     */             
/* 703 */             .getUtility(), entityInventory
/* 704 */             .getActiveUtilitySlot(), entityInventory
/* 705 */             .getUtilityItem());
/*     */       
/*     */       case Ability1:
/*     */       case Ability2:
/*     */       case Ability3:
/*     */       case Pick:
/*     */       case Primary:
/*     */       case Secondary:
/* 713 */         if (entityInventory.usingToolsItem()) {
/* 714 */           return new InteractionContext(manager, ref, -8, entityInventory
/*     */ 
/*     */ 
/*     */               
/* 718 */               .getTools(), entityInventory
/* 719 */               .getActiveToolsSlot(), entityInventory
/* 720 */               .getToolsItem());
/*     */         }
/*     */         
/* 723 */         primary = entityInventory.getItemInHand();
/* 724 */         secondary = entityInventory.getUtilityItem();
/*     */         
/* 726 */         selectedInventory = -1;
/*     */         
/* 728 */         if (primary == null && secondary != null) {
/*     */           
/* 730 */           selectedInventory = -5;
/* 731 */         } else if (primary != null && secondary != null) {
/*     */           
/* 733 */           int prioPrimary = primary.getItem().getInteractionConfig().getPriorityFor(type, PrioritySlot.MainHand);
/* 734 */           int prioSecondary = secondary.getItem().getInteractionConfig().getPriorityFor(type, PrioritySlot.OffHand);
/*     */           
/* 736 */           if (prioPrimary == prioSecondary) {
/*     */             
/* 738 */             if (type == InteractionType.Secondary && primary.getItem().getUtility().isCompatible()) {
/* 739 */               selectedInventory = -5;
/*     */             }
/* 741 */           } else if (prioPrimary < prioSecondary) {
/* 742 */             selectedInventory = -5;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 747 */         if (selectedInventory == -5) {
/* 748 */           return new InteractionContext(manager, ref, -5, entityInventory
/*     */ 
/*     */ 
/*     */               
/* 752 */               .getUtility(), entityInventory
/* 753 */               .getActiveUtilitySlot(), entityInventory
/* 754 */               .getUtilityItem());
/*     */         }
/*     */         
/* 757 */         return new InteractionContext(manager, ref, -1, entityInventory
/*     */ 
/*     */ 
/*     */             
/* 761 */             .getHotbar(), entityInventory
/* 762 */             .getActiveHotbarSlot(), entityInventory
/* 763 */             .getItemInHand());
/*     */     } 
/*     */ 
/*     */     
/* 767 */     return new InteractionContext(manager, ref, -1, entityInventory
/*     */ 
/*     */ 
/*     */         
/* 771 */         .getHotbar(), entityInventory
/* 772 */         .getActiveHotbarSlot(), entityInventory
/* 773 */         .getItemInHand());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   public static InteractionContext withoutEntity() {
/* 780 */     return new InteractionContext(null, null, -1, null, (byte)-1, null);
/*     */   } @Deprecated
/*     */   @FunctionalInterface
/*     */   public static interface SnapshotProvider { EntitySnapshot getSnapshot(CommandBuffer<EntityStore> param1CommandBuffer, Ref<EntityStore> param1Ref, int param1Int); } @Nullable
/*     */   private static Map<String, String> defaultGetVars(@Nonnull InteractionContext c) {
/* 785 */     Item item = c.originalItemType;
/* 786 */     if (item != null) {
/* 787 */       return item.getInteractionVars();
/*     */     }
/* 789 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\entity\InteractionContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */