package web.caseintake.inboxitems;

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
import static data.enums.caseintake.SDGridToggle.PROTECTED;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class InboxInProgressClickAddToAllGroups extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-27842"), @TmsLink("ELEM-28330")})
    @Description("Inbox status In progress -> Inbox owner = Current user -> SD with" +
            "Add to All Groups toggle = TRUE -> Protected toggle is not available for switching")
    @Test
    public void addToAllGroupsTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddToAllGroupsFeature(inbox, sdDto, MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS))
                .add(new VerifySDGridInputsEnabledFeature(inbox, sdDto, getInputs(), false))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .build()
                .editOf(inbox);
    }

    private List<SDGridInput> getInputs() {
        return List.of(PROTECTED);
    }
}