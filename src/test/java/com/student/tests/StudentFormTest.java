
package com.student.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StudentFormTest extends BaseTest {

    @Test
    public void enterFirstName() throws InterruptedException {

        WebElement firstName = driver.findElement(By.id("firstName"));

        typeSlowly(firstName, "Rahul");
        Thread.sleep(700);

        Assert.assertEquals(firstName.getAttribute("value"), "Rahul");

        System.out.println("First Name Entered");
    }

    @Test
    public void enterLastName() throws InterruptedException {

        WebElement lastName = driver.findElement(By.id("lastName"));

        typeSlowly(lastName, "Sharma");
        Thread.sleep(700);

        Assert.assertEquals(lastName.getAttribute("value"), "Sharma");

        System.out.println("Last Name Entered");
    }

    @Test
    public void enterEmail() throws InterruptedException {

        WebElement email = driver.findElement(By.id("userEmail"));

        typeSlowly(email, "rahul@gmail.com");
        Thread.sleep(700);

        Assert.assertEquals(email.getAttribute("value"), "rahul@gmail.com");

        System.out.println("Email Entered");
    }

    @Test
    public void selectGender() throws InterruptedException {

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        Thread.sleep(700);

        System.out.println("Gender Selected");
    }

    @Test
    public void enterMobileNumber() throws InterruptedException {

        WebElement mobile = driver.findElement(By.id("userNumber"));

        typeSlowly(mobile, "9876543210");
        Thread.sleep(700);

        Assert.assertEquals(mobile.getAttribute("value"), "9876543210");

        System.out.println("Mobile Number Entered");
    }
}
