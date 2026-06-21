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
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
    var selectedDurationMinutes by rememberSaveable { mutableStateOf(10) }
    var isSessionActive by rememberSaveable { mutableStateOf(false) }
    var elapsedSeconds by rememberSaveable { mutableStateOf(0) }

    LaunchedEffect(isSessionActive) {
        while (isSessionActive) {
            delay(1000)
            elapsedSeconds += 1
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
            selectedDurationMinutes = selectedDurationMinutes,
            enabled = !isSessionActive,
            onDurationSelected = { selectedDurationMinutes = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        ToiletSessionCard(
            isSessionActive = isSessionActive,
            selectedDurationMinutes = selectedDurationMinutes,
            elapsedSeconds = elapsedSeconds
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (isSessionActive) {
                    isSessionActive = false
                    elapsedSeconds = 0
                } else {
                    isSessionActive = true
                    elapsedSeconds = 0
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
        ) {
            Text(text = if (isSessionActive) "我拉完了" else "开始拉屎")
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
fun ToiletSessionCard(
    isSessionActive: Boolean,
    selectedDurationMinutes: Int,
    elapsedSeconds: Int,
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (isSessionActive) "正在拉" else "还没开始",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "目标时长：$selectedDurationMinutes 分钟",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = if (isSessionActive) {
                    "已经过：${formatElapsedTime(elapsedSeconds)}"
                } else {
                    "选择时长后点击开始。"
                },
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

private fun formatElapsedTime(totalSeconds: Int): String {
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    LaLeTheme {
        HomeScreen()
    }
}
