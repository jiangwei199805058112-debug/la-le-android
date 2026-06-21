# Task 4 计时页面基础 UI 实现记录

## 1. 执行结果

状态：已完成

本次强化首页中的前台计时 UI 和 Compose 内存状态。保留 Task 3 的底部导航结构，不新增依赖，不引入 Navigation Compose，不实现数据库、通知、后台服务、锁屏提醒、传感器、真实屎历记录或游戏化系统。

## 2. 实现内容

| 文件 | 内容 |
|---|---|
| `app/src/main/java/com/jiangwei/lale/ui/home/HomeScreen.kt` | 增强首页计时 UI，新增剩余时间、进度条、超时提示和格式化函数 |
| `docs/tasks/TASK_BREAKDOWN.md` | 更新 Task 4 状态和下一步任务 |

首页计时 UI 当前支持：

- 5 / 10 / 15 分钟快捷时长选择
- 默认选中 10 分钟
- 未开始状态显示说明文案、目标时长和 `开始拉屎`
- 开始后显示 `正在拉`
- 开始后显示目标时长、已用时间、剩余时间和进度条
- 超过目标时长后进度条保持满格，并显示 `该出来了，久蹲容易长痔疮。`
- 点击 `我拉完了` 后回到未开始状态，并清空本次计时

## 3. Composable 拆分

| Composable / 函数 | 作用 |
|---|---|
| `HomeScreen` | 首页容器、快捷时长和前台计时内存状态 |
| `DurationSelector` | 快捷时长选择 |
| `TimerStatusCard` | 当前状态、目标时长、已用时间、剩余时间、超时提示 |
| `TimerProgressBar` | 计时进度条 |
| `formatDuration` | 将秒数格式化为 `mm:ss` |

## 4. 未做内容

- 未写入数据库
- 未生成真实屎历记录
- 未实现通知和后台服务
- 未实现锁屏提醒
- 未实现计时页面路由
- 未实现传感器或屎力坡动画
- 未新增任何依赖
- 未升级 Kotlin / AGP / Gradle

## 5. 验证命令

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\gradlew.bat :app:assembleDebug
```

## 6. 构建结果

结果：成功

```text
BUILD SUCCESSFUL
36 actionable tasks: 4 executed, 32 up-to-date
```
