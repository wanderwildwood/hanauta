package com.wanderwildwood.hanauta.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mudita.mmd.components.text.TextMMD
import com.wanderwildwood.hanauta.R
import com.wanderwildwood.hanauta.music.Key
import com.wanderwildwood.hanauta.music.Note
import com.wanderwildwood.hanauta.music.NoteNames

/** What the place under the bars line keeps, picked or not, so the roll does not jump. */
private val UNDER_ROLL = 156.dp

/**
 * Between the arrows: the bars on the page, or, with a note picked, which note it is and how
 * long. A screen reader also hears where the note starts.
 */
@Composable
internal fun BarsOrNote(bars: String, note: Note?, key: Key, beatsPerBar: Int, modifier: Modifier = Modifier) {
    if (note == null) {
        TextMMD(text = bars, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, modifier = modifier)
        return
    }
    val context = LocalContext.current
    val name = NoteNames.name(note.pitch, key)
    val text = stringResource(R.string.take_selected_length, name, Words.length(context, note.length))
    val (bar, beat) = Words.place(note.start, beatsPerBar)
    val spoken = text + ". " + stringResource(R.string.take_selected, name, bar, beat)
    TextMMD(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = modifier.testTag("selected").semantics { contentDescription = spoken },
    )
}

/**
 * Under the bars line. With a note picked, the [tools] that change it. With none, how to pick
 * one, Undo alone while there is something to take back, and the take's key and tempo, which
 * opens its settings.
 */
@Composable
internal fun UnderRoll(
    picked: Boolean,
    empty: Boolean,
    canUndo: Boolean,
    onUndo: () -> Unit,
    settings: String,
    onSettings: () -> Unit,
    tools: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().heightIn(min = UNDER_ROLL).padding(top = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = if (picked) Arrangement.Top else Arrangement.SpaceEvenly,
    ) {
        if (picked) {
            tools()
        } else {
            // With every note deleted the roll's own place says so, and there is none to press.
            if (!empty) {
                TextMMD(
                    text = stringResource(R.string.take_none_selected),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.testTag("selected"),
                )
            }
            if (canUndo) {
                Row(Modifier.width(120.dp)) { Tool(stringResource(R.string.edit_undo), true, "undo", onClick = onUndo) }
            }
            TextMMD(
                text = settings,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable(onClick = onSettings).wrapContentHeight(Alignment.CenterVertically),
            )
        }
    }
}
