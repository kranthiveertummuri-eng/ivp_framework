package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ReportersComponentModel;

public class FillReporterInfoOnDuplicateSearchFeature implements Feature {
    private final ReportersComponentModel reportersComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillReporterInfoOnDuplicateSearchFeature(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != reportersComponentModel.getFirstName()) {
            duplicateSearchPage.fillReporterFirstName(reportersComponentModel.getFirstName());
        }
        if (null != reportersComponentModel.getLastName()) {
            duplicateSearchPage.fillReporterLastName(reportersComponentModel.getLastName());
        }
        if (null != reportersComponentModel.getOrganizationInstitution()) {
            duplicateSearchPage.fillReporterOrganizationInstitution(reportersComponentModel.getOrganizationInstitution());
        }
    }
}