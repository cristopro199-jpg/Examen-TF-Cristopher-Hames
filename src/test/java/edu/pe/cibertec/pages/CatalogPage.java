package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    private By productTitle = By.xpath("//android.widget.TextView[@content-desc='test-Item title']");
    private By filterButton = AppiumBy.accessibilityId("test-Modal Selector Button");
    private By filterOptionElectronics = By.xpath("//android.widget.TextView[@text='Electronics']");

    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductListDisplayed() {
        return !driver.findElements(productTitle).isEmpty();
    }

    public void filterByElectronics() {
        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(filterOptionElectronics)).click();
    }

    public List<WebElement> getProductList() {
        return driver.findElements(productTitle);
    }
}