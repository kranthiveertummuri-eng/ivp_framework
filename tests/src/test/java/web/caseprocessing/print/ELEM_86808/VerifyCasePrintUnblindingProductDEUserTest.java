package web.caseprocessing.print.ELEM_86808;

import domain.web.featuresimpl.caseprocessing.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.models.caseintake.ProductComponentModel;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class VerifyCasePrintUnblindingProductDEUserTest extends CIBaseWebTest {

    private static final String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-87351"), @TmsLink("ELEM-87349")})
    @Description("CP | Case Print | Study is coded with Unblinded type-> CP User = Data Entry, Review, Finalization or Submission-> " +
            "'Protect Unblinded Information' = TRUE/FALSE and ENABLED -> Generated report has BLINDED/ACTUAL values")
    @Test
    public void verifyCasePrintUnblindingProductDEUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        InboxComponentModel caseModel = SOQLHelpers.getCaseUnblindedProduct();
        new ConsumerIntakeRecordDataRepo().updateCommentsNarrativeSection(caseModel.getId(), CASE_COMMENT);

        ProductComponentModel productModel = SOQLHelpers.getUnblindedProductModelByCaseId(caseModel.getId());

        add(new GenerateCasePrintFeature(caseModel, true, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, true))
                .add(new ClosePrintReportWindowFeature())

                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), false))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, false))
                .triggerCP(cpUser);
    }

    private NarrativeCaseCommentsModel getNarrativeModel() {
        return NarrativeCaseCommentsModel.builder()
                .caseComment(CASE_COMMENT)
                .build();
    }
}
