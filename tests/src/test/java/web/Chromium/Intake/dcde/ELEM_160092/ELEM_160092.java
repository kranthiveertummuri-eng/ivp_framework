package web.Chromium.Intake.dcde.ELEM_160092;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelNotDisplayedFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.StorageFileName.PVI_PM_ALGO_NCC_I_50_1;
import static utils.E2bFormUtil.getUniqueE2bPviWithDuplicateNumberAutoCaseForm;

public class ELEM_160092 extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;
    private E2bDto intake1;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160092() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_60_1")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160092-CASE01").getCSR_NUMBER().get(0))))
                .caseId((String.valueOf(TestData.csvMap.get("ELEM-160092-CASE01").getCSR_ID().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("60")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160092")})
    @Test(groups = {"ELEM-160092", "English", "Regression", "Formal", "Sanity", "V8"},
            description = "CI | DCDE | No Case Category - PM-2 | Verify the duplicate cases that are equal and above 60% of confidence score displays in Duplicate Case Detection panel.")
    public void ELEM_160092() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviWithDuplicateNumberAutoCaseForm(PVI_PM_ALGO_NCC_I_50_1);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new VerifyIntakeHeaderFeature(getIntake())).trigger();
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
    }

    private InboxComponentModel getIntake() {
        return InboxComponentModel.builder()
                .itemStatus(NEW_CASE_CREATED)
                .id(inboxItemModel.getId()).build();
    }
}