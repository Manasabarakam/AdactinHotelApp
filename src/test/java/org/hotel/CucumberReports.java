package org.hotel;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class CucumberReports {

	public static void generateReport(String manasa) {
	
		File f = new File("target/");
		
		Configuration c = new Configuration(f,"Adactin Hotel App");
		
		c.addClassifications("os", "windows");
		c.addClassifications("browser", "chrome");
		c.addClassifications("version","149.0.7827.103");
		c.addClassifications("sprint", "3");
		c.addClassifications("test number", "10");
		
		
		List<String> li = new ArrayList<>();
		li.add(manasa);
		
		ReportBuilder r = new ReportBuilder(li, c);
		r.generateReports();
	}
}
