package io.ejekta.bountiful.kambrik.bridge

import io.ejekta.bountiful.kambrik.Kambrik
import io.ejekta.bountiful.kambrik.neoforge.bridge.KambrikSharedApiForge

// 直接绑定内联 NeoForge 桥接实现，避免与外部 Kambrik 的 ServiceLoader 产生冲突。
val Kambridge: KambrikSharedApi by lazy {
    KambrikSharedApiForge().also {
        Kambrik.Logger.debug("Created embedded Kambrik API For: ${it.platform}")
    }
}