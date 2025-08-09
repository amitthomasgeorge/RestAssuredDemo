package BookStore;
import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
public class Test4 {
	@Test
	public void putOptions() {
		JSONObject m=new JSONObject();
		m.put("isbn","9781491950296");
		m.put("userId", "a97a98e1-c511-47f4-953b-14e3bd7baceb");
		given()
		.accept("application/json")
		.auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6ImFtaXQiLCJwYXNzd29yZCI6IkFtaXRAMjAwMyIsImlhdCI6MTc1Mzg0Nzk1N30.WnJadiXgPHDfaCyNmGHKEW08BtPUSbQGmZFjSnEPZu4")
		.contentType("application/json")
		.body(m)
		.when()
		.delete("https://bookstore.toolsqa.com/BookStore/v1/Book")
		.then()
		.log()
		.all();
	}
}
