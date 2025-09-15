package DemoPackage;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import PayloadFiles.Payloads;

public class BasicRestEndpoint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//given - all input details
		//,when - submit the api
		//,then -validate the response'
		// https://rahulshettyacademy.com
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String responceBody= given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(Payloads.AddPayload())
		.when().post("/maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope",equalTo( "APP"))
		 .header("server","Apache/2.4.52 (Ubuntu)").extract().response().asString();
		//we take the output response in a string to create the reusable bvariable which we can use it anywhere for that we create the object of the jsonpath
		JsonPath js = new JsonPath(responceBody);
		String PlaceId= js.getString("place_id");
		
		//Update API
		String ActualAddress="NB SQUARE AMBEGOAN PUNE";
		given().log().all().queryParam("key", "qaclick123").contentType(ContentType.JSON).body("{\r\n"
				+ "\"place_id\":\""+PlaceId+"\",\r\n"
				+ "\"address\":\""+ActualAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}\r\n"
				+ "")
		.when().put("/maps/api/place/update/json").then().log().all().assertThat().body("msg",equalTo("Address successfully updated"));
		
		//Get API
	String NewAddress=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", PlaceId).contentType(ContentType.JSON)
		.when().get("/maps/api/place/get/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
	JsonPath js1 = new JsonPath(NewAddress);
	String VerifyAddress = js1.getString("address");
	System.out.println(VerifyAddress);
	Assert.assertEquals(ActualAddress, VerifyAddress);
	}

}
