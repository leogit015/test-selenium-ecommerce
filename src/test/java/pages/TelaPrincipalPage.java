package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TelaPrincipalPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;


    private final By menuLogin = By.cssSelector("a[href='/login']");
    private final By botaoHome = By.cssSelector("img[alt='logo']");
    private final By produtoItem = By.cssSelector(".product_item_two");
    private final By addToCartButton = By.cssSelector(".product_button a");
    private final By alertaTitulo = By.id("swal2-title");

    public TelaPrincipalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void clickMenuLogin() {
        driver.findElement(menuLogin).click();
    }

    public void clicarHome() {
        driver.findElement(botaoHome).click();
    }

    public void adicionarPrimeiroItemAoCarrinho() {
        adicionarItemAoCarrinho(0);
    }

    public void adicionarItemAoCarrinho(int indice) {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(produtoItem));
            var produtos = driver.findElements(produtoItem);

            if (produtos.isEmpty()) {
                throw new RuntimeException("Nenhum produto encontrado na tela");
            }

            if (indice >= produtos.size()) {
                throw new RuntimeException("Índice " + indice + " fora do intervalo. Total de produtos: " + produtos.size());
            }

            WebElement produto = produtos.get(indice);

            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", produto);

            Thread.sleep(300);

            actions.moveToElement(produto).perform();

            WebElement botao = wait.until(ExpectedConditions.elementToBeClickable(
                    produto.findElement(addToCartButton)
            ));

            botao.click();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Erro ao adicionar produto ao carrinho", e);
        }
    }

    public String mensagemSucesso() {
        try {
            WebElement alerta = wait.until(ExpectedConditions.visibilityOfElementLocated(alertaTitulo));

            String mensagem = alerta.getText();

            System.out.println("Mensagem capturada: " + mensagem);
            return mensagem;

        } catch (Exception e) {
            System.out.println("Erro ao capturar mensagem de alerta: " + e.getMessage());
            throw new RuntimeException("Não foi possível capturar a mensagem de sucesso", e);
        }
    }



}
