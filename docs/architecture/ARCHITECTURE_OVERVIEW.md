# 架构总览

## 1. 推荐 Android 技术栈

| 类型 | 推荐方案 |
|---|---|
| 语言 | Kotlin |
| UI | Jetpack Compose |
| 架构 | 简单 MVVM |
| 页面导航 | Navigation Compose |
| 本地数据库 | Room |
| 设置存储 | DataStore |
| 异步 | Kotlin Coroutine + Flow |
| 通知 | Android Notification |
| 主题 | Material 3 Light / Dark Theme |
| 传感器 | SensorManager，P2 用于屎力坡体感坡度 |

## 2. 推荐架构

第一版采用简单 MVVM，不引入复杂分层框架。

```text
Screen / Composable
→ ViewModel
→ Repository
→ Room DAO / DataStore
```

P0 阶段重点是功能闭环和本地可靠保存，暂不引入后端、账号、云同步、复杂动画引擎或 AI 服务。

## 3. 页面层、状态层、数据层、通知层关系

```text
页面层 Screen
  读取 ViewModel state
  发送用户事件

状态层 ViewModel
  管理计时、表单、页面状态
  调用 Repository 保存和读取
  触发通知调度

数据层 Repository
  封装 Room 和 DataStore
  对页面隐藏存储细节

通知层 ReminderScheduler / NotificationHelper
  根据计时状态和设置触发提醒
  处理 Android 13+ 通知权限后的展示
```

## 4. 为什么第一版不做后端

- PRD 明确第一版不做登录、不做服务器、不做云同步。
- 核心用户流程只依赖本机数据即可完成。
- 后端会引入账号、安全、同步冲突、隐私合规和部署成本。
- 排便记录属于敏感生活数据，第一版本地保存更符合最小化原则。

## 5. 为什么第一版本地保存即可

- MVP 成功标准是能记录、提醒、保存、查看。
- Room 足够保存 `ToiletSession` 和 `StoolRecord`。
- DataStore 足够保存提醒、主题、声音震动等设置。
- 断网可用是 PRD 的明确目标。

## 6. 为什么复杂动画和体感功能放到后续阶段

- 屎力坡的完整动画依赖传感器、动画稳定性、性能调优和真机验证。
- P0 只需要保存 `hardnessLevel`，普通 Slider 就能完成数据闭环。
- 过早做动画会拖慢核心流程，且容易遮蔽本地保存、通知、屎历等基础问题。
- 体感坡度不属于健康记录数据，只影响表现，适合在 P2 之后独立开发和测试。

## 7. P0 架构边界

P0 只要求：

- Compose 页面能跑通。
- ViewModel 管理页面状态。
- Room 保存如厕和便便记录。
- DataStore 保存设置。
- 普通通知可触发。
- 所有医疗相关内容只做生活观察提示，不做诊断。

