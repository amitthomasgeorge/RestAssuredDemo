import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import org.json.simple.JSONObject;



public  class Test1 {
	@Test
	public void putexample() {
		JSONObject m=new JSONObject();
		m.put("name","BMW");
		m.put("description","god will save you");
		System.out.println(m);
		given()
		.contentType(ContentType.JSON)
		.body(m)
		.auth().oauth2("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")
		.when()
		.post("https://api.github.com/user/repos")
		.then()
		.log()
		.all();
	}
}
