# 开发任务拆分

原则：一次只做一个 Task。每个 Task 完成后运行对应验证，再进入下一项。

| Task | 目标 | 涉及文件 | 验收标准 | 需要真机测试 |
|---|---|---|---|---|
| Task 0：项目准备与目录建立 | 建立准备阶段目录和文档 | `README.md`、`docs/**`、`planning/**` | 所有规划文档存在，未实现 APP 功能 | 否 |
| Task 1：创建 Android 空项目 | 创建 Kotlin + Compose 空项目 | `app/build.gradle.kts`、`settings.gradle.kts`、`MainActivity.kt` | 项目能 Gradle Sync，空页面可运行 | 建议 |
| Task 2：首页 | 实现首页基础 UI | `HomeScreen.kt`、`AppNavGraph.kt` | 显示“我拉”、屎历、我的入口 | 否 |
| Task 3：导航结构 | 建立页面路由 | `AppNavGraph.kt`、各占位 Screen | 首页能进入计时、屎历、我的占位页 | 否 |
| Task 4：计时页面基础 UI | 显示计时页布局 | `TimerScreen.kt` | 显示标题、计时文本、拉完了、还想拉、取消 | 否 |
| Task 5：计时逻辑 | 实现自动计时和提醒状态 | `TimerViewModel.kt`、`TimeFormat.kt` | 进入后自动计时，格式正确，5/10/15/20 分钟文案正确 | 否 |
| Task 6：拉完了按钮与基础记录 | 结束计时并传递 Session 草稿 | `TimerViewModel.kt`、`ToiletSession.kt` | 点击“拉完了”停止计时并进入记录页 | 否 |
| Task 7：Room 数据库 | 建立本地数据库 | `AppDatabase.kt`、DAO、model、repository | 可插入和读取 `ToiletSession` | 否 |
| Task 8：这坨怎么样页面 | 实现便便记录表单 | `StoolRecordScreen.kt`、components | 可选择结果、形状、颜色、质地、软硬、顺畅、标签、备注 | 否 |
| Task 9：保存 StoolRecord | 保存便便状态 | `StoolRecordViewModel.kt`、`StoolRepository.kt` | 保存后本地有 Session 和 StoolRecord 关联 | 否 |
| Task 10：屎历月视图 | 展示月份和日期标记 | `CalendarScreen.kt`、`CalendarViewModel.kt`、`DateUtils.kt` | 有记录日期显示标记，无记录无标记 | 否 |
| Task 11：某天详情 | 展示指定日期详情 | `DayDetailScreen.kt`、`CalendarViewModel.kt` | 点击日期能看到当天记录列表和详情 | 否 |
| Task 12：手动补记 | 支持指定日期补记 | `DayDetailScreen.kt`、`StoolRecordScreen.kt` | 补记后记录出现在对应日期 | 否 |
| Task 13：我的页面 | 实现今日概览和入口 | `MineScreen.kt` | 显示今日次数、今日总用时、设置入口 | 否 |
| Task 14：设置页面 | 实现设置读写 | `SettingsScreen.kt`、`SettingsViewModel.kt`、`SettingsDataStore.kt` | 修改提醒、声音震动、主题后可持久化 | 否 |
| Task 15：通知权限 | 处理 Android 13+ 通知权限 | `NotificationHelper.kt`、`MainActivity.kt` | 首次需要通知时能请求权限 | 是 |
| Task 16：5 分钟提醒 | 实现普通通知提醒 | `ReminderScheduler.kt`、`NotificationHelper.kt` | 切后台到 5 分钟能收到“拉完了吗？” | 是 |
| Task 17：10/15/20 分钟提醒 | 实现延长提醒链路 | `ReminderScheduler.kt`、`TimerViewModel.kt` | 每次延长后提醒文案正确，20 分钟严重提醒正确 | 是 |
| Task 18：主题模式 | 接入白天/夜间/跟随系统 | `Theme.kt`、`SettingsViewModel.kt` | 切换主题后界面生效并持久化 | 否 |
| Task 19：测试和修复 | 完成 P0 流程回归 | `docs/testing/TEST_PLAN.md`、相关代码 | P0 关键流程通过，崩溃和数据问题修复 | 是 |
| Task 20：P0 收尾 | 整理文档、版本和提交 | README、测试记录、Git | P0 可运行、可演示、可提交 | 是 |

## 下一步第一个开发任务

下一步建议执行：

```text
Task 6：拉完了按钮与基础记录
```

Task 6 只整理“拉完了”后的基础记录草稿，不实现 Room 数据库、通知或真实屎历保存。

## 任务状态

| Task | 状态 | 说明 |
|---|---|---|
| Task 0：项目准备与目录建立 | 已完成 | 已创建准备阶段目录、PRD、架构、任务、UI、数据、测试和注意事项文档 |
| Task 1：创建 Android 空项目 | 已完成 | Android Studio Empty Activity Compose 项目已创建；App 显示名为“拉了”；`tasks` 和 `:app:assembleDebug` 均构建成功 |
| Task 2：首页 | 已完成 | 已实现首页 MVP：标题、说明文案、快捷时长选择、开始/结束按钮和 Compose 内存状态；`:app:assembleDebug` 构建成功 |
| Task 3：导航结构 | 已完成 | 已新增 `LaLeApp`、`MainScaffold`、底部导航栏、屎历占位页和设置占位页；`:app:assembleDebug` 构建成功 |
| Task 4：计时页面基础 UI | 已完成 | 已增强首页前台计时 UI：目标时长、已用时间、剩余时间、进度条和超时提示；`:app:assembleDebug` 构建成功 |
| Task 5：计时逻辑 | 已完成 | 已拆出 `ToiletTimerState`、`TimerUiState`、计时计算和格式化纯函数，并补充单元测试；`:app:testDebugUnitTest` 和 `:app:assembleDebug` 均通过 |
