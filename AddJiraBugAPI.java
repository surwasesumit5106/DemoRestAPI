package DemoPackage;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;


public class AddJiraBugAPI {

	@Test
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI="https://surwasesumit5106.atlassian.net/";
		String Response =given().header("Content-Type","application/json").header("Authorization","Basic c3Vyd2FzZXN1bWl0NTEwNkBnbWFpbC5jb206QVRBVFQzeEZmR0YwcGFkbWRFRkhJZkE5MnI1bEpXdEw3WDZHVnBQLU9qQmc3ZlRGNEFJa2ViTzlyZzYwM25vSnp6LWx6Z2JtMlNmN1J5SDVMSS1LZ1k3VVFhR05xeHhMb3BOMVdkcDJaV29XRFBpMndYamhIWDd2VmZyS3k3MWotNExIaXRfUWVaOHBqcmg5VVVzVWJWZk1PTl9oSWVVdlV5Q0htQVJPZnNqSEZ3OEphdVVOckNBPUM3MTgxMDg5")
		.log().all().body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"BUG CREATED THROUGH RESTAPI\",\r\n"
				//+ "       //\"description\": \"Creating of an issue using project keys and issue type names using the REST API\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}\r\n"
				+ "").when().post("rest/api/3/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
		JsonPath jiraResponse= new JsonPath(Response);
		jiraResponse.getString("id");
		System.out.println(jiraResponse.getString("id"));
		String bugId=jiraResponse.getString("id");
		//add attachment to bug
		String verify=given()
		.header("X-Atlassian-Token","no-check")
		.header("Authorization","Basic c3Vyd2FzZXN1bWl0NTEwNkBnbWFpbC5jb206QVRBVFQzeEZmR0YwcGFkbWRFRkhJZkE5MnI1bEpXdEw3WDZHVnBQLU9qQmc3ZlRGNEFJa2ViTzlyZzYwM25vSnp6LWx6Z2JtMlNmN1J5SDVMSS1LZ1k3VVFhR05xeHhMb3BOMVdkcDJaV29XRFBpMndYamhIWDd2VmZyS3k3MWotNExIaXRfUWVaOHBqcmg5VVVzVWJWZk1PTl9oSWVVdlV5Q0htQVJPZnNqSEZ3OEphdVVOckNBPUM3MTgxMDg5")
		.pathParam("key",bugId).multiPart("file",new File("C:/Users/91976/Downloads/1753613672594SDnaSp7KqvWMv0nH.pdf"))
		.when().post("rest/api/3/issue/{key}/attachments")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		JsonPath verifyAttachment = new JsonPath(verify);
		verifyAttachment.getString("id");
		Assert.assertEquals(verifyAttachment,bugId );
		
		
	}

}
