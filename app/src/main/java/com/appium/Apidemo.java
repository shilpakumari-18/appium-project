package com.appium;

import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class Apidemo {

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

        

            driver.findElementByAccessibilityId("Animation").click();
            driver.findElementByAccessibilityId("Hide-Show Animations").click();
            driver.findElementByAndroidUIAutomator("new UiSelector().text(\"0\")").click();
            driver.findElementByAndroidUIAutomator("new UiSelector().text(\"1\")").click();
            driver.findElementByAndroidUIAutomator("new UiSelector().text(\"2\")").click();
            driver.findElementByAndroidUIAutomator("new UiSelector().text(\"3\")").click();

            driver.findElementByAccessibilityId("Show Buttons").click();

         

    }
    
}
