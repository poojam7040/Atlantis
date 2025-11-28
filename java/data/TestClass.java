package data;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.isA;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.io.File;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;



public class TestClass {

	  public static void sample() throws InterruptedException {

		  String jsonBody = "{\n" +
				    "  \"id\": null,\n" +
				    "  \"category\": {\n" +
				    "    \"id\": 222,\n" +
				    "    \"name\": null\n" +
				    "  },\n" +
				    "  \"name\": null,\n" +
				    "  \"photoUrls\": [\n" +
				    "    \"string\"\n" +
				    "  ],\n" +
				    "  \"tags\": [\n" +
				    "    {\n" +
				    "      \"id\": 222,\n" +
				    "      \"name\": \"Manu\"\n" +
				    "    }\n" +
				    "  ],\n" +
				    "  \"status\": \"available\"\n" +
				    "}";

	        // Optional: Set base URI
	        RestAssured.baseURI = "https://petstore.swagger.io/v2";

	        // Get the response
//	        Response response = given()
//	        		 .contentType(ContentType.JSON)
//	                    .body(jsonBody)
//	                .when()
//	                    .post("/pet");
	        Response response = null;
	        for (int i = 0; i < 400; i++) {
	        	  response = given()
       		 .contentType(ContentType.JSON)
                   .body(jsonBody)
               .when()
                   .post("/pet");
	           // Thread.sleep(1000); // 1 second wait
	            System.out.println(i);
	        }
	        // Validate status code
//	       response.then().statusCode(200).body("id", isA(Long.class));
//	       response.then().body("category.id", equalTo(222));
//	      ValidatableResponse hh = response.then();
//	     
//	       System.out.println(response.then().body("category.id", equalTo(222)));;
//
//	       System.out.println("Assertion"); 
//	       int actualId = response.jsonPath().getInt("category.id");
//	       assertEquals(actualId, 222, "Expected category.id to be 222");
//
//	  //     assertEquals(22, actualId, "Expected category.id to be 222");
//            System.out.println();
//	        // Print the response body nicely
//            
//	        String s=response.prettyPrint();
//	      //  System.out.println(s);
	        System.out.println(response.statusCode());
//	        assertEquals(response.jsonPath().getString("tags[0].name"), "Manu");
//
//	       long id =response.jsonPath().get("id");
//	       System.out.println("Id:::"+id);
//	       
//	       String hi = response.jsonPath().getString("category.id");
//	       System.out.println("hi:::::"+hi);
//	     
//	       String hii = response.jsonPath().getString("tags[1].id");
//	       System.out.println("hiiiiiii::::::::"+hii);
//	       
//	       assertNotNull(response.jsonPath().get("id"));
//      
//	       assertTrue(response.jsonPath().get("id") instanceof Integer
//	               || response.jsonPath().get("id") instanceof Long);
//	       
//	       File schemaFile = new File("C:\\Users\\POOJA\\Desktop\\petschema.json");
//	       response.then().body(matchesJsonSchema(schemaFile));

	//       response.then().body(matchesJsonSchemaInClasspath("petschema.json"));

         
          

	    }

	    public static void main(String[] args) throws InterruptedException {
	        sample();
	    }
	}


