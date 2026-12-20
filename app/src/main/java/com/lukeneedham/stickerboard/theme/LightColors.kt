package com.lukeneedham.stickerboard.theme

import androidx.compose.ui.graphics.Color

internal val LightColors = Color(0xFF171D1C).let { ink ->
	AppThemeValues.Colors(
		app = AppThemeValues.Colors.App(
			background = Color(0xFFF4FAF9),
			textPrimary = ink,
			card = Color(0xFFFFFFFF),
			onCard = ink,
			placeholder = Color(0xFFDAE5E3),
			textMuted = Color(0xFF3F4948),
			accent = Color(0xFF00696C),
			border = Color(0xFF6F7978),
			failed = Color(0xFFBA1A1A),
			warning = Color(0xFF7D5260),
			scrim = Color(0x52000000),
			primaryButton = buttonColors(Color(0xFF00696C), Color(0xFFFFFFFF), ink),
			secondaryButton = buttonColors(Color(0xFFCCE8E7), Color(0xFF051F1F), ink),
			textButton = buttonColors(Color.Transparent, Color(0xFF00696C), ink),
			destructiveButton = buttonColors(Color.Transparent, Color(0xFFBA1A1A), ink),
		),
		keyboard = AppThemeValues.Colors.Keyboard(
			background = Color(0xFFFAFDFC),
			textPrimary = Color(0xFF2D3131),
			accent = Color(0xFF0FA3A2),
			onAccent = Color(0xFFE6E6E6),
			pullHandle = Color(0x66888888),
		),
	)
}
