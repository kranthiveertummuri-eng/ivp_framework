package web.caseintake.inboxitems.ELEM_11277;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.Messages;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.Messages.MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.GROUP2;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyProtectedDocNotPresentInSourceGroupTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-27851"))
    @Description("Inbox status \"In progress\" -> Inbox owner = Current user -> SD with \"Add to All Groups\" toggle = FALSE" +
            " -> SD with \"Protected\" toggle = TRUE -> Document is NOT included to any Source Group\n")
    @Test
    public void verifyProtectedDocNotPresentInSourceGroupTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        SDDto sdDto2 = getSdModelByFileName(DUMMY_CIOMS1);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1, sdDto2))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddToAllGroupsFeature(inbox, sdDto1, MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS))
                .add(new AddToAllGroupsFeature(inbox, sdDto1, Messages.MESSAGE_SWITCH_OFF_ADD_TO_ALL_GROUPS))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP1, sdDto1.getFileName()))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP2, sdDto1.getFileName()))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .build()
                .editOf(inbox);
    }
}