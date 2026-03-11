package com.reto.reqres.tasks;

import com.reto.reqres.interactions.ConsumeService;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import java.util.Map;

public class RegisterUser implements Task {
    private final String endpoint;
    private final Map<String, Object> userData;

    public RegisterUser(String endpoint, Map<String, Object> userData) {
        this.endpoint = endpoint;
        this.userData = userData;
    }

    public static RegisterUser withData(Map<String, Object> userData) {
        return new RegisterUser("/users", userData);
    }

    public static RegisterUser onEndpoint(String endpoint, Map<String, Object> userData) {
        return new RegisterUser(endpoint, userData);
    }

    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(ConsumeService.post(endpoint, userData));
    }
}