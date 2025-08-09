import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.testng.annotations.Test;

import generics.Project;


public class JsonFile {

	
	@Test
	public void convertion() throws JsonGenerationException, JsonMappingException, IOException {
		Project p=new Project("Amit","Love you Jesus");
		ObjectMapper objm=new ObjectMapper();
		objm.writeValue(new File("./data.json"), p);
		Project pm=objm.readValue(new FileInputStream("./data.json"), Project.class);
		System.out.println(pm.getName());
		System.out.println(pm.getDesc());
	}
}
