package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.actinium.ELEM134781_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_134781_Verify_Display_Format_Date_Time_Fields_Device extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {


        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-134781")})

    @Test(description = "V7 | Verify Simple DVC For Incorrect Email Address",
            groups = {"ELEM-134781", "Smoke", "Formal", "Japan","Actinium_Smoke"})
    public void ELEM_134781_Verify_Display_Format_Date_Time_Fields_Device() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        add(new ELEM134781_Impl()).triggerWithoutLogin();

    }



}
