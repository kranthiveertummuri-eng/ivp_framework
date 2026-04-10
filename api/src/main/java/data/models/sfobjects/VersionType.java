package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;


@Data
public class VersionType {
    @JsonAlias({"DIVPBASE__Version_Type_EN__c", "IVPBASE__Version_Type_EN__c"})
    private String versionType;
}