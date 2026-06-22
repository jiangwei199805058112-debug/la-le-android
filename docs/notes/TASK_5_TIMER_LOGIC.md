# Task 5 计时逻辑整理记录

## 1. 执行结果

状态：已完成

本次整理首页前台计时逻辑，将计时状态、UI 派生状态、格式化和计算函数从 `HomeScreen` 中拆出。页面视觉和交互保持 Task 4 行为，不新增依赖，不引入 Navigation Compose，不实现数据库、通知、后台服务、锁屏提醒、传感器、真实屎历记录或游戏化系统。

## 2. 实现内容

| 文件 | 内容 |
|---|---|
| `app/src/main/java/com/jiangwei/lale/ui/home/HomeScreen.kt` | 简化为展示和事件转发，使用 `ToiletTimerState` 和 `TimerUiState` |
| `app/src/main/java/com/jiangwei/lale/ui/home/ToiletTimerState.kt` | 新增计时状态、UI 派生状态和状态转换 |
| `app/src/main/java/com/jiangwei/lale/ui/home/TimerCalculations.kt` | 新增纯 Kotlin 计时计算函数 |
| `app/src/main/java/com/jiangwei/lale/ui/home/TimerFormat.kt` | 新增时间格式化函数 |
| `app/src/test/java/com/jiangwei/lale/ui/home/TimerCalculationsTest.kt` | 新增纯函数单元测试 |
| `docs/tasks/TASK_BREAKDOWN.md` | 更新 Task 5 状态和下一步任务 |

## 3. 拆分后的逻辑

| 类型 / 函数 | 作用 |
|---|---|
| `ToiletTimerState` | 保存选中目标时长和本次开始时间 |
| `TimerUiState` | 提供 UI 需要的已用时间、剩余时间、进度和超时状态 |
| `calculateElapsedSeconds` | 根据开始时间和当前时间计算已用秒数 |
| `calculateRemainingSeconds` | 根据目标秒数和已用秒数计算剩余秒数 |
| `calculateProgress` | 计算 0 到 1 的进度值，并限制边界 |
| `isOvertime` | 判断是否达到或超过目标时长 |
| `formatDuration` | 格式化 `mm:ss` |

## 4. 保持不变的行为

- 5 / 10 / 15 分钟选择
- 默认 10 分钟
- `开始拉屎`
- `我拉完了`
- 已用时间
- 剩余时间
- 进度条
- 超时文案：`该出来了，久蹲容易长痔疮。`
- 点击完成后回到未开始状态，不写入数据库

## 5. 未做内容

- 未写入数据库
- 未生成真实屎历记录
- 未实现通知和后台服务
- 未实现锁屏提醒
- 未实现传感器或屎力坡动画
- 未新增任何依赖
- 未升级 Kotlin / AGP / Gradle

## 6. 验证命令

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:assembleDebug
```

## 7. 验证结果

| 命令 | 结果 |
|---|---|
| `.\gradlew.bat :app:testDebugUnitTest` | 成功 |
| `.\gradlew.bat :app:assembleDebug` | 成功 |
