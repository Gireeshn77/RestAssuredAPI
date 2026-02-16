package com.tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import static io.restassured.RestAssured.*;


public class FirstTest {


    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }
	
	@Test
	public void TestMethod()
	{
	  Response response =RestAssured.get("https://jsonplaceholder.typicode.com/posts");
	//  System.out.println("Response body  : "+response.getBody().asString());
	  System.out.println(response.getTime());
	  System.out.println(response.getStatusCode());
	  System.out.println(response.getStatusLine());
	  System.out.println(response.getHeaders());
	  System.out.println(response.getContentType());		
	}
 
	  // ---------------- GET ----------------
    @Test
    public void getUser() {
        given()
        .when()
            .get("/users/2")
        .then()
            .statusCode(200)
            .log().all();
    }


	    // ---------------- POST using JSONObject ----------------
	    @Test
	    public void createUser() {

	        JSONObject json = new JSONObject();
	        json.put("name", "Gireesh");
	        json.put("job", "Tester");

	        given()
	            .contentType(ContentType.JSON)
	            .body(json.toString())   // converting JSONObject to String
	        .when()
	            .post("/users")
	        .then()
	            .statusCode(201)
	            .log().all();
	    }

	    // ---------------- PUT using JSONObject ----------------
	    @Test
	    public void updateUserPut() {

	        JSONObject json = new JSONObject();
	        json.put("name", "Gireesh");
	        json.put("job", "Senior Tester");

	        given()
	            .contentType(ContentType.JSON)
	            .body(json.toString())
	        .when()
	            .put("/users/2")
	        .then()
	            .statusCode(200)
	            .log().all();
	    }

	    // ---------------- PATCH using JSONObject ----------------
	    @Test
	    public void updateUserPatch() {

	        JSONObject json = new JSONObject();
	        json.put("job", "Automation Tester");

	        given()
	            .contentType(ContentType.JSON)
	            .body(json.toString())
	        .when()
	            .patch("/users/2")
	        .then()
	            .statusCode(200)
	            .log().all();
	    }
	    
	    // ---------------- DELETE ----------------
	    @Test
	    public void deleteUser() {
	        given()
	        .when()
	            .delete("/users/2")
	        .then()
	            .statusCode(204)
	            .log().all();
	    }
	    
	    
	}

	
