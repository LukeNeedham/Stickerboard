package com.lukeneedham.stickerboard.theme

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable

/** The colors of an outlined text field. */
@Composable
fun appTextFieldColors(): TextFieldColors {
	val colors = AppTheme.current.colors.app
	return OutlinedTextFieldDefaults.colors(
		focusedTextColor = colors.onCard,
		unfocusedTextColor = colors.onCard,
		errorTextColor = colors.onCard,
		cursorColor = colors.accent,
		errorCursorColor = colors.failed,
		focusedBorderColor = colors.accent,
		unfocusedBorderColor = colors.border,
		errorBorderColor = colors.failed,
		focusedLabelColor = colors.accent,
		unfocusedLabelColor = colors.textMuted,
		errorLabelColor = colors.failed,
		focusedSupportingTextColor = colors.textMuted,
		unfocusedSupportingTextColor = colors.textMuted,
		errorSupportingTextColor = colors.failed,
	)
}
