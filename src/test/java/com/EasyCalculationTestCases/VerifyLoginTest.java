package com.EasyCalculationTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculation.page.LoginEasyCalTest;

import library.Reusability;
import utility.Helper;

public class VerifyLoginTest {
	public WebDriver driver;
	@Test
	public void CheckValidUser() {
		WebDriver driver = Helper.startBrowser("chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturesscreenshot(driver,"Step1. Login to Easycalculation Application");
		LoginEasyCalTest loginPageEasyCal = PageFactory.initElements(driver,LoginEasyCalTest.class);
		loginPageEasyCal.login_EasyCal("8076995880", "gautam");
		
		Reusability.capturesscreenshot(driver,"Step2. Logout to Easycalculation Application");
		
	}

}
