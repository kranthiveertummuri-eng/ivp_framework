package data.models.caseSubmission;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@EqualsAndHashCode
public class VersionModel {
    private String version;
    private String versionName;
    private List<ReportModel> reports;
    private List<LicenseModel> licenses;
}