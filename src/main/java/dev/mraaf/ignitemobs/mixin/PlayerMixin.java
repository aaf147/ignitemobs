package dev.mraaf.ignitemobs.mixin;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {
	@Inject(at = @At("HEAD"), method = "interactOn", cancellable = true)
	private void ignitemobs$onInteractOn(final Entity entity, final InteractionHand hand, final Vec3 location, final CallbackInfoReturnable<InteractionResult> cir) {
		Player player = (Player) (Object) this;
		Level level = entity.level();
		ItemStack stack = player.getItemInHand(hand);
		int igniteSeconds = dev.mraaf.ignitemobs.Config.IGNITE_SECONDS;
		if (!level.isClientSide() && (stack.is(Items.FLINT_AND_STEEL) || stack.is(Items.FIRE_CHARGE)) && !entity.fireImmune() && !entity.isInWater() && entity instanceof LivingEntity && !entity.isOnFire()) {
			if (entity instanceof Creeper) return;
			entity.igniteForSeconds(igniteSeconds);
			if (entity instanceof NeutralMob neutralMob) {
				neutralMob.setPersistentAngerTarget(EntityReference.of(player));
				neutralMob.startPersistentAngerTimer();
			}
			if (stack.is(Items.FIRE_CHARGE)) {
				level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1.0F, (level.getRandom().nextFloat() - level.getRandom().nextFloat()) * 0.2F + 1.0F);
				if (!player.isCreative()) {
					stack.shrink(1);
				}
			} else {
				stack.hurtAndBreak(1, player, hand);
				level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.FLINTANDSTEEL_USE, SoundSource.PLAYERS, 1.0F, level.getRandom().nextFloat() * 0.4F + 0.8F);
			}

		} else {
			return;
		}
		player.swing(hand, SwingAnimation.DEFAULT, true);
		cir.setReturnValue(InteractionResult.SUCCESS);
	}
}