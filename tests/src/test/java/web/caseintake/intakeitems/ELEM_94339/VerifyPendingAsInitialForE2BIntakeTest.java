package web.caseintake.intakeitems.ELEM_94339;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateCaseManuallyFromIntakeInCIOnlyModeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeStatusIconFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyPendingAsInitialForE2BIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-103547")})
    @Description("Intake Only Mode || Pending As Initial Status || E2B Intake")
    @Test(groups = {"Formal", "Regression", "CIOnlyMode"})
    public void verifyPendingAsInitialForE2BIntakeTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);

        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(inboxItemModel))
                .add(new VerifyIntakeStatusIconFeature(intake, PENDING_AS_INITIAL))
                .add(new CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(intake, ItemStatus.NEW_CASE_CREATED))
                .add(new VerifyIntakeStatusIconFeature(intake, NEW_CASE_CREATED))
                .triggerWithoutLogin();

    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
