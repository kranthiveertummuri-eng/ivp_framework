package component;


import lombok.Getter;
import lombok.Setter;


public class ApiResponseHandler {

	// private ReadExcelSheet readExcel;
	public @Getter @Setter String testCaseName;
	//private  @Getter @Setter Xls_Reader xlsReader;

/*	public ApiResponseHandler(Xls_Reader xls) {
		this.xlsReader=xls;

	}

	//
	// Methods for setting the response entities to the excel file
	//
	public void setResponseCodeInSheet(String responseCode) {
		xlsReader.setCellDataApi(API_DATASHEET_NAME, API_ACTUAL_RESPONSE_CODE_COLUMN, getCellRowNumber(), responseCode);
	}

	public void setResponseBodyInSheet(String responseBody) {
		xlsReader.setCellDataApi(API_DATASHEET_NAME, API_ACTUAL_RESPONSE_BODY_COLUMN, getCellRowNumber(), responseBody);
	}

	public void setFinalExecutionResult(String result) {
		xlsReader.setCellDataApi(API_DATASHEET_NAME, API_FINAL_OUTPUT_COLUMN, getCellRowNumber(), result);
	}

	public void setRequestBodyInSheet(String requestBody) {
		xlsReader.setCellDataApi(API_DATASHEET_NAME, API_EXECUTION_REQUEST_BODY_COLUMN, getCellRowNumber(),
				requestBody);
	}

	public void setRequestHeadersInSheet(String requestHeaders) {
		xlsReader.setCellDataApi(API_DATASHEET_NAME, API_EXECUTION_REQUEST_HEADERS_COLUMN, getCellRowNumber(),
				requestHeaders);
	}

	// Get the cell row number to get the header data for a specific cell
	private int getCellRowNumber() {
		return xlsReader.getCellRowNum(API_DATASHEET_NAME, API_NAME_COLUMN, testCaseName);
	}*/

}