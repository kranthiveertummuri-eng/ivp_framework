package web.caseintake.inboxitems.ELEM_156126;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.MarkItemAsInvalidAndSaveChangesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntakeAndAssignToSelfItemFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;

public class VerifyNegativeACKForInvalidIntakeJPTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-155527")})
    @Description("Japan| ACK/NACK - When Negative Ack is generated at Intake level via PMDA sample file than Ack Icon should automatically turn Red at Intake and inbox Summary header.")
    @Test(groups = {"ELEM-155527", "Sanity7", "Japan"})
    public void verifyNegativeACKForInvalidIntakeJPTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        File file = getUniqueE2bR3PMDAForm("PMDA.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .triggerWithoutLogin();
        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(inboxItemModel.getId());
        add(new NavigateToIntakeAndAssignToSelfItemFeature(intakeId))
                .add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_PATIENT))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
}
