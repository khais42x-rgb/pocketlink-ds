package me.magnum.melonds.ui.emulator.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import me.magnum.melonds.ui.theme.SpaceGrotesk
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

enum class RadialAction {
    FAST_FORWARD,
    LID,
    TOUCH_TOGGLE,
    SAVE_STATE,
    LAYOUT_CYCLE,
    FULL_MENU,
    SWAP_SCREENS,
    LOAD_STATE,
    TOGGLE_PAD,
    MUTE_AUDIO,
    MIC_BLOW,
    TOGGLE_FPS,
    ONLINE_ROOM
}

@Composable
fun RadialMenuOverlay(
    isOpen: Boolean,
    onAction: (RadialAction) -> Unit,
    onDismiss: () -> Unit,
) {
    if (!isOpen) return

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        RadialMenuContent(onAction = onAction, onDismiss = onDismiss)
    }
}

@Composable
private fun RadialMenuContent(
    onAction: (RadialAction) -> Unit,
    onDismiss: () -> Unit,
) {
    BackHandler(enabled = true) { onDismiss() }

    val textMeasurer = rememberTextMeasurer()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val minDim = minOf(size.width, size.height)
                    val wheelDiameter = (minDim * 0.56f).coerceIn(220f * density, 280f * density)
                    val wheelRadius = wheelDiameter / 2f
                    val innerRadius = wheelRadius * 0.34f
                    val satRadius = 23f * density
                    val satDist = wheelRadius * 1.12f
                    val diag = 0.7071f * satDist

                    val dx = offset.x - center.x
                    val dy = offset.y - center.y
                    val dist = sqrt(dx * dx + dy * dy)

                    val satOffsets = listOf(
                        RadialAction.MUTE_AUDIO to Offset(center.x - diag, center.y - diag),
                        RadialAction.MIC_BLOW to Offset(center.x + diag, center.y - diag),
                        RadialAction.TOGGLE_FPS to Offset(center.x - diag, center.y + diag),
                        RadialAction.ONLINE_ROOM to Offset(center.x + diag, center.y + diag)
                    )

                    var clickedSat: RadialAction? = null
                    for ((action, satCenter) in satOffsets) {
                        val sdx = offset.x - satCenter.x
                        val sdy = offset.y - satCenter.y
                        if (sqrt(sdx * sdx + sdy * sdy) <= satRadius) {
                            clickedSat = action
                            break
                        }
                    }

                    if (clickedSat != null) {
                        onAction(clickedSat)
                        onDismiss()
                        return@detectTapGestures
                    }

                    if (dist <= innerRadius) {
                        onAction(RadialAction.FAST_FORWARD)
                        onDismiss()
                        return@detectTapGestures
                    }

                    if (dist <= wheelRadius) {
                        var angleDeg = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat()
                        if (angleDeg < 0) angleDeg += 360f
                        val adjustedAngle = (angleDeg + 112.5f) % 360f
                        val sliceIndex = (adjustedAngle / 45f).toInt() % 8
                        val sliceActions = listOf(
                            RadialAction.LID,
                            RadialAction.TOUCH_TOGGLE,
                            RadialAction.SAVE_STATE,
                            RadialAction.LAYOUT_CYCLE,
                            RadialAction.FULL_MENU,
                            RadialAction.SWAP_SCREENS,
                            RadialAction.LOAD_STATE,
                            RadialAction.TOGGLE_PAD
                        )
                        onAction(sliceActions[sliceIndex])
                        onDismiss()
                        return@detectTapGestures
                    }

                    onDismiss()
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val minDim = minOf(size.width, size.height)
            val wheelDiameter = (minDim * 0.56f).coerceIn(220f * density, 280f * density)
            val wheelRadius = wheelDiameter / 2f
            val innerRadius = wheelRadius * 0.34f
            val satRadius = 23f * density
            val satDist = wheelRadius * 1.12f
            val diag = 0.7071f * satDist

            drawRect(color = Color(0xD008070A))

            val pieColor = Color(0xFFC8C8CE)
            val dividerColor = Color(0xFF18181B)
            val labelColor = Color(0xFF18181B)

            for (i in 0 until 8) {
                val startAngle = -112.5f + i * 45f
                val path = Path().apply {
                    arcTo(
                        rect = Rect(
                            center.x - wheelRadius,
                            center.y - wheelRadius,
                            center.x + wheelRadius,
                            center.y + wheelRadius
                        ),
                        startAngleDegrees = startAngle,
                        sweepAngleDegrees = 45f,
                        forceMoveTo = false
                    )
                    arcTo(
                        rect = Rect(
                            center.x - innerRadius,
                            center.y - innerRadius,
                            center.x + innerRadius,
                            center.y + innerRadius
                        ),
                        startAngleDegrees = startAngle + 45f,
                        sweepAngleDegrees = -45f,
                        forceMoveTo = false
                    )
                    close()
                }
                drawPath(path, color = pieColor)
                drawPath(path, color = dividerColor, style = Stroke(width = 3f))
            }

            drawCircle(color = Color(0xFF9A9AA0), radius = innerRadius, center = center)
            drawCircle(color = dividerColor, radius = innerRadius, center = center, style = Stroke(width = 3f))

            val ffIcon = textMeasurer.measure("▶▶", style = TextStyle(color = labelColor, fontSize = 14.sp, fontWeight = FontWeight.Bold))
            val ffLabel = textMeasurer.measure("FFWD", style = TextStyle(color = labelColor, fontSize = 10.sp, fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold))
            drawText(ffIcon, topLeft = Offset(center.x - ffIcon.size.width / 2f, center.y - 12f * density))
            drawText(ffLabel, topLeft = Offset(center.x - ffLabel.size.width / 2f, center.y + 2f * density))

            val sliceLabels = listOf(
                "LID", "TOUCH", "SAVE", "LAYOUT",
                "MENU", "SWAP", "LOAD", "PAD"
            )
            val sliceIcons = listOf(
                "🗁", "🖲", "💾", "🗔",
                "☰", "⇅", "📂", "🎮"
            )

            for (i in 0 until 8) {
                val midAngleRad = Math.toRadians((-90.0 + i * 45.0))
                val labelRadius = (innerRadius + wheelRadius) / 2f
                val lx = center.x + (labelRadius * cos(midAngleRad)).toFloat()
                val ly = center.y + (labelRadius * sin(midAngleRad)).toFloat()

                val iconResult = textMeasurer.measure(sliceIcons[i], style = TextStyle(color = labelColor, fontSize = 13.sp, fontWeight = FontWeight.Bold))
                val labelResult = textMeasurer.measure(sliceLabels[i], style = TextStyle(color = labelColor, fontSize = 9.sp, fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold))

                drawText(iconResult, topLeft = Offset(lx - iconResult.size.width / 2f, ly - 10f * density))
                drawText(labelResult, topLeft = Offset(lx - labelResult.size.width / 2f, ly + 2f * density))
            }

            val satBadges = listOf(
                Triple("MUTE", Offset(center.x - diag, center.y - diag), "🔇"),
                Triple("MIC", Offset(center.x + diag, center.y - diag), "🎙"),
                Triple("FPS", Offset(center.x - diag, center.y + diag), "⚡"),
                Triple("ROOM", Offset(center.x + diag, center.y + diag), "📡")
            )

            for ((label, satCenter, icon) in satBadges) {
                drawCircle(color = Color(0xFFC8C8CE), radius = satRadius, center = satCenter)
                drawCircle(color = dividerColor, radius = satRadius, center = satCenter, style = Stroke(width = 3f))

                val satIconRes = textMeasurer.measure(icon, style = TextStyle(color = labelColor, fontSize = 11.sp, fontWeight = FontWeight.Bold))
                val satLabelRes = textMeasurer.measure(label, style = TextStyle(color = labelColor, fontSize = 8.sp, fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold))

                drawText(satIconRes, topLeft = Offset(satCenter.x - satIconRes.size.width / 2f, satCenter.y - 8f * density))
                drawText(satLabelRes, topLeft = Offset(satCenter.x - satLabelRes.size.width / 2f, satCenter.y + 2f * density))
            }
        }
    }
}
