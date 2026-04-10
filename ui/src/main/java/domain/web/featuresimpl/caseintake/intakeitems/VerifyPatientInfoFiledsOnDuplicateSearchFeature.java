package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.PatientComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyPatientInfoFiledsOnDuplicateSearchFeature implements Feature {
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    private final PatientComponentModel patientComponentModel;

    public VerifyPatientInfoFiledsOnDuplicateSearchFeature(PatientComponentModel patientComponentModel) {
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(patientComponentModel.getInitials())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.INITIALS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), patientComponentModel.getInitials());
        }
        if (Objects.nonNull(patientComponentModel.getFirstName())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), patientComponentModel.getFirstName());
        }
        if (Objects.nonNull(patientComponentModel.getLastName())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), patientComponentModel.getLastName());
        }
        if (Objects.nonNull(patientComponentModel.getDateOfBirth())) {
            duplicateSearchPage.verifyInputFieldValueIsPresent(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.DATE_OF_BIRTH__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), patientComponentModel.getDateOfBirth());
        }
    }
}