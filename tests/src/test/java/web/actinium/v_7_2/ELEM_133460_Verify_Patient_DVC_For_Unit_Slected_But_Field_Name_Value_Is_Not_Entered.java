package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.chromium.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.actinium.ELEM133460_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_133460_Verify_Patient_DVC_For_Unit_Slected_But_Field_Name_Value_Is_Not_Entered extends CIBaseWebTest {

    private final IntakeComponentModel intakeModelWithLrdAndCrdOnly() {
        return IntakeComponentModel.builder()
                .localReceiptDate(LocalDate.now().minusDays(1))
                .centralReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-133460")})

    @Test(description = "V7 | Verify triggering of \"Simple\" UI DVCs on CSR form - Unit is selected but [Field name] value is not entered.",
            groups = {"ELEM-133460", "Smoke", "Formal", "Japan","Actinium_Smoke"})
    public void ELEM_133460_Verify_Reporter_Browser_icon_disabled_upon_NF_Toggle_For_Reporter_Institution_Organization_field() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new CreateIntakeFeature(intakeModelWithLrdAndCrdOnly())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        add(new ELEM133460_Impl()).triggerWithoutLogin();

    }



}
