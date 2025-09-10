package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchResultsPage {
    private WebDriver driver;

    public SearchResultsPage(WebDriver driver){
        this.driver=driver;
    }

    private By resultCardsLocator = By.xpath("//div[@id='srp-river-results']//li[@class='s-card s-card--horizontal']");
    private By transmissionLocator = By.xpath("//div[@aria-controls='x-refine__group_1__0']");
    private By manualCheckBoxLocator = By.xpath("//input[@aria-label='Manual']");
    private By manualFilterLocator = By.xpath("//a[@class='srp-carousel-list__item-link']/div[contains(.,'Manual')]");

    //Dynamic Locator
    private By getResultTitleByItsOrder(int resultOrder){
        return By.xpath("(//a[@aria-label='Opens in a new window or tab']//span)["+resultOrder+"]");
    }

    @Step("Get Number of Result Cards")
    public SearchResultsPage waitUntilPageIsFullyLoaded(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(transmissionLocator));
        return this;
    }

    @Step("Get Number of Result Cards")
    public int getNumberOfResults(){
        return driver.findElements(resultCardsLocator).size();
    }

    @Step("Expand Transmission Section")
    public SearchResultsPage expandTransmissionSection(){
         driver.findElement(transmissionLocator).click();
         return this;
    }

    @Step("Check Manual Check Box")
    public SearchResultsPage checkManualCheckBox(){
        driver.findElement(manualCheckBoxLocator).click();
        return this;
    }

    @Step("Is Manual Filter Displayed at Filters Section")
    public boolean isManualFilterDisplayedAtFiltersSection(){
        return driver.findElement(manualFilterLocator).isDisplayed();
    }

    @Step("Validate On Every Result Title To Contain Search Item")
    public SearchResultsPage validateOnEveryResultTitleToContainSearchText(String searchItem){
        int numberOfResults = getNumberOfResults();
        for (int i=1 ; i< numberOfResults+1 ; i++){
            driver.findElement(getResultTitleByItsOrder(i)).getText().contains(searchItem);
        }
        return this;
    }






}
