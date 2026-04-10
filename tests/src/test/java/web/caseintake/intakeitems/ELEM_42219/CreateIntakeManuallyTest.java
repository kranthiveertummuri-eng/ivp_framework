package web.caseintake.intakeitems.ELEM_42219;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCreatedIntakeManuallyFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class CreateIntakeManuallyTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-43153"), @TmsLink("ELEM-7478"), @TmsLink("ELEM-7495"),@TmsLink("ELEM-7508")})
    @Description("Verify that user is able to see error message on mandatory fields for manual intake creation")
    @Test(groups = {"ELEM-43153", "ELEM-7478", "ELEM-7495", "ELEM-7508", "Sanity", "SanityV7", "Intake"})
    public void createIntakeManuallyTest() {
        add(new VerifyCreatedIntakeManuallyFeature(AppUser.US_GLOBAL_INTAKE_USER_1)).trigger();
    }
}
