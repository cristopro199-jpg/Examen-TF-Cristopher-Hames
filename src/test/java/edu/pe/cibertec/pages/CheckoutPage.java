package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.messages.types.Exception;
import org.htmlunit.xpath.operations.String;
import org.openqa.selenium.By;

public class CheckoutPage {
    private AndroidDriver driver;

    private By firstNameInput = AppiumBy.accessibilityId("test-First Name");
    private By lastNameInput = AppiumBy.accessibilityId("test-Last Name");
    private By zipInput = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private By continueButton = AppiumBy.accessibilityId("test-CONTINUE");

    private By errorMessage = By.xpath("//android.view.ViewGroup[@content-desc='test-Error message']//android.widget.TextView");

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void fillShippingInfo(String name, String last, String zip) {
        driver.findElement(firstNameInput).sendKeys(name);
        driver.findElement(lastNameInput).sendKeys(last);
        driver.findElement(zipInput).sendKeys(zip);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}