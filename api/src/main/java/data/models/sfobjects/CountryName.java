package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class CountryName {
    @JsonProperty("DIVPBASE__Country_Name_EN__c")
    private String countryName;
    @JsonProperty("DIVPBASE__Region_Name_EN__c")
    private String regionName;
    @JsonProperty("DIVPBASE__Code__c")
    private String countryCode;
    @JsonProperty("DIVPBASE__License_Category_v1__c")
    private String licenseCategory;
}
