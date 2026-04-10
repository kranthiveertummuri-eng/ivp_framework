package synapsert.models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RunIdsApiObject {
	private String testerName;
	private String executedBy;
	private String testCaseKey;
	private String executionTimeStamp;
	private String summary;
	private String comment;
	private String status;
	private int id;
	
}
