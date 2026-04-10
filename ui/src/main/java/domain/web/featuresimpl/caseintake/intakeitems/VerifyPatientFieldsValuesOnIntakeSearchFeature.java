package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.PatientComponentModel;

public class VerifyPatientFieldsValuesOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final PatientComponentModel patientComponentModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public VerifyPatientFieldsValuesOnIntakeSearchFeature(PatientComponentModel patientComponentModel) {
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != patientComponentModel.getDateOfBirth()) {
            intakeSearchPage.verifyPatientDateOfBirth(patientComponentModel.getDateOfBirth());
        }
        if (null != patientComponentModel.getFirstName()) {
            intakeSearchPage.verifyPatientFirstName(patientComponentModel.getFirstName());
        }
        if (null != patientComponentModel.getLastName()) {
            intakeSearchPage.verifyPatientLastName(patientComponentModel.getLastName());
        }
        if (null != patientComponentModel.getInitials()) {
            intakeSearchPage.verifyPatientInitials(patientComponentModel.getInitials());
        }
    }
}