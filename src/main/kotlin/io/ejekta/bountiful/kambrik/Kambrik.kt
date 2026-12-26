package io.ejekta.bountiful.kambrik

import io.ejekta.bountiful.kambrik.command.KambrikCommandApi
import io.ejekta.bountiful.kambrik.criterion.KambrikCriterionApi
import io.ejekta.bountiful.kambrik.ext.Identifier
import io.ejekta.bountiful.kambrik.file.KambrikFileApi
import io.ejekta.bountiful.kambrik.logging.KambrikLoggingApi
import io.ejekta.bountiful.kambrik.message.KambrikMessageApi
import io.ejekta.bountiful.kambrik.serial.KambrikSerialApi
import io.ejekta.bountiful.kambrik.structure.KambrikStructureApi
import net.minecraft.resources.Identifier
import org.apache.logging.log4j.LogManager

object Kambrik {

    const val ID = "kambrik"

    fun idOf(unique: String) = Identifier(ID, unique)

    val Logger = LogManager.getLogger("Kambrik")

    val Criterion: KambrikCriterionApi by lazy {
        KambrikCriterionApi()
    }

    val Command: KambrikCommandApi by lazy {
        KambrikCommandApi()
    }

    val Structure: KambrikStructureApi by lazy {
        KambrikStructureApi()
    }

    val File: KambrikFileApi by lazy {
        KambrikFileApi()
    }

    val Logging: KambrikLoggingApi by lazy {
        KambrikLoggingApi()
    }

    val Message: KambrikMessageApi by lazy {
        KambrikMessageApi()
    }

    val Serial: KambrikSerialApi by lazy {
        KambrikSerialApi()
    }

}
