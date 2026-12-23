package org.schabi.newpipe.util.dearrow

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Entries below are copied from a real install of the earlier fork, which wrote this format. */
class DeArrowExclusionsTest {
    private val lgr = "youtube.com/channel/uclx053rwzxciywsbetgdkrq\u001Flgr\u001FLGR"
    private val noUrl = "\u001F98demake\u001F98DEMAKE"
    private val exclusions = DeArrowExclusions(setOf("YaTIerMp1d4"), setOf(lgr, noUrl))

    @Test
    fun videoMatchesById() {
        assertTrue(exclusions.isVideoExcluded("YaTIerMp1d4"))
        assertFalse(exclusions.isVideoExcluded("yatiermp1d4"))
        assertFalse(exclusions.isVideoExcluded(null))
    }

    @Test
    fun channelMatchesOnAnyUrlForm() {
        for (url in listOf(
            "https://www.youtube.com/channel/UClx053rWZxCiYWsBETgdKrQ",
            "http://m.youtube.com/channel/UClx053rWZxCiYWsBETgdKrQ/",
            "youtube.com/channel/UClx053rWZxCiYWsBETgdKrQ",
        )) {
            assertTrue(url, exclusions.isChannelExcluded(url, null))
        }
    }

    @Test
    fun channelMatchesOnNameWhenTheRowHasNoUrl() {
        assertTrue(exclusions.isChannelExcluded(null, " lgr "))
        assertTrue(exclusions.isChannelExcluded(null, "98DEMAKE"))
        // The entry without a URL falls back to the name even when the row has one.
        assertTrue(exclusions.isChannelExcluded("https://www.youtube.com/channel/UCx", "98demake"))
    }

    @Test
    fun aSameNamedChannelWithADifferentUrlIsNotExcluded() {
        assertFalse(exclusions.isChannelExcluded("https://www.youtube.com/channel/UCother", "LGR"))
    }

    @Test
    fun otherChannelsAreNotExcluded() {
        assertFalse(exclusions.isChannelExcluded("https://www.youtube.com/channel/UCother", "X"))
        assertFalse(exclusions.isChannelExcluded(null, null))
        assertFalse(exclusions.isChannelExcluded("", ""))
        // An entry with an empty URL field must not match a row with no URL.
        assertFalse(DeArrowExclusions(emptySet(), setOf(noUrl)).isChannelExcluded("", "x"))
    }

    @Test
    fun labelsPreferTheDisplayName() {
        assertEquals("LGR", DeArrowExclusions.channelLabel(lgr))
        assertEquals("lgr", DeArrowExclusions.channelLabel("youtube.com/c/lgr\u001Flgr\u001F"))
        assertEquals("youtube.com/c/lgr", DeArrowExclusions.channelLabel("youtube.com/c/lgr"))
    }
}
