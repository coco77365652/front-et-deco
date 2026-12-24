package fr.frontdeco;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModContent {
    public static final List<Item> ALL = new ArrayList<>();
    public static Item MUNITIONS;
    public static Item ROQUETTE;

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(FrontDeco.MOD_ID, path);
    }

    private static BlockBehaviour.Properties props() {
        return BlockBehaviour.Properties.of();
    }

    private static void block(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id(name));
        Block block = Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
        item(name, p -> new BlockItem(block, p), new Item.Properties().useBlockDescriptionPrefix());
    }

    public static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
        ALL.add(item);
        return item;
    }

    public static void register() {
        block("marbre", Block::new, props().strength(1.8F, 6.0F));
        block("marbre_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("marbre_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("briques_marbre", Block::new, props().strength(1.8F, 6.0F));
        block("briques_marbre_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("briques_marbre_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("briques_sombres", Block::new, props().strength(1.8F, 6.0F));
        block("briques_sombres_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("briques_sombres_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("tuiles_rouges", Block::new, props().strength(1.8F, 6.0F));
        block("tuiles_rouges_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("tuiles_rouges_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("parquet", Block::new, props().strength(1.8F, 6.0F));
        block("parquet_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("parquet_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("carrelage", Block::new, props().strength(1.8F, 6.0F));
        block("carrelage_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("carrelage_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("beton_renforce", Block::new, props().strength(6.0F, 30.0F));
        block("beton_renforce_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("beton_renforce_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("camo_foret", Block::new, props().strength(1.8F, 6.0F));
        block("camo_foret_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("camo_foret_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("camo_desert", Block::new, props().strength(1.8F, 6.0F));
        block("camo_desert_dalle", SlabBlock::new, props().strength(1.8F, 6.0F));
        block("camo_desert_escalier", p -> new StairBlock(Blocks.STONE.defaultBlockState(), p), props().strength(1.8F, 6.0F));
        block("table", p -> new FacingBlock(p, Block.box(0,0,0,16,16,16)), props().strength(1.5F).noOcclusion());
        block("chaise", p -> new FacingBlock(p, Block.box(3,0,3,13,9,13)), props().strength(1.5F).noOcclusion());
        block("canape", p -> new FacingBlock(p, Block.box(0,0,1,16,8,16)), props().strength(1.5F).noOcclusion());
        block("banc", p -> new FacingBlock(p, Block.box(0,0,4,16,9,14)), props().strength(1.5F).noOcclusion());
        block("etagere", p -> new FacingBlock(p, Block.box(0,0,9,16,16,16)), props().strength(1.5F).noOcclusion());
        block("lampadaire", p -> new FacingBlock(p, Block.box(5,0,5,11,16,11)), props().strength(1.5F).noOcclusion().lightLevel(s -> 15));
        block("lampe_de_table", p -> new FacingBlock(p, Block.box(4,0,4,12,12,12)), props().strength(1.5F).noOcclusion().lightLevel(s -> 13));
        block("television", p -> new FacingBlock(p, Block.box(0,0,6,16,15,11)), props().strength(1.5F).noOcclusion().lightLevel(s -> 7));
        block("ordinateur", p -> new FacingBlock(p, Block.box(2,0,2,14,12,13)), props().strength(1.5F).noOcclusion().lightLevel(s -> 6));
        block("pot_de_fleurs", p -> new FacingBlock(p, Block.box(2,0,2,14,14,14)), props().strength(1.5F).noOcclusion());
        block("cheminee", p -> new FacingBlock(p, Block.box(0,0,5,16,16,16)), props().strength(1.5F).noOcclusion().lightLevel(s -> 14));
        block("sacs_de_sable", p -> new FacingBlock(p, Block.box(0,0,3,16,14,13)), props().strength(2.0F).noOcclusion());
        block("barbele", p -> new BarbedWireBlock(p, Block.box(0,0,0,16,2,16)), props().strength(1.5F).noOcclusion());
        block("mine", p -> new MineBlock(p, Block.box(4,0,4,12,2,12)), props().strength(1.5F).noOcclusion());
        block("caisse_militaire", p -> new FacingBlock(p, Block.box(0,0,0,16,15,16)), props().strength(1.5F).noOcclusion());
        block("herisson", p -> new FacingBlock(p, Block.box(2,0,2,14,14,14)), props().strength(4.0F).noOcclusion());
        block("drapeau", p -> new FacingBlock(p, Block.box(1,0,7,3,16,9)), props().strength(1.5F).noOcclusion().noCollision());

        MUNITIONS = item("munitions", Item::new, new Item.Properties());
        ROQUETTE = item("roquette", Item::new, new Item.Properties().stacksTo(16));
        item("pistolet", p -> new GunItem(p, () -> MUNITIONS, 6.0F, 32.0, 10, 0.0F), new Item.Properties().stacksTo(1));
        item("fusil", p -> new GunItem(p, () -> MUNITIONS, 5.0F, 48.0, 4, 0.0F), new Item.Properties().stacksTo(1));
        item("bazooka", p -> new GunItem(p, () -> ROQUETTE, 0.0F, 64.0, 40, 3.5F), new Item.Properties().stacksTo(1));
        item("sabre", Item::new, new Item.Properties().sword(ToolMaterial.IRON, 4.0F, -2.2F));
        item("couteau", Item::new, new Item.Properties().sword(ToolMaterial.IRON, 1.0F, -1.2F));
        item("trousse_de_soin", MedkitItem::new, new Item.Properties().stacksTo(8));
    }
}
