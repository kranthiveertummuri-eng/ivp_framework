package web.caseintake.smoke.as2intake;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class CreateNewCaseFromAs2PviInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-119006")})
    @Description("CI | E2B | PVI | Create Case from PVI Inbox")
    @Test(groups = {"ELEM-119006", "E2B","Inbox","Regression","Smoke", "SmokeV7", "PVI", "SanityV7"})
    public void createNewCaseFromAs2PviInboxTest() {
        File file = getUniqueE2bPviForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
