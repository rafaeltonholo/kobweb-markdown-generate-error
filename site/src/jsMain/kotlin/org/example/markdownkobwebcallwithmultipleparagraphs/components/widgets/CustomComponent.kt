package org.example.markdownkobwebcallwithmultipleparagraphs.components.widgets

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.toAttrs
import org.jetbrains.compose.web.dom.Div

@Composable
fun CustomComponent(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Div(attrs = modifier.toAttrs()) { content() }
}
