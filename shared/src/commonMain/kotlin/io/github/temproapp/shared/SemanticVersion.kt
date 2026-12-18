package io.github.temproapp.shared

/**
 * A `MAJOR.MINOR.PATCH` version, as used for tempro server and app releases.
 * Pre-release and build suffixes are not used by tempro and are rejected.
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
        /**
         * Parses `1.4.0`; returns `null` for anything else. As in SemVer, each
         * component is ASCII digits only, without leading zeros.
         */
        fun parseOrNull(text: String): SemanticVersion? {
            val parts = text.trim().split('.')
            if (parts.size != 3) return null
            val numbers = parts.map { part ->
                if (part.isEmpty() || part.any { it !in '0'..'9' }) return null
                if (part.length > 1 && part.startsWith('0')) return null
                part.toIntOrNull() ?: return null
            }
            return SemanticVersion(numbers[0], numbers[1], numbers[2])
        }
    }
}

/** Whether this app version may talk to a server that requires [minClientVersion]. */
fun SemanticVersion.satisfies(minClientVersion: SemanticVersion): Boolean = this >= minClientVersion
