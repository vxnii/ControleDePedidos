# 🔧 Notas Técnicas - Controle de Pedidos

## 📦 Estrutura Final do Projeto

```
ControleDePedidos/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/controledepedidos/
│   │   │   ├── MainActivity.kt                    (Atividade principal)
│   │   │   ├── data/
│   │   │   │   ├── database/
│   │   │   │   │   ├── AppDatabase.kt            (Room Database Config)
│   │   │   │   │   └── DatabaseInitializer.kt    (Seed initial data)
│   │   │   │   ├── dao/
│   │   │   │   │   ├── UserDao.kt                (User queries)
│   │   │   │   │   ├── CustomerDao.kt            (Customer CRUD)
│   │   │   │   │   ├── ProductDao.kt             (Product CRUD)
│   │   │   │   │   └── OrderDao.kt               (Order + Join query)
│   │   │   │   ├── entity/
│   │   │   │   │   ├── User.kt                   (User table)
│   │   │   │   │   ├── Customer.kt               (Customer table)
│   │   │   │   │   ├── Product.kt                (Product table)
│   │   │   │   │   └── Order.kt                  (Order table com ForeignKeys)
│   │   │   │   ├── repository/
│   │   │   │   │   └── AppRepository.kt          (Data access layer)
│   │   │   │   └── datastore/
│   │   │   │       └── SettingsManager.kt        (DataStore config)
│   │   │   ├── ui/
│   │   │   │   ├── screens/
│   │   │   │   │   ├── LoginScreen.kt            (Login com validação)
│   │   │   │   │   ├── HomeScreen.kt             (Menu principal)
│   │   │   │   │   ├── CustomerScreen.kt         (List + CRUD)
│   │   │   │   │   ├── ProductScreen.kt          (List + CRUD)
│   │   │   │   │   ├── OrderScreen.kt            (List + Create)
│   │   │   │   │   ├── SettingsScreen.kt         (Config + DataStore)
│   │   │   │   │   └── SplashScreen.kt           (Welcome screen)
│   │   │   │   ├── components/
│   │   │   │   │   ├── FormComponents.kt         (PhoneTextField, PriceTextField, etc)
│   │   │   │   │   └── CardComponents.kt         (ErrorCard, SuccessCard, LoadingCard)
│   │   │   │   ├── viewmodel/
│   │   │   │   │   ├── LoginViewModel.kt         (Login logic)
│   │   │   │   │   ├── CustomerViewModel.kt      (Customer logic)
│   │   │   │   │   ├── ProductViewModel.kt       (Product logic)
│   │   │   │   │   └── OrderViewModel.kt         (Order logic)
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Theme.kt                  (Material 3 Theme)
│   │   │   │   │   ├── Color.kt                  (Color palette)
│   │   │   │   │   └── Type.kt                   (Typography)
│   │   │   │   └── extensions/
│   │   │   │       └── FormatUtils.kt            (Date, Currency formatting)
│   │   │   └── navigation/
│   │   │       └── NavGraph.kt                   (Navigation routes)
│   │   └── res/
│   │       ├── values/
│   │       │   ├── strings.xml
│   │       │   ├── colors.xml
│   │       │   └── themes.xml
│   │       └── mipmap/ (Ícones de app)
│   ├── build.gradle.kts                          (Config de build)
│   └── proguard-rules.pro
├── gradle/
│   ├── libs.versions.toml                        (Version catalog)
│   └── wrapper/
├── settings.gradle.kts
├── build.gradle.kts
├── local.properties                              (Android SDK config)
├── README.md                                     (Este documento)
├── PROJETO_COMPLETO.md                           (Resumo do projeto)
├── GUIA_DEMONSTRACAO.md                          (Como demonstrar)
└── gradlew / gradlew.bat
```

---

## 🎨 Padrão de Arquitetura - MVVM

### Camadas

```
┌─────────────────────────────┐
│         UI Layer            │
│  (Composables, ViewModels)  │
├─────────────────────────────┤
│      Domain Layer           │
│  (Business Logic, Entities) │
├─────────────────────────────┤
│      Data Layer             │
│  (Repository, DAO, Room)    │
├─────────────────────────────┤
│     Local Database          │
│   (SQLite via Room)         │
└─────────────────────────────┘
```

### Fluxo de Dados

```
User Action
    ↓
Composable
    ↓
ViewModel (StateFlow/collect)
    ↓
Repository
    ↓
DAO
    ↓
Room Database
    ↓
[Response Flow back up]
    ↓
Recompose UI
```

---

## 💾 Banco de Dados - Schema

### Tabela: users
```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL
);
```

### Tabela: customers
```sql
CREATE TABLE customers (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    phone TEXT NOT NULL,
    email TEXT NOT NULL,
    city TEXT NOT NULL
);
```

### Tabela: products
```sql
CREATE TABLE products (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    description TEXT NOT NULL,
    price REAL NOT NULL,
    stockQuantity INTEGER NOT NULL
);
```

### Tabela: orders (com Foreign Keys)
```sql
CREATE TABLE orders (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    customerId INTEGER NOT NULL,
    productId INTEGER NOT NULL,
    quantity INTEGER NOT NULL,
    orderDate TEXT NOT NULL,
    orderTime TEXT NOT NULL,
    totalValue REAL NOT NULL,
    FOREIGN KEY (customerId) REFERENCES customers(id) ON DELETE CASCADE,
    FOREIGN KEY (productId) REFERENCES products(id) ON DELETE CASCADE
);

CREATE INDEX idx_orders_customerId ON orders(customerId);
CREATE INDEX idx_orders_productId ON orders(productId);
```

---

## 🔄 Fluxo de Navegação

```
Login Screen (Splash)
    ↓
Home Screen
    ├─→ Customers Screen
    │   ├─→ Add/Edit Customer Screen
    │   └─→ Back to Customers
    ├─→ Products Screen
    │   ├─→ Add/Edit Product Screen
    │   └─→ Back to Products
    ├─→ Orders Screen
    │   ├─→ Add Order Screen (com DatePicker/TimePicker)
    │   └─→ Back to Orders
    └─→ Settings Screen
        └─→ Back to Home
```

### Navigation Routes (NavGraph.kt)

```kotlin
sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object Customers : Screen("customers")
    object Products : Screen("products")
    object Orders : Screen("orders")
    object Settings : Screen("settings")
    object AddEditCustomer : Screen("add_edit_customer?customerId={customerId}")
    object AddEditProduct : Screen("add_edit_product?productId={productId}")
    object AddOrder : Screen("add_order")
}
```

---

## 🔐 Validações Implementadas

### EmailTextField
```kotlin
fun isValidEmail(email: String): Boolean {
    return email.isNotEmpty() && 
           android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}
```

### PhoneTextField com Máscara
```kotlin
class PhoneVisualTransformation : VisualTransformation {
    // (XX) XXXXX-XXXX format
    override fun filter(text: AnnotatedString): TransformedText { ... }
}

fun isValidPhone(phone: String): Boolean {
    return phone.filter { it.isDigit() }.length >= 10
}
```

### PriceTextField
```kotlin
fun isValidPrice(price: String): Boolean {
    return try {
        price.toDouble() >= 0
    } catch (e: Exception) {
        false
    }
}
```

---

## 🔄 StateFlow & Flow Usage

### Exemplo: CustomerViewModel

```kotlin
class CustomerViewModel(private val repository: AppRepository) : ViewModel() {
    // StateFlow para listar clientes
    val customers: StateFlow<List<Customer>> = repository.getAllCustomers()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
    
    // Função suspend para fetch individual
    suspend fun getCustomerById(id: Int): Customer? {
        return repository.getCustomerById(id)
    }
}
```

### Uso em Composable

```kotlin
@Composable
fun CustomerScreen(viewModel: CustomerViewModel) {
    val customers by viewModel.customers.collectAsState()
    
    LazyColumn {
        items(customers) { customer ->
            CustomerItem(customer)
        }
    }
}
```

---

## 📊 DataStore Configuration

### SettingsManager.kt

```kotlin
private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsManager(private val context: Context) {
    companion object {
        val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        val USER_NAME_KEY = stringPreferencesKey("user_name")
    }
    
    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { 
        preferences -> preferences[DARK_MODE_KEY] ?: false
    }
    
    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
        }
    }
}
```

---

## 🎨 Material Design 3 Colors

### Light Theme
```kotlin
val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)
```

### Dark Theme
```kotlin
val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)
```

---

## 📱 Composables Principais

### LoginScreen
- OutlinedTextField para username/password
- PasswordVisualTransformation para senha
- SnackbarHost para exibir erros
- Button para login

### CustomerScreen
- LazyColumn com items para lista
- FloatingActionButton para adicionar
- AlertDialog para deletar
- Cards para visualizar cliente

### OrderScreen
- FilterChip para selecionar cliente
- FilterChip para selecionar produto
- DatePickerDialog com DatePicker
- TimePickerDialog com TimePicker
- Cálculo automático de totalValue

---

## 🚀 Performance Optimizations

1. **LazyColumn** em vez de Column
   - Renderiza apenas itens visíveis
   - Scroll suave em listas grandes

2. **StateFlow** em vez de LiveData
   - Reatividade melhor
   - Integração nativa com Compose

3. **Flow.stateIn()**
   - Converte cold flow em hot state
   - Compartilha entre collectors

4. **Database Indices**
   ```kotlin
   @Index("customerId")
   @Index("productId")
   ```

5. **Suspend Functions**
   - Bloqueia coroutine, não thread
   - Melhor para operações I/O

---

## 🔍 Debugging

### Android Studio
- Database Inspector: `View > Tool Windows > Database Inspector`
- Logcat: `View > Tool Windows > Logcat`
- Profiler: `View > Tool Windows > Profiler`

### ADB Commands
```bash
# Listar packages
adb shell pm list packages | grep controledepedidos

# Ver logs
adb logcat | grep controledepedidos

# Acessar banco de dados
adb shell
sqlite3 /data/data/com.example.controledepedidos/databases/app_database
```

---

## 🛠️ Build Configuration

### build.gradle.kts (app level)

```kotlin
android {
    namespace = "com.example.controledepedidos"
    compileSdk = 36
    
    defaultConfig {
        applicationId = "com.example.controledepedidos"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    // Compose
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    
    // Room
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    
    // Navigation
    implementation(libs.androidx.navigation.compose)
    
    // DataStore
    implementation(libs.androidx.datastore.preferences)
}
```

---

## 📋 Checklist de Código

- [x] Kotlin corretamente tipado
- [x] Sem NullPointerException
- [x] Sem memory leaks
- [x] Composables sem recompose desnecessária
- [x] Repository pattern implementado
- [x] ViewModel factories configuradas
- [x] Validação de entrada completa
- [x] Mensagens de erro claras
- [x] LazyColumn para listas
- [x] Material 3 design system
- [x] Theme dinâmico com DataStore
- [x] Relacionamentos Room corretos
- [x] Navigation bem estruturada

---

## 📚 Recursos Utilizados

### Documentação Official
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [DataStore](https://developer.android.com/topic/libraries/architecture/datastore)
- [Navigation Compose](https://developer.android.com/jetpack/androidx/releases/navigation)
- [Material Design 3](https://m3.material.io/)

### Bibliotecas
- Android KTX
- Lifecycle Viewmodel Compose
- Coroutines
- Kotlin Serialization

---

## 🎓 Conceitos Aplicados

✅ MVVM Architecture  
✅ Repository Pattern  
✅ StateFlow & Flow  
✅ Coroutines  
✅ Room Database  
✅ Foreign Keys & Relations  
✅ DataStore Preferences  
✅ Jetpack Compose  
✅ Material Design 3  
✅ Navigation Compose  
✅ Composable Functions  
✅ Recomposition Strategy  
✅ Form Validation  
✅ Error Handling  
✅ LazyColumn Performance  

---

**Projeto finalizado com sucesso! ✨**

Status: **PRODUCTION READY**

Data: 21/06/2026

