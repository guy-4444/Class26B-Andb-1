package com.guy.common

import java.util.Locale
import kotlin.math.abs

fun Number.toCompactString(): String {
    val value = this.toDouble()
    val absValue = abs(value)

    return when {
        absValue >= 1_000_000_000 -> (value / 1_000_000_000).formatCompact("b")
        absValue >= 1_000_000 -> (value / 1_000_000).formatCompact("m")
        absValue >= 1_000 -> (value / 1_000).formatCompact("k")
        else -> value.formatWithoutTrailingZero()
    }
}

private fun Double.formatCompact(suffix: String): String {
    return formatWithoutTrailingZero() + suffix
}

private fun Double.formatWithoutTrailingZero(): String {
    return if (this % 1.0 == 0.0) {
        this.toLong().toString()
    } else {
        String.format(Locale.US, "%.1f", this)
            .removeSuffix(".0")
    }
}