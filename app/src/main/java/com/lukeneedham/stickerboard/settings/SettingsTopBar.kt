@file:OptIn(ExperimentalMaterial3Api::class)

package com.lukeneedham.stickerboard.settings

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.lukeneedham.stickerboard.theme.AppTheme
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.lukeneedham.stickerboard.R

/** The back-button top bar shared by every non-root page in the settings app. */
@Composable
fun SettingsTopBar(
	title: String,
	onBack: () -> Unit,
	modifier: Modifier = Modifier,
	actions: @Composable RowScope.() -> Unit = {},
) {
	TopAppBar(
		modifier = modifier,
		title = { Text(text = title, fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold) },
		navigationIcon = {
			IconButton(onClick = onBack) {
				Icon(
					painter = painterResource(R.drawable.ic_back),
					contentDescription = stringResource(R.string.back_button),
					tint = AppTheme.current.colors.app.text.primary,
				)
			}
		},
		actions = actions,
		colors = TopAppBarDefaults.topAppBarColors(
			containerColor = AppTheme.current.colors.app.background,
			titleContentColor = AppTheme.current.colors.app.text.primary,
			navigationIconContentColor = AppTheme.current.colors.app.text.primary,
			actionIconContentColor = AppTheme.current.colors.app.text.primary,
		),
	)
}
