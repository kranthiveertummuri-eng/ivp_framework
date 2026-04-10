package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CountryOfIncidence {
    @JsonProperty("DIVPBASE__Country_Name_EN__c")
    @JsonAlias("IVPBASE__Country_Name_EN__c")
    private String country;
}