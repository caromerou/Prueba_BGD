package com.reto.reqres.tasks;

import com.reto.reqres.interactions.ConsumeService;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CheckServiceHealth implements Task {
    public static CheckServiceHealth now() {
        return Tasks.instrumented(CheckServiceHealth.class);
    }

    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(ConsumeService.get("/users?page=1"));
    }
}