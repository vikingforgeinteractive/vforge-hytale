/*      */ package com.hypixel.hytale.server.core.asset.type.item.config;
/*      */ 
/*      */ import com.hypixel.hytale.assetstore.AssetExtraInfo;
/*      */ import com.hypixel.hytale.assetstore.AssetKeyValidator;
/*      */ import com.hypixel.hytale.assetstore.AssetRegistry;
/*      */ import com.hypixel.hytale.assetstore.AssetStore;
/*      */ import com.hypixel.hytale.assetstore.codec.AssetBuilderCodec;
/*      */ import com.hypixel.hytale.assetstore.codec.AssetCodec;
/*      */ import com.hypixel.hytale.assetstore.codec.ContainedAssetCodec;
/*      */ import com.hypixel.hytale.assetstore.map.DefaultAssetMap;
/*      */ import com.hypixel.hytale.assetstore.map.IndexedLookupTableAssetMap;
/*      */ import com.hypixel.hytale.assetstore.map.JsonAssetWithMap;
/*      */ import com.hypixel.hytale.codec.Codec;
/*      */ import com.hypixel.hytale.codec.KeyedCodec;
/*      */ import com.hypixel.hytale.codec.builder.BuilderCodec;
/*      */ import com.hypixel.hytale.codec.codecs.array.ArrayCodec;
/*      */ import com.hypixel.hytale.codec.codecs.map.EnumMapCodec;
/*      */ import com.hypixel.hytale.codec.codecs.map.MapCodec;
/*      */ import com.hypixel.hytale.codec.schema.metadata.AllowEmptyObject;
/*      */ import com.hypixel.hytale.codec.schema.metadata.Metadata;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIButton;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UICreateButtons;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIDefaultCollapsedState;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIDisplayMode;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIEditor;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIEditorPreview;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIEditorSectionStart;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIPropertyTitle;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UIRebuildCaches;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UISidebarButtons;
/*      */ import com.hypixel.hytale.codec.schema.metadata.ui.UITypeIcon;
/*      */ import com.hypixel.hytale.codec.validation.LateValidator;
/*      */ import com.hypixel.hytale.codec.validation.Validator;
/*      */ import com.hypixel.hytale.codec.validation.ValidatorCache;
/*      */ import com.hypixel.hytale.codec.validation.Validators;
/*      */ import com.hypixel.hytale.common.util.MapUtil;
/*      */ import com.hypixel.hytale.protocol.ColorLight;
/*      */ import com.hypixel.hytale.protocol.InteractionType;
/*      */ import com.hypixel.hytale.protocol.ItemAppearanceCondition;
/*      */ import com.hypixel.hytale.protocol.ItemBase;
/*      */ import com.hypixel.hytale.protocol.ItemResourceType;
/*      */ import com.hypixel.hytale.protocol.ModelTrail;
/*      */ import com.hypixel.hytale.server.core.asset.common.CommonAssetValidator;
/*      */ import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
/*      */ import com.hypixel.hytale.server.core.asset.type.buildertool.config.BuilderToolData;
/*      */ import com.hypixel.hytale.server.core.asset.type.itemanimation.config.ItemPlayerAnimations;
/*      */ import com.hypixel.hytale.server.core.asset.type.itemsound.config.ItemSoundSet;
/*      */ import com.hypixel.hytale.server.core.asset.type.model.config.ModelAsset;
/*      */ import com.hypixel.hytale.server.core.asset.type.model.config.ModelParticle;
/*      */ import com.hypixel.hytale.server.core.asset.type.soundevent.config.SoundEvent;
/*      */ import com.hypixel.hytale.server.core.codec.ProtocolCodecs;
/*      */ import com.hypixel.hytale.server.core.inventory.MaterialQuantity;
/*      */ import com.hypixel.hytale.server.core.io.NetworkSerializable;
/*      */ import com.hypixel.hytale.server.core.modules.entitystats.EntityStatsModule;
/*      */ import com.hypixel.hytale.server.core.modules.entitystats.asset.EntityStatType;
/*      */ import com.hypixel.hytale.server.core.modules.interaction.interaction.UnarmedInteractions;
/*      */ import com.hypixel.hytale.server.core.modules.interaction.interaction.config.InteractionConfiguration;
/*      */ import com.hypixel.hytale.server.core.modules.interaction.interaction.config.RootInteraction;
/*      */ import it.unimi.dsi.fastutil.ints.IntSet;
/*      */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*      */ import java.lang.ref.SoftReference;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.EnumMap;
/*      */ import java.util.HashMap;
/*      */ import java.util.Map;
/*      */ import java.util.function.Supplier;
/*      */ import javax.annotation.Nonnull;
/*      */ import javax.annotation.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Item
/*      */   implements JsonAssetWithMap<String, DefaultAssetMap<String, Item>>, NetworkSerializable<ItemBase>
/*      */ {
/*      */   private static final AssetBuilderCodec.Builder<String, Item> CODEC_BUILDER;
/*      */   
/*      */   static {
/*  470 */     CODEC_BUILDER = (AssetBuilderCodec.Builder<String, Item>)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)((AssetBuilderCodec.Builder)AssetBuilderCodec.builder(Item.class, Item::new, (Codec)Codec.STRING, (item, blockTypeKey) -> item.id = blockTypeKey, item -> item.id, (asset, data) -> asset.data = data, asset -> asset.data).metadata((Metadata)new UIEditorPreview(UIEditorPreview.PreviewType.ITEM))).metadata((Metadata)new UITypeIcon("Item.png"))).metadata((Metadata)new UIRebuildCaches(false, new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS, UIRebuildCaches.ClientCache.BLOCK_TEXTURES, UIRebuildCaches.ClientCache.MODEL_TEXTURES, UIRebuildCaches.ClientCache.MAP_GEOMETRY, UIRebuildCaches.ClientCache.ITEM_ICONS }))).metadata((Metadata)new UISidebarButtons(new UIButton[] { new UIButton("server.assetEditor.buttons.equipItem", "EquipItem") }))).metadata((Metadata)new UICreateButtons(new UIButton[] { new UIButton("server.assetEditor.buttons.createAndEquipItem", "EquipItem") }))).appendInherited(new KeyedCodec("Icon", (Codec)Codec.STRING), (item, s) -> item.icon = s, item -> item.icon, (item, parent) -> item.icon = parent.icon).addValidator((Validator)CommonAssetValidator.ICON_ITEM).metadata((Metadata)new UIEditor((UIEditor.EditorComponent)new UIEditor.Icon("Icons/ItemsGenerated/{assetId}.png", 64, 64))).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.ITEM_ICONS })).add()).appendInherited(new KeyedCodec("Categories", (Codec)(new ArrayCodec((Codec)Codec.STRING, x$0 -> new String[x$0])).metadata((Metadata)new UIEditor((UIEditor.EditorComponent)new UIEditor.Dropdown("ItemCategories")))), (item, s) -> item.categories = s, item -> item.categories, (item, parent) -> item.categories = parent.categories).addValidatorLate(() -> ItemCategory.VALIDATOR_CACHE.getArrayValidator().late()).documentation("A list of categories this item will be shown in on the creative library menu.").add()).appendInherited(new KeyedCodec("IconProperties", (Codec)AssetIconProperties.CODEC), (item, s) -> item.iconProperties = s, item -> item.iconProperties, (item, parent) -> item.iconProperties = parent.iconProperties).metadata((Metadata)UIDisplayMode.HIDDEN).add()).appendInherited(new KeyedCodec("TranslationProperties", (Codec)ItemTranslationProperties.CODEC), (item, s) -> item.translationProperties = s, item -> item.translationProperties, (item, parent) -> item.translationProperties = parent.translationProperties).documentation("The translation properties for this item asset.").add()).appendInherited(new KeyedCodec("ItemLevel", (Codec)Codec.INTEGER), (item, s) -> item.itemLevel = s.intValue(), item -> Integer.valueOf(item.itemLevel), (item, parent) -> item.itemLevel = parent.itemLevel).add()).appendInherited(new KeyedCodec("Reticle", (Codec)new ContainedAssetCodec(ItemReticleConfig.class, (AssetCodec)ItemReticleConfig.CODEC)), (item, s) -> item.reticleId = s, item -> item.reticleId, (item, parent) -> item.reticleId = parent.reticleId).addValidator(ItemReticleConfig.VALIDATOR_CACHE.getValidator()).add()).appendInherited(new KeyedCodec("MaxStack", (Codec)Codec.INTEGER), (item, s) -> item.maxStack = s.intValue(), item -> Integer.valueOf(item.maxStack), (item, parent) -> item.maxStack = parent.maxStack).metadata((Metadata)new UIPropertyTitle("Max Stack Size")).documentation("The maximum amount this item can be stacked in the inventory").addValidator(Validators.greaterThan(Integer.valueOf(0))).add()).append(new KeyedCodec("Quality", (Codec)Codec.STRING), (item, s) -> item.qualityId = s, item -> item.qualityId).addValidator(ItemQuality.VALIDATOR_CACHE.getValidator()).add()).appendInherited(new KeyedCodec("ItemEntity", (Codec)ItemEntityConfig.CODEC), (item, itemEntityConfig) -> item.itemEntityConfig = itemEntityConfig, item -> item.itemEntityConfig, (item, parent) -> item.itemEntityConfig = parent.itemEntityConfig).addValidator(Validators.nonNull()).add()).appendInherited(new KeyedCodec("SoundEventId", (Codec)Codec.STRING), (item, s) -> item.soundEventId = s, item -> item.soundEventId, (item, parent) -> item.soundEventId = parent.soundEventId).addValidator(SoundEvent.VALIDATOR_CACHE.getValidator()).add()).appendInherited(new KeyedCodec("ItemSoundSetId", (Codec)Codec.STRING), (item, s) -> item.itemSoundSetId = s, item -> item.itemSoundSetId, (item, parent) -> item.itemSoundSetId = parent.itemSoundSetId).addValidator(Validators.nonNull()).addValidator(ItemSoundSet.VALIDATOR_CACHE.getValidator()).add()).appendInherited(new KeyedCodec("Set", (Codec)Codec.STRING), (item, s) -> item.set = s, item -> item.set, (item, parent) -> item.set = parent.set).add()).appendInherited(new KeyedCodec("Model", (Codec)Codec.STRING), (item, s) -> item.model = s, item -> item.model, (item, parent) -> item.model = parent.model).addValidator((Validator)CommonAssetValidator.MODEL_ITEM).metadata((Metadata)new UIEditorSectionStart("Rendering")).metadata((Metadata)new UIRebuildCaches(false, new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).metadata((Metadata)new UIPropertyTitle("Item Model")).documentation("The model used for rendering this item. If this is a block, BlockType.Model should be used instead.").add()).appendInherited(new KeyedCodec("Scale", (Codec)Codec.DOUBLE), (item, s) -> item.scale = s.floatValue(), item -> Double.valueOf(item.scale), (item, parent) -> item.scale = parent.scale).metadata((Metadata)new UIPropertyTitle("Item Scale")).add()).appendInherited(new KeyedCodec("Texture", (Codec)Codec.STRING), (item, s) -> item.texture = s, item -> item.texture, (item, parent) -> item.texture = parent.texture).addValidator((Validator)CommonAssetValidator.TEXTURE_ITEM).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).metadata((Metadata)new UIPropertyTitle("Item Texture")).documentation("The texture used for rendering this item. If this is a block, block specific properties should be used instead.").add()).appendInherited(new KeyedCodec("Animation", (Codec)Codec.STRING), (item, s) -> item.animation = s, item -> item.animation, (item, parent) -> item.animation = parent.animation).addValidator((Validator)CommonAssetValidator.ANIMATION_ITEM_BLOCK).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).metadata((Metadata)new UIPropertyTitle("Item Animation")).documentation("The animation used for rendering this item. If this is a block, block specific properties should be used instead.").add()).appendInherited(new KeyedCodec("UsePlayerAnimations", (Codec)Codec.BOOLEAN), (item, s) -> item.usePlayerAnimations = s.booleanValue(), item -> Boolean.valueOf(item.usePlayerAnimations), (item, parent) -> item.usePlayerAnimations = parent.usePlayerAnimations).add()).appendInherited(new KeyedCodec("PlayerAnimationsId", ItemPlayerAnimations.CHILD_CODEC), (item, s) -> item.playerAnimationsId = s, item -> item.playerAnimationsId, (item, parent) -> item.playerAnimationsId = parent.playerAnimationsId).addValidator(Validators.nonNull()).addValidator(ItemPlayerAnimations.VALIDATOR_CACHE.getValidator()).add()).appendInherited(new KeyedCodec("DroppedItemAnimation", (Codec)Codec.STRING), (item, animation) -> item.droppedItemAnimation = animation, item -> item.droppedItemAnimation, (item, parent) -> item.droppedItemAnimation = parent.droppedItemAnimation).addValidator((Validator)CommonAssetValidator.ANIMATION_ITEM_BLOCK).add()).appendInherited(new KeyedCodec("Particles", (Codec)ModelParticle.ARRAY_CODEC), (item, s) -> item.particles = s, item -> item.particles, (item, parent) -> item.particles = parent.particles).metadata((Metadata)new UIPropertyTitle("Item Particles")).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).documentation("The particles played for this item. If this is a block, block specific properties should be used instead.").add()).appendInherited(new KeyedCodec("FirstPersonParticles", (Codec)ModelParticle.ARRAY_CODEC), (item, s) -> item.firstPersonParticles = s, item -> item.firstPersonParticles, (item, parent) -> item.firstPersonParticles = parent.firstPersonParticles).metadata((Metadata)new UIPropertyTitle("Item First Person Particles")).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).documentation("The particles played for this item when in first person. If this is a block, block specific properties should be used instead.").add()).appendInherited(new KeyedCodec("Trails", (Codec)ModelAsset.MODEL_TRAIL_ARRAY_CODEC), (item, s) -> item.trails = s, item -> item.trails, (item, parent) -> item.trails = parent.trails).metadata((Metadata)new UIPropertyTitle("Item Trails")).documentation("The trail attached to this item").add()).appendInherited(new KeyedCodec("Light", (Codec)ProtocolCodecs.COLOR_LIGHT), (item, o) -> item.light = o, item -> item.light, (item, parent) -> item.light = parent.light).metadata((Metadata)new UIPropertyTitle("Item Light")).metadata((Metadata)new UIRebuildCaches(new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS })).documentation("The light this item is emitting when being held or dropped. For block light, see Block properties").add()).append(new KeyedCodec("Recipe", (Codec)CraftingRecipe.CODEC), (item, s) -> item.recipeToGenerate = s, item -> item.recipeToGenerate).metadata((Metadata)new UIEditorSectionStart("Crafting")).add()).appendInherited(new KeyedCodec("ResourceTypes", (Codec)new ArrayCodec((Codec)((BuilderCodec.Builder)((BuilderCodec.Builder)BuilderCodec.builder(ItemResourceType.class, ItemResourceType::new).append(new KeyedCodec("Id", (Codec)Codec.STRING), (itemResourceType, s) -> itemResourceType.id = s, itemResourceType -> itemResourceType.id).addValidator(ResourceType.VALIDATOR_CACHE.getValidator()).add()).append(new KeyedCodec("Quantity", (Codec)Codec.INTEGER), (itemResourceType, s) -> itemResourceType.quantity = s.intValue(), itemResourceType -> Integer.valueOf(itemResourceType.quantity)).addValidator(Validators.greaterThan(Integer.valueOf(0))).add()).build(), x$0 -> new ItemResourceType[x$0])), (item, s) -> item.resourceTypes = s, item -> item.resourceTypes, (item, parent) -> item.resourceTypes = parent.resourceTypes).add()).appendInherited(new KeyedCodec("Tool", (Codec)ItemTool.CODEC), (item, s) -> item.tool = s, item -> item.tool, (item, parent) -> item.tool = parent.tool).metadata((Metadata)new UIEditorSectionStart("Functionality")).add()).appendInherited(new KeyedCodec("BlockSelectorTool", (Codec)BlockSelectorToolData.CODEC), (item, s) -> item.blockSelectorToolData = s, item -> item.blockSelectorToolData, (item, parent) -> item.blockSelectorToolData = parent.blockSelectorToolData).add()).appendInherited(new KeyedCodec("BuilderTool", (Codec)BuilderToolData.CODEC), (item, s) -> item.builderToolData = s, item -> item.builderToolData, (item, parent) -> item.builderToolData = parent.builderToolData).add()).appendInherited(new KeyedCodec("Weapon", (Codec)ItemWeapon.CODEC), (item, s) -> item.weapon = s, item -> item.weapon, (item, parent) -> item.weapon = parent.weapon).metadata((Metadata)AllowEmptyObject.INSTANCE).add()).appendInherited(new KeyedCodec("Armor", (Codec)ItemArmor.CODEC), (item, s) -> item.armor = s, item -> item.armor, (item, parent) -> item.armor = parent.armor).add()).appendInherited(new KeyedCodec("Glider", (Codec)ItemGlider.CODEC), (item, s) -> item.glider = s, item -> item.glider, (item, parent) -> item.glider = parent.glider).add()).appendInherited(new KeyedCodec("Utility", (Codec)ItemUtility.CODEC), (item, s) -> item.utility = s, item -> item.utility, (item, parent) -> item.utility = parent.utility).addValidator(Validators.nonNull()).add()).appendInherited(new KeyedCodec("PortalKey", (Codec)PortalKey.CODEC), (item, s) -> item.portalKey = s, item -> item.portalKey, (item, parent) -> item.portalKey = parent.portalKey).add()).appendInherited(new KeyedCodec("Container", (Codec)ItemStackContainerConfig.CODEC), (item, s) -> item.itemStackContainerConfig = s, item -> item.itemStackContainerConfig, (item, parent) -> item.itemStackContainerConfig = parent.itemStackContainerConfig).addValidator(Validators.nonNull()).add()).appendInherited(new KeyedCodec("Consumable", (Codec)Codec.BOOLEAN), (item, s) -> item.consumable = s.booleanValue(), item -> Boolean.valueOf(item.consumable), (item, parent) -> item.consumable = parent.consumable).add()).appendInherited(new KeyedCodec("Variant", (Codec)Codec.BOOLEAN), (item, b) -> item.variant = b.booleanValue(), item -> Boolean.valueOf(item.variant), (item, parent) -> item.variant = parent.variant).documentation("Whether this item is a variant of another. Typically this is only the case for connected blocks. If this item is marked as a variant, then we filter it out of the item library menu by default, unless the player chooses to display variants.").add()).appendInherited(new KeyedCodec("MaxDurability", (Codec)Codec.DOUBLE), (item, s) -> item.maxDurability = s.doubleValue(), item -> Double.valueOf(item.maxDurability), (item, parent) -> item.maxDurability = parent.maxDurability).add()).appendInherited(new KeyedCodec("FuelQuality", (Codec)Codec.DOUBLE), (item, s) -> item.fuelQuality = s.doubleValue(), item -> Double.valueOf(item.fuelQuality), (item, parent) -> item.fuelQuality = parent.fuelQuality).add()).appendInherited(new KeyedCodec("DurabilityLossOnHit", (Codec)Codec.DOUBLE), (item, s) -> item.durabilityLossOnHit = s.doubleValue(), item -> Double.valueOf(item.durabilityLossOnHit), (item, parent) -> item.durabilityLossOnHit = parent.durabilityLossOnHit).add()).appendInherited(new KeyedCodec("BlockType", (Codec)new ContainedAssetCodec(BlockType.class, (AssetCodec)BlockType.CODEC, ContainedAssetCodec.Mode.INHERIT_ID_AND_PARENT)), (item, s) -> item.hasBlockType = true, item -> item.blockId, (item, parent) -> item.blockId = parent.blockId).metadata((Metadata)new UIEditorSectionStart("Block")).metadata((Metadata)new UIRebuildCaches(false, new UIRebuildCaches.ClientCache[] { UIRebuildCaches.ClientCache.MODELS, UIRebuildCaches.ClientCache.BLOCK_TEXTURES, UIRebuildCaches.ClientCache.MODEL_TEXTURES })).metadata((Metadata)UIDefaultCollapsedState.UNCOLLAPSED).add()).appendInherited(new KeyedCodec("Interactions", (Codec)new EnumMapCodec(InteractionType.class, (Codec)RootInteraction.CHILD_ASSET_CODEC)), (item, v) -> item.interactions = MapUtil.combineUnmodifiable(item.interactions, v, ()), item -> item.interactions, (item, parent) -> item.interactions = parent.interactions).addValidator((Validator)RootInteraction.VALIDATOR_CACHE.getMapValueValidator()).metadata((Metadata)new UIEditorSectionStart("Interactions")).add()).appendInherited(new KeyedCodec("InteractionConfig", (Codec)InteractionConfiguration.CODEC), (item, v) -> item.interactionConfig = v, item -> item.interactionConfig, (item, parent) -> item.interactionConfig = parent.interactionConfig).addValidator(Validators.nonNull()).add()).appendInherited(new KeyedCodec("InteractionVars", (Codec)new MapCodec((Codec)RootInteraction.CHILD_ASSET_CODEC, HashMap::new)), (item, v) -> item.interactionVars = MapUtil.combineUnmodifiable(item.interactionVars, v), item -> item.interactionVars, (item, parent) -> item.interactionVars = parent.interactionVars).addValidator((Validator)RootInteraction.VALIDATOR_CACHE.getMapValueValidator()).add()).appendInherited(new KeyedCodec("ItemAppearanceConditions", (Codec)new MapCodec((Codec)new ArrayCodec((Codec)ItemAppearanceCondition.CODEC, x$0 -> new ItemAppearanceCondition[x$0]), HashMap::new)), (item, stringMap) -> item.itemAppearanceConditions = stringMap, item -> item.itemAppearanceConditions, (item, parent) -> item.itemAppearanceConditions = parent.itemAppearanceConditions).documentation("Define per EntityStat an array of ItemAppearanceCondition. Only a single condition will be applied to the item at the same time.").addValidator((Validator)EntityStatType.VALIDATOR_CACHE.getMapKeyValidator().late()).add()).appendInherited(new KeyedCodec("DisplayEntityStatsHUD", (Codec)Codec.STRING_ARRAY), (item, strings) -> item.rawDisplayEntityStatsHUD = strings, item -> item.rawDisplayEntityStatsHUD, (item, parent) -> item.rawDisplayEntityStatsHUD = parent.rawDisplayEntityStatsHUD).documentation("Used to indicate to the client whether an EntityStat HUD UI needs to be displayed").add()).appendInherited(new KeyedCodec("PullbackConfig", (Codec)ItemPullbackConfig.CODEC), (item, s) -> item.pullbackConfig = s, item -> item.pullbackConfig, (item, parent) -> item.pullbackConfig = parent.pullbackConfig).documentation("Overrides the offset of first person arms when close to obstacles").add()).appendInherited(new KeyedCodec("ClipsGeometry", (Codec)Codec.BOOLEAN), (item, s) -> item.clipsGeometry = s.booleanValue(), item -> Boolean.valueOf(item.clipsGeometry), (item, parent) -> item.clipsGeometry = parent.clipsGeometry).add()).appendInherited(new KeyedCodec("RenderDeployablePreview", (Codec)Codec.BOOLEAN), (item, s) -> item.renderDeployablePreview = s.booleanValue(), item -> Boolean.valueOf(item.renderDeployablePreview), (item, parent) -> item.renderDeployablePreview = parent.renderDeployablePreview).add()).appendInherited(new KeyedCodec("DropOnDeath", (Codec)Codec.BOOLEAN), (item, aBoolean) -> item.dropOnDeath = aBoolean.booleanValue(), item -> Boolean.valueOf(item.dropOnDeath), (item, parent) -> item.dropOnDeath = parent.dropOnDeath).add()).afterDecode(Item::processConfig);
/*  471 */   } public static final AssetCodec<String, Item> CODEC = (AssetCodec<String, Item>)CODEC_BUILDER.build();
/*      */ 
/*      */   
/*      */   static {
/*  475 */     CODEC_BUILDER.appendInherited(new KeyedCodec("State", (Codec)new MapCodec((Codec)new ContainedAssetCodec(Item.class, CODEC, ContainedAssetCodec.Mode.INJECT_PARENT), HashMap::new)), (item, m) -> item.stateToBlock = m, item -> item.stateToBlock, (item, parent) -> item.stateToBlock = parent.stateToBlock)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  481 */       .metadata((Metadata)new UIEditorSectionStart("State"))
/*  482 */       .add();
/*      */   }
/*      */   
/*  485 */   public static final ValidatorCache<String> VALIDATOR_CACHE = new ValidatorCache((Validator)new AssetKeyValidator(Item::getAssetStore));
/*      */   private static AssetStore<String, Item, DefaultAssetMap<String, Item>> ASSET_STORE;
/*      */   public static final String UNKNOWN_TEXTURE = "Items/Unknown.png";
/*      */   
/*      */   public static AssetStore<String, Item, DefaultAssetMap<String, Item>> getAssetStore() {
/*  490 */     if (ASSET_STORE == null) ASSET_STORE = AssetRegistry.getAssetStore(Item.class); 
/*  491 */     return ASSET_STORE;
/*      */   }
/*      */   
/*      */   public static DefaultAssetMap<String, Item> getAssetMap() {
/*  495 */     return (DefaultAssetMap<String, Item>)getAssetStore().getAssetMap();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  500 */   public static final Item UNKNOWN = new Item("Unknown")
/*      */     {
/*      */     
/*      */     };
/*      */ 
/*      */   
/*      */   protected AssetExtraInfo.Data data;
/*      */   
/*      */   protected String id;
/*      */   
/*      */   protected String icon;
/*      */   
/*      */   protected AssetIconProperties iconProperties;
/*      */   
/*      */   protected ItemTranslationProperties translationProperties;
/*      */   
/*      */   protected String reticleId;
/*      */   
/*  518 */   protected int reticleIndex = 0;
/*      */   
/*      */   protected int itemLevel;
/*  521 */   protected int maxStack = -1;
/*      */   protected String qualityId;
/*  523 */   protected int qualityIndex = 0;
/*      */   
/*      */   protected CraftingRecipe recipeToGenerate;
/*      */   protected String blockId;
/*      */   protected boolean hasBlockType;
/*      */   protected boolean consumable;
/*      */   protected boolean variant;
/*      */   protected ItemTool tool;
/*      */   protected BlockSelectorToolData blockSelectorToolData;
/*      */   protected BuilderToolData builderToolData;
/*      */   protected ItemWeapon weapon;
/*      */   protected ItemArmor armor;
/*      */   protected ItemGlider glider;
/*  536 */   protected ItemUtility utility = ItemUtility.DEFAULT;
/*  537 */   protected ItemStackContainerConfig itemStackContainerConfig = ItemStackContainerConfig.DEFAULT;
/*      */   
/*      */   protected PortalKey portalKey;
/*  540 */   protected String playerAnimationsId = "Default";
/*      */   protected boolean usePlayerAnimations = false;
/*      */   protected String model;
/*  543 */   protected float scale = 1.0F;
/*  544 */   protected String texture = "Items/Unknown.png";
/*      */   protected String animation;
/*      */   protected String[] categories;
/*      */   protected String set;
/*      */   protected String soundEventId;
/*      */   protected transient int soundEventIndex;
/*  550 */   protected String itemSoundSetId = "ISS_Default";
/*      */   
/*      */   protected transient int itemSoundSetIndex;
/*      */   
/*      */   protected ModelParticle[] particles;
/*      */   protected ModelParticle[] firstPersonParticles;
/*      */   protected ModelTrail[] trails;
/*      */   protected ColorLight light;
/*      */   protected ItemResourceType[] resourceTypes;
/*      */   protected Map<String, String> stateToBlock;
/*      */   protected Map<String, String> blockToState;
/*  561 */   protected Map<InteractionType, String> interactions = Collections.emptyMap();
/*  562 */   protected Map<String, String> interactionVars = Collections.emptyMap();
/*      */   
/*      */   protected InteractionConfiguration interactionConfig;
/*      */   protected ItemEntityConfig itemEntityConfig;
/*      */   protected String droppedItemAnimation;
/*      */   protected double maxDurability;
/*  568 */   protected double fuelQuality = 1.0D;
/*      */   
/*      */   protected double durabilityLossOnHit;
/*      */   
/*      */   protected Map<String, ItemAppearanceCondition[]> itemAppearanceConditions;
/*      */   
/*      */   protected String[] rawDisplayEntityStatsHUD;
/*      */   
/*      */   @Nullable
/*      */   protected int[] displayEntityStatsHUD;
/*      */   protected ItemPullbackConfig pullbackConfig;
/*      */   protected boolean clipsGeometry;
/*      */   protected boolean renderDeployablePreview;
/*      */   protected boolean dropOnDeath;
/*      */   private transient SoftReference<ItemBase> cachedPacket;
/*      */   
/*      */   public Item(String id) {
/*  585 */     this.id = id;
/*      */   }
/*      */   
/*      */   public Item(@Nonnull Item other) {
/*  589 */     this.data = other.data;
/*  590 */     this.id = other.id;
/*  591 */     this.icon = other.icon;
/*  592 */     this.iconProperties = other.iconProperties;
/*  593 */     this.translationProperties = other.translationProperties;
/*  594 */     this.reticleId = other.reticleId;
/*  595 */     this.itemLevel = other.itemLevel;
/*  596 */     this.maxStack = other.maxStack;
/*  597 */     this.qualityId = other.qualityId;
/*  598 */     this.recipeToGenerate = other.recipeToGenerate;
/*  599 */     this.consumable = other.consumable;
/*  600 */     this.variant = other.variant;
/*  601 */     this.playerAnimationsId = other.playerAnimationsId;
/*  602 */     this.usePlayerAnimations = other.usePlayerAnimations;
/*  603 */     this.model = other.model;
/*  604 */     this.scale = other.scale;
/*  605 */     this.texture = other.texture;
/*  606 */     this.animation = other.animation;
/*  607 */     this.tool = other.tool;
/*  608 */     this.blockSelectorToolData = other.blockSelectorToolData;
/*  609 */     this.builderToolData = other.builderToolData;
/*  610 */     this.weapon = other.weapon;
/*  611 */     this.armor = other.armor;
/*  612 */     this.utility = other.utility;
/*  613 */     this.portalKey = other.portalKey;
/*  614 */     this.categories = other.categories;
/*  615 */     this.set = other.set;
/*  616 */     this.soundEventId = other.soundEventId;
/*  617 */     this.soundEventIndex = other.soundEventIndex;
/*  618 */     this.itemSoundSetId = other.itemSoundSetId;
/*  619 */     this.itemSoundSetIndex = other.itemSoundSetIndex;
/*  620 */     this.particles = other.particles;
/*  621 */     this.firstPersonParticles = other.firstPersonParticles;
/*  622 */     this.trails = other.trails;
/*  623 */     this.light = other.light;
/*  624 */     this.resourceTypes = other.resourceTypes;
/*  625 */     this.interactions = other.interactions;
/*  626 */     this.interactionVars = other.interactionVars;
/*  627 */     this.interactionConfig = other.interactionConfig;
/*  628 */     this.droppedItemAnimation = other.droppedItemAnimation;
/*  629 */     this.itemEntityConfig = other.itemEntityConfig;
/*  630 */     this.stateToBlock = other.stateToBlock;
/*  631 */     this.blockId = other.blockId;
/*  632 */     this.hasBlockType = other.hasBlockType;
/*  633 */     this.displayEntityStatsHUD = other.displayEntityStatsHUD;
/*  634 */     this.pullbackConfig = other.pullbackConfig;
/*  635 */     this.clipsGeometry = other.clipsGeometry;
/*  636 */     this.renderDeployablePreview = other.renderDeployablePreview;
/*  637 */     this.dropOnDeath = other.dropOnDeath;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Nonnull
/*      */   public ItemBase toPacket() {
/*  644 */     ItemBase cached = (this.cachedPacket == null) ? null : this.cachedPacket.get();
/*  645 */     if (cached != null) return cached;
/*      */     
/*  647 */     ItemBase packet = new ItemBase();
/*  648 */     packet.id = this.id;
/*      */     
/*  650 */     if (this.icon != null) packet.icon = this.icon; 
/*  651 */     if (this.iconProperties != null) packet.iconProperties = this.iconProperties.toPacket(); 
/*  652 */     if (this.translationProperties != null) packet.translationProperties = this.translationProperties.toPacket(); 
/*  653 */     if (this.model != null) packet.model = this.model; 
/*  654 */     packet.scale = this.scale;
/*  655 */     if (this.texture != null) packet.texture = this.texture; 
/*  656 */     if (this.animation != null) packet.animation = this.animation; 
/*  657 */     packet.playerAnimationsId = this.playerAnimationsId;
/*  658 */     packet.usePlayerAnimations = this.usePlayerAnimations;
/*      */     
/*  660 */     packet.reticleIndex = this.reticleIndex;
/*      */     
/*  662 */     packet.maxStack = this.maxStack;
/*  663 */     packet.itemLevel = this.itemLevel;
/*      */     
/*  665 */     packet.qualityIndex = this.qualityIndex;
/*      */     
/*  667 */     if (this.blockId != null) {
/*  668 */       packet.blockId = BlockType.getAssetMap().getIndexOrDefault(this.blockId, 1);
/*  669 */       if (packet.blockId == 0) throw new IllegalArgumentException("Block Id Can't be 0"); 
/*      */     } 
/*  671 */     packet.consumable = this.consumable;
/*  672 */     packet.variant = this.variant;
/*  673 */     if (this.tool != null) packet.tool = this.tool.toPacket(); 
/*  674 */     if (this.blockSelectorToolData != null) packet.blockSelectorTool = this.blockSelectorToolData.toPacket(); 
/*  675 */     if (this.builderToolData != null) packet.builderToolData = this.builderToolData.toPacket(); 
/*  676 */     if (this.weapon != null) packet.weapon = this.weapon.toPacket(); 
/*  677 */     if (this.armor != null) packet.armor = this.armor.toPacket(); 
/*  678 */     if (this.glider != null) packet.gliderConfig = this.glider.toPacket();
/*      */     
/*  680 */     if (this.utility != null) packet.utility = this.utility.toPacket();
/*      */     
/*  682 */     if (this.categories != null && this.categories.length > 0) packet.categories = this.categories; 
/*  683 */     if (this.set != null) packet.set = this.set; 
/*  684 */     packet.soundEventIndex = this.soundEventIndex;
/*  685 */     packet.itemSoundSetIndex = this.itemSoundSetIndex;
/*  686 */     if (this.particles != null && this.particles.length > 0) {
/*  687 */       packet.particles = new com.hypixel.hytale.protocol.ModelParticle[this.particles.length];
/*      */       
/*  689 */       for (int i = 0; i < this.particles.length; i++) {
/*  690 */         packet.particles[i] = this.particles[i].toPacket();
/*      */       }
/*      */     } 
/*      */     
/*  694 */     if (this.firstPersonParticles != null && this.firstPersonParticles.length > 0) {
/*  695 */       packet.firstPersonParticles = new com.hypixel.hytale.protocol.ModelParticle[this.firstPersonParticles.length];
/*      */       
/*  697 */       for (int i = 0; i < this.firstPersonParticles.length; i++) {
/*  698 */         packet.firstPersonParticles[i] = this.firstPersonParticles[i].toPacket();
/*      */       }
/*      */     } 
/*  701 */     if (this.trails != null && this.trails.length > 0) packet.trails = this.trails; 
/*  702 */     if (this.light != null) packet.light = this.light; 
/*  703 */     if (this.resourceTypes != null && this.resourceTypes.length > 0) packet.resourceTypes = this.resourceTypes;
/*      */     
/*  705 */     Object2IntOpenHashMap<InteractionType> interactionsIntMap = new Object2IntOpenHashMap();
/*  706 */     for (Map.Entry<InteractionType, String> e : this.interactions.entrySet()) {
/*  707 */       interactionsIntMap.put(e.getKey(), RootInteraction.getRootInteractionIdOrUnknown(e.getValue()));
/*      */     }
/*  709 */     packet.interactions = (Map)interactionsIntMap;
/*      */     
/*  711 */     Object2IntOpenHashMap<String> interactionVarsIntMap = new Object2IntOpenHashMap();
/*  712 */     for (Map.Entry<String, String> e : this.interactionVars.entrySet()) {
/*  713 */       interactionVarsIntMap.put(e.getKey(), RootInteraction.getRootInteractionIdOrUnknown(e.getValue()));
/*      */     }
/*  715 */     packet.interactionVars = (Map)interactionVarsIntMap;
/*      */     
/*  717 */     packet.interactionConfig = this.interactionConfig.toPacket();
/*  718 */     packet.durability = getMaxDurability();
/*      */     
/*  720 */     packet.itemEntity = this.itemEntityConfig.toPacket();
/*      */     
/*  722 */     if (this.droppedItemAnimation != null) packet.droppedItemAnimation = this.droppedItemAnimation;
/*      */     
/*  724 */     if (this.itemAppearanceConditions != null) {
/*  725 */       HashMap<Integer, ItemAppearanceCondition[]> map = (HashMap)new HashMap<>();
/*  726 */       for (Map.Entry<String, ItemAppearanceCondition[]> entry : this.itemAppearanceConditions.entrySet()) {
/*  727 */         ItemAppearanceCondition[] conditions = entry.getValue();
/*  728 */         ItemAppearanceCondition[] protocolConditions = new ItemAppearanceCondition[conditions.length];
/*      */         
/*  730 */         for (int i = 0; i < conditions.length; i++) {
/*  731 */           protocolConditions[i] = conditions[i].toPacket();
/*      */         }
/*      */         
/*  734 */         map.put(Integer.valueOf(EntityStatType.getAssetMap().getIndex(entry.getKey())), protocolConditions);
/*      */       } 
/*      */       
/*  737 */       packet.itemAppearanceConditions = map;
/*      */     } 
/*      */     
/*  740 */     if (this.data != null) {
/*  741 */       IntSet expandedTagIndexes = this.data.getExpandedTagIndexes();
/*  742 */       if (expandedTagIndexes != null) packet.tagIndexes = expandedTagIndexes.toIntArray();
/*      */     
/*      */     } 
/*  745 */     packet.displayEntityStatsHUD = this.displayEntityStatsHUD;
/*      */     
/*  747 */     if (this.pullbackConfig != null) packet.pullbackConfig = this.pullbackConfig.toPacket(); 
/*  748 */     packet.clipsGeometry = this.clipsGeometry;
/*  749 */     packet.renderDeployablePreview = this.renderDeployablePreview;
/*      */     
/*  751 */     this.cachedPacket = new SoftReference<>(packet);
/*  752 */     return packet;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public String getItemIdForState(String state) {
/*  757 */     return (this.stateToBlock != null) ? this.stateToBlock.get(state) : null;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Item getItemForState(String state) {
/*  762 */     String id = getItemIdForState(state);
/*  763 */     if (id == null) return null; 
/*  764 */     return (Item)getAssetMap().getAsset(id);
/*      */   }
/*      */   
/*      */   public boolean isState() {
/*  768 */     return (getStateForItem(this.id) != null);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public String getStateForItem(@Nonnull Item item) {
/*  773 */     return getStateForItem(item.getId());
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public String getStateForItem(String key) {
/*  778 */     return (this.blockToState != null) ? this.blockToState.get(key) : null;
/*      */   }
/*      */   
/*      */   public AssetExtraInfo.Data getData() {
/*  782 */     return this.data;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getId() {
/*  787 */     return this.id;
/*      */   }
/*      */   
/*      */   public String getBlockId() {
/*  791 */     return this.blockId;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nonnull
/*      */   public String getTranslationKey() {
/*  801 */     if (this.translationProperties != null) {
/*  802 */       String nameTranslation = this.translationProperties.getName();
/*  803 */       if (nameTranslation != null) {
/*  804 */         return nameTranslation;
/*      */       }
/*      */     } 
/*      */     
/*  808 */     return "server.items." + this.id + ".name";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nonnull
/*      */   public String getDescriptionTranslationKey() {
/*  818 */     if (this.translationProperties != null) {
/*  819 */       String descriptionTranslation = this.translationProperties.getDescription();
/*  820 */       if (descriptionTranslation != null) {
/*  821 */         return descriptionTranslation;
/*      */       }
/*      */     } 
/*      */     
/*  825 */     return "server.items." + this.id + ".description";
/*      */   }
/*      */   
/*      */   public String getModel() {
/*  829 */     return this.model;
/*      */   }
/*      */   
/*      */   public String getTexture() {
/*  833 */     return this.texture;
/*      */   }
/*      */   
/*      */   public boolean isConsumable() {
/*  837 */     return this.consumable;
/*      */   }
/*      */   
/*      */   public boolean isVariant() {
/*  841 */     return this.variant;
/*      */   }
/*      */   
/*      */   public boolean getUsePlayerAnimations() {
/*  845 */     return this.usePlayerAnimations;
/*      */   }
/*      */   
/*      */   public String getPlayerAnimationsId() {
/*  849 */     return this.playerAnimationsId;
/*      */   }
/*      */   
/*      */   public String getIcon() {
/*  853 */     return this.icon;
/*      */   }
/*      */   
/*      */   public AssetIconProperties getIconProperties() {
/*  857 */     return this.iconProperties;
/*      */   }
/*      */   
/*      */   public ItemTranslationProperties getTranslationProperties() {
/*  861 */     return this.translationProperties;
/*      */   }
/*      */   
/*      */   public float getScale() {
/*  865 */     return this.scale;
/*      */   }
/*      */   
/*      */   public String getReticleId() {
/*  869 */     return this.reticleId;
/*      */   }
/*      */   
/*      */   public int getItemLevel() {
/*  873 */     return this.itemLevel;
/*      */   }
/*      */   
/*      */   public int getMaxStack() {
/*  877 */     return this.maxStack;
/*      */   }
/*      */   
/*      */   public int getQualityIndex() {
/*  881 */     return this.qualityIndex;
/*      */   }
/*      */   
/*      */   public ItemTool getTool() {
/*  885 */     return this.tool;
/*      */   }
/*      */   
/*      */   public BlockSelectorToolData getBlockSelectorToolData() {
/*  889 */     return this.blockSelectorToolData;
/*      */   }
/*      */   
/*      */   public BuilderToolData getBuilderToolData() {
/*  893 */     return this.builderToolData;
/*      */   }
/*      */   
/*      */   public ItemArmor getArmor() {
/*  897 */     return this.armor;
/*      */   }
/*      */   
/*      */   public ItemGlider getGlider() {
/*  901 */     return this.glider;
/*      */   }
/*      */   
/*      */   @Nonnull
/*      */   public ItemUtility getUtility() {
/*  906 */     return this.utility;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public PortalKey getPortalKey() {
/*  911 */     return this.portalKey;
/*      */   }
/*      */   
/*      */   @Nonnull
/*      */   public ItemStackContainerConfig getItemStackContainerConfig() {
/*  916 */     return this.itemStackContainerConfig;
/*      */   }
/*      */   
/*      */   public String[] getCategories() {
/*  920 */     return this.categories;
/*      */   }
/*      */   
/*      */   public String getSoundEventId() {
/*  924 */     return this.soundEventId;
/*      */   }
/*      */   
/*      */   public int getSoundEventIndex() {
/*  928 */     return this.soundEventIndex;
/*      */   }
/*      */   
/*      */   public boolean hasBlockType() {
/*  932 */     return (this.blockId != null);
/*      */   }
/*      */   
/*      */   public ItemWeapon getWeapon() {
/*  936 */     return this.weapon;
/*      */   }
/*      */   
/*      */   public ItemResourceType[] getResourceTypes() {
/*  940 */     return this.resourceTypes;
/*      */   }
/*      */   
/*      */   public double getMaxDurability() {
/*  944 */     return this.maxDurability;
/*      */   }
/*      */   
/*      */   public ColorLight getLight() {
/*  948 */     return this.light;
/*      */   }
/*      */   
/*      */   public Map<InteractionType, String> getInteractions() {
/*  952 */     return this.interactions;
/*      */   }
/*      */   
/*      */   public Map<String, String> getInteractionVars() {
/*  956 */     return this.interactionVars;
/*      */   }
/*      */   
/*      */   public ItemEntityConfig getItemEntityConfig() {
/*  960 */     return this.itemEntityConfig;
/*      */   }
/*      */   
/*      */   public String getDroppedItemAnimation() {
/*  964 */     return this.droppedItemAnimation;
/*      */   }
/*      */   
/*      */   public double getDurabilityLossOnHit() {
/*  968 */     return this.durabilityLossOnHit;
/*      */   }
/*      */   
/*      */   public int[] getDisplayEntityStatsHUD() {
/*  972 */     return this.displayEntityStatsHUD;
/*      */   }
/*      */   
/*      */   public ItemPullbackConfig getPullbackConfig() {
/*  976 */     return this.pullbackConfig;
/*      */   }
/*      */   
/*      */   public boolean getClipsGeometry() {
/*  980 */     return this.clipsGeometry;
/*      */   }
/*      */   
/*      */   public boolean getRenderDeployablePreview() {
/*  984 */     return this.renderDeployablePreview;
/*      */   }
/*      */   
/*      */   public double getFuelQuality() {
/*  988 */     return this.fuelQuality;
/*      */   }
/*      */   
/*      */   public InteractionConfiguration getInteractionConfig() {
/*  992 */     return this.interactionConfig;
/*      */   }
/*      */   
/*      */   public int getItemSoundSetIndex() {
/*  996 */     return this.itemSoundSetIndex;
/*      */   }
/*      */   
/*      */   public void collectRecipesToGenerate(Collection<CraftingRecipe> recipes) {
/* 1000 */     if (this.recipeToGenerate != null) {
/* 1001 */       recipes.add(this.recipeToGenerate);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean hasRecipesToGenerate() {
/* 1006 */     return (this.recipeToGenerate != null);
/*      */   }
/*      */   
/*      */   public boolean dropsOnDeath() {
/* 1010 */     return this.dropOnDeath;
/*      */   }
/*      */   
/*      */   protected void processConfig() {
/* 1014 */     if (this.hasBlockType) this.blockId = this.id;
/*      */     
/* 1016 */     if (this.maxStack == -1) {
/* 1017 */       if (this.tool != null || this.weapon != null || this.armor != null || this.builderToolData != null || this.blockSelectorToolData != null) {
/* 1018 */         this.maxStack = 1;
/*      */       } else {
/* 1020 */         this.maxStack = 100;
/*      */       } 
/*      */     }
/*      */     
/* 1024 */     Map<InteractionType, String> interactions = this.interactions.isEmpty() ? new EnumMap<>(InteractionType.class) : new EnumMap<>(this.interactions);
/*      */ 
/*      */     
/* 1027 */     DefaultAssetMap<String, UnarmedInteractions> unarmedInteractionsAssetMap = UnarmedInteractions.getAssetMap();
/*      */     
/* 1029 */     UnarmedInteractions fallbackInteractions = (this.playerAnimationsId != null) ? (UnarmedInteractions)unarmedInteractionsAssetMap.getAsset(this.playerAnimationsId) : null;
/* 1030 */     if (fallbackInteractions != null)
/*      */     {
/* 1032 */       for (Map.Entry<InteractionType, String> entry : (Iterable<Map.Entry<InteractionType, String>>)fallbackInteractions.getInteractions().entrySet()) {
/* 1033 */         interactions.putIfAbsent(entry.getKey(), entry.getValue());
/*      */       }
/*      */     }
/*      */     
/* 1037 */     UnarmedInteractions defaultUnarmedInteractions = (UnarmedInteractions)unarmedInteractionsAssetMap.getAsset("Empty");
/* 1038 */     if (defaultUnarmedInteractions != null)
/*      */     {
/* 1040 */       for (Map.Entry<InteractionType, String> entry : (Iterable<Map.Entry<InteractionType, String>>)defaultUnarmedInteractions.getInteractions().entrySet()) {
/* 1041 */         interactions.putIfAbsent(entry.getKey(), entry.getValue());
/*      */       }
/*      */     }
/*      */     
/* 1045 */     this.interactions = Collections.unmodifiableMap(interactions);
/*      */     
/* 1047 */     if (this.reticleId != null) {
/* 1048 */       this.reticleIndex = ItemReticleConfig.getAssetMap().getIndexOrDefault(this.reticleId, 0);
/*      */     }
/*      */     
/* 1051 */     IndexedLookupTableAssetMap<String, ItemQuality> itemQualityAssetMap = ItemQuality.getAssetMap();
/* 1052 */     if (this.qualityId != null) {
/* 1053 */       this.qualityIndex = itemQualityAssetMap.getIndexOrDefault(this.qualityId, 0);
/*      */       
/* 1055 */       ItemQuality itemQuality = (ItemQuality)itemQualityAssetMap.getAsset(this.qualityIndex);
/* 1056 */       if (this.itemEntityConfig == null && itemQuality != null) {
/* 1057 */         this.itemEntityConfig = itemQuality.getItemEntityConfig();
/*      */       }
/*      */     } 
/*      */     
/* 1061 */     if (this.itemEntityConfig == null) {
/* 1062 */       if (this.blockId != null) {
/* 1063 */         this.itemEntityConfig = ItemEntityConfig.DEFAULT_BLOCK;
/*      */       } else {
/* 1065 */         this.itemEntityConfig = ItemEntityConfig.DEFAULT;
/*      */       } 
/*      */     }
/*      */     
/* 1069 */     if (this.interactionConfig == null) {
/* 1070 */       if (this.weapon != null) {
/* 1071 */         this.interactionConfig = InteractionConfiguration.DEFAULT_WEAPON;
/*      */       } else {
/* 1073 */         this.interactionConfig = InteractionConfiguration.DEFAULT;
/*      */       } 
/*      */     }
/*      */     
/* 1077 */     if (this.soundEventId != null) {
/* 1078 */       this.soundEventIndex = SoundEvent.getAssetMap().getIndex(this.soundEventId);
/*      */     }
/*      */     
/* 1081 */     this.itemSoundSetIndex = ItemSoundSet.getAssetMap().getIndex(this.itemSoundSetId);
/*      */     
/* 1083 */     if (this.stateToBlock != null) {
/* 1084 */       Object2ObjectOpenHashMap<String, String> object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
/* 1085 */       for (Map.Entry<String, String> entry : this.stateToBlock.entrySet()) {
/* 1086 */         object2ObjectOpenHashMap.put(entry.getValue(), entry.getKey());
/*      */       }
/* 1088 */       this.blockToState = Collections.unmodifiableMap((Map<? extends String, ? extends String>)object2ObjectOpenHashMap);
/*      */     } 
/*      */     
/* 1091 */     if (this.recipeToGenerate != null) {
/* 1092 */       CraftingRecipe recipe = this.recipeToGenerate;
/* 1093 */       CraftingRecipe newRecipe = new CraftingRecipe(recipe);
/*      */       
/* 1095 */       MaterialQuantity primaryOutput = new MaterialQuantity(this.id, null, null, newRecipe.primaryOutputQuantity, null);
/*      */       
/* 1097 */       if (newRecipe.outputs == null || newRecipe.outputs.length == 0) {
/* 1098 */         newRecipe.outputs = new MaterialQuantity[] { primaryOutput };
/*      */       }
/*      */       
/* 1101 */       newRecipe.primaryOutput = primaryOutput;
/* 1102 */       newRecipe.id = CraftingRecipe.generateIdFromItemRecipe(this, 0);
/* 1103 */       this.recipeToGenerate = newRecipe;
/*      */     } 
/*      */     
/* 1106 */     this.displayEntityStatsHUD = EntityStatsModule.resolveEntityStats(this.rawDisplayEntityStatsHUD);
/*      */   }
/*      */   
/*      */   protected Item() {}
/*      */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\asset\type\item\config\Item.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */