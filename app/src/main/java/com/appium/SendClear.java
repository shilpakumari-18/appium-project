package com.appium;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;

public class SendClear {

    public static void main(String[] args) throws Exception {

        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("deviceName", "emulator-5554");
        cap.setCapability("automationName", "UiAutomator2");
        cap.setCapability("app", "/Users/shilpakumari/Downloads/ApiDemos-debug.apk");

        cap.setCapability("appPackage", "io.appium.android.apis");
        cap.setCapability("appActivity", "io.appium.android.apis.ApiDemos");

        URL url = new URL("http://127.0.0.1:4723/");

        AndroidDriver driver = new AndroidDriver(url, cap);

        driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"Views\"))");
        driver.findElement(By.xpath("//android.widget.TextView[@text='Views']")).click();

        driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"TextFields\"))");
        driver.findElementByAccessibilityId("TextFields").click();

        WebElement textfield = driver.findElementById("io.appium.android.apis:id/edit1");
        textfield.click();
        textfield.sendKeys("Shilpa Kumari");    
        driver.hideKeyboard();

        Thread.sleep(2000);
        textfield.clear();

        WebElement textfield2 = driver.findElementById("io.appium.android.apis:id/edit2");
        textfield2.sendKeys("Appium");

        Thread.sleep(2000);
        textfield2.clear();

       driver.runAppInBackground(Duration.ofSeconds(9));
        System.out.println("App is back in foreground");


        Thread.sleep(2000);

       driver.terminateApp("io.appium.android.apis");

       System.out.println("App is terminated");


    }
}
