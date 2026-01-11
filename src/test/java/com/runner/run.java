package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class run {
public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		
		String search = ReadExcelData.getParticularCellData();
		
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(search);
		
		String password = ReadExcelData.getParticularCellData();
		
		driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
		
		
	}

}
