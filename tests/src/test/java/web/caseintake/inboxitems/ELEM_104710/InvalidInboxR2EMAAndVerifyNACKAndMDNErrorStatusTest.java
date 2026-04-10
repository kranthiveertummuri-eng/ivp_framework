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

import static helpers.EnvironmentHelper.ENV;

public class InvalidInboxR2EMAAndVerifyNACKAndMDNErrorStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-100916")})
    @Description("E2B | R2 EMA | Decoded Viewer | Intake invalid -> NACK | MDN Error | Decoded NACK report is opened in a new SF tab")
    @Test(enabled = false)
    public void invalidInboxR2EMAAndVerifyNACKAndMDNErrorStatus() {
        AppUser user;
        inboxItemModel = InboxItemsHelper.InboxItem.createAs2R2EMAInboxItem();
        if (ENV.getEnv().equalsIgnoreCase("DIT1") || ENV.getEnv().equalsIgnoreCase("DEV2") || ENV.getEnv().equalsIgnoreCase("SIT6")) {
            user = AppUser.CASE_INTAKE_EU_USER1;
        } else {
            user = AppUser.US_GLOBAL_INTAKE_USER_1;
        }
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, user.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new MarkInboxAsInvalidFeature(inboxItemModel))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName()))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_ERROR))
                .trigger(user);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
