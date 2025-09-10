package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.EBayLandingPage;
import pages.SearchResultsPage;

import java.io.IOException;


public class TestCases extends TestSetUp{
    EBayLandingPage eBayLandingPage;
    SearchResultsPage searchResultsPage;
    TestData data;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() throws IOException {
        eBayLandingPage = new EBayLandingPage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        data = TestData.load("src/test/java/testData/testData.json");
    }

    @Test
    public void validateOnMazdaManualTransmissionFlow(){
        Assert.assertEquals(eBayLandingPage.getMyEbayText(),data.myEbay);
        eBayLandingPage.searchByItem(data.mazdaModel);
        searchResultsPage.waitUntilPageIsFullyLoaded();
        searchResultsPage.validateOnEveryResultTitleToContainSearchText(data.mazdaModel);
        System.out.println("Number of results: " + searchResultsPage.getNumberOfResults());
        searchResultsPage.expandTransmissionSection()
                .checkManualCheckBox();
        Assert.assertTrue(searchResultsPage.isManualFilterDisplayedAtFiltersSection());
    }

}
