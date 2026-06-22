package com.jiangwei.lale.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jiangwei.lale.ui.theme.LaLeTheme
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    var timerState by rememberSaveable(
        stateSaver = ToiletTimerState.Saver
    ) {
        mutableStateOf(ToiletTimerState())
    }
    var nowMillis by remember { mutableStateOf(System.currentTimeMillis()) }
    val timerUiState = timerState.toTimerUiState(nowMillis)

    LaunchedEffect(timerState.isSessionActive) {
        while (timerState.isSessionActive) {
            delay(1000)
            nowMillis = System.currentTimeMillis()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "拉了",
            style = MaterialTheme.typography.displaySmall
        )
        Text(
            text = "控制如厕时间，避免久蹲。",
            modifier = Modifier.padding(top = 12.dp),
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        DurationSelector(
            selectedDurationMinutes = timerUiState.selectedDurationMinutes,
            enabled = !timerUiState.isSessionActive,
            onDurationSelected = { timerState = timerState.selectDuration(it) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        TimerStatusCard(
            timerUiState = timerUiState
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val eventTimeMillis = System.currentTimeMillis()
                nowMillis = eventTimeMillis

                timerState = if (timerUiState.isSessionActive) {
                    timerState.finish()
                } else {
                    timerState.start(eventTimeMillis)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
        ) {
            Text(text = if (timerUiState.isSessionActive) "我拉完了" else "开始拉屎")
        }
    }
}

@Composable
fun DurationSelector(
    selectedDurationMinutes: Int,
    enabled: Boolean,
    onDurationSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "快捷时长",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            listOf(5, 10, 15).forEachIndexed { index, duration ->
                if (index > 0) {
                    Spacer(modifier = Modifier.width(8.dp))
                }
                DurationButton(
                    durationMinutes = duration,
                    selected = selectedDurationMinutes == duration,
                    enabled = enabled,
                    onClick = { onDurationSelected(duration) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun DurationButton(
    durationMinutes: Int,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val content: @Composable () -> Unit = {
        Text(text = "$durationMinutes 分钟")
    }

    if (selected) {
        Button(
            onClick = onClick,
            enabled = enabled,
            modifier = modifier.heightIn(min = 44.dp)
        ) {
            content()
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            enabled = enabled,
            modifier = modifier.heightIn(min = 44.dp)
        ) {
            content()
        }
    }
}

@Composable
fun TimerStatusCard(
    timerUiState: TimerUiState,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (timerUiState.isSessionActive) "正在拉" else "还没开始",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "目标时长：${timerUiState.selectedDurationMinutes} 分钟",
                style = MaterialTheme.typography.bodyMedium
            )
            if (timerUiState.isSessionActive) {
                Text(
                    text = "已用时间：${formatDuration(timerUiState.elapsedSeconds)}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = if (timerUiState.isOvertime) {
                        "剩余时间：已超时"
                    } else {
                        "剩余时间：${formatDuration(timerUiState.remainingSeconds)}"
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
                TimerProgressBar(progress = timerUiState.progress)
                if (timerUiState.isOvertime) {
                    Text(
                        text = "该出来了，久蹲容易长痔疮。",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            } else {
                Text(
                    text = "选择时长后点击开始。",
                    style = MaterialTheme.typography.bodyMedium
                )
                TimerProgressBar(progress = 0f)
            }
        }
    }
}

@Composable
fun TimerProgressBar(
    progress: Float,
    modifier: Modifier = Modifier
) {
    LinearProgressIndicator(
        progress = { progress.coerceIn(0f, 1f) },
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    LaLeTheme {
        HomeScreen()
    }
}
