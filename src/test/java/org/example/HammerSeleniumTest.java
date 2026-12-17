package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

class HammerSeleniumTest {
    private By dataTest(String name) {
        return By.cssSelector("[data-test='" + name + "']");
    }

    @Test
    @DisplayName("Tìm hammer và thêm 2 sản phẩm cùng loại vào giỏ hàng")
    void testTimHammerVaThemVaoGio() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Boolean.getBoolean("headless") || "true".equals(System.getenv("CI"))) {
            options.addArguments("--headless=new");
        }

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        try {
            driver.get("https://practicesoftwaretesting.com/");
            wait.until(elementToBeClickable(dataTest("search-query"))).sendKeys("hammer");
            driver.findElement(dataTest("search-submit")).click();

            By ketQua = By.cssSelector("[data-test='search_completed'] [data-test='product-name']");
            WebElement sanPham = wait.until(elementToBeClickable(ketQua));
            String ten = sanPham.getText().trim();
            assertTrue(ten.toLowerCase(Locale.ROOT).contains("hammer"), ten);
            sanPham.click();

            wait.until(textToBe(dataTest("product-name"), ten));
            wait.until(elementToBeClickable(dataTest("increase-quantity"))).click();
            wait.until(domPropertyToBe(driver.findElement(dataTest("quantity")), "value", "2"));
            wait.until(elementToBeClickable(dataTest("add-to-cart"))).click();
            wait.until(textToBe(dataTest("cart-quantity"), "2"));
            driver.findElement(dataTest("nav-cart")).click();

            wait.until(urlContains("/checkout"));
            WebElement dong = wait.until(visibilityOfElementLocated(
                    By.cssSelector("tbody tr:has(input)")));
            assertTrue(dong.getText().contains(ten), dong.getText());
            assertEquals("2", dong.findElement(By.cssSelector("input")).getDomProperty("value"));
        } finally {
            driver.quit();
        }
    }
}
