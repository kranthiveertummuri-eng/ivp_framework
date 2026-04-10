package web.Chromium.Intake.dcde.ELEM_160890;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelNotDisplayedFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static utils.E2bFormUtil.getE2bR3FormWithUniqueInvestigationEventAndResearchStudy;

public class ELEM_160890 extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;
    InboxComponentModel inboxItemModel2;

    @TmsLinks({@TmsLink("ELEM-160890")})
    @Test(groups = {"ELEM-160890", "English", "Regression", "Formal", "Sanity", "V8"},
            description = "CI | DCDE | Verify the E2B is considered as Initial when the previous record of same safety report ID is marked as invalid due to data error & NACK is generated.")
    public void ELEM_160890() {

        String investigationEvent = "FR-REGENERON PHARMACEUTICALS, INC.-2023-" + System.currentTimeMillis();
        String researchStudy = "WNDG" + System.currentTimeMillis();
        File file = getE2bR3FormWithUniqueInvestigationEventAndResearchStudy("R3_DVR_CT_ALGO_TRY_2.xml", investigationEvent, researchStudy);
        File file2 = getE2bR3FormWithUniqueInvestigationEventAndResearchStudy("Auto_Case_Creation_Sample_CT_ALgo_R3.xml", investigationEvent, researchStudy);

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new NavigateToInbox_Impl(inboxItemModel.getId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyAcknowledgementDataFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), UserType.CI_CP_EU_GLOBAL)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new NavigateToInbox_Impl(inboxItemModel2.getId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel2, DocumentExtractionStatusCIIB.COMPLETE, UserType.CI_CP_EU_GLOBAL)).trigger();
        add(new VerifyIntakeHeaderFeature(getIntake2())).trigger();
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
    }

    private InboxComponentModel getIntake2() {
        return InboxComponentModel.builder()
                .itemStatus(NEW_CASE_CREATED)
                .id(inboxItemModel2.getId()).build();
    }
}