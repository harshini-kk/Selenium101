package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class Selenium101Test extends BaseTest {

    @Test
    public void scenario1SimpleFormDemo() {
        driver.get("https://www.testmuai.com/selenium-playground/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement simpleForm = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Simple Form Demo")));
        simpleForm.click();
        Assert.assertTrue(driver.getCurrentUrl().contains("simple-form-demo"),"URL does not contain simple-form-demo");
        String message = "Welcome to TestMu AI";
        WebElement messageBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-message")));
        messageBox.clear();
        messageBox.sendKeys(message);
        WebElement checkButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("showInput")));
        checkButton.click();
        WebElement displayedMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        Assert.assertEquals(displayedMessage.getText(), message, "Displayed message does not match entered message");
        System.out.println("Scenario 1 PASSED");
    }

    @Test
    public void scenario2DragAndDropSlider() 
    {
        driver.get("https://www.testmuai.com/selenium-playground/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement sliderPage = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Drag & Drop Sliders")));
        sliderPage.click();
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='slider3']/div/input")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",slider);
        System.out.println("Slider initial value: "+ slider.getAttribute("value"));
        System.out.println("Slider width: "+ slider.getSize().getWidth());
        slider.click();
        slider.sendKeys(org.openqa.selenium.Keys.HOME);
        for (int i = 0; i < 94; i++) 
        {
            slider.sendKeys(org.openqa.selenium.Keys.ARROW_RIGHT);
        }
        WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='slider3']//output")));
        String actualValue = output.getText();
        System.out.println("Slider value after drag: "+ actualValue);
        Assert.assertEquals(actualValue,"95","Slider value is not 95");
        System.out.println("Scenario 2 PASSED");
    }
    @Test
public void scenario3InputFormSubmit() {

    driver.get(
            "https://www.testmuai.com/selenium-playground/"
    );

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(15));

    // Open Input Form Submit
    wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.partialLinkText("Input Form")
            )
    ).click();

    // Verify URL
    Assert.assertTrue(
            driver.getCurrentUrl().contains("input-form-demo"),
            "URL verification failed"
    );

    System.out.println("URL Verification PASSED");

    // Name
    WebElement name =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("name")
                    )
            );

    name.sendKeys("Anandita");

    // Email
    WebElement email =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputEmail4")
                    )
            );

    email.sendKeys(
            "anandita@example.com"
    );

    // Password
    WebElement password =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputPassword4")
                    )
            );

    password.sendKeys(
            "Password123"
    );

    // Company
    WebElement company =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("company")
                    )
            );

    company.sendKeys(
            "TestMu AI"
    );

    // Website
    WebElement website =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("websitename")
                    )
            );

    website.sendKeys(
            "https://example.com"
    );

    // Country
    WebElement country =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.name("country")
                    )
            );

    Select countrySelect =
            new Select(country);

    countrySelect.selectByVisibleText(
            "United States"
    );

    // City
    WebElement city =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputCity")
                    )
            );

    city.sendKeys(
            "Coimbatore"
    );

    // Address 1
    WebElement address1 =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputAddress1")
                    )
            );

    address1.sendKeys(
            "1600, Ayyapan Temple"
    );

    // Address 2
    WebElement address2 =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputAddress2")
                    )
            );

    address2.sendKeys(
            "Coimbatore"
    );

    // State
    WebElement state =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputState")
                    )
            );

    state.sendKeys(
            "Tamil Nadu"
    );

    // Zip
    WebElement zip =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("inputZip")
                    )
            );

    zip.sendKeys(
            "94043"
    );

    System.out.println("All fields entered");
    System.out.println("United States selected");

    // Submit
    WebElement submitButton =
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                    "//button[contains(normalize-space(), 'Submit')]"
                            )
                    )
            );

    submitButton.click();

    // Verify success message
    WebElement successMessage =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath(
                                    "//*[contains(normalize-space(), 'Thanks for contacting us')]"
                            )
                    )
            );

    String actualMessage =
            successMessage.getText().trim();

    System.out.println(
            "Success Message: "
                    + actualMessage
    );

    Assert.assertTrue(
            actualMessage.contains(
                    "Thanks for contacting us, we will get back to you shortly."
            ),
            "Success message was not displayed"
    );

    System.out.println(
            "Scenario 3 PASSED"
    );
}
}