package web.caseintake.intakeitems.ELEM_66848;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.ACAM2000;
import static data.enums.caseintake.ProductEncodingTerms.TEST;

public class VerifyPatientWDBCodingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-69424")})
    @Description("WHO Icon verification for Patient and Parent-> Product History section")
    @Test
    public void verifyNotSuspectProductWDBCodingTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
//                .add(new ChangeOwnerFromIntakeRecordFeature(intake, UserHelper.UserClient.createUsGlobalIntakeUser_2().getUserFullName()))
//                .add(new LoginAsUser(UserHelper.UserClient.createUsGlobalIntakeUser_2()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillPatientComponentFeature(intake, PatientComponentModel.builder().build()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new FillPatientProductHistoryFeature(intake, getProductNotCoded()))
                .add(new VerifyPatientProductHistoryWDBСodingFeature(intake, false, 1))
                .add(new FillPatientProductHistoryUsingManualCodingFeature(intake, getProductWDBCoded()))
                .add(new VerifyPatientProductHistoryWDBСodingFeature(intake, true, 2))
                .add(new FillPatientProductHistoryUsingSystemCodingFeature(intake, getProductWDBCoded()))
                .add(new VerifyPatientProductHistoryWDBСodingFeature(intake, true, 3))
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

    private ProductComponentModel getProductWDBCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(ACAM2000)
                .build();
    }

    private ProductComponentModel getProductNotCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .build();
    }

}