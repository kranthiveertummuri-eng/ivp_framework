package data.models.caseSubmission.builders;

import data.enums.casesubmission.reportscheduler.ProductName;
import data.models.caseSubmission.LicenseModel;

public class LicenseModelBuilder {

    private final LicenseModel licenseModel = new LicenseModel();

    public LicenseModelBuilder drugAuthorizationCountryRegion(String drugAuthorizationCountryRegion){
        licenseModel.setDrugAuthorizationCountryRegion(drugAuthorizationCountryRegion);
        return this;
    }
    public LicenseModelBuilder concentration(String concentration){
        licenseModel.setConcentration(concentration);
        return this;
    }
    public LicenseModelBuilder formulation(String formulation){
        licenseModel.setFormulation(formulation);
        return this;
    }
    public LicenseModelBuilder licenseNumber(String licenseNumber){
        licenseModel.setLicenseNumber(licenseNumber);
        return this;
    }
    public LicenseModelBuilder licenseType(String licenseType){
        licenseModel.setLicenseType(licenseType);
        return this;
    }
    public LicenseModelBuilder tradeName(String tradeName){
        licenseModel.setTradeName(tradeName);
        return this;
    }

    public LicenseModelBuilder productNameClinical(ProductName productNameClinical){
        licenseModel.setProductNameClinical(productNameClinical);
        return this;
    }

    public LicenseModel build() {
        return licenseModel;
    }
}
