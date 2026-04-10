package web.caseintake.intakeitems.ELEM_59054;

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

public class VerifyIntakeVisibilityTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-60845")})
    @Description("Verify that Safety User is moved to the Intake item tab and user is able view the intake item")
    @Test (groups = {"ELEM-60845", "SanityV7", "Intake", "Access"})
    public void verifyIntakeVisibilityTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);

        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto.getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifyAccessToIntakeFeature(inbox, true))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }
}


