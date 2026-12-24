package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints2 {
	
	static ResourceBundle getURL() {
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
		
	}
	
	public static Response CreateUser(User Payload) {
		
		String Post_Url = getURL().getString("POST_URL");
		
		Response response = given()
				
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(Payload)
				
				.when()
				.post(Post_Url);
		
		return response;
		
	}
	
public static Response ReadUser(String username) {
	
	String Get_Url = getURL().getString("GET_URL");
		
		Response response = given()
				.pathParam("username", username)
				
				.when()
				.get(Get_Url);
		
		return response;
		
	}

public static Response UpdateUser(String username, User Payload) {
	
	String Update_Url = getURL().getString("PUT_URL");
	
	Response response = given()
			
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", username)
			.body(Payload)
			
			.when()
			.put(Update_Url);
	
	return response;
	
}

public static Response DeteleUser(String username) {
	
	String Delete_Url = getURL().getString("DELETE_URL");
	
	Response response = given()
			.pathParam("username", username)
			
			.when()
			.delete(Delete_Url);
	
	return response;
	
}

}
