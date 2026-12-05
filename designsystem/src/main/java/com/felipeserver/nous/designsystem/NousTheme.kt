package com.felipeserver.nous.designsystem
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
@Composable private fun lightScheme()=lightColorScheme(primary=NousColors.Olive,onPrimary=NousColors.Surface,secondary=NousColors.Clay,background=NousColors.Canvas,onBackground=NousColors.Ink,surface=NousColors.Surface,onSurface=NousColors.Ink,surfaceVariant=NousColors.Muted,onSurfaceVariant=NousColors.Secondary,outline=NousColors.Border)
@Composable private fun darkScheme()=darkColorScheme(primary=NousColors.Olive,onPrimary=Color(0xFF252922),secondary=NousColors.Clay,background=NousColors.Canvas,onBackground=NousColors.Ink,surface=NousColors.Surface,onSurface=NousColors.Ink,surfaceVariant=NousColors.Muted,onSurfaceVariant=NousColors.Secondary,outline=NousColors.Border)
@Composable
fun NousTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    NousTheme(darkTheme, LocalNousGlassStyle.current, content)
}

@Composable
fun NousTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    glass: NousGlassStyle,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalNousGlassStyle provides glass) {
        ProvideReaderPalette(darkTheme){ MaterialTheme(colorScheme=if(darkTheme)darkScheme() else lightScheme(),typography=Typography(displaySmall=TextStyle(fontFamily=FontFamily.Serif,fontSize=36.sp,lineHeight=42.sp,letterSpacing=(-.7).sp),headlineLarge=TextStyle(fontFamily=FontFamily.Serif,fontSize=34.sp,lineHeight=40.sp,letterSpacing=(-.5).sp),headlineMedium=TextStyle(fontFamily=FontFamily.Serif,fontSize=24.sp,lineHeight=30.sp),titleLarge=TextStyle(fontWeight=FontWeight.Medium,fontSize=20.sp,lineHeight=27.sp),titleMedium=TextStyle(fontWeight=FontWeight.Medium,fontSize=16.sp,lineHeight=22.sp),titleSmall=TextStyle(fontWeight=FontWeight.SemiBold,fontSize=14.sp,lineHeight=20.sp),bodyLarge=TextStyle(fontSize=16.sp,lineHeight=24.sp),bodyMedium=TextStyle(fontSize=14.sp,lineHeight=20.sp),bodySmall=TextStyle(fontSize=12.sp,lineHeight=17.sp),labelLarge=TextStyle(fontWeight=FontWeight.SemiBold,fontSize=13.sp,lineHeight=18.sp),labelMedium=TextStyle(fontWeight=FontWeight.Medium,fontSize=12.sp,lineHeight=16.sp,letterSpacing=.2.sp),labelSmall=TextStyle(fontWeight=FontWeight.Medium,fontSize=12.sp,lineHeight=16.sp,letterSpacing=.25.sp)),content=content)}
    }
}
