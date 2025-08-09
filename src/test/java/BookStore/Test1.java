package BookStore;
import static io.restassured.RestAssured.*;

import java.util.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class Test1 {
	@Test
	public void postOption() {
		JSONObject m=new JSONObject();
		m.put("userId","a97a98e1-c511-47f4-953b-14e3bd7baceb");
		List<Object> ls=new ArrayList<>();
		JSONObject m1 =new JSONObject(); 
		m1.put("isbn","9781491950296");
		ls.add(m1);
		m.put("collectionOfIsbns",ls);
		System.out.println(m);
		given()
		.accept("application/json")
		.contentType("application/json")
		.auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6ImFtaXQiLCJwYXNzd29yZCI6IkFtaXRAMjAwMyIsImlhdCI6MTc1Mzg0Nzk1N30.WnJadiXgPHDfaCyNmGHKEW08BtPUSbQGmZFjSnEPZu4")
		.body(m)
		.when()
		.post("https://bookstore.toolsqa.com/BookStore/v1/Books")
		.then()
		.log().all();
	}
}
