package weiwen.ksuk.ui.component.rebootlistpopup

import androidx.compose.runtime.Composable
import weiwen.ksuk.ui.LocalUiMode
import weiwen.ksuk.ui.UiMode

@Composable
fun RebootListPopup() {
    when (LocalUiMode.current) {
        UiMode.Miuix -> RebootListPopupMiuix()
        UiMode.Material -> RebootListPopupMaterial()
    }
}
