package com.telefonica.jquery.questions;

import com.telefonica.jquery.userinterfaces.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Value;

public class VerifyDate implements Question {

    private final String fechaEsperada;

    public VerifyDate(String fechaEsperada) {
        this.fechaEsperada = fechaEsperada;
    }

    public static VerifyDate on(String fechaEsperada) {
        return new VerifyDate(fechaEsperada);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String valorCampo = Value.of(HomePage.DATA_PICKER).answeredBy(actor);
        return valorCampo.equals(fechaEsperada);
    }

}
