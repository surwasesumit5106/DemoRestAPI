package DemoPackage;

import PayloadFiles.Payloads;
import io.restassured.path.json.JsonPath;

public class EvaluateComplexJson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JsonPath CJ = new JsonPath(Payloads.ComplexJson());
		
		/*1. Print No of courses returned by API

		2.Print Purchase Amount

		3. Print Title of the first course

		4. Print All course titles and their respective Prices

		5. Print no of copies sold by RPA Course

		6. Verify if Sum of all Course prices matches with Purchase Amount*/
		
		//Print the number of courses in output response
		
		System.out.println("Print the number of courses in output response");
		int CourseSize=CJ.getInt("courses.size()");
		System.out.println(CourseSize);
		
		//Print Purchase Amount
		System.out.println("Print Purchase Amount");
		int PurchaseAmount=CJ.getInt("dashboard.purchaseAmount");
		System.out.println(PurchaseAmount);
		
		//Print Title of the first course
		System.out.println("Print Title of the first course");
		String CouseTitle =CJ.getString("courses[0].title");
		System.out.println(CouseTitle);
		
		//Print All course titles and their respective Prices
		System.out.println("Print All course titles and their respective Prices");
		for(int i=0;i<CourseSize;i++)
		{
			//CJ.get("courses["+i+"].title");
			System.out.println(CJ.get("courses["+i+"].title").toString());
			//CJ.getInt("courses["+i+"].price");
			System.out.println(CJ.getInt("courses["+i+"].price"));
		}
		
		//Print no of copies sold by RPA Course
		System.out.println("Print no of copies sold by RPA Course");
		for(int i=0;i<CourseSize;i++)
		{
			String Copies =CJ.getString("courses["+i+"].title");
			if(Copies.equalsIgnoreCase("RPA"))
			{
				
				System.out.println(CJ.getInt("courses["+i+"].price"));
				break;
				
			}
		}

	}

}
