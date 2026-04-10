package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CsrCase {
    @JsonProperty("Id")
    private String caseId;
    @JsonProperty("DIVPBASE__CSR_Number__c")
    @JsonAlias("IVPBASE__CSR_Number__c")
    private String caseNumber;
    @JsonProperty("DIVPBASE__Country_Of_Incidence__c")
    @JsonAlias("IVPBASE__Country_Of_Incidence__c")
    private String countryOfIncidenceId;
    @JsonProperty("DIVPBASE__Country_Of_Incidence__r")
    @JsonAlias("IVPBASE__Country_Of_Incidence__r")
    private CountryOfIncidence countryOfIncidence;
    @JsonProperty("DIVPBASE__Manufacturer_Receipt_Date_v1__c")
    @JsonAlias("IVPBASE__Manufacturer_Receipt_Date_v1__c")
    private String manufacturerDate;
    @JsonProperty("DIVPBASE__Seriousness_Text__c")
    @JsonAlias("IVPBASE__Seriousness_Text__c")
    private String caseSeriousness;
}