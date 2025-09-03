package DDT;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ToReadDataFromJSON {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		
		FileReader fir = new FileReader("C:\\Users\\51010343\\eclipse-workspace_Advance_Final\\NinzaCRMFinal\\ConfidData\\CommonData.properties");
		JSONParser parser = new JSONParser();
		
		//Convert Physical File to Java Object
		Object javaobj = parser.parse(fir);
		
		//Type casting
		JSONObject obj = (JSONObject) javaobj;
		
		//Reading Data
		String BROWSER = obj.get("Browser").toString();
		String USERNAME = obj.get("Username").toString();
		String PASSWORD = obj.get("Password").toString();
		System.out.println(BROWSER + USERNAME + PASSWORD);
		
		
		

	}

}
