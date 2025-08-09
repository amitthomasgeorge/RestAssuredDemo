import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;


public class Test3 {

	@Test
	public void deleteoper() {
		baseURI="https://api.github.com/repos";
		given()
		.auth().oauth2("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")
		.when()
		.delete("/amitthomasgeorge/amit07")
		.then()
		.log()
		.all();
	}
	
	
}
