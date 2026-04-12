package weiwen.ksuk.ui.component.uninstalldialog

import androidx.compose.runtime.Composable
import weiwen.ksuk.ui.LocalUiMode
import weiwen.ksuk.ui.UiMode

@Composable
fun UninstallDialog(
    show: Boolean,
    onDismissRequest: () -> Unit
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> UninstallDialogMiuix(show, onDismissRequest)
        UiMode.Material -> UninstallDialogMaterial(show, onDismissRequest)
    }
}
