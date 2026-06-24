// Defensive Programming — Correct Patterns

// --- Assertions ---

data class Item(val price: BigDecimal)

fun processOrder(items: List<Item>): BigDecimal {
    require(items.isNotEmpty()) { "order must have items" }

    val total = items.fold(BigDecimal.ZERO) { sum, item ->
        require(item.price > BigDecimal.ZERO) { "price must be positive" }
        sum + item.price
    }

    check(total > BigDecimal.ZERO) { "total must be positive" }
    return total
}

// --- Readability ---

// 70-line limit, camelCase, units in names
data class LatencyStats(val maxMs: Long, val minMs: Long)

fun computeLatencyStats(timestampsMs: List<Long>): LatencyStats {
    require(timestampsMs.isNotEmpty())

    var maxMs = timestampsMs[0]
    var minMs = timestampsMs[0]

    for (t in timestampsMs) {
        if (t > maxMs) maxMs = t
        if (t < minMs) minMs = t
    }

    return LatencyStats(maxMs, minMs)
}

// --- Error Handling ---

sealed class Result<out T> {
    data class Success<T>(val value: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
}

fun divide(a: Int, b: Int): Result<Int> {
    return if (b == 0) {
        Result.Error("division by zero")
    } else {
        Result.Success(a / b)
    }
}

// --- Exhaustiveness ---

sealed class HttpMethod {
    data object Get : HttpMethod()
    data object Post : HttpMethod()
    data object Put : HttpMethod()
    data object Delete : HttpMethod()
}

fun methodColor(method: HttpMethod): String = when (method) {
    is HttpMethod.Get -> "blue"
    is HttpMethod.Post -> "green"
    is HttpMethod.Put -> "orange"
    is HttpMethod.Delete -> "red"
    // No else branch — compiler errors if a variant is added
}
