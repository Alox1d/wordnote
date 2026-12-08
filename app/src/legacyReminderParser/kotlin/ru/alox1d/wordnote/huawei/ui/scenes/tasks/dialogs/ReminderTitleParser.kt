package ru.alox1d.wordnote.huawei.ui.scenes.tasks.dialogs

import android.content.Context
import com.huawei.wordnote.domain.services.dateparser.ParsedDate

@Suppress("UNUSED_PARAMETER")
internal fun parseReminderTitle(text: String, context: Context, timeZoneId: String): ReminderTitleDraft? {
    ParsedDate.prepareParse(context)
    val match = ParsedDate.parseDate(text).firstOrNull() ?: return null
    return ReminderTitleDraft(match.string as CharSequence, match.valueOf().target_date.timeInMillis)
}
