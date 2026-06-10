package com.appium;

import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.ElementOption;

public class Scroll {

    public static void main(String[] args)throws Exception  {

     DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("deviceName","emulator-5554");
        cap.setCapability("automationName","UiAutomator2");
        cap.setCapability("app","/Users/shilpakumari/Downloads/ApiDemos-debug.apk");
        
        cap.setCapability("appPackage","io.appium.android.apis");
        cap.setCapability("appActivity","io.appium.android.apis.ApiDemos");


            URL url = new URL("http://127.0.0.1:4723/");

            AndroidDriver driver = new AndroidDriver(url, cap);

             
              driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+ 
              ".scrollIntoView(new UiSelector().text(\"Views\"))");

            driver.findElement(By.xpath("//android.widget.TextView[@text='Views']")).click();

            driver.findElementByAccessibilityId("Animation").click();

            driver.findElementByAccessibilityId("Push").click();

            driver.findElementByXPath("//android.widget.Spinner[@class='android.widget.Spinner']").click();

            driver.findElementByXPath("//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and @text=\"Hyperspace\"]").click();
            //android.widget.CheckedTextView[@resource-id="android:id/text1" and @text="Hyperspace"]

            Thread.sleep(4000);

            driver.quit();


              





    }
    
}
