package data.models.caseSubmission;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@EqualsAndHashCode
public class CaseModel  {
    private String caseID;
    private String caseNumber;
    private String caseCountry;
    private List<VersionModel> versions;
}