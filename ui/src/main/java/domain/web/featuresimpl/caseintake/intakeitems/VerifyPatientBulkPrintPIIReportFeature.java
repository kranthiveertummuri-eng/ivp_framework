package domain.web.featuresimpl.caseintake.intakeitems;

import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.PatientComponentModel;
import utils.LocalizationUtils;

import java.time.Duration;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientBulkPrintPIIReportFeature extends IntakeRecordBaseFeature implements Feature {

    private PatientComponentModel patient;
    private boolean isActual;

    public VerifyPatientBulkPrintPIIReportFeature(PatientComponentModel patient, boolean isActual) {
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
            previewTab.verifyPatientLabelANdScrollToView(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), isActual ? patient.getLastName() : LocalizationUtils.translate("PROTECTED"), true);
        if (Objects.nonNull(patient.getFirstName()))
            previewTab.verifyPatientLabelANdScrollToView(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), isActual ? patient.getFirstName() : LocalizationUtils.translate("PROTECTED"), true);
    }
}