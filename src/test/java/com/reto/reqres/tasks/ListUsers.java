package com.reto.reqres.tasks;

import com.reto.reqres.interactions.ConsumeService;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ListUsers implements Task {
    private final int page;

    public ListUsers(int page) {
        this.page = page;
    }

    public static ListUsers onPage(int page) {
        return Tasks.instrumented(ListUsers.class, page);
    }

    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(ConsumeService.get("/users?page=" + page));
    }
}