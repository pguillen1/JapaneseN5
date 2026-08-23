package com.pguillen.japanesen5

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.ComposeViewport
import japanesen5.webapp.generated.resources.Res
import japanesen5.webapp.generated.resources.noto_sans_jp_regular
import kotlinx.browser.document
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.preloadFont

@OptIn(
	ExperimentalComposeUiApi::class,
	ExperimentalResourceApi::class,
)
fun main() {
	ComposeViewport(document.body!!) {
		val font by preloadFont(
			Res.font.noto_sans_jp_regular
		)

		if (font != null) {
			App()
		}
		else {
			Box(
				modifier = Modifier.fillMaxSize(),
				contentAlignment = Alignment.Center,
			) {
				CircularProgressIndicator()
			}
		}
	}
}