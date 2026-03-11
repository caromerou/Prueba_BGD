package com.reto.reqres.tasks;

import com.reto.reqres.interactions.ConsumeService;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import java.util.Map;

public class UpdateUser implements Task {
    private final int userId;
    private final Map<String, Object> userData;

    public UpdateUser(int userId, Map<String, Object> userData) {
        this.userId = userId;
        this.userData = userData;
    }

    public static UpdateUser withIdAndData(int userId, Map<String, Object> userData) {
        return Tasks.instrumented(UpdateUser.class, userId, userData);
    }

    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(ConsumeService.put("/users/" + userId, userData));
    }
}