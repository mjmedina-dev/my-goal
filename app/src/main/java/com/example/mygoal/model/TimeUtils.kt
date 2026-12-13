package com.example.mygoal.model

import android.content.Context
import android.text.format.DateFormat
import android.text.format.DateUtils
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/** Calendar-based helpers (no java.time, so no desugaring is needed on minSdk 24). */
object TimeUtils {
    private val utc: TimeZone = TimeZone.getTimeZone("UTC")

    fun nextRoundHour(now: Long = System.currentTimeMillis()): Long =
        Calendar.getInstance().apply {
            timeInMillis = now
            add(Calendar.HOUR_OF_DAY, 1)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    /** Today (+[dayOffset]) at [hour]:[minute], local time. */
    fun dayAt(dayOffset: Int, hour: Int, minute: Int = 0): Long =
        Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, dayOffset)
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    fun plusMinutesRounded(minutes: Int): Long =
        Calendar.getInstance().apply {
            add(Calendar.MINUTE, minutes)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    fun plusDaysSameTime(millis: Long, days: Int): Long =
        Calendar.getInstance().apply {
            timeInMillis = millis
            add(Calendar.DAY_OF_YEAR, days)
        }.timeInMillis

    /** Material DatePicker works in UTC-midnight millis. */
    fun toUtcDateMillis(localMillis: Long): Long {
        val local = Calendar.getInstance().apply { timeInMillis = localMillis }
        return Calendar.getInstance(utc).apply {
            clear()
            set(local.get(Calendar.YEAR), local.get(Calendar.MONTH), local.get(Calendar.DAY_OF_MONTH))
        }.timeInMillis
    }

    fun todayUtcDateMillis(): Long = toUtcDateMillis(System.currentTimeMillis())

    /** Keeps the local time of [localMillis] but moves it to the date picked in UTC millis. */
    fun withUtcDate(localMillis: Long, utcDateMillis: Long): Long {
        val picked = Calendar.getInstance(utc).apply { timeInMillis = utcDateMillis }
        return Calendar.getInstance().apply {
            timeInMillis = localMillis
            set(Calendar.YEAR, picked.get(Calendar.YEAR))
            set(Calendar.MONTH, picked.get(Calendar.MONTH))
            set(Calendar.DAY_OF_MONTH, picked.get(Calendar.DAY_OF_MONTH))
        }.timeInMillis
    }

    fun withTime(localMillis: Long, hour: Int, minute: Int): Long =
        Calendar.getInstance().apply {
            timeInMillis = localMillis
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    fun hourOf(millis: Long): Int = Calendar.getInstance().apply { timeInMillis = millis }.get(Calendar.HOUR_OF_DAY)
    fun minuteOf(millis: Long): Int = Calendar.getInstance().apply { timeInMillis = millis }.get(Calendar.MINUTE)

    fun formatTime(context: Context, millis: Long): String =
        DateFormat.getTimeFormat(context).format(Date(millis))

    /** "Today", "Tomorrow", or e.g. "Sat, Nov 21, 2026". */
    fun formatDay(millis: Long): String = when {
        DateUtils.isToday(millis) -> "Today"
        DateUtils.isToday(millis - DateUtils.DAY_IN_MILLIS) -> "Tomorrow"
        DateUtils.isToday(millis + DateUtils.DAY_IN_MILLIS) -> "Yesterday"
        else -> SimpleDateFormat("EEE, MMM d, yyyy", Locale.getDefault()).format(Date(millis))
    }

    fun formatDayTime(context: Context, millis: Long): String =
        "${formatDay(millis)}, ${formatTime(context, millis)}"
}
