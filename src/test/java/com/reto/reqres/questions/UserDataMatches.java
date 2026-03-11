package com.reto.reqres.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;
import io.restassured.path.json.JsonPath;

public class UserDataMatches implements Question<Boolean> {
    private final String expectedName;
    private final String expectedJob;

    public UserDataMatches(String expectedName, String expectedJob) {
        this.expectedName = expectedName;
        this.expectedJob = expectedJob;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String responseBody = LastResponse.received().answeredBy(actor).asString();
        JsonPath jsonPath = new JsonPath(responseBody);
        String actualName = jsonPath.getString("name");
        String actualJob = jsonPath.getString("job");
        return expectedName.equals(actualName) && expectedJob.equals(actualJob);
    }

    public static UserDataMatches withExpectedData(String name, String job) {
        return new UserDataMatches(name, job);
    }
}