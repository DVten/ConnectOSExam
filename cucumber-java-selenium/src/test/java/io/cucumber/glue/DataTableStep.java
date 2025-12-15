package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;



public class DataTableStep extends Context {

    public DataTableStep(Manager manager) {
        super(manager);
    }

    public class DataTableSteps {

        @Given("the user is on the data table page")
        public void the_user_is_on_the_data_table_page() {

            manager.getDriver().get("https://the-internet.herokuapp.com/tables#delete");
        }

        @When("the user verifies the data in the table")
        public void the_user_verifies_the_data_in_the_table(io.cucumber.datatable.DataTable dataTable) {
            // Parse the data table into a list of maps (each row as a map)
            List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

            for (Map<String, String> row : rows) {
                String lastName = row.get("Last Name");
                String firstName = row.get("First Name");
                String email = row.get("Email");
                String due = row.get("Due");
                String webSite = row.get("Web Site");
                String action = row.get("Action");

                // Locate the row in the web table that matches the data
                // Example: find row by email or other unique data
                WebElement table = manager.getDriver().findElement(By.id("table1")); // replace with your table's locator

                List<WebElement> allRows = table.findElements(By.tagName("tr"));
                boolean rowFound = false;
                for (WebElement tr : allRows) {
                    String rowText = tr.getText();
                    if (rowText.contains(email)) {
                        // Optionally, verify other data matches
                        // For example:
                        if (tr.getText().contains(lastName) && tr.getText().contains(firstName)) {
                            rowFound = true;
                            // Perform actions if needed, e.g., click edit/delete
                            // WebElement actionLink = tr.findElement(By.linkText("edit"));
                            // actionLink.click();
                            break;
                        }
                    }
                }
                if (!rowFound) {
                    throw new AssertionError("Row with email " + email + " not found in the table");
                }
            }
        }

        @Then("the table data should match the expected data")
        public void the_table_data_should_match_the_expected_data() {

            manager.getDriver().quit();
        }
    }

}
