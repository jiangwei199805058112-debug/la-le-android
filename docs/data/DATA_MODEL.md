# 数据模型

## 1. ToiletSession

用于记录一次如厕过程。

| 字段 | 类型建议 | 允许为空 | P0 必须 | 说明 |
|---|---|---:|---:|---|
| `id` | `Long` | 否 | 是 | 主键，自增 |
| `startTime` | `Long?` | 是 | 是 | 开始时间戳；手动补记可为空 |
| `endTime` | `Long?` | 是 | 是 | 结束时间戳；手动补记可为空 |
| `durationSeconds` | `Long?` | 是 | 是 | 持续秒数；手动补记可为空 |
| `isManual` | `Boolean` | 否 | 是 | 是否为手动补记 |
| `isOvertime` | `Boolean` | 否 | 是 | 是否超过 10 分钟 |
| `overtimeLevel` | `Int` | 否 | 是 | 0 正常，1 偏久，2 严重久蹲 |
| `recordDate` | `String` | 否 | 是 | 记录所属日期，例如 `2026-06-22` |
| `createdAt` | `Long` | 否 | 是 | 创建时间戳 |

未来扩展字段：

- `updatedAt`
- `deletedAt` 或 `isDeleted`
- `source`
- `manualApproxTimeLabel`

## 2. StoolRecord

用于记录本次便便状态。

| 字段 | 类型建议 | 允许为空 | P0 必须 | 说明 |
|---|---|---:|---:|---|
| `id` | `Long` | 否 | 是 | 主键，自增 |
| `sessionId` | `Long` | 否 | 是 | 对应 `ToiletSession.id` |
| `resultType` | `String` | 否 | 是 | `success`、`fart`、`no_feeling`、`skip` |
| `shapeType` | `String?` | 是 | 是 | 一粒一粒、光滑香肠状、水样等 |
| `colorType` | `String?` | 是 | 是 | 棕色、深棕、黄色、绿色、黑色、红色等 |
| `colorHex` | `String?` | 是 | 是 | P0 可保存预设色 Hex，P1 色条使用 |
| `texture` | `String?` | 是 | 是 | 干、正常、黏、稀、水样、不确定 |
| `hardnessLevel` | `Int?` | 是 | 是 | 软硬程度 1-5 |
| `smoothnessLevel` | `Int?` | 是 | 是 | 顺畅程度 1-5 |
| `factorTags` | `String` | 否 | 是 | 标签列表，P0 可用逗号分隔或 JSON |
| `note` | `String?` | 是 | 是 | 用户文字备注 |
| `qualityTags` | `String` | 否 | 是 | 自动标签，如久蹲、偏干、颜色异常 |
| `createdAt` | `Long` | 否 | 是 | 创建时间戳 |

未来扩展字段：

- `isAbnormalColor`
- `source`
- `photoLocalPath`
- `aiSummary`
- `updatedAt`

## 3. AppSettings

用于保存 APP 设置。建议使用 DataStore。

| 字段 | 类型建议 | 默认值 | 允许为空 | P0 必须 | 说明 |
|---|---|---|---:|---:|---|
| `firstReminderMinutes` | `Int` | `5` | 否 | 是 | 第一次提醒时间 |
| `extendMinutes` | `Int` | `5` | 否 | 是 | 每次延长时间 |
| `severeOvertimeMinutes` | `Int` | `20` | 否 | 是 | 严重久蹲阈值 |
| `reminderMode` | `String` | `notification` | 否 | 是 | `notification` 或 `alarm` |
| `alarmEnabled` | `Boolean` | `false` | 否 | 是 | 闹钟提醒默认关闭 |
| `soundEnabled` | `Boolean` | `true` | 否 | 是 | 是否开启声音 |
| `vibrationEnabled` | `Boolean` | `true` | 否 | 是 | 是否开启震动 |
| `saveHistoryEnabled` | `Boolean` | `true` | 否 | 是 | 是否保存历史 |
| `themeMode` | `String` | `system` | 否 | 是 | `light`、`dark`、`system` |
| `calendarDefaultView` | `String` | `month` | 否 | 是 | `month` 或 `week` |
| `poopIconStyle` | `String` | `neutral` | 否 | 是 | `neutral`、`male`、`female` |
| `sensorSlopeEnabled` | `Boolean` | `true` | 否 | 规划中 | P2 体感坡度开关 |

未来扩展字段：

- `statisticsEnabled`
- `backupEnabled`
- `privacyLockEnabled`
- `lastExportAt`

## 4. 数据关系

```text
ToiletSession 1 ── 0..1 StoolRecord

AppSettings 独立保存，不直接关联记录表。
```

手动补记也建议创建一条 `ToiletSession`，并设置 `isManual = true`，再关联 `StoolRecord`。这样屎历和详情页可以统一读取。

