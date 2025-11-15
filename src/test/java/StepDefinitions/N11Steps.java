package StepDefinitions;

import Pages.N11Pages;
import Util.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class N11Steps {
    AppiumDriver driver = DriverFactory.getDriver();
    N11Pages n11Pages = new N11Pages(DriverFactory.getDriver());

    @When("Click on categories")
    public void clickOnCategories() {
        N11Pages.clickOnCategories();
    }

    @When("Click on electronics")
    public void clickOnElectronics() {
        N11Pages.clickOnElectronics();
    }

    @When("Select phone and accessories")
    public void selectPhoneAndAccessories() {
        N11Pages.selectPhoneAndAccessories();
    }

    @When("Select mobile phone")
    public void selectMobilePhone() {
        N11Pages.selectMobilePhone();
    }

    @When("Select brand")
    public void selectBrand() {
        N11Pages.selectBrand();
    }

    @When("Click on filter")
    public void clickOnFilter() {
        N11Pages.clickOnFilter();
    }

    @When("Do filter")
    public void doFilter() {
        N11Pages.doFilter();
    }

    @When("Click on show results")
    public void clickOnShowResults() {
        N11Pages.clickOnShowResults();
    }

    @When("Add the item to cart")
    public void addTheItemToCart() {
        N11Pages.addTheItemToCart();
    }

    @When("Go to my cart")
    public void goToMyCart() {
        N11Pages.goToMyCart();
    }

    @Then("Check the cart")
    public void checkTheCart() {
        N11Pages.checkTheCart();
    }
}