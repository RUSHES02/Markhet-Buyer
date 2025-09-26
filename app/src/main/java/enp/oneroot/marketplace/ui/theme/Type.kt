package enp.oneroot.marketplace.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import enp.oneroot.marketplace.R

val RobotoFont = FontFamily(
	Font(R.font.roboto_regular, FontWeight.Normal),
	Font(R.font.roboto_medium, FontWeight.Medium),
	Font(R.font.roboto_light, FontWeight.Light),
	Font(R.font.roboto_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val Typography = Typography(
//	displayLarge = TODO(),
//	displayMedium = TODO(),
//	displaySmall = TODO(),
	headlineLarge = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 28.sp,
		lineHeight = 28.sp,
		letterSpacing = 0.sp
	),
	headlineMedium = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 21.sp,
		lineHeight = 28.sp,
		letterSpacing = 0.sp
	),
	headlineSmall = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 16.sp,
		lineHeight = 20.sp,
		letterSpacing = 0.5.sp
	),
	titleLarge = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Medium,
		fontSize = 16.sp,
		lineHeight = 24.sp,
		letterSpacing = 0.sp
	),
	titleMedium = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 16.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.sp
	),
	titleSmall = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Light,
		fontSize = 14.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.5.sp
	),
	bodyLarge = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Bold,
		fontSize = 12.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.5.sp
	),
	bodyMedium = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 14.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.5.sp
	),
	bodySmall = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Medium,
		fontSize = 12.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.sp
	),
	labelLarge = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Bold,
		fontSize = 24.sp,
		lineHeight = 24.sp,
		letterSpacing = 0.5.sp
	),
	labelMedium = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Medium,
		fontSize = 16.sp,
		lineHeight = 16.sp,
		letterSpacing = 0.sp
	),
	labelSmall = TextStyle(
		fontFamily = RobotoFont,
		fontWeight = FontWeight.Normal,
		fontSize = 10.sp,
		lineHeight = 10.sp,
		letterSpacing = 0.sp
	),
)

val Typography.inputFieldLabel: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 19.sp
    )

val Typography.labelMedSmall: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 10.sp
    )

val Typography.buttonText: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 16.sp
    )

val Typography.progressTacker: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp
    )

val Typography.hintBold: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )

val Typography.small: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Medium,
        fontSize = 8.sp,
        lineHeight = 8.sp
    )

val Typography.switch: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Normal,
        fontSize = 8.sp,
        lineHeight = 8.sp
    )

val Typography.inputPlaceholder: TextStyle
    get() = TextStyle(
        fontFamily = RobotoFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 16.sp
    )