package com.lukeneedham.stickerboard.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** The colours of one button style; the same four apply to every button of that style. */
@Immutable
class AppButtonColors(
	val background: Color,
	val content: Color,
	val disabledBackground: Color,
	val disabledContent: Color,
)

internal fun buttonColors(background: Color, content: Color, ink: Color) = AppButtonColors(
	background = background,
	content = content,
	disabledBackground = if (background == Color.Transparent) background else ink.copy(alpha = 0.12f),
	disabledContent = ink.copy(alpha = 0.38f),
)

