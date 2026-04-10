package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IPatientLabTestOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientLabTestComponentModel;

import java.util.Objects;

public class FillPatientLabTestFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientLabTestOverlay labTestOverlay;
    private final PatientLabTestComponentModel labTestModel;
    public FillPatientLabTestFeature(InboxComponentModel model, PatientLabTestComponentModel labTestModel) {
        this.model = model;
        this.labTestModel = labTestModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        labTestOverlay = page.getPatientLabTestComponent().clickNewButton();
        labTestOverlay.verifyPopupOpen();
        fillPatientLabTest();
        labTestOverlay.save();
    }

    private void fillPatientLabTest() {
        if (Objects.nonNull(labTestModel.getTestName()))
            labTestOverlay.fillLabTestReported(labTestModel.getTestName());
        if (Objects.nonNull(labTestModel.getLabTestDate()))
            labTestOverlay.fillLabTestDate(labTestModel.getLabTestDate());
    }

}