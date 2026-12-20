package com.lukeneedham.stickerboard.settings

import com.lukeneedham.stickerboard.theme.AppTheme
import androidx.compose.runtime.Composable
import com.lukeneedham.common.ui.DebugTheme
import com.lukeneedham.common.ui.ProvideDebugSettings

/**
 * [ProvideDebugSettings] with the shared library's debug pages themed to match the app's
 * theme. Place it inside the app's theme, since it reads the colours and font from there.
 */
@Composable
fun ProvideAppDebugSettings(content: @Composable () -> Unit) {
	val theme = AppTheme.current
	val colors = theme.colors.app
	ProvideDebugSettings(
		theme = DebugTheme(
			background = colors.background,
			onBackground = colors.text.primary,
			surface = colors.placeholder,
			onSurface = colors.text.secondary,
			primary = colors.button.primary.background,
			onPrimary = colors.button.primary.content,
			outline = colors.border,
			error = colors.status.failed,
			warning = colors.status.warning,
			fontFamily = theme.typefaces.body,
		),
		content = content,
	)
}
