package web.caseprocessing.print.ELEM_86808;

import data.enums.caseintake.UserType;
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

public class VerifyCasePrintUnblindingProductReadOnlyUserTest extends CIBaseWebTest {

    private static final String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-87347"), @TmsLink("ELEM-87348")})
    @Description("CP | Case Print | Study is coded with Unblinded type-> CP User = Read only user -> " +
            "'Protect Unblinded Information' = TRUE/FALSE and ENABLED -> Generated report has BLINDED/ACTUAL values")
    @Test(groups = {"ELEM-87347", "ELEM-87348"})
    public void verifyCasePrintUnblindingProductReadOnlyUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPReadOnlyUser();
        InboxComponentModel caseModel = SOQLHelpers.getCaseUnblindedProduct(UserType.CP_USER_RO);
        new ConsumerIntakeRecordDataRepo().updateCommentsNarrativeSection(caseModel.getId(), CASE_COMMENT);

        ProductComponentModel productModel = SOQLHelpers.getUnblindedProductModelByCaseId(caseModel.getId());

        add(new GenerateCasePrintFeature(caseModel, true, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, true))
                .add(new ClosePrintReportWindowFeature())

                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .add(new VerifyProductCasePrintReportUnblindingFeature(caseModel, productModel, false))
                .triggerCP(cpUser);
    }

    private NarrativeCaseCommentsModel getNarrativeModel() {
        return NarrativeCaseCommentsModel.builder()
                .caseComment(CASE_COMMENT)
                .build();
    }
}
