package com.telefonica.jquery.stepdefinitions;

import com.telefonica.jquery.interactions.ClickWebElement;
import com.telefonica.jquery.questions.VerifyDate;
import com.telefonica.jquery.userinterfaces.HomePage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class SelectAnotherDateStepDefinitions {

    @Before
    public void setUp() {
        setTheStage( new OnlineCast());
    }

    @When("navega al próximo mes")
    public void navegaAlPróximoMes() {
        theActorCalled("Usuario");
        theActorInTheSpotlight().attemptsTo(
                ClickWebElement.on(HomePage.BUTTON_NEXT_MOUNT)
        );
    }
    @When("selecciona el día 10 del próximo mes")
    public void seleccionaElDíaDelPróximoMes() {
        theActorInTheSpotlight().attemptsTo(
                ClickWebElement.on(HomePage.DAY_10)
        );
    }
    @Then("la fecha seleccionada es correcta")
    public void laFechaSeleccionadaEsCorrecta() {
        theActorInTheSpotlight().should(
                seeThat("la fecha seleccionada es correcta",
                        VerifyDate.on("09/10/2025"),
                        equalTo(true)
                )
        );
    }
}
