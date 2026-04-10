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

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class InvalidInboxR2FDAAndVerifyNACKAndMDNErrorStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-100898")})
    @Description("E2B | R2 FDA | Decoded Viewer | Inbox invalid -> NACK | MDN Error | Decoded NACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void anvalidInboxR2FDAAndVerifyNACKAndMDNErrorStatus() {
        File inputfile = getUniqueE2bR2Form();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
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
