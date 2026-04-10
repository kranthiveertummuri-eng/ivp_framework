package web.caseprocessing.print.ELEM_88474;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.caseintake.intakeitems.pii.FillNarrativeAndCaseCommentFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintUnblindingCheckboxFeature;
import domain.web.featuresimpl.caseprocessing.VerifyNarrativeCasePrintUnblindingReportFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.models.caseintake.StudyComponentModel;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class VerifyBlindedLabelSponsorUserTest extends CIBaseWebTest {

    private String CASE_COMMENT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-88560")})
    @Description("CP | Case Print | Study is coded with Blinded/Double Blinded type-> CP User = Sponsor User -> " +
            "'Protect Unblinded Information' = TRUE and DISABLED-> Generated report has BLINDED values")
    @Test(groups = {"ELEM-88560", "SanityV7", "CP", "CasePrint"})
    public void verifyBlindedLabelSponsorUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSponsorUser();
        add(new CreateIntakeManuallyFeature(getIntakeModel()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillNarrativeAndCaseCommentFeature(intake, CASE_COMMENT))
                .add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 1))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new VerifyCasePrintUnblindingCheckboxFeature(caseModel, false, false, true))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyNarrativeCasePrintUnblindingReportFeature(caseModel, getNarrativeModel(), true))
                .triggerCP(cpUser);
    }

    private InitialFollowUpComponentModel getIntakeModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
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
