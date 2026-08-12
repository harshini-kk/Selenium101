package base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    @BeforeMethod
public void setUp() throws MalformedURLException {

    String username = System.getenv("LT_USERNAME");
    String accessKey = System.getenv("LT_ACCESS_KEY");

    if (username == null || accessKey == null) {
        throw new RuntimeException(
                "TestMu AI credentials are not set."
        );
    }

    String hubURL =
            "https://" + username + ":" + accessKey
            + "@hub.lambdatest.com/wd/hub";

    ChromeOptions options = new ChromeOptions();

    options.setBrowserVersion("latest");
    options.setPlatformName("Windows 10");

    Map<String, Object> ltOptions = new HashMap<>();

    ltOptions.put("username", username);
    ltOptions.put("accessKey", accessKey);

    ltOptions.put("buildName", "Selenium 101 Assignment");
    ltOptions.put("name", "Scenario 1 - Simple Form");

    ltOptions.put("network", true);
    ltOptions.put("video", true);
    ltOptions.put("visual", true);
    ltOptions.put("console", true);

    options.setCapability("LT:Options", ltOptions);

    driver = new RemoteWebDriver(
            new URL(hubURL),
            options
    );

    driver.manage()
            .timeouts()
            .implicitlyWait(Duration.ofSeconds(5));

    driver.manage().window().maximize();

    System.out.println("=================================");
    System.out.println("Browser  : Chrome");
    System.out.println("Platform : Windows 10");
    System.out.println(
            "Session ID: "
            + ((RemoteWebDriver) driver).getSessionId()
    );
    System.out.println("=================================");
}
    

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}