package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Unit {
    @JsonProperty("IVPBASE__Unit_EN__c")
    @JsonAlias({"DIVPBASE__Unit_EN__c"})
    private String unit;
}