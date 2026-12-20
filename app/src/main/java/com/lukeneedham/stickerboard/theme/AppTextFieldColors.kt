package com.lukeneedham.stickerboard.theme

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable

/** The colors of an outlined text field. */
@Composable
fun appTextFieldColors(): TextFieldColors {
	val colors = AppTheme.current.colors.app
	return OutlinedTextFieldDefaults.colors(
		focusedTextColor = colors.card.text,
		unfocusedTextColor = colors.card.text,
		errorTextColor = colors.card.text,
		cursorColor = colors.accent,
		errorCursorColor = colors.status.failed,
		focusedBorderColor = colors.accent,
		unfocusedBorderColor = colors.border,
		errorBorderColor = colors.status.failed,
		focusedLabelColor = colors.accent,
		unfocusedLabelColor = colors.text.secondary,
		errorLabelColor = colors.status.failed,
		focusedSupportingTextColor = colors.text.secondary,
		unfocusedSupportingTextColor = colors.text.secondary,
		errorSupportingTextColor = colors.status.failed,
	)
}
