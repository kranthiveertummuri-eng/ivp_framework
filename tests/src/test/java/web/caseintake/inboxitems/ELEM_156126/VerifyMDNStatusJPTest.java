package web.caseintake.inboxitems.ELEM_156126;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ActionTakenSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.SendAndValidateMDNStatusFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ValidateMDNStatusOnIntakeFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;

public class VerifyMDNStatusJPTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-147992")})
    @Description("CI | JP | MDN, PROCESSING_ERROR_TYPE | Verify whether the picklists are translated into the correct Japanese.")
    @Test(groups = {"ELEM-147992", "SmokeV7", "Japan"})
    public void verifyMDNStatusTranslatedToJPTest() {
        ActionTakenSnowflake.NOT_CHANGED.getLabelLocalized();
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        File file = getUniqueE2bR3PMDAForm("PMDA.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .add(new VerifyInboxHeaderFeature(getExpectedModel(inboxItemModel)))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_RECEIVED))
                .add(new NavigateToIntake_Impl(TestContext.getIntakeId()))
                .add(new ValidateMDNStatusOnIntakeFeature(MDNStatusSnowflake.MDN_RECEIVED))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_ERROR))
                .add(new NavigateToIntake_Impl(TestContext.getIntakeId()))
                .add(new ValidateMDNStatusOnIntakeFeature(MDNStatusSnowflake.MDN_ERROR))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }

    private InboxComponentModel getExpectedModel(InboxComponentModel inbox) {
        return InboxComponentModel.builder()
                .mdnStatus(MDNStatusSnowflake.PENDING_MDN.getLabelLocalized())
                .build()
                .editOf(inbox);
    }
}
