package com.reto.reqres.interactions;

import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.interactions.RestInteraction;
import java.util.Map;

public class ConsumeService {

    public static RestInteraction get(String resource) {
        return new RestInteraction() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                rest().contentType(ContentType.JSON).get(resource);
            }
        };
    }

    public static RestInteraction post(String resource, Map<String, Object> body) {
        return new RestInteraction() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                rest().contentType(ContentType.JSON).body(body).post(resource);
            }
        };
    }

    public static RestInteraction put(String resource, Map<String, Object> body) {
        return new RestInteraction() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                rest().contentType(ContentType.JSON).body(body).put(resource);
            }
        };
    }

    public static RestInteraction delete(String resource) {
        return new RestInteraction() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                rest().delete(resource);
            }
        };
    }
}