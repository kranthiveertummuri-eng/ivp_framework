package web.caseintake.inboxitems.ELEM_104710;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class InvalidInboxPVIAndVerifyNACKAndMDNErrorStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-101917")})
    @Description("E2B | PVI | Decoded Viewer | Intake invalid -> NACK | MDN Error | Decoded NACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void invalidInboxPVIAndVerifyNACKAndMDNErrorStatus() {
        inboxItemModel = InboxItemsHelper.InboxItem.createAs2PviInboxItem();
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new MarkInboxAsInvalidFeature(inboxItemModel))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName()))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_ERROR))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
