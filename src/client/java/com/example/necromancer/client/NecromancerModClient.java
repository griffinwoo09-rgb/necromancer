package com.example.necromancer.client;

import com.example.necromancer.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class NecromancerModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(NecromancerModel.LAYER, NecromancerModel::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(BoneSpikeModel.LAYER, BoneSpikeModel::createLayer);
		ModelLayerRegistry.registerModelLayer(SoulSkullRenderer.LAYER, SoulSkullRenderer.SkullModel::createLayer);
		renderer(ModEntities.NECROMANCER, NecromancerRenderer::new);
		renderer(ModEntities.NECROMANCER_FANGS, NecromancerFangsRenderer::new);
		renderer(ModEntities.NECROMANCER_SKELETON, SkeletonRenderer::new);
		renderer(ModEntities.SOUL_SKULL, SoulSkullRenderer::new);
	}

	// 26.4 moved entity renderers into a client registry keyed by the entity type's id.
	private static <T extends Entity> void renderer(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
		Registry.register(BuiltInClientRegistries.ENTITY_RENDERER,
				ResourceKey.create(ClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type)), provider);
	}
}
