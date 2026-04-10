package synapsert.models;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@JsonSerialize
@Getter @Setter
public class FilteringTestCases {
	

	    int testCycleId;
	    String testCycleName;
	    List<String> addTestCaseKeys;
	    List<String> removeTestCaseKeys;

	    
	}

