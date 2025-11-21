# Automação de Testes com Selenium, Java e Page Object Model

Projeto de automação de testes utilizando Selenium WebDriver com arquitetura Page Object Model (POM).

## 🎯 Objetivo

Automatizar testes de e-commerce com foco em boas práticas e maintibilidade.

## 🛠️ Tecnologias

- **Selenium WebDriver 4.x**
- **Java 11+**
- **TestNG/JUnit**
- **Maven**
- **Page Object Model (POM)**

## 📋 Pré-requisitos

- Java JDK 11 ou superior
- Maven instalado
- ChromeDriver compatível com sua versão do Chrome

## 🚀 Como executar
```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/automacao-testes-selenium-pom.git

# Entrar na pasta
cd automacao-testes-selenium-pom

# Executar os testes
mvn test
```

## 📂 Estrutura do Projeto

- `src/main/java/pages/` - Page Objects
- `src/test/java/tests/` - Classes de teste

## ✨ Exemplos de Testes

### Adicionar item ao carrinho
```java
@Test
public void addItemAoCarrinhoTests() {
    TelaPrincipalPage telaPrincipal = new TelaPrincipalPage(driver);
    telaPrincipal.adicionarPrimeiroItemAoCarrinho();
    String mensagem = telaPrincipal.pegarMensagemAlerta();
    Assert.assertEquals("Success!", mensagem);
}
```

## 📌 Boas Práticas Implementadas

✅ Page Object Model (POM)
✅ Explicit Waits (WebDriverWait)
✅ Padrão Arrange-Act-Assert (AAA)
✅ Tratamento de elementos dinâmicos
✅ Hover interactions com Actions

## 👤 Autor

Leonardo Carvalho - [@leogit015](https://github.com/leogit015)

## 📄 Licença

Este projeto está sob a licença MIT.
```
