package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.whole_test.actinium.ELEM131757_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_131757_Verify_Japan_DVCs_For_Patient_Section extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {
        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }






    @TmsLinks({@TmsLink("ELEM-131757")})
    @Test(description = "V7 | JP | Verify Revised DVCs for Patient section",
            groups = {"ELEM-131757", "Smoke", "Japan","Actinium_Smoke"})
    public void ELEM_131757_Verify_Japan_DVCs_For_Patient_Section() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new ELEM131757_Impl()).triggerWithoutLogin();




      /*  add(new CreateCaseFromIntakeWithProceedAnywayFeature(AppUser.GLOBAL_INTAKE_JAPAN_USER_1)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).triggerWithoutLogin();
        add(new VerifyWarningsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedWarnings())).triggerWithoutLogin();
        add(new VerifyErrorsForFieldsOnCaseFullViewPageFeature(fieldLabelsAndExpectedErrors())).triggerWithoutLogin();
 */
    }

}
