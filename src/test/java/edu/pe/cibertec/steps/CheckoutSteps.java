package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.CheckoutPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {
    CheckoutPage checkoutPage = new CheckoutPage(Hook.getDriver());

    @When("intenta proceder al checkout sin datos")
    public void intentarCheckoutVacio() {
        checkoutPage.clickContinue();
    }

    @Then("deberia ver mensaje de error requerida")
    public void validarError() {
        String error = checkoutPage.getErrorMessage();
        Assertions.assertTrue(error.contains("First Name is required"), "El mensaje de error no coincide.");
    }
}