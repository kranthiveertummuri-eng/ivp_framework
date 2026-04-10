package web.caseprocessing.print.ELEM_88474;

import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintUnblindingCheckboxFeature;
import domain.web.featuresimpl.caseprocessing.VerifyNarrativeCasePrintUnblindingReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class VerifyUnblindedLabelSponsorUserTest extends CIBaseWebTest {

    private String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-87355")})
    @Description("CP | Case Print | Study is coded with Unblinded type-> CP User = Sponsor user -> " +
            "'Protect Unblinded Information' = TRUE and DISABLED -> Generated report has BLINDED values")
    @Test
    public void verifyUnblindedLabelSponsorUserTest() {
        InboxComponentModel caseModel = SOQLHelpers.getCaseUnblindedProduct();
        new ConsumerIntakeRecordDataRepo().updateCommentsNarrativeSection(caseModel.getId(), CASE_COMMENT);
        UserModel cpSponsorUser = new ConsumerUserDataRepo().getCPSponsorUser();

        add(new VerifyCasePrintUnblindingCheckboxFeature(caseModel, false, false, true))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .triggerCP(cpSponsorUser);
    }

    private NarrativeCaseCommentsModel getNarrativeModel() {
        return NarrativeCaseCommentsModel.builder()
                .caseComment(CASE_COMMENT)
                .build();
    }
}
