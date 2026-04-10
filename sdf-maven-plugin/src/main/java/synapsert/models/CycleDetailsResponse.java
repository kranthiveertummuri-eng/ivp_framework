package synapsert.models;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CycleDetailsResponse {
	private String active;
	private String draft;
	private String deleteable;
	private String aborted;
	private String completed;
	private String nameHtml;
	private String adhocTestCycle;
	private String cycleName;
	private String cycleStartedDate;
	private String cycleCompletedDate;
	private String plannedStartDate;
	private String plannedEndDate;
	private String status;
	private String name;
	private int id;
}
