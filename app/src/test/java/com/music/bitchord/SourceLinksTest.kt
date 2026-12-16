package com.music.bitchord

import com.music.bitchord.data.SourceLinks
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SourceLinksTest {

    @Test
    fun `a GitHub repository URL maps to its latest release API`() {
        assertEquals(
            "https://api.github.com/repos/jaewhanseries/ReChord-Play/releases/latest",
            SourceLinks.releaseApiUrl("https://github.com/jaewhanseries/ReChord-Play"),
        )
    }

    @Test
    fun `a trailing slash or git suffix is tolerated`() {
        assertEquals(
            "https://api.github.com/repos/owner/repo/releases/latest",
            SourceLinks.releaseApiUrl("https://github.com/owner/repo/"),
        )
        assertEquals(
            "https://api.github.com/repos/owner/repo/releases/latest",
            SourceLinks.releaseApiUrl("https://github.com/owner/repo.git"),
        )
    }

    @Test
    fun `anything that is not a GitHub owner and repo is refused`() {
        assertNull(SourceLinks.releaseApiUrl(""))
        assertNull(SourceLinks.releaseApiUrl("https://example.com/owner/repo"))
        assertNull(SourceLinks.releaseApiUrl("https://github.com/owner"))
        assertNull(SourceLinks.releaseApiUrl("https://github.com/owner/repo/extra"))
        assertNull(SourceLinks.releaseApiUrl("https://github.com//repo"))
        assertNull(SourceLinks.releaseApiUrl("https://github.com/owner/repo with spaces"))
    }

    @Test
    fun `this build's links point at this build's repository`() {
        assertEquals(BuildConfig.SOURCE_REPO_URL, SourceLinks.repoUrl)
        assertEquals("${SourceLinks.repoUrl}/blob/main/LICENSE", SourceLinks.licenseUrl)
        assertEquals("${SourceLinks.repoUrl}/blob/main/NOTICE", SourceLinks.noticeUrl)
        assertEquals("${SourceLinks.repoUrl}/releases", SourceLinks.releasesUrl)
    }
}
