package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static helpers.EnvironmentHelper.ENV;
import static utils.E2bFormUtil.getUniqueE2bR3Form;

public class CreateNewCaseFromAs2R3InboxTest extends CIBaseWebTest {

    @TmsLink("10")
    @Description("R3 file processing")
    @Test(enabled = false)
    public void createAs2R3InboxTest() {
        AppUser user;
        UserType userType;
        if (ENV.getEnv().equalsIgnoreCase("DIT1") || ENV.getEnv().equalsIgnoreCase("DEV2") || ENV.getEnv().equalsIgnoreCase("SIT6")) {
            user = AppUser.CASE_INTAKE_EU_USER1;
            userType = UserType.EU_STANDARD_USER;
        } else {
            user = AppUser.US_GLOBAL_INTAKE_USER_1;
            userType = UserType.STANDARD_USER;
        }
        File file = getUniqueE2bR3Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, user.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger(user);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, userType);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, user.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
