package GenericUtility;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileUtility {

	public String toGetDataFromPropertiesFile(String key) throws IOException 
	{
		
		FileInputStream fis = new FileInputStream("C:\\Users\\51010343\\eclipse-workspace_Advance_Final\\NinzaCRMFinal\\ConfidData\\CommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
		
	}

}
