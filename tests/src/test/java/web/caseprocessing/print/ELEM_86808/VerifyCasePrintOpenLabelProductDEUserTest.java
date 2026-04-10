package web.caseprocessing.print.ELEM_86808;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.caseintake.intakeitems.pii.FillNarrativeAndCaseCommentFeature;
import domain.web.featuresimpl.caseprocessing.*;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class VerifyCasePrintOpenLabelProductDEUserTest extends CIBaseWebTest {

    ProductComponentModel productModel;
    private static final String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-88653"), @TmsLink("ELEM-88574")})
    @Description("CP | Case Print | Study is coded with Open label type-> CP User = data enrty user' OR 'review user' OR 'finalization user' OR 'submission user' -> " +
            "'Protect Unblinded Information' = TRUE/FALSE and ENABLED-> Generated report has ACTUAL values")
    @Test
    public void verifyCasePrintOpenLabelProductDEUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 0))
                .add(new FillNarrativeAndCaseCommentFeature(intake, CASE_COMMENT))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        productModel = SOQLHelpers.getProductModelByCaseId(caseModel.getId());

        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, true))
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
                .protocolId("IVP001")
                .build();
    }
}
