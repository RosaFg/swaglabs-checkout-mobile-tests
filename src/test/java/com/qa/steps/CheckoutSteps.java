package com.qa.steps;

import com.qa.pages.CartPage;
import com.qa.pages.CheckoutPage;
import com.qa.pages.LoginPage;
import com.qa.pages.ProductsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutSteps {

    @Dado("que el usuario está en la pantalla de login")
    public void enLogin() {
        assertTrue(new LoginPage().isDisplayed());
    }

    @Cuando("inicia sesión con usuario {string} y contraseña {string}")
    public void login(String user, String pass) {
        new LoginPage().login(user, pass);
    }

    @Entonces("debería ver el catálogo de productos")
    public void verCatalogo() {
        assertTrue(new ProductsPage().isDisplayed());
    }

    @Cuando("agrega el primer producto al carrito")
    public void agregar() {
        new ProductsPage().addFirstProduct();
    }

    @Entonces("el ícono del carrito debería mostrar {string}")
    public void badge(String n) {
        assertEquals(n, new ProductsPage().cartBadge());
    }

    @Y("abre el carrito")
    public void abrirCarrito() {
        new ProductsPage().openCart();
    }

    @Entonces("el carrito debería tener {int} producto(s)")
    public void cantidad(int n) {
        assertEquals(n, new CartPage().itemCount());
    }

    @Cuando("procede al checkout con nombre {string}, apellido {string} y código postal {string}")
    public void checkout(String nombre, String apellido, String cp) {
        new CartPage().checkout();
        new CheckoutPage().fillInfo(nombre, apellido, cp);
    }

    @Entonces("debería ver el error {string}")
    public void error(String esperado) {
        assertEquals(esperado, new LoginPage().error());
    }

    @Cuando("elige seguir comprando")
    public void seguirComprando() {
        new CartPage().continueShopping();
    }

    @Entonces("el resumen debería mostrar {string}")
    public void resumen(String texto) {
        assertEquals(texto, new CheckoutPage().summaryText(texto));
    }
}
