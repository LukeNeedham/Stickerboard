package com.lukeneedham.stickerboard

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.lukeneedham.stickerboard.navigation.Route
import com.lukeneedham.stickerboard.utilities.SetupStatus
import com.lukeneedham.common.ui.navBackTransition
import com.lukeneedham.common.ui.navForwardTransition
import com.lukeneedham.common.ui.navPredictiveBackTransition

/**
 * Owns the back stack and the [NavDisplay]; called only by [Root]. Decides whether to land on onboarding, settings, or
 * (when [sharedImageUris] is non-empty, i.e. [MainActivity] was opened via another app's Share action) straight into
 * the sticker-pack picker.
 */
@Composable
fun AppNavigation(
	sharedImageUris: List<Uri>,
	onCancelShareImport: () -> Unit,
) {
	val context = LocalContext.current
	val startRoute = remember(sharedImageUris) {
		when {
			sharedImageUris.isNotEmpty() && SetupStatus.isOnboardingComplete(context) ->
				Route.ShareImport(sharedImageUris.map { it.toString() })

			SetupStatus.isOnboardingComplete(context) -> Route.Settings
			else -> Route.Onboarding
		}
	}
	val backStack = rememberNavBackStack(startRoute)

	NavDisplay(
		backStack = backStack,
		onBack = { backStack.removeLastOrNull() },
		transitionSpec = navForwardTransition(),
		popTransitionSpec = navBackTransition(),
		predictivePopTransitionSpec = navPredictiveBackTransition(),
		entryProvider = { key ->
			val route = key as Route
			NavEntry(route) {
				Router(backStack, route, onCancelShareImport)
			}
		},
	)
}
