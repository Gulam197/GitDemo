package WebFramework.data;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.json.JsonMapper;

public class DataReader {
	
	public List<HashMap<String, String>> GetJsonDataToMap(String FilePath) throws IOException
	{
		// read json to String
		String jsonContent = FileUtils.readFileToString(new File(FilePath),"UTF-8");
		
		// String to HashMap
		JsonMapper mapper = new JsonMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent,
        		new TypeReference<List<HashMap<String, String>>>() {});

		return data;
		
		
	}

}
