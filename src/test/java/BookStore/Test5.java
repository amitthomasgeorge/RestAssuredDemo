package BookStore;
import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
public class Test5 {

	@Test
	public void putOption(){
		JSONObject obj=new JSONObject();
		obj.put("userId","a97a98e1-c511-47f4-953b-14e3bd7baceb");
		obj.put("isbn","9781449331818");
		given()
		.pathParam("isbn", "9781491950296")
		.accept("application/json")
		.auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6ImFtaXQiLCJwYXNzd29yZCI6IkFtaXRAMjAwMyIsImlhdCI6MTc1Mzg0Nzk1N30.WnJadiXgPHDfaCyNmGHKEW08BtPUSbQGmZFjSnEPZu4")
		.contentType("application/json")
		.body(obj)
		.when()
		.put("https://bookstore.toolsqa.com/BookStore/v1/Books/{isbn}")
		.then()
		.log()
		.all();
		
	}
}
