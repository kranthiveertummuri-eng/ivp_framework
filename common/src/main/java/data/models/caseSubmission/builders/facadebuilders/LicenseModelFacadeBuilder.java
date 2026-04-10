package data.models.caseSubmission.builders.facadebuilders;

import data.enums.casesubmission.reportscheduler.ProductName;
import data.models.caseSubmission.builders.LicenseModelBuilder;

public class LicenseModelFacadeBuilder {

    private final VersionModelFacadeBuilder versionModelBuilder;

    private final LicenseModelBuilder licenseModelBuilder = new LicenseModelBuilder();

    LicenseModelFacadeBuilder(VersionModelFacadeBuilder versionModelBuilder) {
        this.versionModelBuilder = versionModelBuilder;
    }

    public LicenseModelFacadeBuilder drugAuthorizationCountryRegion(String drugAuthorizationCountryRegion) {
        licenseModelBuilder.drugAuthorizationCountryRegion(drugAuthorizationCountryRegion);
        return this;
    }

    public LicenseModelFacadeBuilder concentration(String concentration) {
        licenseModelBuilder.concentration(concentration);
        return this;
    }

    public LicenseModelFacadeBuilder formulation(String formulation) {
        licenseModelBuilder.formulation(formulation);
        return this;
    }

    public LicenseModelFacadeBuilder licenseNumber(String licenseNumber) {
        licenseModelBuilder.licenseNumber(licenseNumber);
        return this;
    }

    public LicenseModelFacadeBuilder tradeName(String tradeName) {
        licenseModelBuilder.tradeName(tradeName);
        return this;
    }

    public LicenseModelFacadeBuilder licenseType(String licenseType) {
        licenseModelBuilder.licenseType(licenseType);
        return this;
    }

    public LicenseModelFacadeBuilder productNameClinical(ProductName productNameClinical) {
        licenseModelBuilder.productNameClinical(productNameClinical);
        return this;
    }


    public VersionModelFacadeBuilder buildLicense() {
//        licenseModelBuilder.displayName(versionModelBuilder.caseBuilder.caseModel.getCaseID(),
//                versionModelBuilder.versionModel.getVersion());
        versionModelBuilder.setLicenses(licenseModelBuilder.build());
        return versionModelBuilder;
    }
}
