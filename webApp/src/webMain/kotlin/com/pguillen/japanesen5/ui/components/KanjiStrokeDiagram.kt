package com.pguillen.japanesen5.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeData
import japanesen5.webapp.generated.resources.Res
import japanesen5.webapp.generated.resources.allDrawableResources
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private fun getStrokeDiagramResource(
    character: String,
): DrawableResource? {
    val codePoint = character.singleOrNull()?.code
        ?.toString(16)
        ?.padStart(5, '0')
        ?: return null

    return Res.allDrawableResources["stroke_order_$codePoint"]
}

@Composable
fun KanjiStrokeDiagram(
    strokeData: KanjiStrokeData?,
    modifier: Modifier = Modifier.size(128.dp),
) {
    val resource = remember(strokeData?.character) {
        strokeData?.character?.let(::getStrokeDiagramResource)
    }

    Box(
        modifier = modifier.aspectRatio(1f),
        contentAlignment = Alignment.Center,
    ) {
        if (resource != null) {
            Image(
                painter = painterResource(resource),
                contentDescription =
                    "Orden de trazos de ${strokeData?.character}",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            Text(
                text = "—",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}