package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerificarSesion {

    public static void confirmada() {
        Page page = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        assertThat(page.locator(".inventory_list")).isVisible();
    }

    public static void tituloEs(String tituloEsperado) {
        Page page = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        assertThat(page.locator("[data-test='title']")).containsText(tituloEsperado);
    }
}