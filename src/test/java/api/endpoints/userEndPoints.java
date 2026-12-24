package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints {
	
	public static Response CreateUser(User Payload) {
		
		Response response = given()
				
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(Payload)
				
				.when()
				.post(Routes.Post_URL);
		
		return response;
		
	}
	
public static Response ReadUser(String username) {
		
		Response response = given()
				.pathParam("username", username)
				
				.when()
				.get(Routes.Get_URL);
		
		return response;
		
	}

public static Response UpdateUser(String username, User Payload) {
	
	Response response = given()
			
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", username)
			.body(Payload)
			
			.when()
			.put(Routes.Update_URL);
	
	return response;
	
}

public static Response DeteleUser(String username) {
	
	Response response = given()
			.pathParam("username", username)
			
			.when()
			.delete(Routes.Delete_URL);
	
	return response;
	
}

}
