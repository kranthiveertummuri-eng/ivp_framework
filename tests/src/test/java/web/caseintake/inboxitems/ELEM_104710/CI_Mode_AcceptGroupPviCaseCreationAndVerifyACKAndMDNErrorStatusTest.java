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
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class CI_Mode_AcceptGroupPviCaseCreationAndVerifyACKAndMDNErrorStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-101913")})
    @Description("E2B | PVI | Decoded Viewer | Case Creation ->ACK | MDN Error | Decoded ACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void acceptGroupPviCaseCreationAndVerifyACKAndMDNErrorStatus() {
        File file = getUniqueE2bPviForm();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intake))
                .add(new CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(intake, NEW_CASE_CREATED))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_ERROR))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
