package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductUsingManualBrowserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_US;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;

public class ProductSecurityUser2Test extends CIBaseWebTest {

    @TmsLink("18")
    @Description("PG security: US2 -> US1 -> Supervisor")
    @Test
    public void verifyProductSecurityUser2ToUs1ToSupervisorTest() {
        add(new CreateIntakeManuallyFeature(getInitialModel()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillProductUsingManualBrowserFeature(intake, getProductCoded(), true))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyAccessToIntakeRecord(intake, false))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyAccessToIntakeRecord(intake, true))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getInitialModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(DateHelper.getCurrentDate())
                .localReceiptDate(DateHelper.getCurrentDate())
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ProductComponentModel getProductCoded() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(WONDER_VACCINE_US)
                .build();
    }

}
