package DemoPackage;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.path.json.JsonPath;
import ppoJoClass.Api;
import ppoJoClass.GetterClass;
import ppoJoClass.getCourses;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

public class oauthExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//RestAssured.baseURI="https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";
		String Outh=given().formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type","client_credentials")
		.formParam("scope" ,"trust")
		.log().all()
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath OauthToken= new JsonPath(Outh);
		OauthToken.getString("access_token");
		System.out.println(OauthToken.getString("access_token"));
		
		
		GetterClass BookDetails= given().queryParam("access_token",OauthToken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
		.then().log().all().assertThat().statusCode(401).extract().response().as(GetterClass.class);
		
		/*"instructor": "RahulShetty",
    "url": "rahulshettycademy.com",
    "services": "projectSupport",
    "expertise": "Automation",*/
		
		GetterClass obj = new GetterClass ();
		obj.setInstructor("RahulShetty");
		obj.setUrl("rahulshettycademy.com");
		obj.setServices("projectSupport");
		obj.setExperties("Automation");
		
		getCourses obj2 = new getCourses();
		List<String> apilist1 = new ArrayList<String>();
		apilist1.add("Rest Assured Automation using Java");
		apilist1.add("50");
		obj2.setApi(null);
		 
				
		System.out.println(BookDetails.getLinkedIn());
		BookDetails.getCourses().getApi().get(1).getCourseTitle();
		
		List<Api> apiCoursesList=BookDetails.getCourses().getApi();
		
		for(int i=0;i<apiCoursesList.size();i++)
			
			if(apiCoursesList.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
				apiCoursesList.get(i).getPrice();
			}
		{
			
		}
		
		
		 	
		
		
	}

}
