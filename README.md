# FarmIN

O **FarmIN** é um aplicativo Kotlin Multiplatform para monitoramento de fazendas de morangos. O projeto compartilha a interface e a lógica principal entre Android e iOS com Compose Multiplatform e possui como tela inicial um fluxo de login para acesso ao painel da unidade de produção.

> Estado atual do código: o login realiza validações locais e não autentica contra uma API. Os dados apresentados na tela inicial são estáticos. A infraestrutura de HTTP, persistência e navegação está configurada para evolução do produto.

## Visão geral técnica

- **Versão do aplicativo:** `1.0`
- **VersionName:** `1.0`
- **VersionCode:** `1`
- **Nome do pacote Android:** `br.farmin`
- **Namespace da biblioteca compartilhada:** `br.farmin.shared`
- **SDK mínimo Android:** API 24 (Android 7.0)
- **SDK alvo Android:** API 37
- **Compile SDK Android:** API 37
- **Alvo JVM:** Java 11
- **Arquitetura de interface:** Compose Multiplatform com Material 3
- **Arquitetura Android/iOS:** módulo compartilhado Kotlin com entry points por plataforma
- **Injeção de dependências:** Koin
- **Armazenamento local:** Multiplatform Settings
- **Cliente HTTP preparado:** Ktor
- **Serialização:** kotlinx.serialization
- **Navegação:** Navigation Compose
- **Gradle:** 9.5.1
- **Android Gradle Plugin:** 9.1.1
- **Kotlin:** 2.4.21
- **Compose Multiplatform:** 1.12.2

## Estrutura do projeto

```text
FarmIN/
├── androidApp/                  Entry point Android
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── kotlin/br/farmin/MainActivity.kt
├── iosApp/                      Aplicação hospedeira iOS
├── shared/                      Código compartilhado Android e iOS
│   └── src/
│       ├── commonMain/          UI, navegação, ViewModels e código comum
│       ├── androidMain/         Engine HTTP Android
│       └── iosMain/             Framework compartilhado e engine HTTP Darwin
├── gradle/
│   ├── libs.versions.toml       Catálogo centralizado de versões e libs
│   └── wrapper/                 Wrapper do Gradle
├── build.gradle.kts             Plugins do projeto
├── settings.gradle.kts          Módulos do projeto
└── gradle.properties            Configurações JVM e Android
```

Os módulos registrados são `:androidApp` e `:shared`.

## Telas do aplicativo

### Login

**Rota:** `login`

É a tela inicial do aplicativo. Apresenta os campos de email e senha, opção para mostrar ou ocultar a senha, opção “Salvar Login”, recuperação de senha e acesso à criação de conta.

Funções principais:

- valida preenchimento e formato do email;
- exige uma senha com pelo menos seis caracteres;
- salva email e senha no armazenamento local quando “Salvar Login” está ativo;
- restaura os dados salvos ao abrir o app;
- altera o estado visual de carregamento durante a ação de login;
- navega para a Home após uma validação local bem-sucedida.

A validação fica em `LoginViewModel`. Não existe autenticação remota ou consulta de credenciais nesta implementação.

### Home

**Rota:** `home`

É o painel principal da unidade de produção “Estufa Alpha - Morangos”. Macrofunções:

- mostrar o status da unidade de produção;
- apresentar telemetria em tempo real de temperatura, umidade e condutividade;
- indicar estados ideais, ótimos ou equilibrados dos sensores;
- reservar uma área visual para registro da plantação e visão computacional;
- mostrar uma estimativa visual de Brix;
- listar os últimos acionamentos de irrigação, ventilação e sombra.

Todos os valores exibidos na Home são demonstrações estáticas embutidas na interface. Os textos de status MQTT, câmera, sensores e histórico não estão ligados a serviços externos neste momento.

### Nova conta

**Rota referenciada:** `new_account`

O botão “Criar nova conta” chama a navegação para esta rota. Porém, ainda não existe um `composable("new_account")` implementado no `NavGraph`, portanto a tela não está disponível no fluxo atual.

### Recuperação de senha

**Rota referenciada:** `forgot_password`

O botão “Esqueci minha senha?” chama a navegação para esta rota. Porém, o destino correspondente ainda não possui implementação no `NavGraph`.

### Setup

**Rota definida no navegador:** `setup`

O destino `setup` existe no `NavGraph`, mas não possui `Composable` implementado. É um placeholder sem navegação ativa para ele.

## Fluxo de navegação

```text
Início
  └─ Login
      ├─ Login válido
      │   └─ Home
      │       └─ painel da unidade de produção
      ├─ Criar nova conta
      │   └─ rota new_account (ainda não implementada)
      └─ Esqueci minha senha?
          └─ rota forgot_password (ainda não implementada)
```

O destino inicial do `NavHost` é `login`.

Ao concluir o login localmente, o app navega para `home` e remove `login` da pilha, impedindo o retorno imediato à tela de login pelo botão voltar.

O fluxo de criação de conta e recuperação de senha foi preparado na interface de navegação, mas os destinos ainda não estão registrados.

## APIs e integrações

### Cliente HTTP

O `HttpClient` é criado no módulo Koin compartilhado com:

- negociação de conteúdo JSON;
- `ignoreUnknownKeys = true`;
- saída JSON em formato legível;
- JSON leniente;
- logging completo das requisições e respostas;
- engine Android com Ktor;
- engine Darwin com Ktor no iOS.

Nenhuma implementação de API está ativa no estado atual do projeto. O registro dos serviços remotos em `Modules.kt` está comentado.

### Supabase/PostgREST

O arquivo `GlobalKeys.kt` contém URLs de um projeto Supabase/PostgREST herdado de uma aplicação financeira:

| Constante | Endpoint configurado | Uso atual |
|---|---|---|
| `baseUrlSession` | `/rest/v1/TB_STOCK_SESSION` | Não utilizado |
| `baseUrlDividend` | `/rest/v1/TB_STOCKS_DIVIDENDS` | Não utilizado |
| `baseUrlLogin` | `/rest/v1/TB_STOCK_LOGIN` | Não utilizado |
| `baseUrlWallet` | `/rest/v1/TB_STOCK_WALLET` | Não utilizado |
| `baseUrlExpenses` | `/rest/v1/TB_STOCK_EXPENSES` | Não utilizado |

A constante `apiKey` existe como chave configurável, mas está mascarada no repositório e não é utilizada por nenhuma implementação ativa.

Esses endpoints pertencem ao contexto anterior de estoque/dividendos e não representam APIs técnicas de monitoramento agrícola implementadas no FarmIN. O projeto ainda não possui endpoint de login, telemetria, histórico, câmera, irrigação ou sensores.

### MQTT

Os textos da Home mencionam conectividade via MQTT, mas não há biblioteca MQTT, broker, assinatura de tópicos ou publicação configurada no projeto.

### Armazenamento local

Com Multiplatform Settings são persistidas:

- email: `saved_email`;
- senha: `saved_password`;
- opção “Salvar Login”: `saved_remember_me`;
- identificador de usuário: `saved_user_id`.

O identificador de usuário está definido em `GlobalKeys`, mas não é utilizado na implementação atual.

> A senha é armazenada em texto claro pelas Settings quando “Salvar Login” está ativo. Para uma versão de produção, recomenda-se evitar persistir a senha e usar tokens seguros de sessão.

## Injeção de dependências

O `appModule` do Koin registra:

- `HttpClient` configurado;
- `Settings`;
- `LoginViewModel`.

As dependências Android e iOS inicializam o Koin separadamente:

- Android: `MainActivity` usa `androidContext(applicationContext)`;
- iOS: `MainViewController` inicia o contexto Koin antes de criar a interface Compose.

## Como executar

### Android

Na raiz do projeto:

```bash
./gradlew :androidApp:assembleDebug
```

O APK gerado fica em `androidApp/build/outputs/apk/debug/`.

Também é possível executar a configuração Android pelo run widget da IDE.

### iOS

Abra `iosApp/iosApp.xcodeproj` ou `iosApp/` no Xcode e execute o projeto no simulador ou dispositivo configurado.

Para executar os testes compartilhados no simulador ARM64:

```bash
./gradlew :shared:iosSimulatorArm64Test
```

## Testes

O projeto contém testes de exemplo nas fontes Android, iOS e comum:

- testes comuns em `shared/src/commonTest`;
- testes Android Host em `shared/src/androidHostTest`;
- testes iOS em `shared/src/iosTest`.

Comando para testes Android Host:

```bash
./gradlew :shared:testAndroidHostTest
```

## Bibliotecas utilizadas

### Bibliotecas Android

- `androidx.activity:activity-compose:1.13.0`
- `androidx.core:core-ktx:1.19.1`
- `androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0`
- `androidx.lifecycle:lifecycle-runtime-compose:2.11.0`
- `androidx.test:runner:1.7.0`

### Compose e interface

- Compose Multiplatform `1.12.2`
- Compose Runtime
- Compose Foundation
- Compose Material 3 `1.12.0-alpha03`
- Compose UI
- Compose UI Tooling
- Compose UI Tooling Preview
- Compose Components Resources
- Compose Material Icons Extended `1.7.3`
- Navigation Compose `2.10.0`

### Kotlin e serialização

- Kotlin Multiplatform `2.4.21`
- Kotlin Test
- kotlinx.serialization JSON `1.13.0`
- Kotlin Serialization Gradle Plugin

### Navegação

- JetBrains Navigation Compose `2.10.0`

### Injeção de dependências

- Koin Core `4.2.2`
- Koin Compose ViewModel `4.2.2`
- Koin Android `4.2.2`

### Rede

- Ktor Client Core `3.6.1`
- Ktor Client Content Negotiation `3.6.1`
- Ktor Client Logging `3.6.1`
- Ktor Serialization kotlinx JSON `3.6.1`
- Ktor Client Android `3.6.1`
- Ktor Client Darwin `3.6.1`

### Persistência multiplataforma

- Multiplatform Settings `1.3.0`
- Multiplatform Settings No-Arg `1.3.0`

### Testes

- Kotlin Test
- Kotlin Test JUnit
- JUnit `4.13.2`
- AndroidX Test Ext JUnit `1.3.0`
- AndroidX Test Runner `1.7.0`
- AndroidX Espresso Core `3.7.0`

### Plugins de build

- Android Application Gradle Plugin `9.1.1`
- Android Kotlin Multiplatform Library Gradle Plugin `9.1.1`
- Kotlin Multiplatform Plugin `2.4.21`
- Compose Multiplatform Plugin `1.12.2`
- Compose Compiler Plugin `2.4.21`
- Kotlin Serialization Plugin `2.4.21`
