package io.cucumber.Helper;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class Helper extends Context{

    public Helper(Manager manager) {
        super(manager);
    }

    public void click(String xpath) {

        manager.getDriver().findElement(By.xpath(xpath));

    }

    public void getText(String xpath, String Expected) throws Exception {

        Thread.sleep(1000);
        WebElement elem = manager.getDriver().findElement(By.xpath(xpath));
        scrollIntoView(elem);
        String text = elem.getText();

        boolean check;
        check = text.equalsIgnoreCase(Expected);

        if (check) {

            System.out.println(text + " is visible");

        } else {

            System.out.println(text + " is not visible");

            throw new Exception(text + " is not visible");

        }

    }

    public void scrollIntoView(WebElement xpath) {

        ((JavascriptExecutor) manager.getDriver()).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", xpath);

    }

    public void typeInto (String User, String Pass, String xpath) {

        try {

            Thread.sleep(1000);
            manager.getDriver().findElement(By.xpath(xpath)).sendKeys(User);
            Thread.sleep(1000);
            manager.getDriver().findElement(By.xpath(xpath)).sendKeys(Pass);

        }
        catch (Exception e) {

            e.printStackTrace();

        }

    }

}

