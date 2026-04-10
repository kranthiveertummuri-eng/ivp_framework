package web.caseintake.intakeitems.ELEM_64204;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeOnHoldOtherJustificationFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

public class VerifyOtherOnHoldJustification extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65125"), @TmsLink("ELEM-65129")})
    @Description("Add 'Other' and corresponding Text field value in Hold Justification")
    @Test(groups = {"ELEM-65125", "ELEM-65129","Sanity", "SanityV7"})
    public void verifyOnHoldOtherJustificationTest() {
        TestContext.setAppUser(AppUser.US_GLOBAL_INTAKE_USER_1);
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeOnHoldOtherJustificationFeature(intake, RandomString.make(110)))
                .trigger();
    }
}