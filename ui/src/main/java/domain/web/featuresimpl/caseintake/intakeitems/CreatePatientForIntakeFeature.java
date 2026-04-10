package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.models.caseintake.PatientComponentModel;
import data.enums.AppUser;

public class CreatePatientForIntakeFeature extends IntakeRecordBaseFeature implements Feature {


    private final AppUser appUser;
    private final String intakeId;
    private final PatientComponentModel patientComponentModel;

    public CreatePatientForIntakeFeature(AppUser appUser, String intakeId, PatientComponentModel patientComponentModel) {
        this.appUser = appUser;
        this.intakeId = intakeId;
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createPatientForIntake(appUser, intakeId, patientComponentModel);
    }
}
