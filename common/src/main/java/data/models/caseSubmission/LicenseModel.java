package data.models.caseSubmission;

import data.enums.casesubmission.reportscheduler.ProductName;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
public class LicenseModel {
    private String drugAuthorizationCountryRegion;
    private ProductName productNameClinical;
    private String concentration;
    private String formulation;
    private String tradeName;
    private String licenseNumber;
    private String licenseType;
}
