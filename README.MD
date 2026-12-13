# SLOADFIT — Aplicativo de Treinos

## Sobre o projeto

O SLOADFIT é um aplicativo Android desenvolvido com o objetivo de auxiliar os usuários na organização e realização de seus treinos físicos.

O aplicativo permite que o usuário informe seus dados, responda a um questionário relacionado ao seu histórico físico, selecione suas limitações, defina seus objetivos e receba uma organização de treinos de acordo com as informações fornecidas.

O projeto foi desenvolvido utilizando Kotlin, Spring Boot e MySQL, com comunicação entre o aplicativo e o servidor por meio de uma API REST.

## Tecnologias utilizadas

### Aplicativo Android
- Android Studio
- Kotlin
- XML
- Retrofit
- Gson

### Backend
- IntelliJ IDEA
- Java
- Spring Boot
- Spring Data JPA
- Maven
- BCrypt

### Banco de dados
- MySQL
- MySQL Workbench
- JDBC

## Arquitetura do sistema

O SLOADFIT utiliza uma arquitetura cliente-servidor, na qual o aplicativo Android realiza requisições HTTP para o backend, que processa as informações e realiza as operações no banco de dados.

Fluxo de comunicação

Android (KotlinXML) → Retrofit → API REST (Spring Boot) → MySQL

O aplicativo não realiza conexão direta com o banco de dados. Todas as operações são intermediadas pelo backend.

## Funcionalidades

- Cadastro de usuários.
- Login com validação de senha.
- Aceite dos Termos de Serviço e Aviso de Privacidade.
- Questionário de saúde e histórico físico.
- Registro de limitações físicas.
- Definição de objetivos de treino.
- Seleção da quantidade de dias de treinamento.
- Geração de planos de treino personalizados conforme as informações fornecidas.
- Visualização dos exercícios e grupos musculares.
- Acompanhamento da execução dos treinos.
- Registro do progresso dos exercícios.
- Histórico de treinos realizados.
- Consulta e edição dos dados da conta.
- Alteração de senha.
- Recuperação de senha por e-mail.
- Exclusão de conta.

## Organização do projeto

O repositório está dividido em três partes principais

```text
SLOADFIT
│
├── android-app
│   └── Aplicativo Android (KotlinXML)
│
├── backend-api
│   └── API REST (Spring Boot)
│
├── database
│   ├── estrutura_sloadfit.sql
│   └── dados_iniciais_sloadfit.sql
│
├── .gitignore
└── README.md
```

## Banco de dados

O sistema utiliza o MySQL com o banco de dados chamado `sloadfit_db`.

Os arquivos SQL estão disponíveis na pasta `database`

- `estrutura_sloadfit.sql` contém a estrutura das tabelas e relacionamentos.
- `dados_iniciais_sloadfit.sql` contém os dados iniciais necessários para o funcionamento dos modelos de treino e exercícios.

Para preparar o banco

1. Instale o MySQL.
2. Execute o arquivo `estrutura_sloadfit.sql`.
3. Execute o arquivo `dados_iniciais_sloadfit.sql`.
4. Configure as credenciais de acesso no backend.

## Configuração do backend

O backend utiliza variáveis de ambiente para proteger as credenciais de acesso ao banco de dados e ao serviço de e-mail.

Variáveis necessárias

 Variável  Descrição 
------
 `SLOADFIT_DB_USERNAME`  Usuário do MySQL 
 `SLOADFIT_DB_PASSWORD`  Senha do MySQL 
 `SLOADFIT_EMAIL`  E-mail utilizado pelo sistema 
 `SLOADFIT_EMAIL_PASSWORD`  Senha de aplicativo do Gmail 

O servidor Spring Boot utiliza a porta 8080 por padrão.

Após configurar as variáveis, abra o projeto `backend-api` no IntelliJ IDEA e execute a aplicação.

## Configuração do aplicativo Android

1. Abra a pasta `android-app` no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Confira o endereço IP configurado na URL base do Retrofit.
4. Utilize o endereço IP da máquina onde o backend está sendo executado, caso utilize um dispositivo físico na mesma rede.
5. Execute o aplicativo em um emulador ou dispositivo Android.

## Objetivo acadêmico

O projeto foi desenvolvido como parte das atividades acadêmicas do curso de Ciência da Computação, com o objetivo de aplicar conhecimentos de desenvolvimento mobile, programação orientada a objetos, integração de sistemas, APIs REST e gerenciamento de banco de dados.

## Desenvolvedor

Projeto acadêmico desenvolvido por Diego.

## Licença

Projeto desenvolvido para fins acadêmicos e educacionais.