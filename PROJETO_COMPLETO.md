# 📱 Projeto Final: Controle de Pedidos e Clientes

## ✅ Status do Projeto

**BUILD SUCCESSFUL** - Projeto compilado com sucesso!

### 📊 Artefatos Gerados

- **app-debug.apk** - 11,41 MB (para desenvolvimento/teste)
- **app-release-unsigned.apk** - 7,52 MB (para distribuição)

Localização: `app/build/outputs/apk/`

---

## 🎯 Funcionalidades Implementadas

### ✓ Obrigatórias (Conforme enunciado)

#### 1. **Tela de Login**
- ✅ Validação de usuário no banco de dados
- ✅ Campos: Usuário e Senha
- ✅ Mensagens de erro com Snackbar
- ✅ Usuários padrão pré-carregados

#### 2. **Tela Principal (Home)**
- ✅ Menu de navegação com ícones
- ✅ Acesso aos módulos: Clientes, Produtos, Pedidos, Configurações
- ✅ Cards com navegação intuitiva

#### 3. **Cadastro de Clientes**
- ✅ CRUD completo (Create, Read, Update, Delete)
- ✅ LazyColumn para listagem eficiente
- ✅ Campos: Nome, Telefone, E-mail, Cidade
- ✅ AlertDialog para confirmação de exclusão
- ✅ Validação de e-mail e telefone
- ✅ Mascara de telefone (XX) XXXXX-XXXX

#### 4. **Cadastro de Produtos**
- ✅ CRUD completo
- ✅ Campos: Nome, Descrição, Valor, Quantidade em Estoque
- ✅ LazyColumn para listagem
- ✅ Validação de preço
- ✅ Controle de disponibilidade

#### 5. **Cadastro de Pedidos**
- ✅ Relacionamentos implementados (Pedido → Cliente, Pedido → Produto)
- ✅ DatePicker para seleção de data
- ✅ TimePicker para seleção de hora
- ✅ Cálculo automático de valor total
- ✅ AlertDialog para confirmação de exclusão
- ✅ Validação de estoque
- ✅ ListagemLazyColumn com detalhes do cliente e produto

#### 6. **Tela de Configurações**
- ✅ DataStore para persistência de configurações
- ✅ Tema escuro/claro com toggle Switch
- ✅ Persistência de nome do usuário
- ✅ Aplicação dinâmica de tema

### 🎨 Tecnologias Obrigatórias

- ✅ **Kotlin** - Linguagem principal
- ✅ **Jetpack Compose** - Interface moderna e reativa
- ✅ **MVVM** - Padrão arquitetural com ViewModels
- ✅ **Room Database** - Persistência local com sqlite
- ✅ **Navigation Compose** - Navegação entre telas
- ✅ **StateFlow/Flow** - Reatividade e fluxo de dados
- ✅ **DataStore** - Armazenamento de preferências
- ✅ **LazyColumn** - Listagens eficientes
- ✅ **Material 3** - Design system moderno

---

## 📋 Credenciais de Teste

### Usuários Padrão (Auto-inseridos no primeiro acesso)

1. **Administrador**
   - Usuário: `admin`
   - Senha: `123456`

2. **Usuário Comum**
   - Usuário: `user`
   - Senha: `123`

---

## 🏗️ Arquitetura do Projeto

```
app/src/main/java/com/example/controledepedidos/
├── data/
│   ├── database/
│   │   ├── AppDatabase.kt       (Configuração do Room)
│   │   └── DatabaseInitializer.kt (Inicialização de dados)
│   ├── dao/
│   │   ├── UserDao.kt
│   │   ├── CustomerDao.kt
│   │   ├── ProductDao.kt
│   │   └── OrderDao.kt
│   ├── entity/
│   │   ├── User.kt
│   │   ├── Customer.kt
│   │   ├── Product.kt
│   │   └── Order.kt
│   ├── repository/
│   │   └── AppRepository.kt    (Camada de dados)
│   └── datastore/
│       └── SettingsManager.kt  (Gerenciador de configurações)
├── ui/
│   ├── screens/
│   │   ├── LoginScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── CustomerScreen.kt
│   │   ├── ProductScreen.kt
│   │   ├── OrderScreen.kt
│   │   ├── SettingsScreen.kt
│   │   └── SplashScreen.kt
│   ├── components/
│   │   ├── FormComponents.kt   (TextFields validados)
│   │   └── CardComponents.kt   (Cards customizados)
│   ├── viewmodel/
│   │   ├── LoginViewModel.kt
│   │   ├── CustomerViewModel.kt
│   │   ├── ProductViewModel.kt
│   │   └── OrderViewModel.kt
│   ├── theme/
│   │   ├── Theme.kt
│   │   ├── Color.kt
│   │   └── Type.kt
│   └── extensions/
│       └── FormatUtils.kt      (Utilitários)
├── navigation/
│   └── NavGraph.kt             (Rotas de navegação)
└── MainActivity.kt
```

---

## 🔍 Validações Implementadas

### Clientes
- ✓ Nome obrigatório
- ✓ E-mail no formato válido
- ✓ Telefone com mínimo 10 dígitos
- ✓ Cidade obrigatória

### Produtos
- ✓ Nome obrigatório
- ✓ Descrição obrigatória
- ✓ Preço positivo e válido
- ✓ Quantidade em estoque é número inteiro

### Pedidos
- ✓ Cliente selecionado obrigatoriamente
- ✓ Produto selecionado obrigatoriamente
- ✓ Quantidade maior que zero
- ✓ Quantidade não excede estoque disponível
- ✓ Cálculo automático de valor total

---

## 🗄️ Banco de Dados

### Tabelas Criadas

#### users
- id (PRIMARY KEY)
- username (UNIQUE)
- password

#### customers
- id (PRIMARY KEY)
- name
- phone
- email
- city

#### products
- id (PRIMARY KEY)
- name
- description
- price
- stockQuantity

#### orders
- id (PRIMARY KEY)
- customerId (FOREIGN KEY)
- productId (FOREIGN KEY)
- quantity
- orderDate
- orderTime
- totalValue

---

## 🚀 Como Usar

### 1. **Login**
   - Abra o aplicativo
   - Insira as credenciais padrão
   - Clique em "Entrar"

### 2. **Gerenciar Clientes**
   - Na tela inicial, clique em "Clientes"
   - Use o botão flutuante (+) para adicionar
   - Deslize para editar ou clique na lixeira para deletar
   - Confirme ações com AlertDialog

### 3. **Gerenciar Produtos**
   - Acesse "Produtos" no menu
   - Mesmo fluxo de clientes
   - Controle preço e estoque

### 4. **Criar Pedidos**
   - Vá para "Pedidos"
   - Clique em (+) para novo pedido
   - Selecione cliente e produto com chips
   - Use DatePicker e TimePicker para data/hora
   - Confirme criação

### 5. **Configurar Preferências**
   - Acesse "Configurações"
   - Alterne tema escuro/claro
   - Defina nome do usuário
   - Clique "Salvar Configurações"

---

## 📱 Detalhes Técnicos

### Ambiente
- **Target SDK:** 36
- **Min SDK:** 24
- **Compilação:** Kotlin 2.0.21
- **Gradle:** 8.13

### APKs
- **Debug**: 11,41 MB (com símbolos de debug)
- **Release**: 7,52 MB (otimizado)

### Estados Reativos
- Todos os dados usam **StateFlow** para reatividade
- **Flow** assíncrono do Room para queries
- **Coroutines** para operações I/O

---

## ✨ Extras Implementados

- ✅ Validação avançada de formulários
- ✅ Mascaras de entrada (telefone, moeda)
- ✅ Tema dinâmico escuro/claro
- ✅ Persistência de configurações
- ✅ Back buttons em telas de formulário
- ✅ Mensagens de erro em cards
- ✅ Componentes customizados reutilizáveis
- ✅ Utilitários de formatação
- ✅ Tela Splash para boas-vindas
- ✅ Confirmação antes de deletar

---

## 📦 Dependências Principais

```kotlin
// Compose
androidx.activity:activity-compose
androidx.compose.ui:ui
androidx.compose.material3:material3
androidx.compose.foundation:foundation

// Navigation
androidx.navigation:navigation-compose

// Room
androidx.room:room-runtime
androidx.room:room-ktx

// DataStore
androidx.datastore:datastore-preferences

// Lifecycle
androidx.lifecycle:lifecycle-viewmodel-compose
androidx.lifecycle:lifecycle-runtime-ktx

// Coroutines
org.jetbrains.kotlinx:kotlinx-coroutines-android
```

---

## 📝 Notas de Desenvolvimento

### Padrões Seguidos
1. **MVVM** com ViewModel e StateFlow
2. **Repository Pattern** para acesso a dados
3. **Composição** para reutilização de UI
4. **Type Safety** com Kotlin

### Performance
- LazyColumn para listas eficientes
- Flow para queries não bloqueantes
- Coroutines para operações assincronamente
- StateFlow para reatividade otimizada

### Segurança
- Validação de entrada em todos os formulários
- Confirmação para operações críticas
- DataStore para dados sensíveis
- Banco Room com type safety

---

## 🎓 Conceitos Aplicados

✓ Composição de funções Compose  
✓ Navegação declarativa  
✓ Gerenciamento de estado reativo  
✓ Padrão MVVM  
✓ Coroutines e async/await  
✓ Room Database com relationships  
✓ DataStore Preferences  
✓ Validação de dados  
✓ Tratamento de erros  
✓ UI responsiva e moderna  

---

## 📚 Recursos

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [Navigation Compose](https://developer.android.com/jetpack/androidx/releases/navigation)
- [DataStore Preferences](https://developer.android.com/topic/libraries/architecture/datastore)

---

## ✅ Checklist de Requisitos

- [x] Tela de Login com validação
- [x] Tela Principal com menu
- [x] CRUD de Clientes
- [x] CRUD de Produtos
- [x] CRUD de Pedidos com relacionamentos
- [x] DatePicker e TimePicker
- [x] Tela de Configurações com DataStore
- [x] LazyColumn para listagens
- [x] Validação de formulários
- [x] AlertDialog para confirmações
- [x] Material Design 3
- [x] Arquitetura MVVM
- [x] Room Database
- [x] Navigation Compose
- [x] StateFlow/Flow
- [x] Tema escuro/claro

---

**Projeto desenvolvido com ✨ para PDM**

Data: 21 de Junho de 2026  
Status: ✅ COMPLETO E FUNCIONAL

