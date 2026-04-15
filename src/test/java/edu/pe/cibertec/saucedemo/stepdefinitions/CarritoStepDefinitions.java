package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(product)
        );
    }

    // ESTE ES EL QUE FALTABA O TENÍA ERROR DE TEXTO
    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.elProducto(product)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconDisplay(String count) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                // Clave para evitar el "was ''": esperar a que el badge sea visible
                WaitUntil.the(CarritoPage.CART_BADGE, isVisible()).forNoMoreThan(5).seconds()
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CarritoPage.CART_BADGE), is(count))
        );
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContain(String product1, String product2) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.CART_LINK)
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CarritoPage.CART_ITEM_NAME).asListOf(String.class),
                        hasItems(product1, product2))
        );
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String product) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CarritoPage.CART_ITEM_NAME).asListOf(String.class),
                        hasItem(product))
        );
    }
}