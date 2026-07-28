# 每日定时提醒 App 📱⏰

一个简洁的安卓应用：**每天在设定时间弹出通知提醒**，文案从你预设的列表中随机或顺序选取。

## ✨ 功能

- ⏰ 每天固定时间弹出系统通知
- 📝 预设文案列表（默认6条，可自行增删）
- 🎲 支持**随机**或**顺序轮播**两种文案模式
- 🔁 开机自启，闹钟自动恢复
- 🎨 Material Design 界面

## 🚀 三步获取 APK（无需安装Android Studio）

### 第1步：创建GitHub仓库
1. 打开 [github.com](https://github.com)，登录/注册
2. 点击右上角 **+** → **New repository**
3. 仓库名填 `DailyReminder`，选 **Public**，点 **Create repository**

### 第2步：上传代码
你有**两种方式**上传：

**方式A：网页直接上传（最简单）**
1. 下载本项目的 `DailyReminder.zip`，解压
2. 在GitHub仓库页面，点击 **uploading an existing file** 链接
3. 把解压后的 `DailyReminder` 文件夹里**所有文件和文件夹**拖进去
4. 点击 **Commit changes**

**方式B：用Git命令行**
```bash
# 在解压后的 DailyReminder 文件夹里执行
git init
git add .
git commit -m "初始提交"
git remote add origin https://github.com/你的用户名/DailyReminder.git
git push -u origin main
```

### 第3步：下载APK
1. 代码推上去后，GitHub 会自动开始构建
2. 点击仓库顶部的 **Actions** 标签页，等待绿色 ✅ 出现
3. 点进去 → 在底部 **Artifacts** 区域找到 `DailyReminder-Debug-APK`
4. 点击下载 → 得到 `app-debug.apk`

### 第4步：安装到手机
1. 把 APK 传到手机（微信文件传输/数据线/邮件都行）
2. 手机打开 APK 文件，允许「安装未知来源应用」
3. 安装完成，打开 App，设置时间，开启提醒 🎉

---

## 🛠 本地开发（可选）

如果你装了 Android Studio，直接 `File → Open` 打开本项目文件夹，点 ▶️ Run 即可。

## 📁 项目结构

```
DailyReminder/
├── .github/workflows/build-apk.yml   # GitHub Actions自动构建
├── app/
│   ├── build.gradle                   # 模块构建配置
│   └── src/main/
│       ├── AndroidManifest.xml        # 权限 + 组件注册
│       ├── java/com/dailyreminder/
│       │   ├── MainActivity.kt        # 主界面
│       │   ├── ReminderReceiver.kt    # 闹钟→通知
│       │   ├── ReminderScheduler.kt   # 闹钟调度
│       │   ├── Preferences.kt         # 本地存储
│       │   ├── BootReceiver.kt       # 开机恢复
│       │   └── MessageAdapter.kt      # 文案列表
│       └── res/                       # 布局/图标/主题
├── gradle/wrapper/                    # Gradle包装器
├── build.gradle                       # 项目级构建
├── settings.gradle
└── README.md
```

## ⚙️ 技术栈

Kotlin · Android SDK 34 · AlarmManager · NotificationManager · SharedPreferences · Material Design 3
