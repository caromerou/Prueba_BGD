package com.reto.reqres.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.reto.reqres.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = ""
)
public class CucumberTestSuite {
}