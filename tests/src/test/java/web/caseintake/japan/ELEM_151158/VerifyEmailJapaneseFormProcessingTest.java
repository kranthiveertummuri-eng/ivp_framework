package web.caseintake.japan.ELEM_151158;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static helpers.EnvironmentHelper.ENV;

public class VerifyEmailJapaneseFormProcessingTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-117903")})
    @Test(description = "Japan | CI | Japanese Form Processing | Inbox -> Intake -> Case -> Submission State",
            groups = {"ELEM-117903", "Smoke", "Regression", "Japan"})
    public void verifyEmailJapaneseFormProcessingTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlowJP(StorageFileName.CIOMS_JP);
        SDDto sdDto = FileUtil.getSdModelByFileName(StorageFileName.CIOMS_JP.getName());

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        inbox = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.JP_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inbox))
                .triggerWithoutLogin();

        if (!ENV.getCIOnly()) {
            String caseNumber = SOQLHelpers.getSafetyCaseIdByIntake(inbox.getId(), UserType.JP_USER);
            InboxComponentModel caseModel = SOQLHelpers.getCaseModelByCaseNumber(caseNumber, UserType.JP_CP_USER);
            add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING))
                    .add(new NavigateToCase(caseModel.getId()))
                    .add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR))
                    .add(new PassDataEntryStageFeature(caseModel, "Comment", AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR))
                    .add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR))
                    .add(new PassReviewStageFeature("Comment"))
                    .add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR))
                    .add(new PassFinalizationStageFeature("Comment"))
                    .triggerWithoutLogin();
        }
    }
}
