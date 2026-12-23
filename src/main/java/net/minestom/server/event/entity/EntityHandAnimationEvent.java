package net.minestom.server.event.entity;

import net.minestom.server.entity.LivingEntity;
import net.minestom.server.entity.PlayerHand;
import net.minestom.server.event.trait.CancellableEvent;
import net.minestom.server.event.trait.EntityEvent;
import net.minestom.server.item.component.SwingAnimation;

//  Voxelite--

/**
 * Called when a {@link LivingEntity} is about to execute a {@code hand-swing} animation.
 * See {@link LivingEntity#swingMainHand()} and {@link LivingEntity#swingOffHand()} and it's related functions.
 * <p></p>
 * If {@code cancelled} flag is {@code true}, the animation will not process.
 */
public class EntityHandAnimationEvent implements EntityEvent, CancellableEvent {

    private final LivingEntity livingEntity;
    private final boolean hand;                     // true = mainHand,     false = offHand
    private final SwingAnimation.Type swingType;

    private boolean cancelled;

    public EntityHandAnimationEvent(final LivingEntity livingEntity, final boolean hand, final SwingAnimation.Type swingType) {
        this.livingEntity = livingEntity;
        this.hand = hand;
        this.swingType = swingType;
    }

    public EntityHandAnimationEvent(final LivingEntity livingEntity, final PlayerHand playerHand, final SwingAnimation.Type swingType) {
        this(livingEntity, playerHand == PlayerHand.MAIN, swingType);
    }

    public boolean isMainHand() {
        return this.hand;
    }

    public boolean isOffHand() {
        return !this.hand;
    }

    public PlayerHand handAnimationType() {
        return this.hand ? PlayerHand.MAIN : PlayerHand.OFF;
    }

    public SwingAnimation.Type getSwingType() {
        return this.swingType;
    }

    @Override
    public LivingEntity getEntity() {
        return this.livingEntity;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
