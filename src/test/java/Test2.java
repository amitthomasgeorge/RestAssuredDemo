
import static io.restassured.RestAssured.*;

import java.util.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Test2 {

	@Test
	public void patchoperation() {
		Map<Object,Object> m=new HashMap<Object,Object>();
		m.put("name", "amit07");
		given()
		.contentType(ContentType.JSON)
		.body(m)
		.auth().oauth2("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")
		.when()
		.patch("https://api.github.com/repos/amitthomasgeorge/amitthomasgeorge")
		.then()
		.log()
		.all();
	}
}
