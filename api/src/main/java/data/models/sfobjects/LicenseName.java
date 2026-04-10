package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LicenseName {
    @JsonProperty("DIVPBASE__License_Name_v1__c")
    @JsonAlias("IVPBASE__License_Name_v1__c")
    private String licenseName;
    @JsonProperty("IVPBASE__License_Number__c")
    @JsonAlias("DIVPBASE__License_Number__c")
    private String licenseNumber;

}