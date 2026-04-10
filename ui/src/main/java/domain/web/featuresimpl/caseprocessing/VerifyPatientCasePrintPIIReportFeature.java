package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;

import java.time.Duration;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientCasePrintPIIReportFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private PatientComponentModel patient;
    private boolean isActual;

    public VerifyPatientCasePrintPIIReportFeature(InboxComponentModel model, PatientComponentModel patient, boolean isActual) {
        this.model = model;
        this.patient = patient;
        this.isActual = isActual;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
    }

    @Override
    public void execute() {
        IFormPrintPreviewTab previewTab = CaseIntakePageFactory.getFormPrintPreviewTab()
                .verifyPrintFormPreviewDisplayed(true);

        if (Objects.nonNull(patient.getLastName()))
            previewTab.verifyPatientLabel("Last Name", isActual ? patient.getLastName() : "PROTECTED");
        if (Objects.nonNull(patient.getFirstName()))
            previewTab.verifyPatientLabel("First Name", isActual ? patient.getFirstName() : "PROTECTED");
    }
}