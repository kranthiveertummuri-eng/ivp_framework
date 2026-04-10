package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.PatientComponentModel;

public class FillPatientInfoOnDuplicateSearchFeature implements Feature {

    private final PatientComponentModel patientComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillPatientInfoOnDuplicateSearchFeature(PatientComponentModel patientComponentModel) {
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != patientComponentModel.getFirstName()) {
            duplicateSearchPage.fillPatientFirstName(patientComponentModel.getFirstName());
        }
        if (null != patientComponentModel.getInitials()) {
            duplicateSearchPage.fillPatientInitials(patientComponentModel.getInitials());
        }
        if (null != patientComponentModel.getLastName()) {
            duplicateSearchPage.fillPatientLastName(patientComponentModel.getLastName());
        }
        if (null != patientComponentModel.getDateOfBirth()) {
            duplicateSearchPage.fillPatientDOB(patientComponentModel.getDateOfBirth());
        }
        if (null != patientComponentModel.getPatientSubjectId()) {
            duplicateSearchPage.fillPatientSubjectID(patientComponentModel.getPatientSubjectId());
        }
    }
}
