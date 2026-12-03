package com.nyp.scaffoldingapp.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.provider.CalendarContract
import android.widget.Toast

object CalendarHelper {
	private const val MATCH_DURATION_MS = 120 * 60 * 1000L

	fun addEvent(
		context: Context,
		title : String,
		description: String,
		location: String,
		startTime: Long,
		endTime: Long = startTime + MATCH_DURATION_MS
	)
	{
		val intent = Intent(Intent.ACTION_INSERT).apply {

			data = CalendarContract.Events.CONTENT_URI

			putExtra(CalendarContract.Events.TITLE, title)
			putExtra(CalendarContract.Events.DESCRIPTION, description)
			putExtra(CalendarContract.Events.EVENT_LOCATION, location)

			putExtra(
				CalendarContract.EXTRA_EVENT_BEGIN_TIME,
				startTime
			)

			putExtra(
				CalendarContract.EXTRA_EVENT_END_TIME,
				endTime
			)
		}

		try {
			context.startActivity(intent)
		}
		catch (e: ActivityNotFoundException)
		{
			Toast.makeText(
				context,
				"No calendar application installed",
				Toast.LENGTH_SHORT
			).show()
		}
	}
}