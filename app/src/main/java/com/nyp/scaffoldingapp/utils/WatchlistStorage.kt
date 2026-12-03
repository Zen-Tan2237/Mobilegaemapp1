package com.nyp.scaffoldingapp.utils

import android.content.Context

class WatchlistStorage(context : Context) {
	private val preferences = context.getSharedPreferences(
		"fixture_watchlist",
		Context.MODE_PRIVATE
	)

	companion object {
		private const val WATCHLIST_KEY = "saved_fixtures"
	}

	fun load() : Set<String> {
		return preferences.getStringSet(WATCHLIST_KEY, emptySet())?.toSet() ?: emptySet()
	}

	fun save(watchlist: Set<String>) {
		preferences.edit()
			.putStringSet(WATCHLIST_KEY, watchlist.toSet())
			.apply()
	}

}