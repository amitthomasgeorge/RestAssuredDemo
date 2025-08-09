package BookStore;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;
public class Test3 {
	@Test
	public void getOptions() {
		given()
		.queryParam("ISBN","9781449331818")
		.accept("application/json")
		.auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6ImFtaXQiLCJwYXNzd29yZCI6IkFtaXRAMjAwMyIsImlhdCI6MTc1Mzg0Nzk1N30.WnJadiXgPHDfaCyNmGHKEW08BtPUSbQGmZFjSnEPZu4")
		.when()
		.get("https://bookstore.toolsqa.com/BookStore/v1/Books")
		.then()
		.log()
		.all();
	}
}
