package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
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

import static data.enums.caseintake.SDGridToggle.PROTECTED;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyEmailGlobalSDButtonsTest extends CIBaseWebTest {
    private SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-27791"), @TmsLink("ELEM-27938"), @TmsLink("ELEM-27721")})
    @Description("Inbox status New/Accepted/Invalid -> Protected toggle is not available for switching" +
            "Redact button is displayed and disabled, Affiliate Complete not displayed")
    @Test
    public void verifyEmailGlobalSDButtonsTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        InboxComponentModel newInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new VerifySDGridInputsEnabledFeature(inbox, sdDto, getDisabledInputs(), false))
                .add(new VerifyAffiliateCompleteBtnExistFeature(inbox, false))
                .add(new VerifyRedactBtnEnabledFeature(inbox, getSDNotSupportedRedaction(), false))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new MarkRecordAsAcceptedFeature(inbox))
                .add(new VerifyAffiliateCompleteBtnExistFeature(inbox, false))
                .add(new VerifyRedactBtnEnabledFeature(inbox, getSDNotSupportedRedaction(), false))
                .add(new VerifySDGridInputsEnabledFeature(inbox, sdDto, getDisabledInputs(), false))
                .add(new ChangeOwnerFromRecordFeature(newInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxAsInvalidFeature(newInbox))
                .add(new VerifyAffiliateCompleteBtnExistFeature(newInbox, false))
                .add(new VerifyRedactBtnEnabledFeature(newInbox, getSDNotSupportedRedaction(), false))
                .add(new VerifySDGridInputsEnabledFeature(newInbox, sdDto, getDisabledInputs(), false))
                .trigger();
    }

    private List<SDGridInput> getDisabledInputs() {
        return List.of(PROTECTED);
    }

    private List<SDDto> getSDNotSupportedRedaction() {
        return List.of(sdDto);
    }
}