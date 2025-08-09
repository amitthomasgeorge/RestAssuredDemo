package BookStore;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Test0 {

	@Test
	public void getOption() {
		given()
		.accept("application/json")
		.when()
		.get("https://bookstore.toolsqa.com/BookStore/v1/Books")
		.then()
		.log()
		.all();
	}
}
