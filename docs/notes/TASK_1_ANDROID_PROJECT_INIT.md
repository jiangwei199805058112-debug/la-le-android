# Task 1 Android 空项目初始化记录

## 1. 执行结果

状态：已完成

Android Studio 已创建 Empty Activity Jetpack Compose 项目。Codex 已完成 Task 1 收尾检查、显示名调整、构建验证和任务状态更新。

## 2. 本次创建或确认的 Android 项目文件

| 路径 | 作用 |
|---|---|
| `settings.gradle.kts` | Gradle 项目设置，root project 为 `LaLe`，包含 `:app` 模块 |
| `build.gradle.kts` | 根项目插件声明 |
| `gradle.properties` | Gradle JVM 参数、配置缓存、Kotlin 代码风格 |
| `gradlew` | Unix Gradle Wrapper |
| `gradlew.bat` | Windows Gradle Wrapper |
| `gradle/wrapper/` | Gradle Wrapper jar 和 properties |
| `gradle/libs.versions.toml` | AGP、Kotlin、Compose、AndroidX 版本目录 |
| `gradle/gradle-daemon-jvm.properties` | Gradle Daemon Java 21 toolchain criteria |
| `app/build.gradle.kts` | Android app module 配置 |
| `app/src/main/AndroidManifest.xml` | Android 清单，使用 `@string/app_name` 作为显示名 |
| `app/src/main/java/com/jiangwei/lale/MainActivity.kt` | Compose 空项目占位页 |
| `app/src/main/java/com/jiangwei/lale/ui/theme/` | Material 3 Light / Dark 主题模板 |
| `app/src/main/res/values/strings.xml` | App 显示名，已配置为“拉了” |

## 3. Android Studio 和 SDK 安装情况

| 项目 | 当前值 |
|---|---|
| Android Studio | `AI-261.23567.138.2611.15646644`，目录标识 `AndroidStudio2026.1.1` |
| Android Studio 路径 | `C:\Program Files\Android\Android Studio` |
| Android SDK 路径 | `C:\Users\xu\AppData\Local\Android\Sdk` |
| 已安装 SDK Platform | `android-36.1` |
| 已安装 Build Tools | `36.0.0`、`36.1.0`、`37.0.0` |
| 命令行 JDK | `java` 未加入 PATH；验证时临时使用 Android Studio bundled JBR |
| JBR 路径 | `C:\Program Files\Android\Android Studio\jbr` |

## 4. 项目配置

| 项目 | 当前值 |
|---|---|
| Package name / namespace | `com.jiangwei.lale` |
| Application ID | `com.jiangwei.lale` |
| App 显示名称 | `拉了` |
| UI | Jetpack Compose |
| 主题 | Material 3，保留 Light / Dark / Dynamic Color 模板 |
| `minSdk` | 26 |
| `targetSdk` | 36 |
| `compileSdk` | `android-36.1` |
| Kotlin Gradle Plugin | 2.2.10 |
| Android Gradle Plugin | 9.2.1 |
| Gradle Wrapper | 9.4.1 |
| Gradle embedded Kotlin | 2.3.0 |
| Launcher JVM | JetBrains JBR 21.0.10 |

说明：Android Studio 提示 Kotlin 2.3.10 available，但本次没有升级 Kotlin、Gradle 或 AGP。

## 5. 验证命令

由于 `java` 未加入 PATH，命令行验证时先临时设置：

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
```

已执行：

```powershell
.\gradlew.bat tasks
.\gradlew.bat :app:assembleDebug
```

## 6. 构建结果

| 命令 | 结果 |
|---|---|
| `.\gradlew.bat tasks` | 成功 |
| `.\gradlew.bat :app:assembleDebug` | 成功 |

Debug APK 已生成：

```text
app/build/outputs/apk/debug/app-debug.apk
```

构建日志中出现一条非阻塞提示：

```text
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so.
```

该提示没有导致构建失败，当前不需要处理。

## 7. Git 跟踪检查

`local.properties` 存在于本地，但未被 Git 跟踪，符合要求。
