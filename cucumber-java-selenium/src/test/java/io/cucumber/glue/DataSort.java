package io.cucumber.glue;

import io.cucumber.Helper.Helper;
import io.cucumber.Selector.Selector;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class DataSort extends Context{


    public DataSort(Manager manager) {
        super(manager);
    }

    Helper helper = new Helper(manager);

    @Given("the user is on the data table page")
    public void the_user_is_on_the_data_table_page() {

        manager.getDriver().get("https://the-internet.herokuapp.com/tables");

    }
    @When("the user verifies the data in the table")
    public void the_user_verifies_the_data_in_the_table() {
        WebElement table = manager.getDriver().findElement(By.xpath(Selector.tableTbody));

        List<WebElement> rows = table.findElements(By.tagName("tr"));

        List<List<String>> expectedValuesPerRow = Arrays.asList(
                Arrays.asList("Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"),
                Arrays.asList("Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"),
                Arrays.asList("Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"),
                Arrays.asList("Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com")
        );

        for (int i = 0; i < rows.size(); i++) {
            WebElement row = rows.get(i);
            List<WebElement> cells = row.findElements(By.tagName("td"));

            List<String> cellTexts = new java.util.ArrayList<>();
            for (WebElement cell : cells) {
                cellTexts.add(cell.getText());
            }

            List<String> expectedValues = expectedValuesPerRow.get(i);
            boolean allValuesPresent = true;
            for (String expectedValue : expectedValues) {
                if (!cellTexts.contains(expectedValue)) {
                    System.out.println("Missing value '" + expectedValue + "' in row " + (i+1));
                    allValuesPresent = false;
                    throw new RuntimeException("Missing value '" + expectedValue + "' in row " + (i+1));
                }
            }

            if (allValuesPresent) {
                System.out.println("All expected values are present in row " + (i+1));
            }
        }

    }
    @Then("the table data should match the expected data")
    public void the_table_data_should_match_the_expected_data() {

        System.out.println("All Expected Values are present in the table");


    }

}
