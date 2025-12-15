package io.cucumber.glue;

import io.cucumber.Helper.Helper;
import io.cucumber.Selector.Selector;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BasicAuth extends Context {

    public BasicAuth(Manager manager) {
        super(manager);
    }

    Helper helper = new Helper(manager);

    @Given("the Basic Auth example is opened")
    public void theBasicAuthExampleIsOpened() {

        helper.click(Selector.BasicAuth);

    }

    @When("valid credentials are supplied")
    public void valid_credentials_are_supplied() {

//        manager.getDriver().get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        manager.getDriver().get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }

    @Then("Congratulations should be displayed")
    public void congratulations_should_be_displayed() throws Exception {
        // Write code here that turns the phrase above into concrete actions
        helper.getText(Selector.Congratulations,"Congratulations! You must have the proper credentials.");
        System.out.println("Expected Output is visible");
        manager.getDriver().quit();
    }

}
