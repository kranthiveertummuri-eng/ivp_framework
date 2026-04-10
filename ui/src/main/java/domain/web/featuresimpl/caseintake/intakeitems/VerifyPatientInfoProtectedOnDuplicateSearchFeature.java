package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyPatientInfoProtectedOnDuplicateSearchFeature implements Feature {
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public VerifyPatientInfoProtectedOnDuplicateSearchFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        duplicateSearchPage.verifyFieldProtected(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel())
                .verifyFieldProtected(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel())
                .verifyFieldProtected(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.INITIALS__PATIENT__PATIENT_DETAILS.getLocalizedLabel())
                .verifyFieldProtected(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.DATE_OF_BIRTH__PATIENT__PATIENT_DETAILS.getLocalizedLabel());
    }
}