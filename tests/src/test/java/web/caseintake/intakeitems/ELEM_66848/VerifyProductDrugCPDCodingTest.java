package web.caseintake.intakeitems.ELEM_66848;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;

public class VerifyProductDrugCPDCodingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-69919")})
    @Description("CPD Icon verification when product is Suspected Drug")
    @Test
    public void verifyProductDrugCPDCodingTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
//                .add(new ChangeOwnerFromIntakeRecordFeature(intake, UserHelper.UserClient.createUsGlobalIntakeUser_2().getUserFullName()))
//                .add(new LoginAsUser(UserHelper.UserClient.createUsGlobalIntakeUser_2()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductUsingSystemTriggerFeature(intake, getProductCPDCoded()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 1, true, false))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductCPDCoded(), true))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 2, true, false))
                .trigger();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .country(US)
                .primaryReporter(true)
                .build();
    }

    private ProductComponentModel getProductCPDCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US)
                .build();
    }

}