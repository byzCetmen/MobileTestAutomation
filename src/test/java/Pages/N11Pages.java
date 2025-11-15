package Pages;

import Util.ElementHelper;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class N11Pages {
    static AppiumDriver driver;
    static ElementHelper elementHelper;
    WebDriverWait wait;

    static By categoriesButton = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Kategoriler\")");
    static By apple = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Apple\")");
    static By filterButton = new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/listingFilterRL\")");
    static By storage = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Dahili Hafıza\")");
    static By gbSize = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"128 GB\")");
    static By applyButton = new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/applyBtn\")");
    static By model = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Model\")");
    static By iphone13 = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Iphone 13\")");
    static By color = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Renk\")");
    static By bluecolor = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Mavi\")");
    static By resultButton = new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/giybiFilterShowResultsBTN\")");
    static By addButton = new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/ivAddToBasket\")");
    static By mycart = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Sepetim\")");
    static By checkCart = new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/basketItemProductLayoutRoot\")");

    public N11Pages(AppiumDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20L));
        this.elementHelper = new ElementHelper(driver);
    }

    public static void clickOnCategories() {
        driver.findElement(categoriesButton).click();
    }

    public static void clickOnElectronics() {
        List <WebElement> ListofElement = driver.findElements(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/ivCategoryItem\")"));
        ListofElement.get(1).click();
    }

    public static void selectPhoneAndAccessories() {
        List <WebElement> ListofElement = driver.findElements(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/ivCategoryItem\")"));
        ListofElement.get(0).click();
    }

    public static void selectMobilePhone() {
        List <WebElement> ListofElement = driver.findElements(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.dmall.mfandroid:id/ivCategoryItem\")"));
        ListofElement.get(0).click();
    }

    public static void selectBrand() {
        driver.findElement(apple).click();
    }

    public static void clickOnFilter() {
        driver.findElement(filterButton).click();
    }

    public static void doFilter() {
        driver.findElement(storage).click();
        driver.findElement(gbSize).click();
        driver.findElement(applyButton).click();
        driver.findElement(model).click();
        driver.findElement(iphone13).click();
        driver.findElement(applyButton).click();
        driver.findElement(color).click();
        driver.findElement(bluecolor).click();
        driver.findElement(applyButton).click();
    }

    public static void clickOnShowResults() {
        driver.findElement(resultButton).click();
    }

    public static void addTheItemToCart() {
        driver.findElement(addButton).click();
    }

    public static void goToMyCart() {
        driver.findElement(mycart).click();
    }

    public static void checkTheCart() {
        elementHelper.check(checkCart);
    }
}