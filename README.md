# Saison · 订阅管理（精简版）

基于 [JoyinJoester/Saison](https://github.com/JoyinJoester/Saison)（GPL-3.0）精简而来，**只保留订阅管理**，移除了任务、日历、课程表、番茄钟、节拍器、习惯/日常、事件、买断（倒数日）、桌面小部件、通知、WebDAV 备份、本地导入导出、加密、Saison Plus / 支付 / 赞助等全部无关内容。

## 功能

- 订阅列表：新增 / 编辑 / 删除，搜索，按状态（全部 / 生效中 / 已逾期 / 已中断）与分类筛选
- 费用统计：累计花费、月均 / 日均成本、下次续费日期
- 订阅详情：续费历史记录、手动续费、跳过周期、中断 / 恢复、结束日期
- 分类管理：新增 / 重命名 / 删除
- 外观设置：13 个季节主题 + 动态取色，浅色 / 深色 / 跟随系统 / 动态时间

## 构建

- Android 10（API 29）及以上
- Android Studio（JDK 17）打开后直接运行，或：

```
./gradlew assembleDebug
```

## 技术栈

Kotlin · Jetpack Compose (Material 3) · Hilt · Room · DataStore · Navigation Compose

## 结构

```
app/src/main/java/takagi/ru/saison/
├── data/        # Room（订阅 / 订阅历史 / 分类）、DataStore（主题偏好）、Repository
├── di/          # Hilt 模块
├── domain/      # SkipDuration
├── ui/
│   ├── navigation/   # 订阅列表 → 订阅详情 / 设置
│   ├── screens/      # subscription、settings
│   ├── components/   # SubscriptionItemCompact
│   └── theme/        # 季节主题
└── util/        # 续费 / 日期 / 统计 / 校验 / 历史记录
```

## 与原版数据库的兼容

数据库版本为 18，包含 `17 → 18` 迁移：保留原版的 `subscriptions`、`subscription_history`、`categories` 三张表及其数据，删除其余无关表。从原版直接覆盖安装可保留订阅数据。
