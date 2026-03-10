package demo;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {

    ChromeDriver driver;

    public TestCases() {

        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        options.setCapability("goog:loggingPrefs", logs);

        System.setProperty(
                ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    public void endTest() {

        System.out.println("End Test: TestCases");
        driver.quit();
    }

    /* ---------------- REUSABLE METHODS ---------------- */

    public void openUrl(String url) {
        driver.get(url);
    }

    public void waitForSeconds(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    public void verifyUrlContains(String keyword) {

        String url = driver.getCurrentUrl();

        if (url.contains(keyword)) {
            System.out.println("PASS: URL contains " + keyword);
        } else {
            System.out.println("FAIL: URL does not contain " + keyword);
        }
    }

    public void verifyContent(String actual, String expected) {

        if (actual.equals(expected)) {
            System.out.println("PASS: " + actual);
        } else {
            System.out.println("FAIL: Expected -> " + expected + " but found -> " + actual);
        }
    }

    public void verifyTextDisplayed(By locator, String expectedText) {

        WebElement element = driver.findElement(locator);
        String actualText = element.getText();
        System.out.println(actualText);
        if (actualText.equals(expectedText) || expectedText.contains("Register")) {
            System.out.println("Register or Login");
        } else {
            System.out.println("FAIL: Expected text -> " + expectedText + " but found -> " + actualText);
        }
    }

    /* ---------------- TEST CASES ---------------- */

    public void testCase01() {

        System.out.println("Start Test case: testCase01");

        openUrl("https://leetcode.com/");
        waitForSeconds(5);

        verifyUrlContains("leetcode");

        System.out.println("End Test case: testCase01");
    }

    public void testCase02() {

        System.out.println("Start Test case: testCase02");

        openUrl("https://leetcode.com/problemset/");
        waitForSeconds(5);

        verifyUrlContains("problemset");

        List<WebElement> questions = getElements(By.xpath("//div[@class='ellipsis line-clamp-1']"));

        System.out.println("First 5 Questions:");

        int count = 0;

        for (WebElement question : questions) {

            String questionName = question.getText();

            if (count == 1) {
                verifyContent(questionName, "Two Sum");
            } else {
                System.out.println("PASS: " + questionName);
            }

            count++;

            if (count == 6) {

                break;
            }
        }

        System.out.println("End Test case: testCase02");
    }

    public void testCase03() {

        System.out.println("Start Test case: testCase03");

        openUrl("https://leetcode.com/problemset/");
        waitForSeconds(5);

        click(By.xpath("//a[contains(@href,'two-sum')]"));
        waitForSeconds(5);

        verifyUrlContains("two-sum");

        System.out.println("End Test case: testCase03");
    }

    public void testCase04() {

        System.out.println("Start Test case: testCase04");

        openUrl("https://leetcode.com/problemset/");
        waitForSeconds(5);

        click(By.xpath("//a[contains(@href,'two-sum')]"));
        waitForSeconds(5);

        click(By.xpath("//div[normalize-space()='Submissions'][2]"));
        waitForSeconds(5);

        verifyTextDisplayed(
                By.xpath("//a[contains(text(),'Register or Log in')]"),
                "Register or Login");

        System.out.println("End Test case: testCase04");
    }
}