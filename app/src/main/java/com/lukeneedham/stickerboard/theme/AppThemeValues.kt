package com.lukeneedham.stickerboard.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. Read with `AppTheme.current`, so a colour is
 * `AppTheme.current.colors.app.background` and a typeface `AppTheme.current.typefaces.body`. Light and dark are decided in [AppTheme]. There are no
 * text styles: each composable sets its own font size and line height, and only the typeface comes from here.
 */
@Immutable
class AppThemeValues(
	val colors: Colors,
	val typefaces: Typefaces,
) {
	/**
	 * Every colour the app uses, in two groups so that the keyboard stays independent of the settings pages: the [app] colours, read as
	 * `AppTheme.current.colors.app`, and the [keyboard] colours, read as `AppTheme.current.colors.keyboard`.
	 */
	@Immutable
	class Colors(
		val app: App,
		val keyboard: Keyboard,
	) {
		/**
		 * Every colour the settings pages and everything else that is not the keyboard use, named for where it is used. A palette
		 * seeded from the app's teal brand color, kept independent of the [Keyboard] colours so restyling the settings UI can never change
		 * how the keyboard looks. Nothing reads a generic slot: a new use gets a new name here.
		 */
		@Immutable
		class App(
			/** The page behind everything, and the text and icons on it. */
			val background: Color,
			val text: Text,
			val card: Card,
			/** The fill behind thumbnails, pack tiles and other boxes on a [card] or [background]. */
			val placeholder: Color,
			/** The brand color: icons, progress and headings. */
			val accent: Color,
			/** The border of a text field. */
			val border: Color,
			val status: Status,
			/** Dims the page behind a sheet. */
			val scrim: Color,
			val button: Button,
		) {
			@Immutable
			data class Button(
				/** The main action on a page. */
				val primary: Style,
				/** Everything else that can be pressed. */
				val secondary: Style,
				/** A quiet action with no fill. */
				val text: Style,
				/** A quiet action that deletes something. */
				val destructive: Style,
			) {
				fun of(style: AppButtonStyle): Style = when (style) {
					AppButtonStyle.Primary -> primary
					AppButtonStyle.Secondary -> secondary
					AppButtonStyle.Text -> text
					AppButtonStyle.Destructive -> destructive
				}

				/** The colours of one button style; the same four apply to every button of that style. */
				@Immutable
				data class Style(
					val background: Color,
					val content: Color,
					val disabledBackground: Color,
					val disabledContent: Color,
				) {
					companion object {
						/** A style from its [background] and [content]; the disabled colours follow from them and the text colour [ink]. */
						fun from(background: Color, content: Color, ink: Color) = Style(
							background = background,
							content = content,
							disabledBackground = if (background == Color.Transparent) background else ink.copy(alpha = 0.12f),
							disabledContent = ink.copy(alpha = 0.38f),
						)
					}
				}
			}

			@Immutable
			data class Text(
				val primary: Color,
				/** Secondary text and icons. */
				val secondary: Color,
			)

			@Immutable
			data class Card(
				/** Cards, sheets and dialogs, and the text on them. */
				val background: Color,
				val text: Color,
			)

			@Immutable
			data class Status(
				val failed: Color,
				/** Warnings (only the shared debug pages show it). */
				val warning: Color,
			)
		}

		/**
		 * Every colour the keyboard IME's own Compose UI ([com.lukeneedham.stickerboard.keyboard.KeyboardView]) uses, read as
		 * `AppTheme.current.colors.keyboard`. Independent of [App], so restyling the settings UI can never change how the keyboard itself looks.
		 */
		@Immutable
		data class Keyboard(
			val background: Color,
			val text: Color,
			val accent: Accent,
			val pullHandle: Color,
		) {
			@Immutable
			data class Accent(
				val background: Color,
				val text: Color,
			)
		}
	}

	/** Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`. */
	@Immutable
	class Typefaces(
		/** All text. */
		val body: FontFamily,
	)
}
