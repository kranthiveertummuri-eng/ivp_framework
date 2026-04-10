package data.models.sfobjects;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class IntakeInformationResponseModel {
    private Attributes attributes;
    @JsonProperty("Id")
    private String id;
    @JsonProperty("Name")
    private String name;
    @JsonProperty("CaseNumber")
    private String caseNumber;
}
