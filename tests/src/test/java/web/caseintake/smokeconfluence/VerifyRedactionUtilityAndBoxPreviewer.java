package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.RedactFileInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyBoxPreviewerFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyRedactionUtilityAndBoxPreviewer extends CIBaseWebTest {
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-119025")})
    @Description("CI | Email Inbox | Redaction Utility | Redact PDF file")
    @Test(groups = {"ELEM-119025", "Email", "Inbox", "Regression", "Smoke", "SmokeV7", "SanityV7"})
    public void verifyRedactionUtilityAndBoxPreviewerTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifyBoxPreviewerFeature(inbox, getSDModel()))
                .add(new RedactFileInboxFeature(inbox, getSDModel()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .documentValidity("ADVERSE REACTION REPORT")
                .build()
                .editOf(getSdModelByFileName(CIOMS));
    }
}
