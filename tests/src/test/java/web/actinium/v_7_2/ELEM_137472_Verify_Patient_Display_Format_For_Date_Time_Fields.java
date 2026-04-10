package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.actinium.ELEM137472_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_137472_Verify_Patient_Display_Format_For_Date_Time_Fields extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {
        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-137472")})

    @Test(description = "V7 | Verify triggering of \"Simple\" UI DVCs on CSR form - Unit is selected but [Field name] value is not entered.",
            groups = {"ELEM-137472", "Smoke", "Formal", "Japan","Actinium_Sanity","Actinium_Formal"})
    public void ELEM_137472_Verify_Patient_Display_Format_For_Date_Time_Fields() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        add(new ELEM137472_Impl()).triggerWithoutLogin();

    }



}
