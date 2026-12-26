package io.ejekta.bountiful.kambrik.logging

import io.ejekta.bountiful.kambrik.Kambrik
import net.minecraft.resources.Identifier

data class KambrikMarker(val id: Identifier) {
    companion object {
        val Rendering = KambrikMarker(Kambrik.idOf("rendering"))
        val NBT = KambrikMarker(Kambrik.idOf("nbt"))
    }
}