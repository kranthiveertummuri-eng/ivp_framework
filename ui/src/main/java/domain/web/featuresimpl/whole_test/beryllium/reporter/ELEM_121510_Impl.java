package domain.web.featuresimpl.whole_test.beryllium.reporter;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ReportersComponentModel;

public class ELEM_121510_Impl implements Feature {
    private final ReportersComponentModel reporterModel;

    public ELEM_121510_Impl(ReportersComponentModel reporterModel) {
        this.reporterModel = reporterModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .enterTitleSalutation(reporterModel.getTitle())
                .enterFirstName(reporterModel.getFirstName())
                .enterMiddleName(reporterModel.getMiddleName())
                .enterLastName(reporterModel.getLastName())
                .enterOrganization(reporterModel.getOrganizationInstitution())
                .enterDepartment(reporterModel.getDepartment())
                .enterStreetAddress(reporterModel.getStreetAddress1())
                .enterStreetAddress2(reporterModel.getStreetAddress2())
                .enterCity(reporterModel.getCity())
                .enterCountry(reporterModel.getCountryString())
                .enterStateProvince(reporterModel.getStateOfProvince())
                .enterCounty(reporterModel.getCounty())
                .enterPostalCode(reporterModel.getPostalCode())
                .enterQualification(reporterModel.getQualification())
                .enterQualificationDetail(reporterModel.getQualificationDetail())
                .enterPhoneNumber(reporterModel.getPhoneNumber())
                .enterFaxNumber(reporterModel.getFaxNumber())
                .enterEmailAddress(reporterModel.getEmail())
                .selectReportSentToHaByReporter(reporterModel.getReportSentToHaByReporter())
                .enterReporterID(reporterModel.getReporterId())
                .enterInstitutionID(reporterModel.getInstitutionId())
                .clickSave()
                .clickNewReporter()
                .clickReporterBrowserIcon()
                .clickReporterSearchTab()
                .setFirstName(reporterModel.getFirstName())
                .clickSearchButton()
                .clickSelectionButton()
                .verifyTitleSalutation(reporterModel.getTitle())
                .verifyFirstName(reporterModel.getFirstName())
                .verifyLastName(reporterModel.getLastName())
                .verifyStreetAddress(reporterModel.getStreetAddress1())
                .verifyCountry(reporterModel.getCountryString())
                .verifyStateProvince(reporterModel.getStateOfProvince())
                .verifyCity(reporterModel.getCity())
                .verifyCounty(reporterModel.getCounty())
                .verifyPostalCode(reporterModel.getPostalCode())
                .verifyReporterID(reporterModel.getReporterId())
                .verifyQualification(reporterModel.getQualification())
                .verifyOrganization(reporterModel.getOrganizationInstitution())
                .verifyInstitutionID(reporterModel.getInstitutionId());
    }

}
