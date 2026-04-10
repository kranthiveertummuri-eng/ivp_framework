package component;

import data.constans.Constants;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;


public class JsonParse {

	//private ExtentTest testSteps;

	/*//public JsonParse(ExtentTest testSteps) {
		this.testSteps = testSteps;
	}*/

	public int jsonRecordsCount(Response jsonResponse, String jsonPath) {
		int jsonSize = 0;
try{
	jsonSize = jsonResponse.jsonPath().getList(jsonPath).size();
}
catch(IllegalArgumentException e) {
	//testSteps.log(Status.FAIL, "Please verify the JSON path given in column 'Expected_JsonPath' in 'APIData' sheet");
}
		

		return jsonSize;
	}

	public ArrayList<String> jsonArrayExtraction(Response jsonResponse, String jsonPath) {
		ArrayList<String> afterFormatJsonElementsList = new ArrayList<>();
		try {
			//testSteps.log(Status.INFO, "Formatting JSON Array ");

			int jsonSize = jsonRecordsCount(jsonResponse, jsonPath);

			List<Object> beforeFormatJsonList = jsonResponse.jsonPath().getList(jsonPath);

			for (int i = 0; i < jsonSize; i++) {
				String jsonElement = beforeFormatJsonList.get(i).toString();
				if(jsonElement.contains("[")) {
				jsonElement = jsonElement.substring(1, jsonElement.length() - 1);
				}
				afterFormatJsonElementsList.add(jsonElement);

			}
			//.log(Status.INFO, "Formated JSON Array list:  " + afterFormatJsonElementsList);
		} catch (Exception ex) {
			
			return null;

		}
		return afterFormatJsonElementsList;

	}

	public String jsonArrayListElementComparision(ArrayList<String> jsonArrayList, String expectedElementString) {

		String[] expectedElementArray = expectedElementString.split("\\,");
		List<String> logList = new LinkedList<String>(Arrays.asList(expectedElementArray));
		List<String> expectedElementList = new LinkedList<String>(Arrays.asList(expectedElementArray));
		//List<String> listforFiltringtheElements=expectedElementList;
		//testSteps.log(Status.INFO, "Expected Elements are : " + expectedElementList);
		List<String> matchingElementList = null;

		// testSteps.log(Status.INFO, "Actual JSON Elements are : " + jsonArrayList);
		matchingElementList = jsonArrayList.stream().filter(expectedElementList::contains).collect(Collectors.toList());
		//testSteps.log(Status.INFO, "Matching Elements found in JSON are : " + matchingElementList);

		if (matchingElementList.size() == 0) {
			// testSteps.log(Status.INFO, "No element found in JSON Body");
			return "No matching element found in JSON Body";
		}

		if (matchingElementList.containsAll(expectedElementList)) {
			//testSteps.log(Status.INFO, "Elements " + matchingElementList + " present in JSON ");
			return Constants.PASS;
		}

		else {
			//System.out.println(expectedElementList);
			expectedElementList.removeAll(matchingElementList);
			/*testSteps.log(Status.INFO, "Elements not found in JSON is/are : " + expectedElementList
					+ " against expected list of elements: " + logList);*/
			return Constants.FAIL;

		}
	}
}
