package com.music.bitchord.data

import com.music.bitchord.BuildConfig

/**
 * The one place every link to this project's own repository is built from.
 *
 * The repository URL comes from `BuildConfig.SOURCE_REPO_URL` (set in
 * `app/build.gradle.kts` and `tv/build.gradle.kts`, overridable with a
 * `SOURCE_REPO_URL` line in `local.properties`), so a fork keeps its updater,
 * its Settings colophon, its Credits source links and its Discord button
 * pointing at its own releases instead of the upstream project's.
 *
 * Upstream credit links (BitChord, Mochy Music, Auris) are deliberately not
 * built here: they point at their own authors' repositories.
 */
object SourceLinks {

    /** The repository this build publishes its releases and source from, without a trailing slash. */
    val repoUrl: String get() = BuildConfig.SOURCE_REPO_URL.trim().trimEnd('/')

    /** `main` branch file links, for the license, notice and maintainers documents. */
    val licenseUrl: String get() = "$repoUrl/blob/main/LICENSE"
    val noticeUrl: String get() = "$repoUrl/blob/main/NOTICE"
    val maintainersUrl: String get() = "$repoUrl/blob/main/MAINTAINERS.md"

    /** The releases page, used as the fallback when a release carries no APK. */
    val releasesUrl: String get() = "$repoUrl/releases"

    /**
     * GitHub's "latest release" API endpoint for [repoUrl], or null when the
     * URL is not a `github.com/owner/repo` address. Null means the in-app
     * updater has nothing it can poll safely — it stays quiet rather than
     * querying a repository that is not this build's.
     */
    val latestReleaseApiUrl: String? get() = releaseApiUrl(repoUrl)

    /**
     * Derives `https://api.github.com/repos/<owner>/<repo>/releases/latest`
     * from a GitHub repository URL. Accepts a trailing slash and a `.git`
     * suffix; anything that is not exactly one owner and one repository name
     * on github.com returns null.
     */
    internal fun releaseApiUrl(repo: String): String? {
        val trimmed = repo.trim().trimEnd('/').removeSuffix(".git").trimEnd('/')
        val prefix = "https://github.com/"
        if (!trimmed.startsWith(prefix, ignoreCase = true)) return null
        val parts = trimmed.substring(prefix.length).split('/')
        if (parts.size != 2) return null
        val owner = parts[0]
        val name = parts[1]
        if (!OWNER_PATTERN.matches(owner) || !REPO_PATTERN.matches(name)) return null
        return "https://api.github.com/repos/$owner/$name/releases/latest"
    }

    // GitHub user/org logins: letters, digits and hyphens, never only hyphens.
    private val OWNER_PATTERN = Regex("^[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?$")

    // Repository names: letters, digits, hyphens, underscores and dots.
    private val REPO_PATTERN = Regex("^[A-Za-z0-9._-]+$")
}
