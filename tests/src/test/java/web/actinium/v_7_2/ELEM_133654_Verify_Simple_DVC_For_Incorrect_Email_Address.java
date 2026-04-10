package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.actinium.ELEM133654_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;

import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_133654_Verify_Simple_DVC_For_Incorrect_Email_Address extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {




        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();


    }
    @TmsLinks({@TmsLink("ELEM-133654")})
    @Test(description = "V7 | Verify Simple DVC For Incorrect Email Address",
            groups = {"ELEM-133654", "Smoke", "Formal", "Japan","Actinium_Smoke"})
    public void ELEM_133654_Verify_Simple_DVC_For_Incorrect_Email_Address() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        add(new ELEM133654_Impl()).triggerWithoutLogin();

    }

}
