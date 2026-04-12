package weiwen.ksuk.ui.viewmodel

import androidx.compose.runtime.Immutable
import weiwen.ksuk.ui.UiMode
import weiwen.ksuk.ui.theme.AppSettings

@Immutable
data class MainActivityUiState(
    val appSettings: AppSettings,
    val pageScale: Float,
    val enableBlur: Boolean,
    val enableFloatingBottomBar: Boolean,
    val enableFloatingBottomBarBlur: Boolean,
    val enableSmoothCorner: Boolean,
    val uiMode: UiMode,
)
