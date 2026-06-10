package com.appium;

import java.net.URL;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.android.AndroidDriver;

public class GestSwipe {
    
    public static void main(String[] args)throws Exception  {

     DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("deviceName","emulator-5554");
        cap.setCapability("automationName","UiAutomator2");
        cap.setCapability("app","/Users/shilpakumari/Downloads/ApiDemos-debug.apk");
        
        cap.setCapability("appPackage","io.appium.android.apis");
        cap.setCapability("appActivity","io.appium.android.apis.ApiDemos");
        cap.setCapability("autoGrantPermissions", true);   


            URL url = new URL("http://127.0.0.1:4723/");

            AndroidDriver driver = new AndroidDriver(url, cap);

             
          driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+ 
          ".scrollIntoView(new UiSelector().text(\"Views\"))");
          driver.findElement(By.xpath("//android.widget.TextView[@text='Views']")).click();

           driver.findElementByAccessibilityId("Gallery").click();
          driver.findElementByAccessibilityId("1. Photos").click();

           driver.executeScript("mobile: swipeGesture",Map.of( "left", 224,"top", 160,"width", 272,
            "height", 176,"direction", "left", "percent", 0.03));

            
            driver.terminateApp("io.appium.android.apis");


            driver.activateApp("io.appium.android.apis");
            System.out.println("App is launced");


  

}
}
