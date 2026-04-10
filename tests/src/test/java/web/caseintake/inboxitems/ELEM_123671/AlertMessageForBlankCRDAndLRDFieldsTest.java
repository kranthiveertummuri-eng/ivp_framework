package web.caseintake.inboxitems.ELEM_123671;

import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeCreationFormFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpsFieldShouldNotBeEmptyFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class AlertMessageForBlankCRDAndLRDFieldsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-124298")})
    @Description("CI | Verify the alert Message \"Complete this field.\" in Red Color if Mandatory fields CRD and LRD is Blank")
    @Test(groups = {"Formal", "Regression", "Validation", "Intake"})
    public void alertMessageForBlankCRDAndLRDFieldsTest() {
        add(new OpenIntakeCreationFormFeature())
                .add(new VerifyInitialFollowUpsFieldShouldNotBeEmptyFeature("Local Receipt Date"))
                .add(new VerifyInitialFollowUpsFieldShouldNotBeEmptyFeature("Central Receipt Date"))
                .trigger();
    }
}
