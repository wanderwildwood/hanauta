package com.wanderwildwood.hanauta.ui

import com.wanderwildwood.hanauta.music.PPQ
import org.junit.Assert.assertEquals
import org.junit.Test

class WordsTest {
    @Test
    fun aLengthIsWholeBeatsAndAPart() {
        assertEquals(0 to "½", Words.beats(PPQ / 2))
        assertEquals(1 to "", Words.beats(PPQ))
        assertEquals(1 to "½", Words.beats(PPQ * 3 / 2))
        assertEquals(2 to "", Words.beats(PPQ * 2))
        assertEquals(0 to "⅓", Words.beats(PPQ / 3))
        assertEquals(0 to "¼", Words.beats(PPQ / 4))
    }
}
