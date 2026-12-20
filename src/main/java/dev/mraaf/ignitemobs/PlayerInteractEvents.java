package dev.mraaf.ignitemobs;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = IgniteMobs.MODID)
public class PlayerInteractEvents {
    @SubscribeEvent
    public static void onPlayerInteract(PlayerInteractEvent.EntityInteract event) {
        Entity target = event.getTarget();
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        Level level = event.getLevel();
        int igniteSeconds = Config.IGNITE_SECONDS.get();
        if (!level.isClientSide() && (stack.is(Items.FLINT_AND_STEEL) || stack.is(Items.FIRE_CHARGE)) && !target.fireImmune() && !target.isInWater() && target instanceof LivingEntity && !target.isOnFire()) {
            if (target instanceof Creeper) return;
            target.setSecondsOnFire(igniteSeconds);
            if (target instanceof NeutralMob neutralMob) {
                neutralMob.setPersistentAngerTarget(player.getUUID());
                neutralMob.startPersistentAngerTimer();
            }
            if (stack.is(Items.FIRE_CHARGE)) {
                level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1.0F, (level.getRandom().nextFloat() - level.getRandom().nextFloat()) * 0.2F + 1.0F);
                if (!player.isCreative()) {
                    stack.shrink(1);
                }
            } else {
                stack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(event.getHand()));
                level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.FLINTANDSTEEL_USE, SoundSource.PLAYERS, 1.0F, level.getRandom().nextFloat() * 0.4F + 0.8F);
            }

        } else {
            return;
        }
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}

