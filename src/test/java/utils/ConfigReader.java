package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	static Properties prop;
	
	public static String get(String key) {
		try {
			String env = System.getProperty("env","qa");
			InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream("configs\\"+env+".properties");
			prop = new Properties();
			prop.load(stream);
			
			return prop.getProperty(key);
		}catch(Exception e) {
			throw new RuntimeException("Config file not found", e);
		}
	}
}
