package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class FinalizarOrden {
    public static Performable ahora() {
        return Task.where("{0} finishes the order",
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }
}