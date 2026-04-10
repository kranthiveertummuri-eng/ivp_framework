package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.ReportersComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyReporterInfoFiledsOnDuplicateSearchFeature implements Feature {
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    private final ReportersComponentModel reporterComponentModel;

    public VerifyReporterInfoFiledsOnDuplicateSearchFeature(ReportersComponentModel patientComponentModel) {
        this.reporterComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(reporterComponentModel.getFirstName())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel(), reporterComponentModel.getFirstName());
        }
        if (Objects.nonNull(reporterComponentModel.getLastName())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel(), reporterComponentModel.getLastName());
        }
        if (Objects.nonNull(reporterComponentModel.getOrganizationInstitution())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel(), reporterComponentModel.getOrganizationInstitution());
        }
    }
}