# Controle de Pedidos e Clientes

Um aplicativo Android moderno desenvolvido em Kotlin com Jetpack Compose para gerenciamento de clientes, produtos e pedidos.

## Características Principais

- ✅ **Tela de Login** com validação de usuário
- ✅ **Gerenciamento de Clientes** (CRUD completo)
- ✅ **Gerenciamento de Produtos** (CRUD completo)
- ✅ **Gerenciamento de Pedidos** com relacionamentos
- ✅ **DatePicker e TimePicker** para seleção de datas e horas
- ✅ **Validação de Formulários** com mensagens de erro
- ✅ **Tema Escuro/Claro** com persistência via DataStore
- ✅ **LazyColumn** para listagens eficientes
- ✅ **Banco de Dados Local** com Room
- ✅ **Arquitetura MVVM** com StateFlow

## Tecnologias Utilizadas

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - Interface moderna
- **Material Design 3** - Design system
- **Room Database** - Persistência local
- **Navigation Compose** - Navegação entre telas
- **DataStore Preferences** - Armazenamento de configurações
- **StateFlow/Flow** - Reatividade
- **Coroutines** - Operações assíncronas

## Estrutura do Projeto

```
app/src/main/java/com/example/controledepedidos/
├── data/
│   ├── database/          # Configuração do Room Database
│   ├── dao/               # Data Access Objects
│   ├── entity/            # Entidades do banco de dados
│   ├── repository/        # Repositório (camada de dados)
│   └── datastore/         # Gerenciador de DataStore
├── ui/
│   ├── screens/           # Composables das telas
│   ├── components/        # Componentes reutilizáveis
│   ├── viewmodel/         # ViewModels (lógica de negócio)
│   └── theme/             # Configuração de tema
├── navigation/            # Rotas de navegação
└── MainActivity.kt        # Atividade principal
```

## Dados de Login Padrão

- **Usuário:** admin
- **Senha:** 123456

Ou

- **Usuário:** user
- **Senha:** 123

## Funcionalidades por Módulo

### Clientes
- Adicionar novo cliente
- Editar cliente existente
- Excluir cliente
- Validação de e-mail e telefone
- Listagem com LazyColumn

### Produtos
- Cadastro de produtos com preço e estoque
- Edição de informações
- Controle de quantidade em estoque
- Validação de preço

### Pedidos
- Criação de pedidos com cliente e produto
- Seleção de data e hora
- Cálculo automático de valor total
- Validação de disponibilidade em estoque
- Listagem com detalhes do cliente e produto

### Configurações
- Alternar tema escuro/claro
- Salvar nome do usuário
- Persistência com DataStore

## Como Usar

1. **Login:** Insira as credenciais padrão (admin/123456)
2. **Navegação:** Use o menu da tela inicial para acessar os módulos
3. **Clientes:** Adicione, edite ou delete clientes
4. **Produtos:** Gerencie o catálogo de produtos
5. **Pedidos:** Crie pedidos vinculando cliente e produto
6. **Configurações:** Personalize o aplicativo

## Validações Implementadas

✓ Email válido (formato correto)
✓ Telefone válido (mínimo 10 dígitos)
✓ Preço positivo
✓ Campos obrigatórios
✓ Quantidade em estoque
✓ Quantidade do pedido válida

## Arquitetura

O projeto segue padrão **MVVM** com camadas bem definidas:

- **Data Layer:** Room, DAOs, Repositories
- **Domain Layer:** Entidades
- **UI Layer:** Composables, ViewModels

## Build & Deploy

### Requisitos
- Android Studio Flamingo+
- Android SDK 24+
- JDK 11+

### Compilar
```bash
./gradlew build
```

### Gerar APK
```bash
./gradlew assembleRelease
```

## Autor

Desenvolvido para a disciplina de Projeto Final – Desenvolvimento de Aplicativos Mobile (PDM)

## License

Projeto educacional

