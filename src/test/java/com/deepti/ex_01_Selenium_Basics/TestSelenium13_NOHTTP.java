package com.deepti.ex_01_Selenium_Basics;

public class TestSelenium13_NOHTTPP {
    public static void main(String[] args) {
        FirefoxDriver driver = new FirefoxDriver();
//        driver.get("bing.com"); // HTTPs is important.
        driver.get("https://bing.com"); // HTTPs is important.
        driver.quit();
    }
}
