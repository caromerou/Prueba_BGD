package com.reto.reqres.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class LastResponseBody implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        return LastResponse.received().answeredBy(actor).asString();
    }

    public static LastResponseBody get() {
        return new LastResponseBody();
    }
}