package fr.frontdeco;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.ArrayList;
import java.util.List;

public final class ModEntities {
    public static final List<Item> EGGS = new ArrayList<>();
    public static EntityType<Zombie> SOLDAT, BLINDE, COUREUR, GENERAL;

    private static EntityType<Zombie> zombie(String name, WarZombie.Kind kind, double health, double speed, double damage, int weight) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, ModContent.id(name));
        EntityType<Zombie> type = EntityType.Builder
                .<Zombie>of((t, level) -> new WarZombie(t, level, kind), MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .clientTrackingRange(8)
                .build(key);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
        FabricDefaultAttributeRegistry.register(type, Zombie.createAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, damage)
                .add(Attributes.FOLLOW_RANGE, 48.0));
        SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER, type, weight, 1, 2);
        EGGS.add(ModContent.item(name + "_oeuf", SpawnEggItem::new, new Item.Properties().spawnEgg(type)));
        return type;
    }

    public static void register() {
        SOLDAT = zombie("zombie_soldat", WarZombie.Kind.SOLDAT, 24, 0.26, 4, 30);
        BLINDE = zombie("zombie_blinde", WarZombie.Kind.BLINDE, 40, 0.21, 6, 12);
        COUREUR = zombie("zombie_coureur", WarZombie.Kind.COUREUR, 16, 0.36, 3, 20);
        GENERAL = zombie("zombie_general", WarZombie.Kind.GENERAL, 80, 0.27, 9, 2);
    }
}
