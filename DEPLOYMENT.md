# 仓库管理收银系统 - 部署文档

## 环境要求

1. **操作系统**：Windows 10/11，macOS 10.15+，Linux Ubuntu 18.04+
2. **开发工具**：
   - Android Studio 2022.1.1 或更高版本
   - Gradle 7.5 或更高版本
   - JDK 11 或更高版本
3. **Android SDK**：
   - API Level 33 或更高版本
   - Android Build Tools 33.0.2 或更高版本
   - Android Emulator 或真实 Android 设备（Android 6.0+）

## 构建步骤

### 1. 克隆代码仓库

```bash
git clone <仓库地址>
cd <项目目录>
```

### 2. 配置环境变量

确保以下环境变量已正确配置：

- `ANDROID_HOME`：指向 Android SDK 安装目录
- `JAVA_HOME`：指向 JDK 安装目录
- `PATH`：包含 Gradle 可执行文件路径

### 3. 构建 APK

#### 使用 Android Studio 构建

1. 打开 Android Studio
2. 选择「Open an existing project」，导航到项目目录并打开
3. 等待项目同步完成
4. 点击菜单栏的「Build」→「Build Bundle(s) / APK(s)」→「Build APK(s)」
5. 构建完成后，APK 文件将生成在 `app/build/outputs/apk/debug/` 目录下

#### 使用 Gradle 命令行构建

```bash
# 构建 Debug 版本
./gradlew assembleDebug

# 构建 Release 版本
./gradlew assembleRelease
```

构建完成后，APK 文件将生成在 `app/build/outputs/apk/` 目录下。

## 部署到设备

### 使用 Android Studio 部署

1. 确保 Android 设备已连接到电脑，并启用了「开发者选项」和「USB 调试」
2. 在 Android Studio 中，点击工具栏的「Run」按钮或使用快捷键 `Shift + F10`
3. 选择要部署的设备，点击「OK」
4. 应用将自动安装并运行在设备上

### 使用 ADB 命令行部署

```bash
# 安装 Debug 版本
adb install app/build/outputs/apk/debug/app-debug.apk

# 安装 Release 版本
adb install app/build/outputs/apk/release/app-release.apk
```

## 发布说明

### 版本号：v1.0.0

#### 发布日期：2024-01-15

#### 主要功能

1. 商品管理
   - 添加、编辑、删除商品
   - 商品分类管理
   - 商品上架/下架状态管理
   - 库存数量管理

2. 条形码扫描
   - 使用手机相机扫描商品条形码
   - 自动填充商品信息

3. 搜索与筛选
   - 按商品名称、分类、条形码搜索
   - 按分类筛选商品
   - 搜索结果高亮显示

4. 数据导入导出
   - 支持从 CSV 文件导入商品数据
   - 支持将商品数据导出为 CSV 文件

#### 技术栈

- **开发语言**：Kotlin
- **UI 框架**：Android Jetpack (View Binding, RecyclerView)
- **数据库**：Room Persistence Library
- **条形码扫描**：ZXing Android Embedded
- **构建工具**：Gradle

#### 兼容性

- 支持 Android 6.0 (API Level 23) 及以上版本
- 适配各种屏幕尺寸和分辨率

## 常见问题解决

### 1. 构建失败：找不到 Android SDK

确保 `ANDROID_HOME` 环境变量已正确配置，或在 Android Studio 中设置正确的 SDK 路径。

### 2. 设备连接问题

- 确保设备已启用「开发者选项」和「USB 调试」
- 尝试更换 USB 数据线或 USB 端口
- 重启设备和电脑

### 3. 扫描条形码无反应

- 确保应用已获得相机权限
- 确保条形码清晰可见，光线充足
- 尝试调整设备与条形码的距离

## 维护与更新

### 代码结构

```
app/src/main/java/com/example/inventorypos/
├── data/               # 数据层
│   ├── AppDatabase.kt  # 数据库实例
│   ├── Product.kt      # 商品实体类
│   └── ProductDao.kt   # 数据库操作接口
├── MainActivity.kt     # 主活动，商品列表
├── AddEditProductActivity.kt  # 添加/编辑商品活动
├── ProductAdapter.kt   # 商品列表适配器
└── ScanBarcodeActivity.kt     # 条形码扫描活动
```

### 添加新功能流程

1. 在 `data/` 目录下定义新的实体类和 DAO 接口
2. 创建新的 Activity 或 Fragment 实现 UI
3. 在 `AndroidManifest.xml` 中注册新的组件
4. 编写测试用例
5. 运行构建和测试
6. 生成发布版本

## 联系方式

如有任何问题或建议，请联系开发团队：

- 邮箱：<联系方式>
- GitHub Issues：<GitHub 仓库地址>/issues

---

**© 2026 仓库管理收银系统. All rights reserved.**
