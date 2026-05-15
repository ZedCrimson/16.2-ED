package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class LoginPage {
    private WebDriver driver;

    // Locators
    private By inputUsuario = By.id("user-name");
    private By inputContrasena = By.id("password");
    private By botonAcceso = By.id("login-button");
    private By mensajeError = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void escribirUsuario(String usuario) {
        WebElement element = driver.findElement(inputUsuario);
        element.clear();
        element.sendKeys(usuario);
    }

    public void escribirContrasena(String contrasena) {
        WebElement element = driver.findElement(inputContrasena);
        element.clear();
        element.sendKeys(contrasena);
    }

    public void pulsarBotonAcceso() {
        driver.findElement(botonAcceso).click();
    }

    public void login(String usuario, String contrasena) {
        escribirUsuario(usuario);
        escribirContrasena(contrasena);
        pulsarBotonAcceso();
    }

    public boolean hayMensajeError() {
        List<WebElement> errores = driver.findElements(mensajeError);
        return !errores.isEmpty() && errores.get(0).isDisplayed();
    }
}
