package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CommonUtils {

	static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
	
	public static String reportName = "AutomationTestReport"+ LocalDateTime.now().format(dtf);
}
