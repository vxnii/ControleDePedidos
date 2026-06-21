# 🎬 Guia de Demonstração - Controle de Pedidos

## 1️⃣ Primeira Execução

### Passo 1: Instalar o APK
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Passo 2: Iniciar o Aplicativo
- Abra o app "Controle de Pedidos"
- Você verá a tela de Login

---

## 2️⃣ Teste de Login

### Dados Padrão
**Opção 1 - Administrador:**
- Usuário: `admin`
- Senha: `123456`

**Opção 2 - Usuário Comum:**
- Usuário: `user`
- Senha: `123`

### Resultado Esperado
✓ Após login bem-sucedido → Tela inicial com menu

---

## 3️⃣ Módulo de Clientes

### Adicionar Cliente
1. Clique no card "Clientes" ou no botão (+) quando estiver na tela
2. Preencha os campos:
   - **Nome**: Qualquer nome válido (ex: João Silva)
   - **Telefone**: 11 dígitos (ex: 11987654321)
   - **E-mail**: E-mail válido (ex: joao@email.com)
   - **Cidade**: Qualquer cidade (ex: São Paulo)
3. Clique "Salvar"
4. Será redirecionado para a lista

### Editar Cliente
1. Na lista de clientes, clique no ícone de edição (lápis)
2. Modifique os dados
3. Clique "Salvar"

### Deletar Cliente
1. Clique na lixeira próximo ao cliente
2. Confirme a exclusão no AlertDialog

### Validações Testáveis
❌ **Nome vazio** → "Nome é obrigatório"
❌ **Telefone < 10 dígitos** → "Telefone inválido"
❌ **E-mail inválido** → "E-mail inválido"
❌ **Cidade vazia** → "Cidade é obrigatória"

---

## 4️⃣ Módulo de Produtos

### Adicionar Produto
1. Acesse "Produtos"
2. Clique no botão (+)
3. Preencha:
   - **Nome**: Ex: "Notebook"
   - **Descrição**: Ex: "Notebook gamer i7"
   - **Valor**: Ex: 3500.00 (formato: R$ X,XX)
   - **Quantidade em Estoque**: Ex: 10
4. Clique "Salvar"

### Observações
- O preço é formatado automaticamente com "R$ "
- A quantidade só aceita números inteiros
- Ambos são essenciais para criar pedidos

### Validações
❌ **Preço negativo** → "Valor deve ser um número válido e positivo"
❌ **Quantidade inválida** → "Quantidade deve ser um número inteiro"

---

## 5️⃣ Módulo de Pedidos (O mais importante!)

### Criar Pedido
1. Acesse "Pedidos"
2. Clique no botão (+)
3. **Selecione um Cliente**:
   - Clique em um chip com o nome do cliente
   - Será destacado quando selecionado

4. **Selecione um Produto**:
   - Clique em um chip com nome e preço
   - Será destacado quando selecionado

5. **Insira Quantidade**:
   - Ex: 2 (não pode exceder o estoque)

6. **Defina Data** (DatePicker):
   - Clique no botão "Data: DD/MM/YYYY"
   - Selecione a data no calendário
   - Confirme com OK

7. **Defina Hora** (TimePicker):
   - Clique no botão "Hora: HH:MM"
   - Ajuste a hora e minuto
   - Confirme com OK

8. **Finalize o Pedido**:
   - Clique "Finalizar Pedido"
   - O valor total será calculado automaticamente

### Validações de Pedidos
❌ **Sem cliente selecionado** → "Selecione um cliente"
❌ **Sem produto selecionado** → "Selecione um produto"
❌ **Quantidade = 0** → "Quantidade deve ser maior que zero"
❌ **Quantidade > Estoque** → "Quantidade indisponível no estoque"

### Resultado
✓ Pedido criado e exibido na lista com:
- Nome do cliente
- Nome do produto
- Quantidade
- Valor total calculado
- Data e hora

### Deletar Pedido
- Clique no ícone de lixeira
- Confirme a exclusão

---

## 6️⃣ Módulo de Configurações

### Tema Escuro/Claro
1. Acesse "Configurações"
2. Toggle o switch "Tema Escuro"
3. **Resultado**: Toda a aplicação muda de tema
4. **Persistência**: Tema é salvo e persiste entre sessões

### Nome de Usuário
1. Na mesma tela, edite o campo "Nome do Usuário"
2. Clique "Salvar Configurações"
3. **Resultado**: Nome é armazenado no DataStore

---

## 7️⃣ Teste de Fluxo Completo

### Cenário: Venda de Produtos

**SETUP:**
1. ✅ Faça login como 'admin'
2. ✅ Acesse Clientes e adicione 3 clientes:
   - Cliente 1: João | 11999999999 | joao@email.com | São Paulo
   - Cliente 2: Maria | 21988888888 | maria@email.com | Rio de Janeiro
   - Cliente 3: Pedro | 85977777777 | pedro@email.com | Fortaleza

3. ✅ Acesse Produtos e adicione 3 produtos:
   - Produto 1: Teclado Mecânico | Descrição: Ótimo para jogos | R$ 250 | Estoque: 15
   - Produto 2: Mouse RGB | Descrição: Mouse com LED | R$ 80 | Estoque: 20
   - Produto 3: Headset | Descrição: Sem fio, 40h batteria | R$ 350 | Estoque: 8

**TESTE:**
4. ✅ Acesse Pedidos e crie 3 pedidos:
   - Pedido 1: João + Teclado Mecânico | Qtd: 2 | Data: hoje | Hora: 14:30
   - Pedido 2: Maria + Mouse RGB | Qtd: 3 | Data: hoje | Hora: 15:45
   - Pedido 3: Pedro + Headset | Qtd: 1 | Data: hoje | Hora: 16:00

5. ✅ Verifique os valores totais calculados:
   - Pedido 1: R$ 500 (2 × R$ 250)
   - Pedido 2: R$ 240 (3 × R$ 80)
   - Pedido 3: R$ 350 (1 × R$ 350)

**VALIDAÇÃO:**
6. ✅ Tente criar um pedido com quantidade > estoque
   - Deve exibir: "Quantidade indisponível no estoque"

7. ✅ Alterne o tema e confirme que persiste

---

## 8️⃣ Comportamentos Especiais

### Mascara de Telefone
- Tipo: 11987654321
- Exibe: (11) 98765-4321

### Validação de E-mail
- Aceita: exemplo@dominio.com
- Rejeita: exemplo@
- Rejeita: @dominio.com

### Validação de Preço
- Aceita: 1000.00
- Rejeita: -50 (negativo)
- Rejeita: abc

### DatePicker
- Permite selecionar qualquer data
- Exibe em formato: DD/MM/YYYY

### TimePicker
- Permite selecionar hora e minuto
- Exibe em formato: HH:MM

---

## 9️⃣ Tratamento de Erros

### Se vir mensagens de erro
✓ **Erro: Nome é obrigatório** → Preencheu nome vazio
✓ **Erro: Telefone inválido** → Menos de 10 dígitos
✓ **Erro: E-mail inválido** → Formato incorreto
✓ **Erro: Usuário ou senha inválidos** → Credenciais erradas

### Se receber erro de aplicativo
- Força parar o app
- Limpe cache: `adb shell pm clear com.example.controledepedidos`
- Reinstale o APK
- Reinicie o dispositivo

---

## 🔟 Dicas Importantes

### Dados Persistem
- ✅ Todos os dados (clientes, produtos, pedidos) são salvos no banco Room
- ✅ Os dados persistem mesmo após fechar o app
- ✅ Configurações são salvas no DataStore

### Banco de Dados
- 📁 Localizado em: `/data/data/com.example.controledepedidos/databases/app_database`
- 🔍 Pode ser inspecionado com Android Studio Database Inspector

### Logs
- 📱 Use: `adb logcat` para ver logs em tempo real
- 🐛 Útil para debugar comportamentos inesperados

### Limpeza Total
```bash
# Limpar dados do app
adb shell pm clear com.example.controledepedidos

# Desinstalar
adb uninstall com.example.controledepedidos

# Reinstalar
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📊 Resumo de Testes

| Feature | Funciona? | Observações |
|---------|-----------|-------------|
| Login | ✅ | Usa credenciais do banco |
| Clientes CRUD | ✅ | Validação completa |
| Produtos CRUD | ✅ | Controle de estoque |
| Pedidos CRUD | ✅ | Cálculo automático |
| DatePicker | ✅ | Formato DD/MM/YYYY |
| TimePicker | ✅ | Formato HH:MM |
| Tema Escuro | ✅ | Persiste em DataStore |
| LazyColumn | ✅ | Performance ótima |
| Validações | ✅ | Mensagens claras |
| AlertDialog | ✅ | Confirmação de exclusão |

---

## 🎯 Checklist de Apresentação

- [ ] Mostrar tela de login
- [ ] Demonstrar adição de cliente
- [ ] Demonstrar edição de cliente
- [ ] Demonstrar exclusão de cliente
- [ ] Criar alguns produtos
- [ ] Criar pedido completo (com DatePicker e TimePicker)
- [ ] Mostrar validação de erro
- [ ] Alternar tema escuro/claro
- [ ] Fechar e reabrir app (demonstrar persistência)
- [ ] Explicar arquitetura MVVM
- [ ] Mencionar uso de Room e DataStore

---

**Boa apresentação! 🚀**

