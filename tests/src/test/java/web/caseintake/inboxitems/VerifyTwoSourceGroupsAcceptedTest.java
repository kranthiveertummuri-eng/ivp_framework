package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyTwoSourceGroupsAcceptedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-6692"), @TmsLink("ELEM-6688")})
    @Description("The warning message displays after button Accept All clicked in case one of the created Source Groups doesn't contain any file")
    @Test
    public void verifyTwoSourceGroupsAcceptedTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto.getFileName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyAcceptAllWarningFeature(inbox))
                .trigger();
    }
}