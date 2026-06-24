// Defensive Programming — Anti-Patterns

// --- Assertions ---

fun processOrderBad(items: List<Item>): BigDecimal {
    return items.fold(BigDecimal.ZERO) { sum, item -> sum + item.price }
    // No assertions on empty items, positive prices, or positive total
}

// --- Readability ---

// Abbreviated names, no units
fun calc(a: List<Long>, b: List<Long>): Long {
    var x = 0L
    for (i in a.indices) {
        x += a[i] - b[i]
    }
    return x
}
// What does this calculate? What are the units?

// Compound condition — loses precision on failure
fun processOrderBad2(items: List<Item>) {
    require(items.isNotEmpty() && items.all { it.price > BigDecimal.ZERO })
    // If this fails, which condition was violated?
}

// --- Error Handling ---

// Catching everything
suspend fun fetchUserBad(id: String): User? {
    return try {
        api.getUser(id)
    } catch (e: Exception) {
        // Swallows all errors — network, auth, validation, bugs
        null
    }
}

// --- Exhaustiveness ---

// No else branch on non-exhaustive when
sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Rect(val width: Double, val height: Double) : Shape()
}

fun areaBad(shape: Shape): Double = when (shape) {
    is Shape.Circle -> Math.PI * shape.radius * shape.radius
    is Shape.Rect -> shape.width * shape.height
    // Adding Triangle will compile silently (if when is not exhaustive)
}.let { it ?: error("unreachable") }
// Better: let the compiler enforce exhaustiveness
