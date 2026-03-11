package com.reto.reqres.tasks;

import com.reto.reqres.interactions.ConsumeService;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class DeleteUser implements Task {
    private final int userId;

    public DeleteUser(int userId) {
        this.userId = userId;
    }

    public static DeleteUser withId(int userId) {
        return Tasks.instrumented(DeleteUser.class, userId);
    }

    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(ConsumeService.delete("/users/" + userId));
    }
}