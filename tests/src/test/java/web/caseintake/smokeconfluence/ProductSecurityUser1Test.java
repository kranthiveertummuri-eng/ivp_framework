package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductUsingManualBrowserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;

public class ProductSecurityUser1Test extends CIBaseWebTest {

    @TmsLink("17")
    @Description("PG security: US1 -> US2 -> Supervisor")
    @Test
    public void verifyProductSecurityUser1ToUs2ToSupervisorTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductCoded(), true))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_2))
                .add(new VerifyAccessToIntakeRecord(intake, false))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyAccessToIntakeRecord(intake, true))
                .trigger();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ProductComponentModel getProductCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_CA)
                .build();
    }
}
