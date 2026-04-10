package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ReportersComponentModel;

public class FillReporterInfoOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final ReportersComponentModel reportersComponentModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public FillReporterInfoOnIntakeSearchFeature(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != reportersComponentModel.getFirstName()) {
            intakeSearchPage.fillReporterFirstName(reportersComponentModel.getFirstName());
        }
        if (null != reportersComponentModel.getLastName()) {
            intakeSearchPage.fillReporterLastName(reportersComponentModel.getLastName());
        }
        if (null != reportersComponentModel.getOrganizationInstitution()) {
            intakeSearchPage.fillReporterOrganisation(reportersComponentModel.getOrganizationInstitution());
        }
    }
}