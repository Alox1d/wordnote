@file:OptIn(kotlin.time.ExperimentalTime::class)

package ru.alox1d.wordnote.huawei.ui.scenes.tasks.dialogs

import android.content.Context
import io.github.alox1d.dateparser.DateParser
import kotlinx.datetime.TimeZone
import kotlin.time.Clock

private val reminderDateParser = DateParser()

@Suppress("UNUSED_PARAMETER")
internal fun parseReminderTitle(text: String, context: Context, timeZoneId: String): ReminderTitleDraft? {
    val now = Clock.System.now()
    val match = reminderDateParser.parse(text, reference = now, timeZone = TimeZone.of(timeZoneId))
        .singleOrNull() ?: return null
    if (match.endInstant != null || match.recurrence != null) return null

    val epochMinute = match.instant.toEpochMilliseconds().floorDiv(60_000L)
    if (epochMinute <= now.toEpochMilliseconds().floorDiv(60_000L)) return null

    val title = match.remainingText.trim().takeIf { it.isNotEmpty() } ?: return null
    return ReminderTitleDraft(title, epochMinute * 60_000L)
}
