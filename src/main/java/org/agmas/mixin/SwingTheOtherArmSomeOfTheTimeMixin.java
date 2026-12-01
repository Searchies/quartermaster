package org.agmas.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import org.agmas.item.SicklesItem;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntity.class)
public abstract class SwingTheOtherArmSomeOfTheTimeMixin extends Entity {

	public SwingTheOtherArmSomeOfTheTimeMixin(EntityType<?> entityType, Level level) {
		super(entityType, level);
	}

	//? if <26.3 {
	@WrapMethod(method = "swing(Lnet/minecraft/world/InteractionHand;Z)V")
	private void parry(InteractionHand hand, boolean bl, Operation<Void> original) {
	//? } else if >=26.3 {
	/*@WrapMethod(method = "swing")
	private boolean parry(InteractionHand hand, SwingAnimation animation, boolean bl, Operation<Boolean> original) {
	*///? }
		if (getWeaponItem() != null) {
			if (getWeaponItem().getItem() instanceof SicklesItem) {
				//? if >=26.3
				//return
						original.call(Math.random() > 0.5 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND
								//? if >=26.3
								//, animation
								,bl);
			}
		}

		//? if >=26.3
		//return
				original.call(hand
				//? >=26.3
				//,animation
				,bl);
	}
}