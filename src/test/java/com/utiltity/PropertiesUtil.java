package com.utiltity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import com.constant.Environment;

public class PropertiesUtil {
// read properties util
	
	public static String readProperty(Environment env, String propertyName) {

		File propfile = new File(System.getProperty("user.dir") + "//config//" + env + ".properties");
		FileReader filereader=null ;
		Properties properties = new Properties();
		try {
			filereader = new FileReader(propfile);
			properties.load(filereader);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		String value = properties.getProperty(propertyName);
		return value;

	}

}
