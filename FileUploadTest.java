package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utils.BaseTest;

public class FileUploadTest extends BaseTest {

    @Test
    public void uploadFile() {
        driver.findElement(By.xpath("//span[text()='Elements']")).click();
        driver.findElement(By.xpath("//span[text()='Upload and Download']")).click();
        driver.findElement(By.id("uploadFile")).sendKeys("C:\\Users\\YourName\\Documents\\sample.txt");
    }
}