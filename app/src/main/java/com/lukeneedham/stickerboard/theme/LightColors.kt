package com.lukeneedham.stickerboard.theme

import androidx.compose.ui.graphics.Color

internal val LightColors = Color(0xFF171D1C).let { ink ->
	AppThemeValues.Colors(
		app = AppThemeValues.Colors.App(
			background = Color(0xFFF4FAF9),
			text = AppThemeValues.Colors.App.Text(
				primary = ink,
				secondary = Color(0xFF3F4948),
			),
			card = AppThemeValues.Colors.App.Card(
				background = Color(0xFFFFFFFF),
				text = ink,
			),
			placeholder = Color(0xFFDAE5E3),
			accent = Color(0xFF00696C),
			border = Color(0xFF6F7978),
			status = AppThemeValues.Colors.App.Status(
				failed = Color(0xFFBA1A1A),
				warning = Color(0xFF7D5260),
			),
			scrim = Color(0x52000000),
			button = AppThemeValues.Colors.App.Button(
				primary = AppThemeValues.Colors.App.Button.Style(
					background = Color(0xFF00696C),
					content = Color(0xFFFFFFFF),
					disabledBackground = ink.copy(alpha = 0.12f),
					disabledContent = ink.copy(alpha = 0.38f),
				),
				secondary = AppThemeValues.Colors.App.Button.Style(
					background = Color(0xFFCCE8E7),
					content = Color(0xFF051F1F),
					disabledBackground = ink.copy(alpha = 0.12f),
					disabledContent = ink.copy(alpha = 0.38f),
				),
				text = AppThemeValues.Colors.App.Button.Style(
					background = Color.Transparent,
					content = Color(0xFF00696C),
					disabledBackground = Color.Transparent,
					disabledContent = ink.copy(alpha = 0.38f),
				),
				destructive = AppThemeValues.Colors.App.Button.Style(
					background = Color.Transparent,
					content = Color(0xFFBA1A1A),
					disabledBackground = Color.Transparent,
					disabledContent = ink.copy(alpha = 0.38f),
				),
			),
		),
		keyboard = AppThemeValues.Colors.Keyboard(
			background = Color(0xFFFAFDFC),
			text = Color(0xFF2D3131),
			accent = AppThemeValues.Colors.Keyboard.Accent(
				background = Color(0xFF0FA3A2),
				text = Color(0xFFE6E6E6),
			),
			pullHandle = Color(0x66888888),
		),
	)
}
