package web.caseintake.inboxitems.ELEM_122590;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.picklists.CountrySnowflake.US;
import static utils.E2bFormUtil.getUniqueEMDRForm;

public class EMDRAckGenerationOnCaseFollowUpTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-135143"))
    @Description("MDR | Verify +ve ACK is generated on creation of case follow up.")
    @Test(groups = {"Formal", "Regression", "eMDR"})
    public void eMDRAckGenerationOnCaseFollowUpTest() {
        File file1 = getUniqueEMDRForm("eMDR.xml");
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file1);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new FillCaseOverviewComponentFeature(inbox, getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_US_GLOBAL);

        File file2 = getUniqueEMDRForm("eMDR.xml");
        InboxComponentModel inbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox2, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .triggerWithoutLogin();
        InboxComponentModel intake2 = SOQLHelpers.getIntakeFromInboxId(inbox2);
        add(new ChangeOwnerFromIntakeRecordFeature(intake2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new FillCaseOverviewComponentFeature(inbox2, getCaseModel()))
                .add(new UpdateCaseIntakeStatusFeature(intake2, caseModel.getCaseNumber(), getCaseCompareModel()))
                .triggerWithoutLogin();

        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        Selenide.sleep(20000);
        add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inbox2, ACKStatus.POSITIVE_ACK.getName()))
                .triggerCI(AppUser.US_GLOBAL_INTAKE_USER_1);

    }

    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
}
