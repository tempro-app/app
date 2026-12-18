package io.github.temproapp.shared

/**
 * A `MAJOR.MINOR.PATCH` version as published by tempro servers in `/v1/meta`
 * and in `min_client_version`. Pre-release and build suffixes are not used
 * by tempro and are rejected.
 */
data class SemanticVersion(
    val major: Int,
    val minor: Int,
    val patch: Int,
) : Comparable<SemanticVersion> {

    init {
        require(major >= 0 && minor >= 0 && patch >= 0) { "Version components must be non-negative" }
    }

    override fun compareTo(other: SemanticVersion): Int =
        compareValuesBy(this, other, SemanticVersion::major, SemanticVersion::minor, SemanticVersion::patch)

    override fun toString(): String = "$major.$minor.$patch"

    companion object {
        /** Parses `1.4.0`; returns `null` for anything else. */
        fun parseOrNull(text: String): SemanticVersion? {
            val parts = text.trim().split('.')
            if (parts.size != 3) return null
            val numbers = parts.map { part ->
                if (part.isEmpty() || part.any { !it.isDigit() }) return null
                part.toIntOrNull() ?: return null
            }
            return SemanticVersion(numbers[0], numbers[1], numbers[2])
        }
    }
}

/** Whether this app version may talk to a server that requires [minClientVersion]. */
fun SemanticVersion.satisfies(minClientVersion: SemanticVersion): Boolean = this >= minClientVersion
