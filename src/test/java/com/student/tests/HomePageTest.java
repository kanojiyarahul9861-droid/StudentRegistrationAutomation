package com.student.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyTitle() {

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("demosite"));
    }

    @Test
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("demoqa.com"));

        System.out.println("URL Verified");
    }

    @Test
    public void verifyRegistrationForm() {

        boolean formDisplayed = driver.findElement(
                By.id("userForm")).isDisplayed();

        Assert.assertTrue(formDisplayed);

        System.out.println("Registration Form Verified");
    }

    @Test
    public void verifyPageHeading() {

    	String heading = driver.findElement(By.cssSelector("h1.text-center")).getText();

        Assert.assertEquals(heading, "Practice Form");

        System.out.println("Page Heading Verified");
    }
}
