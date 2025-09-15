package DemoPackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import PayloadFiles.Payloads;
import io.restassured.path.json.JsonPath;

public class TestNGExample {

	@Test
	public void sumOfCourses()
	{
		int sum =0;
		JsonPath CJ = new JsonPath(Payloads.ComplexJson());
		int count=CJ.getInt("courses.size()");
		for(int i=0;i<count;i++)
		{
			int price=CJ.getInt("courses["+i+"].price");
			int copies = CJ.getInt("courses["+i+"].copies");
			int amount= price*copies;
			System.out.println(amount);
			sum= sum+amount;
		}
		System.out.println(sum);
		int purchaseAmount=CJ.getInt("dashboard.purchaseAmount");
		Assert.assertEquals(purchaseAmount, sum);
		
	}
//surwasesumit5106@gmail.com:ATATT3xFfGF0padmdEFHIfA92r5lJWtL7X6GVpP-OjBg7fTF4AIkebO9rg603noJzz-lzgbm2Sf7RyH5LI-KgY7UQaGNqxxLopN1Wdp2ZWoWDPi2wXjhHX7vVfrKy71j-4LHit_QeZ8pjrh9UUsUbVfMON_hIeUvUyCHmAROfsjHFw8JauUNrCA=C7181089
}
