package web.caseintake.smokeconfluence;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyPatientCasePrintPIIReportFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static org.testng.Assert.assertEquals;

public class IntakePrint extends CIBaseWebTest {

    private String FIRST_NAME = RandomString.make(5);

    @TmsLink("13")
    @Description("Intake print")
    @Test
    public void intakePrintTest() {
        assertEquals("Y", SOQLHelpers.getPIIProtectedValueByBU("US Global BU"), "PII protected value was changed!");

        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyPatientCasePrintPIIReportFeature(intake, getPatientModel(), false))

                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyPatientCasePrintPIIReportFeature(intake, getPatientModel(), true))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .build();
    }
}
