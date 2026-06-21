# 拉了

《拉了》是一款以排便记录、如厕计时和屎历查看为核心的 Android 生活记录 APP。第一版目标是让用户能快速开始一次如厕计时、收到久蹲提醒、保存便便状态，并在本地屎历中回看记录。

## 技术栈建议

| 类型 | 建议 |
|---|---|
| 语言 | Kotlin |
| UI | Jetpack Compose |
| 架构 | 简单 MVVM |
| 本地数据库 | Room |
| 设置存储 | DataStore |
| 通知 | Android Notification |
| 主题 | Material 3 Light / Dark Theme |
| 后续传感器 | SensorManager |

## 当前阶段

项目准备阶段。当前只建立目录、PRD、架构规划、数据模型、任务拆分、测试清单和开发顺序，不实现正式 APP 功能。

## 目录结构

```text
docs/
├── prd/            PRD 原文和摘要
├── architecture/   架构、模块关系、文件关系、文件数量估算
├── tasks/          开发任务拆分
├── ui/             页面流程和屎力坡交互规划
├── data/           数据模型和字段说明
├── testing/        测试计划和验收清单
└── notes/          开发注意事项
planning/           路线图和开发优先级
app/                后续 Android 项目代码目录
```

## 如何继续开发

下一步从 `docs/tasks/TASK_BREAKDOWN.md` 的 Task 1 开始：创建 Android Kotlin + Jetpack Compose 空项目。每次只做一个 Task，完成后运行对应验证，再进入下一项。

## 当前不做

- 不做完整 APP 功能实现
- 不做复杂动画和完整屎力坡体感
- 不做 AI、账号、服务器、云同步
- 不做医疗诊断或病因判断

