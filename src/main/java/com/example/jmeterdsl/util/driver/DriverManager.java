package com.example.jmeterdsl.util.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {

    WebDriver driver;

    public DriverManager() {
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("headless");
        options.addArguments("disable-gpu");
        driver = new ChromeDriver(options);
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void closeDriver() {
        driver.quit();
    }

}
