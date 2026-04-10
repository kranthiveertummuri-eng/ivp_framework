package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class AcnowledmentStatusRefModel {
    @JsonProperty("DIVPBASE__Code__c")
    @JsonAlias("IVPBASE__Code__c")
    private String acknowledmentStatus;

    @JsonProperty("IVPBASE__E2B_R2__c")
    @JsonAlias("DIVPBASE__E2B_R2__c")
    private String test;

}
