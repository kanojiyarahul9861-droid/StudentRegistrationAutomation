
package com.student.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {

    @Test
    public void enterDateOfBirth() {

        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));

        Assert.assertTrue(dob.isDisplayed());

        System.out.println("Date of Birth Field Verified");
    }

    @Test
    public void enterSubject() throws InterruptedException {

        WebElement subject = driver.findElement(By.id("subjectsInput"));

        typeSlowly(subject, "Computer Science");
        Thread.sleep(700);

        System.out.println("Subject Entered");
    }

    @Test
    public void selectHobby() throws InterruptedException {

        driver.findElement(By.xpath("//label[text()='Sports']")).click();

        Thread.sleep(700);

        System.out.println("Hobby Selected");
    }

    @Test
    public void enterAddress() throws InterruptedException {

        WebElement address = driver.findElement(By.id("currentAddress"));

        typeSlowly(address, "Mumbai, Maharashtra");
        Thread.sleep(700);

        Assert.assertEquals(
            address.getAttribute("value"),
            "Mumbai, Maharashtra"
        );

        System.out.println("Address Entered");
    }

    @Test
    public void verifyStateAndCity() {

        Assert.assertTrue(
            driver.findElement(By.id("state")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("city")).isDisplayed()
        );

        System.out.println("State and City Fields Verified");
    }
}
