package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.PatientComponentModel;

public class FillPatientInfoOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final PatientComponentModel patientComponentModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public FillPatientInfoOnIntakeSearchFeature(PatientComponentModel patientComponentModel) {
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != patientComponentModel.getFirstName()) {
            intakeSearchPage.fillPatientFirstName(patientComponentModel.getFirstName());
        }
        if (null != patientComponentModel.getInitials()) {
            intakeSearchPage.fillPatientInitials(patientComponentModel.getInitials());
        }
        if (null != patientComponentModel.getLastName()) {
            intakeSearchPage.fillPatientLastName(patientComponentModel.getLastName());
        }
        if (null != patientComponentModel.getDateOfBirth()) {
            intakeSearchPage.fillPatientDateOfBirth(patientComponentModel.getDateOfBirth());
        }
        if (null != patientComponentModel.getPatientSubjectId()) {
            intakeSearchPage.fillPatientSubjectID(patientComponentModel.getPatientSubjectId());
        }
    }
}
