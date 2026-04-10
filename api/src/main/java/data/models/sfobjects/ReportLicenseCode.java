package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class ReportLicenseCode {
    @JsonProperty("DIVPBASE__License_Code_Type_EN__c")
    @JsonAlias({"IVPBASE__License_Code_Type_EN__c"})
    private String licenseCodeType;
}