package web.caseintake.inboxitems.ELEM_11277;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.SDGridInput;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.Messages.MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SDGridToggle.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.GROUP2;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;
import static utils.FileUtil.getSdModelByFileName;

public class AddToAllGroupsAndAcceptAllTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-28458"), @TmsLink("ELEM-27724"), @TmsLink("ELEM-27947")})
    @Description("Inbox page layout -> SDs grid has SD with Turned ON Add to All Groups switcher button -> All Source Groups" +
            "are accepted successfully and Inbox record Status = Accepted")
    @Test
    public void addToAllGroupsAndAcceptAllTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        SDDto sdDto2 = getSdModelByFileName(DUMMY_CIOMS1);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1, sdDto2))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto1.getFileName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddToAllGroupsFeature(inbox, sdDto2, MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS))
                .add(new UngroupSDFeature(inbox, GROUP1, sdDto2.getFileName()))
                .add(new VerifySDGridInputsEnabledFeature(inbox, sdDto2, getInputs(), true))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(sdDto1.getFileName()), true))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP2, List.of(sdDto2.getFileName()), true))
                .add(new AcceptAllGroupsAndOpenIntakeFeature(inbox))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .build()
                .editOf(inbox);
    }

    private List<SDGridInput> getInputs() {
        return List.of(ADD_TO_ALL_GROUPS);
    }
}