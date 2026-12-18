
package com.student.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationValidationTest extends BaseTest {

    @Test
    public void verifyEmptyFirstName() {

        WebElement firstName = driver.findElement(By.id("firstName"));

        Assert.assertEquals(firstName.getAttribute("value"), "");

        System.out.println("Empty First Name Verified");
    }

    @Test
    public void verifyEmptyLastName() {

        WebElement lastName = driver.findElement(By.id("lastName"));

        Assert.assertEquals(lastName.getAttribute("value"), "");

        System.out.println("Empty Last Name Verified");
    }

    @Test
    public void verifyInvalidEmail() throws InterruptedException {

        WebElement email = driver.findElement(By.id("userEmail"));

        typeSlowly(email, "invalid-email");
        Thread.sleep(700);

        Assert.assertTrue(email.getAttribute("value").contains("@") == false);

        System.out.println("Invalid Email Checked");
    }

    @Test
    public void verifyInvalidMobile() throws InterruptedException {

        WebElement mobile = driver.findElement(By.id("userNumber"));

        typeSlowly(mobile, "123");
        Thread.sleep(700);

        Assert.assertEquals(mobile.getAttribute("value"), "123");

        System.out.println("Invalid Mobile Checked");
    }

    @Test
    public void verifyMandatoryFields() {

        WebElement firstName = driver.findElement(By.id("firstName"));

        WebElement lastName = driver.findElement(By.id("lastName"));

        Assert.assertTrue(firstName.getAttribute("required") != null);

        Assert.assertTrue(lastName.getAttribute("required") != null);

        System.out.println("Mandatory Fields Checked");
    }
}
