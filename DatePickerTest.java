package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import utils.BaseTest;

public class DatePickerTest extends BaseTest {

    @Test
    public void selectDate() {
        driver.findElement(By.xpath("//span[text()='Widgets']")).click();
        driver.findElement(By.xpath("//span[text()='Date Picker']")).click();
        driver.findElement(By.id("datePickerMonthYearInput")).sendKeys("09/04/2025");
        driver.findElement(By.id("datePickerMonthYearInput")).sendKeys(Keys.ENTER);
    }
}