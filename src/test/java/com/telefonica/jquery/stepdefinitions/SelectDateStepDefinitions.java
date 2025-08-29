package com.telefonica.jquery.stepdefinitions;

import com.telefonica.jquery.interactions.ClickWebElement;
import com.telefonica.jquery.interactions.ClickWithJS;
import com.telefonica.jquery.questions.VerifyDate;
import com.telefonica.jquery.tasks.ChangeFrame;
import com.telefonica.jquery.tasks.OpenHomePage;
import com.telefonica.jquery.userinterfaces.HomePage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class SelectDateStepDefinitions {

    @Before
    public void setUp() {
        setTheStage( new OnlineCast());
    }

    @Given("que abro la página principal de JQuery Datepicker")
    public void queAbroLaPáginaPrincipalDeJQueryDatepicker() {
        theActorCalled("Usuario");
        theActorInTheSpotlight().wasAbleTo(
                OpenHomePage.on()
        );
    }

    @When("hago clic en el la fecha")
    public void hagoClicEnElLaFecha() {
        theActorInTheSpotlight().attemptsTo(
                ChangeFrame.on(),
                ClickWebElement.on(HomePage.DATA_PICKER)
        );
    }
    @When("selecciono el día 15 del mes actual")
    public void seleccionoElDíaDelMesActual() {
        theActorInTheSpotlight().attemptsTo(
                ClickWebElement.on(HomePage.DAY)
        );
    }
    @Then("debería ver la fecha seleccionada en el campo de texto")
    public void deberíaVerLaFechaSeleccionadaEnElCampoDeTexto() {

        theActorInTheSpotlight().should(
                seeThat("la fecha seleccionada es correcta",
                        VerifyDate.on("08/15/2025"),
                        equalTo(true)
                )
        );

    }
}
