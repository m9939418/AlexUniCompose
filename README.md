# 📱 AlexUniCompose - News App (Jetpack Compose + Clean Architecture)

使用 **Kotlin + Jetpack Compose + Clean Architecture + Hilt + Paging 3 + Retrofit + Kotlinx Serialization + Coil** 打造的新聞列表 App。程式碼結構清晰、模組化，採用業界主流 Android 架構與最佳實務，並基於高效的初始化系統與優化後的 ImageLoader，讓整體效能與維護性兼具。

---

## 🚀 技術架構總覽

### **🔹 UI Layer**

* Jetpack Compose（Material3）
* LazyColumn + Paging Compose
* Image loading：Coil（自定義 Cache 與 Memory 配置）
* Custom Tab（由下往上動畫）

### **🔹 Presentation Layer**

* ViewModel（Hilt 注入）
* Flow + StateFlow
* Paging 3：cachedIn + LazyPagingItems

### **🔹 Domain Layer**

* UseCase：`FetchNewsUseCase`
* Domain models：`News` / `Data`

### **🔹 Data Layer**

* Repository Pattern：`NewsRepository` + `NewsRepositoryImpl`
* Retrofit（Kotlinx Serialization Converter）
* BaseDto / Resource / SafeApiCall（完整錯誤處理）
* PagingSource：`NewsPagingSource`

### **🔹 App Initialization（業界級架構）**

* AppInitializers（集中式初始化）
* CoilInitializer
* Hilt Multibindings

---

## 📦 專案資料夾結構

```
app/
 ├─ core/
 │   ├─ di/                 # Hilt 模組 (ApiModule, Binds Modules)
 │   ├─ network/           # BaseDto, Resource, SafeApiCall
 │   └─ utils/             # 工具類：時間格式、CustomTabs、Formatter 等
 ├─ feature/
 │   └─ home/
 │        ├─ data/         # DTO, Mapper, RepositoryImpl
 │        ├─ domain/       # Repository Interface + UseCase
 │        └─ presentation/ # ViewModel + Compose UI
 ├─ MainActivity.kt
 └─ App.kt
```

---

## 📰 功能特色

### ✔ **分頁新聞列表（Paging 3）**

* 自動載入下一頁
* 網路錯誤重試
* Loading/Empty/Error 狀態完整處理

### ✔ **點擊開啟 Custom Tab（底部滑入動畫）**

* 使用自定義動畫 `slide_in_up` / `slide_out_down`
* 保留 Chrome Cookies / 登入狀態

### ✔ **高效影像載入（Coil + OkHttp 優化）**

* 25% Memory Cache
* 4% Disk Cache
* Lazy ImageLoader 初始化

### ✔ **乾淨架構（Clean Architecture）**

* UseCase → Repository → PagingSource → ViewModel → Compose
* 好測試、好維護、易擴充

---

## 🛠 初始化架構（AppInitializers）

* 所有初始化（Coil、Crashlytics、Logging…）集中管理
* Hilt Multibindings 自動註冊
* App 啟動時會依序初始化

```kotlin
class App : Application() {
    @Inject lateinit var initializers: AppInitializers

    override fun onCreate() {
        super.onCreate()
        initializers.initialize(this)
    }
}
```

---

## 🧩 Networking（Retrofit + Kotlinx Serialization）

* Base URL：`https://webapi.chinatimes.com/`
* Kotlinx Serialization 解析效率高 + 無反射
* SafeApiCall 統一錯誤處理

```kotlin
suspend fun <T> safeApiCall(
    request: suspend () -> Response<T>,
    response: (T) -> Resource<R>
)
```

---

## 📡 資料流程（核心流程）

```
UI (HomeScreen)
      ↓
ViewModel.newsPagingFlow
      ↓
FetchNewsUseCase()
      ↓
Pager + PagingConfig
      ↓
NewsPagingSource.load()
      ↓
Repository.fetchNews(page)
      ↓
Retrofit → SafeApiCall → BaseDto
      ↓
Mapper → Domain Model
      ↓
Flow<PagingData<News>> → Compose UI
```

---

## 🖼 UI 呈現（News 卡片）

* CachedAsyncImage + RoundedCorner
* category badge
* publishDatetime → `fmtDay()`（幾分鐘前）

---

## 🔒 錯誤處理（Resource + SafeApiCall）

* HTTP 錯誤 mapping（400 / 401 / 403 / 429 / 500 / 503）
* SSL / Timeout / JsonParseException
* 一律轉成 `Resource.Error(msg)` 回 ViewModel

---

## 🌐 Custom Tabs

```kotlin
val customTabsIntent = CustomTabsIntent.Builder()
    .setShowTitle(true)
    .setStartAnimations(context, R.anim.slide_in_up, R.anim.stay)
    .setExitAnimations(context, R.anim.stay, R.anim.slide_out_down)
    .build()
```

---

## 🧪 待補強（下一步 Roadmap）

### ✔（建議）加入

* ViewModel UIState
* Domain Result 型態 (`Result<Success, Error>`)
* Preloading / Placeholder Skeleton
* Offline Cache（Room + RemoteMediator）
* Compose Navigation

---

## 👨‍💻 作者

**Alex Yang** — 資深 Android 工程師

* Jetpack Compose
* Clean Architecture
* Multi-module
* CI/CD、Kotlin、Hilt、Coroutines

---

