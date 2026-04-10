package web.caseprocessing.print.ELEM_86808;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.caseprocessing.*;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class VerifyCasePrintBlindedProductReadOnlyUserTest extends CIBaseWebTest {

    private static final String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-87298"), @TmsLink("ELEM-88551")})
    @Description("CP | Case Print | Study is coded with Blinded/Double Blinded type-> CP User = Read only user -> " +
            "'Protect Unblinded Information' = TRUE/FALSE and ENABLED-> Generated report has BLINDED/ACTUAL values")
    @Test
    public void verifyCasePrintBlindedProductReadOnlyUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPReadOnlyUser();
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 1))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        ProductComponentModel productModel = SOQLHelpers.getProductModelByCaseId(caseModel.getId());
        new ConsumerIntakeRecordDataRepo().updateCommentsNarrativeSection(caseModel.getId(), CASE_COMMENT);

        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, false))
                .add(new ClosePrintReportWindowFeature())

                .add(new GenerateCasePrintFeature(caseModel, true, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, true))
                .triggerCP(cpUser);
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .manufacturerReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }

    private NarrativeCaseCommentsModel getNarrativeModel() {
        return NarrativeCaseCommentsModel.builder()
                .caseComment(CASE_COMMENT)
                .build();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("WNDG002")
                .build();
    }
}
