package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utils.BaseTest;

public class WebTablesTest extends BaseTest {

    @Test
    public void addAndDeleteRow() {
        driver.findElement(By.xpath("//span[text()='Elements']")).click();
        driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
        driver.findElement(By.id("addNewRecordButton")).click();
        driver.findElement(By.id("firstName")).sendKeys("Harsha");
        driver.findElement(By.id("lastName")).sendKeys("Marabi");
        driver.findElement(By.id("userEmail")).sendKeys("harsha@example.com");
        driver.findElement(By.id("age")).sendKeys("25");
        driver.findElement(By.id("salary")).sendKeys("50000");
        driver.findElement(By.id("department")).sendKeys("IT");
        driver.findElement(By.id("submit")).click();

        driver.findElement(By.id("delete-record-1")).click();
    }
}