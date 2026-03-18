# 📱 Projeto Cadastro Online

Este é um aplicativo Android moderno desenvolvido em **Kotlin**, focado no gerenciamento de usuários através da integração com serviços em nuvem. O projeto utiliza as tecnologias mais recentes do ecossistema Android para garantir uma interface reativa e uma comunicação de rede eficiente.

---

## 🚀 Funcionalidades Principais

* **Gestão de Usuários:** Interface completa para cadastro e consulta de perfis.
* **Consumo de API REST:** Comunicação assíncrona com servidor externo para persistência de dados.
* **Interface Reativa:** UI construída inteiramente com **Jetpack Compose**.
* **Monitoramento de Tráfego:** Sistema de logs em tempo real para auditoria de requisições HTTP.
* **Validação de Dados:** Tratamento de respostas JSON e conversão automática para objetos nativos.

---

## 🛠️ Stack Técnica

* **Linguagem:** [Kotlin](https://kotlinlang.org/) (v1.9.0)
* **Toolkit de UI:** Jetpack Compose (Material Design 3)
* **Comunicação de Rede:** * **Retrofit 2.9.0:** Para abstração da camada HTTP.
    * **OkHttp & Logging Interceptor:** Para gerenciamento e debug de chamadas de rede.
    * **GSON:** Para serialização e desserialização de dados JSON.
* **Arquitetura:** Baseada em componentes AndroidX (Lifecycle, ViewModel).

---

## 📂 Estrutura do Projeto

O projeto segue a estrutura padrão do Android Studio (Gradle Kotlin DSL):

```text
.
├── build.gradle.kts                          # Configurações de build do projeto (Raiz)
├── settings.gradle.kts                       # Definição de repositórios e módulos
├── gradle/
│   └── libs.versions.toml                    # Centralizador de versões (Version Catalog)
└── app/                                      # Módulo principal da aplicação
    ├── build.gradle.kts                      # Configurações e dependências específicas do app
    └── src/main/
        ├── java/com/example/projetocadastro  # Código-fonte (UI e Lógica)
        ├── res/                              # Recursos (Ícones, Temas, etc.)
        └── AndroidManifest.xml               # Manifesto e Permissões de Internet
```
---

## ⚙️ Configuração e Instalação

### 1. Pré-requisitos
* **Android Studio** (Versão Ladybug ou superior recomendada).
* **Java Development Kit (JDK) 17** ou superior.
* Dispositivo físico ou emulador com **Android 5.0 (API 21)** ou superior.

### 2. Ajuste de Memória (Build)
Este projeto utiliza Jetpack Compose e Kotlin, o que pode exigir mais memória durante a compilação. Caso ocorra erro de `Out of Memory` no Gradle, verifique ou adicione a seguinte linha no seu arquivo `gradle.properties`:

```properties
org.gradle.jvmargs=-Xmx4096m -Dfile.encoding=UTF-8
```
### 3. Execução

Siga os passos abaixo para rodar o aplicativo:

1. **Clonar o Repositório:** Clone este repositório em sua máquina local ou baixe o arquivo ZIP.
2. **Importar no Android Studio:** Abra a IDE e selecione **Open**, navegando até a pasta raiz do projeto.
3. **Sincronização:** Aguarde o Android Studio concluir o **Gradle Sync**. Isso garantirá que o Kotlin, Jetpack Compose e o Retrofit sejam baixados corretamente.
4. **Permissões:** O arquivo `AndroidManifest.xml` já contém a permissão de internet (`android.permission.INTERNET`) necessária para as chamadas de API.
5. **Instalação:** Clique no ícone de triângulo verde (**Run**) para compilar e instalar o app no seu dispositivo ou emulador.

---

## 🌐 Camada de Rede (API)

O projeto está estruturado para consumir serviços REST de forma eficiente:
* **Endpoints:** Realiza chamadas para gerenciamento de usuários (POST para cadastro e GET para busca).
* **Segurança e Log:** Utiliza o `Logging Interceptor` para monitorar o status das requisições (200 OK, 404 Not Found, etc.) diretamente no Logcat da IDE.

---

## 👨‍💻 Autor

**Rodrigo Corrêa de Sá Farah**
*Graduando em Ciência da Computação – Universidade Veiga de Almeida (UVA)*

---

## 📜 Licença

Este projeto foi desenvolvido como parte de estudos acadêmicos sobre desenvolvimento Android moderno e integração com APIs. Sinta-se à vontade para explorar e utilizar o código para fins de aprendizado.
