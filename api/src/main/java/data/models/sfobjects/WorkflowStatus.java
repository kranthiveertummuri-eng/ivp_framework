package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class WorkflowStatus {
    @JsonProperty("DIVPBASE__State_EN__c")
    @JsonAlias("IVPBASE__State_EN__c")
    private String workflowStatus;
}