package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.*;
import static utils.FileUtil.getSdModelByFileName;

public class NewSourceGroupAvailabilityButtonsTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-6485"), @TmsLink("ELEM-6475"), @TmsLink("ELEM-6508")})
    @Description(" New Source Group with appropriate elements displays" +
            " after the button \"New Group\" was clicked on the component \"Source Groups\"")
    @Test
    public void newSourceGroupAvailabilityButtonsTest() {
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(CIOMS);
        SDDto sdDto2 = getSdModelByFileName(TAKEDA);
        SDDto sdDto3 = getSdModelByFileName(JPEG_SAMPLE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1, sdDto2, sdDto3))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto1.getFileName()))
                .add(new MarkSDAsInvalidFromSourceGroupFeature(inbox, sdDto2))
                .add(new AvailabilitySourceGroupButtonsFeature(inbox))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .build()
                .editOf(inbox);
    }
}