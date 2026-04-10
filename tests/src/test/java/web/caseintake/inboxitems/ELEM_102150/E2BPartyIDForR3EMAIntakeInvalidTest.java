package web.caseintake.inboxitems.ELEM_102150;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import helpers.EnvironmentHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class E2BPartyIDForR3EMAIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111128")})
    @Description("E2B Party ID | R3 EMA | Intake Invalid")
    @Test(groups = {"Formal", "NACK", "Inbox"})
    public void e2BPartyIDForR3EMAIntakeInvalidTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, SourceGroup.GROUP1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new VerifyAcknowledgementDataFeature(
                        inboxItemModel,
                        ACKStatus.NEGATIVE_ACK.getName(),
                        "R3 EMA", expectedData(),
                        UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("receiver.device.id.extension", EnvironmentHelper.ENV.getR3EMANewSender());
        expectedData.put("sender.device.id.extension", EnvironmentHelper.ENV.getR3EMANewReceiver());
        expectedData.put("mCCIIN000002UV01.receiver.device.id.extension", EnvironmentHelper.ENV.getR3EMANewSender());
        expectedData.put("mCCIIN000002UV01.sender.device.id.extension",  EnvironmentHelper.ENV.getR3EMANewReceiver());
        return expectedData;
    }
}
