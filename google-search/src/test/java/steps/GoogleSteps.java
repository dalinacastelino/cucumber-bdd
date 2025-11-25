package steps;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class GoogleSteps {
    WebDriver driver;

    @Given("I am on the Google homepage")
    public void i_am_on_the_google_homepage() {
        // Automatically sets up the correct ChromeDriver version
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
    }

    @When("I search for {string}")
    public void i_search_for(String keyword) {
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(keyword);
        searchBox.submit();
    }

    @Then("I should see results related to {string}")
    public void i_should_see_results_related_to(String keyword) {
        assertTrue(driver.getPageSource().contains(keyword));
        driver.quit();
    }
}
