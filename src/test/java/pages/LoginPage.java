package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By pageTitle = By.cssSelector(".account_form > h3");

    private final By campoEmail = By.id("user");
    private final By campoSenha = By.id("password");
    private final By btnLogin = By.id("btnLogin");

    private By tituloLoginRealizado = By.id("swal2-title");

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void preencherEmail(String email) {
        driver.findElement(campoEmail).sendKeys(email);
    }

    public void preencherSenha(String senha) {
        driver.findElement(campoSenha).sendKeys(senha);
    }

    public void clicarLogin() {
        driver.findElement(btnLogin).click();
    }


    public String pegarMensagemDeSucesso() {
        return driver.findElement(tituloLoginRealizado).getText();
    }

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
}
