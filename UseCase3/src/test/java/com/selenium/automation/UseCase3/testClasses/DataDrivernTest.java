package com.selenium.automation.UseCase3.testClasses;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.selenium.automation.UseCase3.utilities.ExcelDataReader;

public class DataDrivernTest {

	@Test(dataProvider = "Product_Data_asObject")
	public void productDataTest(String name, String type, int quantity ) {
		
		System.out.println("Product Name : " + name);
		System.out.println("Product type : " + type);
		System.out.println("Product quantity : " + quantity);
		System.out.println();

	}

	@Test(dataProvider = "Product_Data_asHashMap")
	public void productTestDataAsHashMap(HashMap<String,Object> map)
	{
		
	}
	@DataProvider(name = "Product_Data_asObject")
	public Object[][] getDataAsObject() throws Exception {

		String filePath = System.getProperty("user.dir")
				+ "/src/test/resources/excel/TestData.xlsx";
		
		String sheetName = "Product_Details";
		
		return ExcelDataReader.getExcelData(filePath, sheetName);
	}
	
	@DataProvider(name = "Product_Data_asHashMap")
	public void getDataAsHashMap(){
		
	}
}
