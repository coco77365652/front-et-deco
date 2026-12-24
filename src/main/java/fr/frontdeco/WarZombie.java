package fr.frontdeco;

import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class WarZombie extends Zombie {
    public enum Kind { SOLDAT, BLINDE, COUREUR, GENERAL }

    private final Kind kind;

    public WarZombie(EntityType<? extends Zombie> type, Level level, Kind kind) {
        super(type, level);
        this.kind = kind;
    }

    @Override
    public boolean isBaby() {
        return false;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        // "kind" est déjà défini ici : la méthode est appelée après la construction.
        switch (kind) {
            case SOLDAT -> {
                wear(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
                wear(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
                if (random.nextBoolean()) wear(EquipmentSlot.CHEST, new ItemStack(Items.CHAINMAIL_CHESTPLATE));
            }
            case BLINDE -> {
                wear(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
                wear(EquipmentSlot.CHEST, new ItemStack(Items.IRON_CHESTPLATE));
                wear(EquipmentSlot.LEGS, new ItemStack(Items.IRON_LEGGINGS));
                wear(EquipmentSlot.FEET, new ItemStack(Items.IRON_BOOTS));
            }
            case COUREUR -> wear(EquipmentSlot.FEET, new ItemStack(Items.LEATHER_BOOTS));
            case GENERAL -> {
                wear(EquipmentSlot.MAINHAND, new ItemStack(Items.DIAMOND_SWORD));
                wear(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));
                wear(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
                wear(EquipmentSlot.LEGS, new ItemStack(Items.IRON_LEGGINGS));
                wear(EquipmentSlot.FEET, new ItemStack(Items.DIAMOND_BOOTS));
            }
        }
    }

    private void wear(EquipmentSlot slot, ItemStack stack) {
        setItemSlot(slot, stack);
        setDropChance(slot, 0.05F);
    }
}
