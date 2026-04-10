package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientDVCFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final PatientComponentModel patientModel;
    private IIntakeItemRecordPage page;
    private boolean isDisplayed;

    public VerifyPatientDVCFeature(InboxComponentModel model, PatientComponentModel patientModel, boolean isDisplayed) {
        this.model = model;
        this.patientModel = patientModel;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IPatientFullViewEdit patientOverlay =
                page.getPatientComponent().editRow();

        if (Objects.nonNull(patientModel.getDateOfBirth()))
            patientOverlay.verifyWarningMessage("Date of Birth", patientModel.getDateOfBirth(), isDisplayed);

        patientOverlay.cancel();
    }
}
