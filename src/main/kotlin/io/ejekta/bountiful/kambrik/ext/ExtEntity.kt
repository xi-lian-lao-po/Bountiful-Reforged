package io.ejekta.bountiful.kambrik.ext

import net.minecraft.world.entity.LivingEntity

fun LivingEntity.healFully() {
    heal(maxHealth - health)
}