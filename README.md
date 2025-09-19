# Testes Automatizados - Automation Exercise

Projeto de testes automatizados para https://automationexercise.com usando Selenium WebDriver, TestNG e Page Object Model.

## Tecnologias

- Java 11
- Selenium WebDriver 4.15.0  
- TestNG 7.8.0
- WebDriverManager 5.6.2
- Maven

## Estrutura

```
src/test/java/org/example/
├── base/BaseTest.java
├── pages/HomePage.java, LoginPage.java, AccountCreatedPage.java  
├── tests/AuthenticationTest.java
└── utils/TestDataGenerator.java, ExtentManager.java
```

## Testes Implementados

- Cadastro de usuário
- Login com credenciais inválidas
- Login com campos vazios  
- Fluxo completo (cadastro → logout → login)

## Execução

```bash
mvn clean install
mvn test
```

## Script

```bash
./run-tests.sh
./run-tests.sh compile
./run-tests.sh install
```
