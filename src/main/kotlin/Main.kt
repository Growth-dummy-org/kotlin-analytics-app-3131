// Kotlin analytics application (build variant 5)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Analytics(val id: Int, val name: String, val tags: String? = null)

fun main() {
    val items = mutableListOf<Analytics>()
    items.add(Analytics(1, "first"))

    val first: Analytics? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
