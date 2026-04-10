package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupAndOpenIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyBoxPreviewerFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.E2B_R2;
import static utils.FileUtil.getSdModelByFileName;

public class InboxCreationAndUploadDoc extends CIBaseWebTest {

    SDDto sdDto;

    @TmsLink("12")
    @Description("Inbox creation and XML uploading")
    @Test
    public void inboxCreationAndUploadXMLTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxTakedaItem();
        sdDto = getSdModelByFileName(E2B_R2);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inbox, List.of(FileUtil.getE2BFileByName(E2B_R2))))
                .add(new VerifyBoxPreviewerFeature(inbox, getSdModel()))
                .add(new AcceptSourceGroupAndOpenIntakeFeature(inbox, sdDto))
                .trigger();
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .documentValidity("ichicsrmessageheader")
                .build().editOf(sdDto);
    }

}
