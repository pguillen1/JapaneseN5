package com.pguillen.japanesen5.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import japanesen5.webapp.generated.resources.Res
import japanesen5.webapp.generated.resources.noto_sans_jp_regular
import org.jetbrains.compose.resources.Font

@Composable
fun japaneseFontFamily(): FontFamily {
	return FontFamily(
		Font(
			resource = Res.font.noto_sans_jp_regular,
			weight = FontWeight.Normal,
		)
	)
}