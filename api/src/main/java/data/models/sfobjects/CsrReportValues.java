package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class CsrReportValues {
    @JsonAlias({"DIVPBASE__Name_EN__c", "IVPBASE__Name_EN__c"})
    private String reportDestinationName;
    @JsonAlias({"DIVPBASE__Form_Name_EN__c", "IVPBASE__Form_Name_EN__c"})
    private String reportFormName;
}