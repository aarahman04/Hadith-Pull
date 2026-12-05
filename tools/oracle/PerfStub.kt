// SearchEngine wraps search in the Android trace section; the oracle runs it plain.
package online.hadithpull.app.perf
inline fun <T> trace(@Suppress("UNUSED_PARAMETER") name: String, block: () -> T): T = block()
