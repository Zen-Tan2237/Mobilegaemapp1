package com.nyp.scaffoldingapp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nyp.scaffoldingapp.ui.theme.glassSurface

@Composable
fun WatchlistSelector(
	watchlistOnly: Boolean,
	watchlistCount: Int,
	onSelected: (Boolean) -> Unit,
	modifier: Modifier = Modifier
) {
	Row(
		modifier = modifier
			.fillMaxWidth()
			.glassSurface(cornerRadius = 16)
			.padding(4.dp),

		horizontalArrangement = Arrangement.spacedBy(4.dp)
	) {
		WatchlistTab(
			label = "All fixtures",
			selected = !watchlistOnly,
			onClick = { onSelected(false) },
			modifier = Modifier.weight(1f)
		)

		WatchlistTab(
			label = "Watchlist ($watchlistCount)",
			selected = watchlistOnly,
			onClick = { onSelected(true) },
			modifier = Modifier.weight(1f)
		)
	}
}

@Composable
private fun WatchlistTab(
	label: String,
	selected: Boolean,
	onClick: () -> Unit,
	modifier: Modifier = Modifier
) {
	val background by animateColorAsState(
		targetValue = if (selected)
			MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
		else
			Color.Transparent,

		animationSpec = tween(200),
		label = "watchlistBackground"
	)

	val textColour by animateColorAsState(
		targetValue = if (selected)
			MaterialTheme.colorScheme.primary
		else
			MaterialTheme.colorScheme.onSurfaceVariant,

		animationSpec = tween(200),
		label = "watchlistText"
	)

	Box(
		modifier = modifier
			.clip(RoundedCornerShape(12.dp))
			.background(background)
			.clickable(onClick = onClick)
			.height(40.dp),

		contentAlignment = Alignment.Center
	) {
		Text(
			text = label,
			color = textColour,
			style = MaterialTheme.typography.labelLarge,
			fontWeight = if (selected)
				FontWeight.SemiBold
			else
				FontWeight.Normal
		)
	}
}