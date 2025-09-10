package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class EBayLandingPage {
    private WebDriver driver;

    public EBayLandingPage(WebDriver driver){
        this.driver=driver;
    }


    private By myEbayTextLocator = By.xpath("//div[@class='gh-flyout is-left-aligned gh-my-ebay']//span");
    private By searchBarLocator = By.xpath("//div[@id='gh-ac-wrap']/input");


    @Step("Retrieve My Ebay Text")
    public String getMyEbayText(){
        return driver.findElement(myEbayTextLocator).getText();
    }

    @Step("Search By Item At Search Bar")
    public EBayLandingPage searchByItem(String searchItem){
        driver.findElement(searchBarLocator).sendKeys(searchItem+ Keys.ENTER);
        return this;
    }

}
