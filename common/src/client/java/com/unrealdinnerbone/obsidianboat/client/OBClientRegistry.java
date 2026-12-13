package com.unrealdinnerbone.obsidianboat.client;

import com.unrealdinnerbone.obsidianboat.OBRegistry;
import com.unrealdinnerbone.obsidianboat.ObsidianBoat;
import com.unrealdinnerbone.trenzalore.api.registry.Regeneration;
import com.unrealdinnerbone.trenzalore.api.registry.RegistryEntry;
import com.unrealdinnerbone.trenzalore.api.registry.RegistryObjects;
import com.unrealdinnerbone.trenzalore.client.platform.services.IClientRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

import java.util.List;

public class OBClientRegistry implements IClientRegistry {

    private static final RegistryObjects<EntityRendererProvider<?>> ENTITY_RENDERS = Regeneration.of(ObsidianBoat.MOD_ID, BuiltInClientRegistries.ENTITY_RENDERER);

    private static final RegistryEntry<EntityRendererProvider<?>> OBSIDIAN_BOAT_RENDERER = ENTITY_RENDERS.register(OBRegistry.ENTITY_TYPE.key().identifier().getPath(), () -> (EntityRendererProvider<AbstractBoat>) ObsidianBoatRender::new);

    @Override
    public List<RegistryObjects<?>> getRegistryObjects() {
        return List.of(ENTITY_RENDERS);
    }

    @Override
    public String getModID() {
        return ObsidianBoat.MOD_ID;
    }
}
