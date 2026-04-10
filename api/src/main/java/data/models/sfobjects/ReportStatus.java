package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class ReportStatus {
    @JsonProperty("DIVPBASE__Report_Status_EN__c")
    @JsonAlias("IVPBASE__Report_Status_EN__c")
    private String status;
}