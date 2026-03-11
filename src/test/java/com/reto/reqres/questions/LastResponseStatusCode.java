package com.reto.reqres.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class LastResponseStatusCode implements Question<Integer> {
    @Override
    public Integer answeredBy(Actor actor) {
        return LastResponse.received().answeredBy(actor).statusCode();
    }

    public static LastResponseStatusCode is() {
        return new LastResponseStatusCode();
    }
}