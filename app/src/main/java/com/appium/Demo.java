package com.appium;

import java.net.URL;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.MobileElement;

import io.appium.java_client.android.AndroidDriver;


public class Demo {

        public static void main(String[] args) throws Exception {
        
            DesiredCapabilities cap = new DesiredCapabilities();
            cap.setCapability("platformName", "Android");
            cap.setCapability("deviceName","emulator-5554");
            cap.setCapability("automationName","UiAutomator2");
           cap.setCapability("app","/Users/shilpakumari/Downloads/universal.apk");

            cap.setCapability("appPackage","com.blobit.app");
            cap.setCapability("appActivity","com.blobit.app.MainActivity");
            cap.setCapability("autoGrantPermissions", true);   


            URL url = new URL("http://127.0.0.1:4723/");

            AndroidDriver driver = new AndroidDriver(url, cap);
            
            

            MobileElement ele = (MobileElement) driver.findElementById("android:id/button2");
            ele.click();

                //manually handled notifications
            //driver.findElementById("com.android.permissioncontroller:id/permission_deny_button").click();
            driver.findElementByAndroidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)").click();
           
            MobileElement email = (MobileElement) driver.findElementByXPath("//android.widget.EditText[@text=\"abc@xyz.com\"]");
            email.sendKeys("shilpa.kumari@geekyants.com");

            MobileElement password = (MobileElement) driver.findElementByXPath("//android.widget.EditText[@text=\"●●●●●●●●\"]");
            password.sendKeys("Shilpa@123");

            MobileElement loginButton = (MobileElement) driver.findElementByXPath("//android.widget.TextView[@text=\"Sign In\"]");
            loginButton.click();

             driver.terminateApp("com.blobit.app");


        }
}