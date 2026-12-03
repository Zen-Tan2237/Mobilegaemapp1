package com.nyp.scaffoldingapp.ui.pages

import android.app.Application
import com.nyp.scaffoldingapp.data.model.FootballMatch
import com.nyp.scaffoldingapp.data.repository.ApiMatchRepository
import com.nyp.scaffoldingapp.utils.WatchlistStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

class ScheduleViewModel(application: Application) : MatchListViewModel<FootballMatch>(
	fetchMatches = {
		ApiMatchRepository().getUpcomingMatches()
	}
)
{
	companion object {
		val Factory = viewModelFactory {
			initializer {
				val application = checkNotNull(this[APPLICATION_KEY])
				ScheduleViewModel(application)
			}
		}
	}
	private val storage = WatchlistStorage(application)

	private val _watchlist = MutableStateFlow(storage.load())

	val watchlist = _watchlist.asStateFlow()

	fun toggleWatchlist(matchId: String) {

		val current = _watchlist.value

		val updated = if (matchId in current) {
			current - matchId
		} else {
			current + matchId
		}

		_watchlist.value = updated

		storage.save(updated)
	}

	fun isInWatchlist(matchId: String): Boolean {
		return matchId in _watchlist.value
	}
}