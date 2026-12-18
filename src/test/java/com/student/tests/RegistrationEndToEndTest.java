
package com.student.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationEndToEndTest extends BaseTest {

    @Test
    public void completeRegistration() throws InterruptedException {

        // First Name
        WebElement firstName = driver.findElement(By.id("firstName"));
        typeSlowly(firstName, "Rahul");
        Thread.sleep(700);

        // Last Name
        WebElement lastName = driver.findElement(By.id("lastName"));
        typeSlowly(lastName, "Sharma");
        Thread.sleep(700);

        // Email
        WebElement email = driver.findElement(By.id("userEmail"));
        typeSlowly(email, "rahul@gmail.com");
        Thread.sleep(700);

        // Gender
        driver.findElement(By.xpath("//label[text()='Male']")).click();
        Thread.sleep(700);

        // Mobile
        WebElement mobile = driver.findElement(By.id("userNumber"));
        typeSlowly(mobile, "9876543210");
        Thread.sleep(700);

        // Subjects
        WebElement subject = driver.findElement(By.id("subjectsInput"));
        typeSlowly(subject, "Computer Science");
        Thread.sleep(700);

        subject.sendKeys(Keys.ENTER);
        Thread.sleep(700);

        // Hobbies
        WebElement sports = driver.findElement(
                By.xpath("//label[text()='Sports']"));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", sports);
        Thread.sleep(700);

        // Address
        WebElement address = driver.findElement(By.id("currentAddress"));
        typeSlowly(address, "Mumbai Maharashtra");
        Thread.sleep(700);

        // State
        WebElement state = driver.findElement(
                By.id("react-select-3-input"));

        typeSlowly(state, "NCR");
        Thread.sleep(700);

        state.sendKeys(Keys.ENTER);
        Thread.sleep(700);

        // City
        WebElement city = driver.findElement(
                By.id("react-select-4-input"));

        typeSlowly(city, "Delhi");
        Thread.sleep(700);

        city.sendKeys(Keys.ENTER);
        Thread.sleep(700);

        // Submit
        WebElement submitButton = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", submitButton);
        Thread.sleep(700);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", submitButton);

        // Confirmation
        WebElement confirmation = driver.findElement(
                By.id("example-modal-sizes-title-lg"));

        Assert.assertTrue(confirmation.isDisplayed());

        System.out.println("Registration Completed Successfully");
    }
}
