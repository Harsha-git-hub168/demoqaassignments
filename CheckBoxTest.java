package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utils.BaseTest;

public class CheckBoxTest extends BaseTest {

    @Test
    public void checkClassifiedCheckbox() {
        driver.findElement(By.xpath("//span[text()='Elements']")).click();
        driver.findElement(By.xpath("//span[text()='Check Box']")).click();
        driver.findElement(By.xpath("//span[text()='Home']/preceding-sibling::span[@class='rct-checkbox']")).click();
    }
}