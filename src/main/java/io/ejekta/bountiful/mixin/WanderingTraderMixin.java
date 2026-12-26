package io.ejekta.bountiful.mixin;

import io.ejekta.bountiful.content.BountifulContent;
import io.ejekta.bountiful.content.villager.DecreeTradeFactory;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 适配 26.1.2 移除 WandererTradesEvent 后的流浪商人动态法令交易注入。
 */
@Mixin(WanderingTrader.class)
public class WanderingTraderMixin {
    @Inject(method = "updateTrades", at = @At("TAIL"))
    private void bo_addDecreeTrade(ServerLevel level, CallbackInfo ci) {
        if (BountifulContent.INSTANCE.getDecrees().isEmpty()) {
            return;
        }
        WanderingTrader self = (WanderingTrader) (Object) this;
        MerchantOffer offer = DecreeTradeFactory.INSTANCE.createOffer(self, self.getRandom());
        if (offer != null) {
            self.getOffers().add(offer);
        }
    }
}
