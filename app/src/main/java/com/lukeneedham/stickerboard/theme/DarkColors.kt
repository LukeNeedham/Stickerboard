package com.lukeneedham.stickerboard.theme

import androidx.compose.ui.graphics.Color

internal val DarkColors = Color(0xFFDDE4E2).let { ink ->
	AppThemeValues.Colors(
		app = AppThemeValues.Colors.App(
			background = Color(0xFF0E1514),
			text = AppThemeValues.Colors.App.Text(
				primary = ink,
				secondary = Color(0xFFBFC9C7),
			),
			card = AppThemeValues.Colors.App.Card(
				background = Color(0xFF151C1B),
				text = ink,
			),
			placeholder = Color(0xFF3F4948),
			accent = Color(0xFF83D4D3),
			border = Color(0xFF899391),
			status = AppThemeValues.Colors.App.Status(
				failed = Color(0xFFFFB4AB),
				warning = Color(0xFFEFB8C8),
			),
			scrim = Color(0x52000000),
			button = AppThemeValues.Colors.App.Button(
				primary = AppThemeValues.Colors.App.Button.Style(
					background = Color(0xFF83D4D3),
					content = Color(0xFF00373A),
					disabledBackground = ink.copy(alpha = 0.12f),
					disabledContent = ink.copy(alpha = 0.38f),
				),
				secondary = AppThemeValues.Colors.App.Button.Style(
					background = Color(0xFF324B4B),
					content = Color(0xFFCCE8E7),
					disabledBackground = ink.copy(alpha = 0.12f),
					disabledContent = ink.copy(alpha = 0.38f),
				),
				text = AppThemeValues.Colors.App.Button.Style(
					background = Color.Transparent,
					content = Color(0xFF83D4D3),
					disabledBackground = Color.Transparent,
					disabledContent = ink.copy(alpha = 0.38f),
				),
				destructive = AppThemeValues.Colors.App.Button.Style(
					background = Color.Transparent,
					content = Color(0xFFFFB4AB),
					disabledBackground = Color.Transparent,
					disabledContent = ink.copy(alpha = 0.38f),
				),
			),
		),
		keyboard = AppThemeValues.Colors.Keyboard(
			background = Color(0xFF191C1B),
			text = Color(0xFFE0E3E1),
			accent = AppThemeValues.Colors.Keyboard.Accent(
				background = Color(0xFF0FA3A2),
				text = Color(0xFFE6E6E6),
			),
			pullHandle = Color(0x66888888),
		),
	)
}
