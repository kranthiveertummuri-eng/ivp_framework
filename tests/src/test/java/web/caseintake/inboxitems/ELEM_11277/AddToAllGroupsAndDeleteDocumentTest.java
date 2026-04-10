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
import static utils.FileUtil.getSdModelByFileName;

public class AddToAllGroupsAndDeleteDocumentTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-28293"), @TmsLink("ELEM-28318"), @TmsLink("ELEM-28322")})
    @Description("Inbox page layout -> The SD with turned on Add to All Groups switcher is added to the newly created Source Group.")
    @Test
    public void addToAllGroupsAndDeleteDocumentFromSGTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AddToAllGroupsFeature(inbox, sdDto, MESSAGE_SWITCH_ON_ADD_TO_ALL_GROUPS))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(sdDto.getFileName()), true))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP2, List.of(sdDto.getFileName()), true))
                .add(new UngroupSDFeature(inbox, GROUP1, sdDto.getFileName()))
                .add(new VerifySDGridInputsEnabledFeature(inbox, sdDto, getInputs(), true))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP2, List.of(sdDto.getFileName()), true))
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