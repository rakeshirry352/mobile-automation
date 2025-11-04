package org.practice.appium;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import static utilities.MobileTestUtility.*;

public class MobileTestfindelemt2 
{
	@Test	
	public void appiumtest() throws Exception, URISyntaxException 
	{
		//to start appium server by using code without manual
		AppiumDriverLocalService service=new AppiumServiceBuilder().withAppiumJS(new File("C://Users//pc//AppData//Roaming//npm//node_modules//appium//build//lib//main.js"))
				.withIPAddress("127.0.0.1")
				.usingPort(4723)
				.withTimeout(Duration.ofSeconds(60))
				.build(); // Adjust timeout.build();	
		// Set options for UiAutomator2
		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("realme RMX3360");//device name which is used in android studio
		options.setApp("F://learningit//learningit workspace appium//appium//src//test//resources//resources//app-release.apk");//path of the apk file
		// Initialize the AndroidDriver
		service.start();//server starts
		System.out.println("server started"+service.getUrl());
		AndroidDriver driver= new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);//arguements are localhost server,device related options
		//appium automation code
		
		driver.close();
		service.stop();//server stops
	}

}
