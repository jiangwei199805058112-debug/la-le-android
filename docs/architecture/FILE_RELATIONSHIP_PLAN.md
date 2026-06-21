# 文件关系规划

此文件用于规划未来 Android 项目主要代码文件。当前阶段不创建这些 Kotlin 文件，只明确长期结构和依赖关系。

## 1. 未来推荐包结构

```text
app/src/main/java/com/lale/app/
├── MainActivity.kt
├── LaLeApp.kt
├── navigation/
│   └── AppNavGraph.kt
├── ui/
│   ├── home/
│   │   └── HomeScreen.kt
│   ├── timer/
│   │   ├── TimerScreen.kt
│   │   └── TimerViewModel.kt
│   ├── stool/
│   │   ├── StoolRecordScreen.kt
│   │   └── StoolRecordViewModel.kt
│   ├── calendar/
│   │   ├── CalendarScreen.kt
│   │   ├── DayDetailScreen.kt
│   │   └── CalendarViewModel.kt
│   ├── mine/
│   │   └── MineScreen.kt
│   ├── settings/
│   │   ├── SettingsScreen.kt
│   │   └── SettingsViewModel.kt
│   ├── components/
│   │   ├── PoopIcon.kt
│   │   ├── HardnessSlider.kt
│   │   ├── ShiliSlopeView.kt
│   │   ├── ColorSelector.kt
│   │   └── FactorTagChips.kt
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt
│   │   ├── ToiletSessionDao.kt
│   │   ├── StoolRecordDao.kt
│   │   └── SettingsDataStore.kt
│   ├── model/
│   │   ├── ToiletSession.kt
│   │   ├── StoolRecord.kt
│   │   └── AppSettings.kt
│   └── repository/
│       ├── SessionRepository.kt
│       ├── StoolRepository.kt
│       └── SettingsRepository.kt
├── notification/
│   ├── ReminderScheduler.kt
│   └── NotificationHelper.kt
├── sensor/
│   └── SlopeSensorManager.kt
└── util/
    ├── TimeFormat.kt
    ├── DateUtils.kt
    └── QualityTagGenerator.kt
```

## 2. 文件用途与阶段

| 文件 | 用途 | 阶段 |
|---|---|---|
| `MainActivity.kt` | Android 入口，挂载 Compose | P0 |
| `LaLeApp.kt` | 应用根组件，提供主题和导航 | P0 |
| `navigation/AppNavGraph.kt` | 管理首页、计时、记录、屎历、我的、设置路由 | P0 |
| `ui/home/HomeScreen.kt` | 首页，“我拉”、屎历、我的入口 | P0 |
| `ui/timer/TimerScreen.kt` | 计时 UI、延长、拉完了、取消 | P0 |
| `ui/timer/TimerViewModel.kt` | 计时状态、提醒节点、结束记录 | P0 |
| `ui/stool/StoolRecordScreen.kt` | “这坨怎么样”表单 | P0 |
| `ui/stool/StoolRecordViewModel.kt` | 表单状态、保存、跳过 | P0 |
| `ui/calendar/CalendarScreen.kt` | 屎历月视图和日期标记 | P0 |
| `ui/calendar/DayDetailScreen.kt` | 某天详情列表和添加入口 | P0 |
| `ui/calendar/CalendarViewModel.kt` | 月数据、日详情数据、日期筛选 | P0 |
| `ui/mine/MineScreen.kt` | 我的页面、今日概览、设置入口 | P0 |
| `ui/settings/SettingsScreen.kt` | 设置 UI | P0 |
| `ui/settings/SettingsViewModel.kt` | DataStore 设置读写 | P0 |
| `ui/components/PoopIcon.kt` | 屎历图标和基础便便图标 | P0/P1 |
| `ui/components/HardnessSlider.kt` | P0 普通软硬滑块 | P0 |
| `ui/components/ShiliSlopeView.kt` | 屎力坡静态和后续互动视觉 | P1/P2/P3 |
| `ui/components/ColorSelector.kt` | P0 预设颜色，P1 色条 | P0/P1 |
| `ui/components/FactorTagChips.kt` | 影响因素标签选择 | P0 |
| `ui/theme/Color.kt` | Material 3 色彩 | P0 |
| `ui/theme/Theme.kt` | 白天、夜间、跟随系统主题 | P0 |
| `ui/theme/Type.kt` | 字体排版 | P0 |
| `data/local/AppDatabase.kt` | Room 数据库入口 | P0 |
| `data/local/ToiletSessionDao.kt` | `ToiletSession` 增删查 | P0 |
| `data/local/StoolRecordDao.kt` | `StoolRecord` 增删查 | P0 |
| `data/local/SettingsDataStore.kt` | 设置持久化 | P0 |
| `data/model/ToiletSession.kt` | 如厕过程实体 | P0 |
| `data/model/StoolRecord.kt` | 便便状态实体 | P0 |
| `data/model/AppSettings.kt` | 设置模型 | P0 |
| `data/repository/SessionRepository.kt` | 如厕记录数据入口 | P0 |
| `data/repository/StoolRepository.kt` | 便便记录数据入口 | P0 |
| `data/repository/SettingsRepository.kt` | 设置数据入口 | P0 |
| `notification/ReminderScheduler.kt` | 5/10/15/20 分钟提醒调度 | P0 |
| `notification/NotificationHelper.kt` | 通知渠道、权限后通知展示 | P0 |
| `sensor/SlopeSensorManager.kt` | 手机倾斜坡度读取和平滑 | P2 |
| `util/TimeFormat.kt` | 秒数和时间戳格式化 | P0 |
| `util/DateUtils.kt` | 日期、月份、记录所属日处理 | P0 |
| `util/QualityTagGenerator.kt` | 生成“久蹲”“偏干”“颜色异常”等标签 | P0 |

## 3. 依赖关系

```text
MainActivity
  → LaLeApp
    → Theme
    → AppNavGraph

AppNavGraph
  → HomeScreen
  → TimerScreen
  → StoolRecordScreen
  → CalendarScreen
  → DayDetailScreen
  → MineScreen
  → SettingsScreen

TimerViewModel
  → SessionRepository
  → SettingsRepository
  → ReminderScheduler

StoolRecordViewModel
  → StoolRepository
  → SessionRepository
  → QualityTagGenerator

CalendarViewModel
  → SessionRepository
  → StoolRepository
  → DateUtils

SettingsViewModel
  → SettingsRepository
  → SettingsDataStore

Repositories
  → AppDatabase / DAO / DataStore
```

## 4. P0 文件

P0 建议实现 29-32 个 Kotlin 文件，覆盖入口、导航、基础页面、ViewModel、本地数据、通知和工具。`ShiliSlopeView.kt` 可以在 P0 只保留静态占位或不实现，软硬记录先用 `HardnessSlider.kt`。

## 5. P1/P2/P3 文件

| 阶段 | 规划 |
|---|---|
| P1 | 强化 `ColorSelector.kt`、`ShiliSlopeView.kt`、`PoopIcon.kt`，增加周视图和更完整补记 UI |
| P2 | 新增或完善 `sensor/SlopeSensorManager.kt`，让屎力坡接入 SensorManager |
| P3 | 在组件或动画包中增加滚动、弹跳、贴地、流淌、成就和统计趋势文件 |

## 6. 预计文件数量

| 类型 | 数量 |
|---|---:|
| 未来核心 Kotlin 文件 | 38 |
| P0 预计 Kotlin 文件 | 29-32 |
| P1 预计新增/扩展文件 | 6-10 |
| P2 预计新增/扩展文件 | 2-5 |
| P3 预计新增/扩展文件 | 5-10 |

