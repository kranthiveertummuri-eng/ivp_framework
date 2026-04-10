package web.Technetium.CI.E2B.V_8_1;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2FormWithSpecialCharacters;
import static utils.E2bFormUtil.getUniqueE2bR3WithSpecialCharacters;

public class ELEM_167006_CI_E2B_R2_R3_VerifySystemHandleSpecialCharacters extends NoLoginWebTest {

    private InboxComponentModel inboxR3WithMixedChar, inboxWithSpace, inboxWithBackSlash, inboxWithSlash, inboxWithGreaterThan, inboxWithSmallerThan, inboxWithColon, inboxR2WithMixedChar;

    @TmsLinks({@TmsLink("ELEM-167006")})
    @Description("E2B R3 - Verify the Product Substance and Name Part Fields should displayed on UI and Viewer")
    @Test(groups = {"ELEM-167006", "Formal", "V8", "Sanity"})
    public void ELEM_167006_CI_E2B_R2_R3_VerifySystemHandleSpecialCharacters() {

        File r3WithMixedChar = getUniqueE2bR3WithSpecialCharacters("!@#$%^()_+><:':{}';,./=-';:||/");
        inboxR3WithMixedChar = InboxItemsHelper.InboxItemCompute.createE2BInbox(r3WithMixedChar);
        File r3WithSpace = getUniqueE2bR3WithSpecialCharacters(" h   ");
        inboxWithSpace = InboxItemsHelper.InboxItemCompute.createE2BInbox(r3WithSpace);
        File r2WithBackSlash = getUniqueE2bR2FormWithSpecialCharacters("\\");
        inboxWithBackSlash= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithBackSlash);
        File r2WithSlash = getUniqueE2bR2FormWithSpecialCharacters("/");
        inboxWithSlash= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithSlash);
        File r2WithGreaterThan = getUniqueE2bR2FormWithSpecialCharacters(">>");
        inboxWithGreaterThan= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithGreaterThan);
        File r2WithSmallerThan = getUniqueE2bR2FormWithSpecialCharacters("<<");
        inboxWithSmallerThan= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithSmallerThan);
        File r2WithColon = getUniqueE2bR2FormWithSpecialCharacters("::");
        inboxWithColon= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithColon);
        File r2WithMixedChar = getUniqueE2bR2FormWithSpecialCharacters("!@#$%^()_+><:':{}';,./=-';:||/");
        inboxR2WithMixedChar= InboxItemsHelper.InboxItemCompute.createE2BInbox(r2WithMixedChar);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxR3WithMixedChar, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithSpace, getSDModel())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithBackSlash, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithSlash, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithGreaterThan, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithSmallerThan, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxWithColon, getSDModel())).trigger();
        add(new WaitUntilInboxProcessedFeature(inboxR2WithMixedChar, getSDModel())).trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
