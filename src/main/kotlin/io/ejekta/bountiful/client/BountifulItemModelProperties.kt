package io.ejekta.bountiful.client

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import io.ejekta.bountiful.content.BountifulContent
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.ItemDisplayContext
import net.minecraft.world.item.ItemStack

/**
 * 26.1.2 物品模型选择属性：按悬赏单稀有度切换 common / uncommon / rare / epic 模型。
 */
class BountyRarityProperty : SelectItemModelProperty<String> {
    override fun get(
        stack: ItemStack,
        level: ClientLevel?,
        owner: LivingEntity?,
        seed: Int,
        displayContext: ItemDisplayContext
    ): String {
        return stack[BountifulContent.BOUNTY_INFO]?.rarity?.name?.lowercase() ?: "common"
    }

    override fun valueCodec(): Codec<String> = Codec.STRING

    override fun type(): SelectItemModelProperty.Type<out SelectItemModelProperty<String>, String> = TYPE

    companion object {
        val TYPE: SelectItemModelProperty.Type<BountyRarityProperty, String> =
            SelectItemModelProperty.Type.create(MapCodec.unit(BountyRarityProperty()), Codec.STRING)
    }
}

/**
 * 26.1.2 物品模型条件属性：判断法令是否已揭示（存在非空法令集合）。
 */
class DecreeKnownProperty : ConditionalItemModelProperty {
    override fun get(
        stack: ItemStack,
        level: ClientLevel?,
        owner: LivingEntity?,
        seed: Int,
        displayContext: ItemDisplayContext
    ): Boolean {
        return stack[BountifulContent.DECREE_DATA]?.ids?.isNotEmpty() == true
    }

    override fun type(): MapCodec<out ConditionalItemModelProperty> = MAP_CODEC

    companion object {
        val MAP_CODEC: MapCodec<DecreeKnownProperty> = MapCodec.unit(DecreeKnownProperty())
    }
}
