package com.ui.dataProviders;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.ui.pojo.TestData;
import com.ui.pojo.User;
import com.utiltity.CSVReaderUtility;
import com.utiltity.ExcelReaderUtility;

public class LoginDataProvider {

	@DataProvider(name = "LoginDataProvider")

	public Iterator<Object[]> loginDataProvider() throws FileNotFoundException {

		Gson gson = new Gson();
		File testDataFile = new File(System.getProperty("user.dir") + "\\testData\\loginData.json");
		FileReader filereader = new FileReader(testDataFile);

		TestData data = gson.fromJson(filereader, TestData.class);

		List<Object[]> dataToReturn = new ArrayList<>();

		for (User user : data.getData()) {
			dataToReturn.add(new Object[] { user });
		}
		return dataToReturn.iterator();
	}

	@DataProvider(name= "LoginTestCSVDataProvider")
	public Iterator<User> LoginTestCSVDataProvider(){
	return  CSVReaderUtility.readCSVFile("loginData.csv");
	
	}
	
	@DataProvider(name= "LoginTestExcelDataProvider")
	public Iterator<User> LoginTestExcelDataProvider(){
	return  ExcelReaderUtility.readExcelFile("LoginDataExcel.xlsx");
	
	}

	
}
