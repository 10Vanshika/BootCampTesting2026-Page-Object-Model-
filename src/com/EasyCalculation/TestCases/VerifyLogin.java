package com.EasyCalculation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculation.Pages.LoginEasyCal;

import library.Reusability;
import utility.HelperClass;

public class VerifyLogin {
public WebDriver driver;

@Test
public void ChechValidUser() {
	WebDriver driver = HelperClass.startBrowser("chrome","https://www.login.hiox.com/login?referrer=easycalculation.com");
	Reusability.capturedScreenShot(driver, "Step1. Login to EasyCalculation Application");
	
	LoginEasyCal loginPageEasyCal = PageFactory.initElements(driver ,LoginEasyCal.class);
		loginPageEasyCal.login_EasyCal("8307974783", "vanshika@12");
		Reusability.capturedScreenShot(driver, "Step2. Logout Application");

	

}
}
