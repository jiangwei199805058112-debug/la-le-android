# 模块关系说明

## 1. 主流程

```text
首页
→ 计时页面
→ 这坨怎么样页面
→ 本地保存
→ 屎历页面
→ 某天详情
→ 手动补记
→ 我的页面
→ 设置页面
```

实际导航不是单向链条，而是围绕首页、屎历、我的三个主入口展开。

## 2. 模块图示

```text
HomeScreen
  ├── StartSession
  │   └── TimerScreen
  ├── NavigateToCalendar
  │   └── CalendarScreen
  └── NavigateToMine
      └── MineScreen

TimerScreen
  ├── ActiveSessionState
  ├── ReminderTrigger
  ├── ExtendSession
  ├── FinishSession
  │   └── StoolRecordScreen
  └── CancelSession

StoolRecordScreen
  ├── EditResultType
  ├── EditShapeColorTexture
  ├── EditHardnessSmoothness
  ├── EditFactorTagsAndNote
  ├── SaveStoolRecord
  │   └── LocalStorage
  └── NavigateToCalendarOrHome

CalendarScreen
  ├── MonthView
  ├── DateMarker
  ├── SelectDate
  │   └── DayDetailScreen
  └── AddManualRecord
      └── StoolRecordScreen

DayDetailScreen
  ├── SessionSummary
  ├── StoolRecordDetail
  └── AddManualRecord

MineScreen
  ├── TodayOverview
  ├── IconStyleEntry
  ├── DataManagementEntry
  └── NavigateToSettings

SettingsScreen
  ├── ReminderSettings
  ├── SoundVibrationSettings
  ├── ThemeSettings
  ├── CalendarDefaultView
  └── SensorSlopeToggle
```

## 3. 本地保存关系

```text
TimerScreen
  → 保存 ToiletSession

StoolRecordScreen
  → 保存 StoolRecord
  → 关联 ToiletSession.sessionId

SettingsScreen
  → 保存 AppSettings

CalendarScreen / DayDetailScreen / MineScreen
  → 读取 ToiletSession + StoolRecord
  → 生成日期标记、详情、今日概览
```

## 4. P0 模块依赖顺序

| 顺序 | 模块 | 依赖 |
|---:|---|---|
| 1 | 首页 | 无 |
| 2 | 导航 | 首页、占位页面 |
| 3 | 计时页面 | 设置默认值、通知规划 |
| 4 | 基础记录 | `ToiletSession` |
| 5 | 这坨怎么样 | `StoolRecord`、标签和选项 |
| 6 | 本地保存 | Room、Repository |
| 7 | 屎历 | 本地记录读取 |
| 8 | 某天详情 | 日期筛选、记录详情 |
| 9 | 手动补记 | 指定日期、手动 Session |
| 10 | 我的和设置 | DataStore、记录统计 |

