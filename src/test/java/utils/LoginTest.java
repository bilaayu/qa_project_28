package tests;

import base.BaseTest;
import utils.ExcelReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ExcelReader.getData(
                "src/test/resources/data/loginData.xlsx",
                "Sheet1"
        );
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedResult) {

        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        if (expectedResult.equalsIgnoreCase("success")) {

            boolean success = driver.getCurrentUrl().contains("inventory.html");
            Assert.assertTrue(success, "Login seharusnya berhasil, tetapi gagal.");

        } else if (expectedResult.equalsIgnoreCase("fail")) {

            WebElement error = driver.findElement(By.cssSelector("[data-test='error']"));
            Assert.assertTrue(error.isDisplayed(), "Error message seharusnya muncul.");

        }
    }
}
