package com.appium;

import java.net.URL;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;

public class GestLong {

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
          driver.findElementByAccessibilityId("Expandable Lists").click();
          driver.findElementByAccessibilityId("1. Custom Adapter").click();

          driver.findElement(By.xpath("//android.widget.TextView[@text=\"Cat Names\"]"));
          driver.executeScript( "mobile: longClickGesture",Map.of( "x", 360, "y", 324, "duration", 3000));
                    //we got  x and y coordinates

             driver.quit();
        
    
}
}
