import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Test0 {

	@Test
	public void getOperation() {
		given().
		get("https://github.com/amitthomasgeorge/amitthomasgeorge")
		.then()
		.statusCode(200);
	}
	
}
