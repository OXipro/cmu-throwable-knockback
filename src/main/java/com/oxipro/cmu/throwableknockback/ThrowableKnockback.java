package com.oxipro.cmu.throwableknockback;

import org.bukkit.entity.Egg;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class ThrowableKnockback implements Listener {

    private final double horizontal;
    private final double vertical;

    public ThrowableKnockback() {
        this(0.6, 0.35);
    }

    public ThrowableKnockback(double horizontal, double vertical) {
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    @EventHandler
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof LivingEntity)) return;
        if (!(event.getDamager() instanceof Snowball) && !(event.getDamager() instanceof Egg)) return;

        LivingEntity target = (LivingEntity) event.getEntity();
        Projectile projectile = (Projectile) event.getDamager();

        Vector velocity = projectile.getVelocity();
        if (velocity.lengthSquared() == 0) return;

        Vector direction = velocity.normalize();
        Vector knockback = direction.multiply(horizontal);
        knockback.setY(vertical);

        target.setVelocity(target.getVelocity().add(knockback));
    }
}