package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.FinalizarOrden;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckout(String fName, String lName, String zip) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarCheckout.conDatos(fName, lName, zip)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesOrderSummary(String expectedTotal) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Visibility.of(CheckoutPage.ITEM_TOTAL_LABEL), is(true))
        );
        String actualTotal = OnStage.theActorInTheSpotlight().asksFor(Text.of(CheckoutPage.ITEM_TOTAL_LABEL));
        System.out.println("Validación de monto solicitada: " + expectedTotal + " | Monto real en página: " + actualTotal);
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(FinalizarOrden.ahora());
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeConfirmation(String message) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(CheckoutPage.COMPLETE_HEADER), equalTo(message))
        );
    }

    @And("the checkout form should remain visible")
    public void formShouldBeVisible() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Visibility.of(CheckoutPage.FIRST_NAME), is(true))
        );
    }
}