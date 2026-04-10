package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.GROUP2;

public class AcceptTwoGroupsTests extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-6672")})
    @Description("Two (2) Source Groups was accepted by user via clicking on the \"Accept All Groups\" button")
    @Test(groups = {"Smoke"})
    public void acceptTwoSourceGroupsTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel1()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel2()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getSDModel1().getFileName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP2, getSDModel2().getFileName()))
                .add(new AcceptAllGroupsAndOpenIntakeFeature(inbox))
                .trigger();
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_CIOMS.getName())
                .build();
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_CIOMS1.getName())
                .build();
    }
}
