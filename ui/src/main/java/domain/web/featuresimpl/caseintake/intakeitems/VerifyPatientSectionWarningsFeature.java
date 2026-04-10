package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;

import java.util.Objects;

public class VerifyPatientSectionWarningsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final PatientComponentModel patientComponentModel;
    private IIntakeItemRecordPage page;

    public VerifyPatientSectionWarningsFeature(InboxComponentModel intakeModel, PatientComponentModel patientComponentModel) {
        this.intakeModel = intakeModel;
        this.patientComponentModel = patientComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        IPatientFullViewEdit patientOverlay = page.getPatientComponent().editRow();
        if (Objects.nonNull(patientComponentModel.getAge()))
            patientOverlay.verifyPatientWarningDisplayed("The 'Age' of the patient does not match with the 'DOB' provided. Please enter the correct age or correct DOB of the patient.");

        patientOverlay.verifyPatientWarningDisplayed("Patients date of birth is after the initial central receipt date");
    }
}
