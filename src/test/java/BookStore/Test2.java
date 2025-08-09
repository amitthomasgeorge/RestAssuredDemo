package BookStore;
import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class Test2 {
	@Test
	public void deleteOption() {
		given()
		.auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6ImFtaXQiLCJwYXNzd29yZCI6IkFtaXRAMjAwMyIsImlhdCI6MTc1Mzg0Nzk1N30.WnJadiXgPHDfaCyNmGHKEW08BtPUSbQGmZFjSnEPZu4")
		.pathParam("userId", "a97a98e1-c511-47f4-953b-14e3bd7baceb")
		.accept("application/json")
		.when()
		.delete("https://bookstore.toolsqa.com/BookStore/v1/Books/{userId}")
		.then()
		.log()
		.all();
	}
}
