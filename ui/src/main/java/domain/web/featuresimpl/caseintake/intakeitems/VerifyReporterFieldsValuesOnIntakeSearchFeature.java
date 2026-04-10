package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyReporterFieldsValuesOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final ReportersComponentModel reporterComponentModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public VerifyReporterFieldsValuesOnIntakeSearchFeature(ReportersComponentModel reporterComponentModel) {
        this.reporterComponentModel = reporterComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != reporterComponentModel.getFirstName()) {
            intakeSearchPage.verifyReporterFirstName(reporterComponentModel.getFirstName());
        }
        if (null != reporterComponentModel.getLastName()) {
            intakeSearchPage.verifyReporterLastName(reporterComponentModel.getLastName());
        }
        if (null != reporterComponentModel.getOrganizationInstitution()) {
            intakeSearchPage.verifyReporterOrganisation(reporterComponentModel.getOrganizationInstitution());
        }
    }
}