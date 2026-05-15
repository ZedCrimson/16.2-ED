package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    // Locator para el contador del carrito
    private By contadorCarrito = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Añade un producto al carrito.
     * Ejemplo de nombreProducto: "sauce-labs-backpack"
     * Se convertirá a "add-to-cart-sauce-labs-backpack"
     */
    public void anadirProductoAlCarrito(String idProducto) {
        By botonAnadir = By.id("add-to-cart-" + idProducto);
        driver.findElement(botonAnadir).click();
    }

    /**
     * Obtiene el número de productos del carrito.
     * Si no hay el elemento (carrito vacío), devuelve 0.
     */
    public int obtenerNumeroProductosCarrito() {
        List<WebElement> badges = driver.findElements(contadorCarrito);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText());
    }

    /**
     * Comprueba si el botón cambia a 'Remove' para un producto dado.
     */
    public boolean apareceBotonRemove(String idProducto) {
        By botonRemove = By.id("remove-" + idProducto);
        List<WebElement> botones = driver.findElements(botonRemove);
        return !botones.isEmpty() && botones.get(0).isDisplayed();
    }
}
