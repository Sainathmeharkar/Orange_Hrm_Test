package FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperty {
	public static String readProperty(String s) throws IOException {
		Properties p = new Properties();
		FileInputStream f1 = new FileInputStream("C:\\Users\\saina\\OneDrive\\Desktop\\java\\Oops\\com.crm.OrangeHrm\\src\\main\\resources\\Configuration.properties");
		p.load(f1);
		p.containsKey(s);
		return p.getProperty(s);
	}
	
}

