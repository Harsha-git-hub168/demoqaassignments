package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utils.BaseTest;

public class DynamicPropertiesTest extends BaseTest {

    @Test
    public void validateButton() throws InterruptedException {
        driver.findElement(By.xpath("//span[text()='Elements']")).click();
        driver.findElement(By.xpath("//span[text()='Dynamic Properties']")).click();
        Thread.sleep(6000); // wait for button to become enabled
        driver.findElement(By.id("enableAfter")).isEnabled();
    }
}