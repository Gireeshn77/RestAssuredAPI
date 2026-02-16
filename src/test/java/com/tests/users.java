package com.tests;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class users {
	
	int id; 
	// >>>>>>>>> The Local dummy json Data has been created and kept in user.json file in future if require you can refer the file availe in project itself <<<<<<<<<<<
	
	@Test(priority = 1)
	void getuser()
	{
		given()

	    .when()
	    .get("http://localhost:3000/users")

	    .then()
	    .statusCode(200)
	    .body("lastName[1]", equalTo("Musk"))
	    .log().all();		
	}
	
	
	@Test(priority = 2)
	void createUser()
	{

		JSONObject data = new JSONObject();
	    data.put("firstName", "Ratan");
		data.put("lastName", "Tata");
		data.put("subjectId", "321");

	    id = given()
	            .contentType("application/json")
	            .body(data.toString())

	        .when()
	            .post("http://localhost:3000/users")
	            .jsonPath().getInt("id");

	    //.then()
	    //    .statusCode(201)
	    //    .log().all();
	}
	
	@Test(priority=3, dependsOnMethods = {"createUser"})
	void updateUser()
	{
		JSONObject data = new JSONObject();
	    data.put("firstName", "Ratan Trust");
		data.put("lastName", "Tata Company");
		data.put("subjectId", "321");
	

	    given()
	        .contentType("application/json")
	        .body(data.toString())

	    .when()
	        .put("http://localhost:3000/users/"+id)

	    .then()
	      //  .statusCode(201)
	        .log().all();

	}

	@Test(priority=4)
	void deleteUser()
	{

	    given()

	    .when()
	        .delete("https://reqres.in/api/users/"+id)

	    .then()
	        .statusCode(204)
	        .log().all();
	}
	
}
