package com.utiltity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import com.constant.Environment;
import com.google.gson.Gson;
import com.ui.pojo.Config;
import com.ui.pojo.Environ;

public class JSONUtility {

	public static Environ readJson(Environment env) {
		Gson gson = new Gson();

		File jsonFile = new File(System.getProperty("user.dir") + "//config//config.json");

		FileReader filereader = null;

		try {
			filereader = new FileReader(jsonFile);
		} catch (FileNotFoundException e) {

			e.printStackTrace();
		}
		Config config = gson.fromJson(filereader, Config.class);

		Environ environ = config.getEnvironments().get("QA");
		return environ;

	}
}