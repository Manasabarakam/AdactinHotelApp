package org.run;

import org.hotel.CucumberReports;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = //"src\\test\\resources\\Folder\\Tc_registration.feature",// 
//"src\\test\\resources\\Folder\\Tc_ForgotPassword.feature",//
//"src\\test\\resources\\Folder\\Tc_LoginPage.feature",// 
//"src\\test\\resources\\Folder\\Tc_SearchHotel.feature",//
//"src\\test\\resources\\Folder\\Tc_BookHotel.feature",//
"src\\test\\resources\\Folder\\Tc_HotelApp.feature",
glue = "org.hotel",

plugin = {"pretty",

"junit:target\\MavenReport\\sample4.xml",
"html:target\\MavenReport\\index4.html",
"json:target\\MavenReport\\sample4.json"
		
})


public class RunnerClass {

	@AfterClass
	public static void viewReport() {
		
CucumberReports.generateReport("target/MavenReport/sample.json");		
	}
}
