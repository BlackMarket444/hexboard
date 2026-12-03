package org.futo.inputmethod.latin.uix.theme.presets

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Rect
import android.graphics.Typeface
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import org.futo.inputmethod.latin.R
import org.futo.inputmethod.latin.uix.KeyboardColorScheme
import org.futo.inputmethod.latin.uix.extendedDarkColorScheme
import org.futo.inputmethod.latin.uix.theme.ThemeOption

// Hexboard modification: a theme matching the BD // LAUNCHER "Daemon MK2" look. Dark maroon
// background with circuit lines, cyan outlined letter keys, red outlined functional keys, a cyan
// enter key and the Rajdhani typeface.

private val Cyan = Color(0xFF5DF4FE)
private val CyanDeep = Color(0xFF03D7EE)
private val Red = Color(0xFFFB3048)
private val RedDark = Color(0xFF710100)
private val Maroon = Color(0xFF35121A)
private val Night = Color(0xFF150D17)
private val Ink = Color(0xFF0D0E19)

private val baseScheme = extendedDarkColorScheme(
    primary = CyanDeep,
    onPrimary = Ink,
    primaryContainer = Color(0xFF3A1520),
    onPrimaryContainer = Cyan,
    secondary = Red,
    onSecondary = Color(0xFF1A0508),
    secondaryContainer = Color(0xFF3A1520),
    onSecondaryContainer = Red,
    tertiary = Color(0xFF297C73),
    onTertiary = Ink,
    tertiaryContainer = Color(0xFF173F3B),
    onTertiaryContainer = Cyan,
    error = Red,
    onError = Ink,
    errorContainer = Color(0xFF5A1018),
    onErrorContainer = Color(0xFFFFD9DD),
    outline = Color(0xFF8A2A34),
    outlineVariant = Color(0xFF3A1520),
    surface = Night,
    onSurface = Cyan,
    onSurfaceVariant = Color(0xFF7FC9D1),
    surfaceContainerHighest = Color(0xFF2B1019),
    shadow = Color(0xFF000000).copy(alpha = 0.7f),
    keyboardSurface = Color(0xFF1F0E15),
    keyboardContainer = Color(0xFF210E15).copy(alpha = 0.72f),
    keyboardContainerVariant = Color(0xFF2B1019).copy(alpha = 0.72f),
    onKeyboardContainer = Cyan,
    keyboardPress = Color(0xFF3A1520),
    keyboardFade0 = Night,
    keyboardFade1 = Night,
    // The gradient lives in the background picture, so the brush on top of it stays clear.
    keyboardBackgroundGradient = SolidColor(Color.Transparent),
    primaryTransparent = Cyan.copy(alpha = 0.3f),
    onSurfaceTransparent = Cyan.copy(alpha = 0.1f),
    navigationBarColor = Night,
    navigationBarColorForTransparency = Color(0xFF000000),
    keyboardContainerPressed = Cyan.copy(alpha = 0.32f),
    hintColor = Red.copy(alpha = 0.9f),
)

private object DaemonAssets {
    @Volatile private var image: ImageBitmap? = null
    @Volatile private var thumbnail: ImageBitmap? = null
    @Volatile private var font: Typeface? = null
    @Volatile private var loaded = false

    fun load(context: Context) {
        if (loaded) return
        synchronized(this) {
            if (loaded) return
            try {
                val options = BitmapFactory.Options().apply { inScaled = false }
                val bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.daemon_keyboard_bg, options)
                if (bitmap != null) {
                    image = bitmap.asImageBitmap()
                    thumbnail = Bitmap.createScaledBitmap(bitmap, bitmap.width / 4, bitmap.height / 4, true).asImageBitmap()
                }
            } catch (_: Throwable) { }
            try {
                font = Typeface.createFromAsset(context.assets, "fonts/Rajdhani-SemiBold.ttf")
            } catch (_: Throwable) { }
            loaded = true
        }
    }

    fun scheme(context: Context): KeyboardColorScheme {
        load(context)
        val img = image
        val advanced = baseScheme.extended.advancedThemeOptions.copy(
            backgroundImage = img,
            backgroundImageVisibleArea = img?.let { Rect(0, 0, it.width, it.height) },
            thumbnailImage = thumbnail,
            thumbnailScale = 0.25f,
            keyBorders = true,
            keyRoundness = 0.6f,
            actionBarOpacity = 0.35f,
            font = font,
            textSizeMultiplier = 1.12f,
            keyOutlineColor = Cyan.copy(alpha = 0.85f).toArgb(),
            functionalKeyOutlineColor = Red.copy(alpha = 0.9f).toArgb(),
            themeName = "Daemon MK2",
        )
        return baseScheme.copy(extended = baseScheme.extended.copy(advancedThemeOptions = advanced))
    }
}

val DaemonMK2 = ThemeOption(
    dynamic = false,
    key = "DaemonMK2",
    name = R.string.theme_daemon_mk2,
    available = { true }
) { context ->
    DaemonAssets.scheme(context)
}
