package datadriventesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJsonFile {

	public static void main(String[] args) throws IOException, ParseException {
		JSONParser jsonparser = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\CommonData.json");
		Object javaobj = jsonparser.parse(reader);
		JSONObject obj = (JSONObject) javaobj;
		String value = obj.get("browser").toString();
		String uname = obj.get("username").toString();
		String pwd = obj.get("password").toString();
		System.out.println(value);
		System.out.println(uname);
		System.out.println(pwd);
		

	}

}
