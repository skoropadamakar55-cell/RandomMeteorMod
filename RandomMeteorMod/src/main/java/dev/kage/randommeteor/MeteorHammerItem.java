package dev.kage.randommeteor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class MeteorHammerItem extends Item {
    public MeteorHammerItem(Settings settings) {
        super(settings.sword(ToolMaterials.NETHERITE, 9.0F, -3.2F));
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient) {
            Box area = user.getBoundingBox().expand(5.0, 2.0, 5.0);
            for (LivingEntity target : world.getEntitiesByClass(
                    LivingEntity.class, area,
                    entity -> entity != user && entity.isAlive())) {
                target.takeKnockback(1.8, user.getX() - target.getX(), user.getZ() - target.getZ());
                target.damage(user.getDamageSources().playerAttack(user), 6.0F);
            }
            user.getItemCooldownManager().set(this, 100);
            user.getStackInHand(hand).damage(1, user);
        }
        return ActionResult.SUCCESS;
    }
}
