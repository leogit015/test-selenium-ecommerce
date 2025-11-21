package tests;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.LoginPage;
import pages.TelaPrincipalPage;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

public class PrincipalTests {

    WebDriver driver;

    @Before
    public void preparar(){
        DriverFactory driverFactory = new DriverFactory();
        driver = driverFactory.getChromeDriver();
        driver.get("https://www.automationpratice.com.br");
    }

    @Test
    public void acessarTelaLogin(){
        TelaPrincipalPage telaPrincipalPage = new TelaPrincipalPage(driver);
        telaPrincipalPage.clickMenuLogin();
        WebElement pageTitle = driver.findElement(By.cssSelector(".account_form > h3"));
        Assert.assertEquals("Login", pageTitle.getText());
    }

    @Test
    public void realizarLoginComSucesso() {

        TelaPrincipalPage telaPrincipalPage = new TelaPrincipalPage(driver);
        telaPrincipalPage.clickMenuLogin();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.preencherEmail("qateste@outlook.com.br");
        loginPage.preencherSenha("qualidade");
        loginPage.clicarLogin();

        String mensagem = loginPage.pegarMensagemDeSucesso();

        Assert.assertEquals("Login realizado", mensagem);

    }

    @Test
    public void addItemAoCarrinho(){
        TelaPrincipalPage telaPrincipal = new TelaPrincipalPage(driver);

        telaPrincipal.adicionarPrimeiroItemAoCarrinho();

        String mensagemObtida = telaPrincipal.mensagemSucesso();

        Assert.assertNotNull("Alerta não foi exibido!", mensagemObtida);
        Assert.assertEquals("Mensagem de sucesso não corresponde", "Success!", mensagemObtida);

        System.out.println("✓ Teste passou!");
        System.out.println("Mensagem exibida: " + mensagemObtida);
    }






    @After
    public void fechar(){
        driver.quit();
    }

}
