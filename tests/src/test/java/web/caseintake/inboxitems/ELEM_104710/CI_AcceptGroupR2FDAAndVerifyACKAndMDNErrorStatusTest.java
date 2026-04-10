package web.caseintake.inboxitems.ELEM_104710;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateCaseManuallyFromIntakeInCIOnlyModeFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class CI_AcceptGroupR2FDAAndVerifyACKAndMDNErrorStatusTest extends CIBaseWebTest {
    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-104694")})
    @Description("CI Only Mode | E2B | R2 FDA | Decoded Viewer | Case Creation ->ACK | MDN Received | Decoded ACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void caseIntakeAcceptGroupModeR2FDAACKAndMDNReceivedStatus() {
        File inputfile = getUniqueE2bR2Form();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intake))
                .add(new CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(intake, NEW_CASE_CREATED))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_RECEIVED))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
