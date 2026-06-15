package com.utiltity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.ui.pojo.User;

public class ExcelReaderUtility {

	public static Iterator<User> readExcelFile(String filename) {

		// xlsx file

		File xlsxfile = new File(System.getProperty("user.dir") + "\\testData\\"+filename);

		XSSFWorkbook xssfworkbook = null;
		XSSFSheet xssfsheet;
		Iterator<Row> rowIterator;
		Row row;
		Cell emailAddress;
		Cell password;
		List<User> userList=null;
		User user;
		try {
			xssfworkbook = new XSSFWorkbook(xlsxfile);

			userList = new ArrayList<>();
			xssfsheet = xssfworkbook.getSheet("LoginTestData");

			rowIterator = xssfsheet.iterator();
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				emailAddress = row.getCell(0);
				password = row.getCell(1);
				user = new User(emailAddress.toString(), password.toString());

				userList.add(user);
				xssfworkbook.close();
			}
		} catch (InvalidFormatException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
return userList.iterator();
	}
}
