package com.reto.reqres.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import com.reto.reqres.tasks.*;
import com.reto.reqres.questions.LastResponseBody;
import com.reto.reqres.questions.LastResponseStatusCode;
import com.reto.reqres.questions.UserDataMatches;

import java.util.HashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.CoreMatchers.is;

public class ReqResStepDefinitions {

    private Actor usuario = Actor.named("Usuario");
    private String baseUrl;
    private Map<String, Object> userData = new HashMap<>();
    private int userId;

    @Given("el servicio está disponible en {string}")
    public void setBaseUrl(String url) {
        this.baseUrl = url;
        usuario.can(CallAnApi.at(url));
    }

    @Given("el servicio responde correctamente")
    public void checkServiceHealth() {
        usuario.attemptsTo(CheckServiceHealth.now());
        usuario.should(
            seeThat("El código de respuesta", LastResponseStatusCode.is(), equalTo(200)),
            seeThat("El cuerpo no está vacío",
                actor -> !LastResponseBody.get().answeredBy(actor).isEmpty(),
                is(true))
        );
    }

    @When("solicita la lista de usuarios en la página {int}")
    public void listUsers(int page) {
        usuario.attemptsTo(ListUsers.onPage(page));
        final String responseBody = LastResponseBody.get().answeredBy(usuario);
        usuario.remember("responseBody", responseBody);
    }

    @Then("la respuesta debe tener código {int}")
    public void verifyStatusCode(int expectedCode) {
        usuario.should(seeThat(LastResponseStatusCode.is(), equalTo(expectedCode)));
    }

    @Then("el cuerpo de la respuesta debe contener al menos un usuario")
    public void verifyBodyHasAtLeastOneUser() {
        usuario.should(seeThat(
            actor -> {
                String body = LastResponseBody.get().answeredBy(actor);
                io.restassured.path.json.JsonPath jsonPath = io.restassured.path.json.JsonPath.from(body);
                return jsonPath.getList("data").size() > 0;
            },
            is(true)
        ));
    }

    @Given("se tienen los datos de un nuevo usuario")
    public void setNewUserData(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> data = dataTable.asMap();
        userData.put("name", data.get("name"));
        userData.put("job", data.get("job"));
    }

    @When("se envía la solicitud de registro")
    public void registerUser() {
        usuario.attemptsTo(RegisterUser.withData(userData));
        final String responseBody = LastResponseBody.get().answeredBy(usuario);
        usuario.remember("responseBody", responseBody);
    }

    @When("se envía la solicitud de registro a {string}")
    public void registerUserToEndpoint(String endpoint) {
        usuario.attemptsTo(RegisterUser.onEndpoint(endpoint, userData));
        final String responseBody = LastResponseBody.get().answeredBy(usuario);
        usuario.remember("responseBody", responseBody);
    }

    @Then("el cuerpo debe contener el id y createdAt del usuario creado")
    public void verifyUserCreated() {
        final String body = usuario.recall("responseBody");
        usuario.should(
            seeThat(actor -> io.restassured.path.json.JsonPath.from(body).get("id") != null, is(true)),
            seeThat(actor -> io.restassured.path.json.JsonPath.from(body).get("createdAt") != null, is(true))
        );
    }

    @Given("se tienen datos incompletos para el registro")
    public void setIncompleteUserData(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> data = dataTable.asMap();
        userData.clear();
        userData.put("email", data.get("email"));
    }

    @Then("el cuerpo debe contener un mensaje de error")
    public void verifyErrorMessage() {
        final String body = usuario.recall("responseBody");
        usuario.should(seeThat(actor -> body.contains("error"), is(true)));
    }

    @Given("se tienen nuevos datos para el usuario con id {int}")
    public void setUpdateData(int id, io.cucumber.datatable.DataTable dataTable) {
        this.userId = id;
        Map<String, String> data = dataTable.asMap();
        userData.put("name", data.get("name"));
        userData.put("job", data.get("job"));
    }

    @When("se envía la solicitud de actualización PUT")
    public void updateUser() {
        usuario.attemptsTo(UpdateUser.withIdAndData(userId, userData));
        final String responseBody = LastResponseBody.get().answeredBy(usuario);
        usuario.remember("responseBody", responseBody);
    }

    @Then("el cuerpo debe reflejar los datos actualizados y la fecha de actualización")
    public void verifyUpdatedData() {
        final String body = usuario.recall("responseBody");
        usuario.should(
            seeThat(actor -> io.restassured.path.json.JsonPath.from(body).getString("name"), equalTo(userData.get("name"))),
            seeThat(actor -> io.restassured.path.json.JsonPath.from(body).getString("job"), equalTo(userData.get("job"))),
            seeThat(actor -> io.restassured.path.json.JsonPath.from(body).getString("updatedAt") != null, is(true))
        );
    }

    @Given("se desea eliminar el usuario con id {int}")
    public void setDeleteUser(int id) {
        this.userId = id;
    }

    @When("se envía la solicitud de eliminación")
    public void deleteUser() {
        usuario.attemptsTo(DeleteUser.withId(userId));
        final String responseBody = LastResponseBody.get().answeredBy(usuario);
        usuario.remember("responseBody", responseBody);
    }

    @Then("el cuerpo de la respuesta debe estar vacío")
    public void verifyEmptyBody() {
        final String body = usuario.recall("responseBody");
        usuario.should(seeThat(actor -> body, isEmptyOrNullString()));
    }
}