package web.caseintake.inboxitems.ELEM_104710;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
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
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class CI_AcceptAllGroupsR3EMAAndVerifyACKAndMDNErrorStatusTest extends CIBaseWebTest {
    private ItemStatus status;
    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-104693")})
    @Description("CI Only Mode | E2B | R3 EMA | Decoded Viewer | Case Creation ->ACK | MDN Received | Decoded ACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void caseIntakeAcceptR3EMAInvalidInboxACKAndMDNErrorStatusTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        status = NEW_CASE_CREATED;
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intakeModel))
                .add(new CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(intakeModel, status))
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
