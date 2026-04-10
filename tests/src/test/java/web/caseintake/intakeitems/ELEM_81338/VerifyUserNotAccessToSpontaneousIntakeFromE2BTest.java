package web.caseintake.intakeitems.ELEM_81338;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.R2_SPONTANEOUS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyUserNotAccessToSpontaneousIntakeFromE2BTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-82213")})
    @Description("Intake -> Intake is created from an Inbox for a spontaneous case -> User doesn't have access to the " +
            "current PG -> User is not able to open Intake record")
    @Test
    public void verifyUserNotAccessToSpontaneousIntakeFromE2BTest() {
        File file = getUniqueE2bR2Form(R2_SPONTANEOUS);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger();

        InboxComponentModel updatedModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        add(new VerifyAccessToIntakeRecord(updatedModel, false))
                .triggerWithoutLogin();

    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
