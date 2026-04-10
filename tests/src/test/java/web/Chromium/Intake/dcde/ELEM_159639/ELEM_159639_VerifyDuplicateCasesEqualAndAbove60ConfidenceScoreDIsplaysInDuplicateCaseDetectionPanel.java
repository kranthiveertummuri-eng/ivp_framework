package web.Chromium.Intake.dcde.ELEM_159639;

import com.github.javafaker.Faker;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDCDEViewAllDisplayedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseFormWithUniqueReporter;

public class ELEM_159639_VerifyDuplicateCasesEqualAndAbove60ConfidenceScoreDIsplaysInDuplicateCaseDetectionPanel extends NoLoginWebTest {


    private final String reporterFirstName = Faker.instance().name().firstName();
    private final String reporterLastName = Faker.instance().name().lastName();
    private final String matchingCriteria1 = "Ref,Rep, Rep(last) , Cntry , Prod , <30d";
    private final String matchingCriteria2 = "Ref,evnt , <30d";
    InboxComponentModel inboxItemModelCase;
    InboxComponentModel inboxItemModelCase2;
    InboxComponentModel inboxItemModelIntake;
    InboxComponentModel inboxItemModelIntake2;
    private DuplicateSearchResultsDto caseDto1;
    private DuplicateSearchResultsDto caseDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159639_VerifyDuplicateCasesEqualAndAbove60ConfidenceScoreDIsplaysInDuplicateCaseDetectionPanel() {
        caseDto1 = DuplicateSearchResultsDto.builder()
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("90")
                .matchingCriteria(matchingCriteria1)
                .build();

        caseDto2 = DuplicateSearchResultsDto.builder()
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("70")
                .matchingCriteria(matchingCriteria2)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159639")})
    @Test(groups = {"ELEM-159639", "English", "Regression", "Formal", "V8"},
            description = "CI | DCDE | PM-2 | Verify the duplicate cases that are equal and above 60% of confidence score displays in Duplicate Case Detection panel.")
    public void ELEM_159639_VerifyDuplicateCasesEqualAndAbove60ConfidenceScoreDIsplaysInDuplicateCaseDetectionPanel() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviAutoCaseFormWithUniqueReporter(PVI_PM_ALGO_ELEM_159639_C_90, reporterFirstName, reporterLastName);
        inboxItemModelCase = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelCase, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelCase, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        caseDto1.setCaseNumber(TestContext.getCaseNumber());

        File file2 = getUniqueE2bPviAutoCaseFormWithUniqueReporter(PVI_PM_ALGO_ELEM_159639_I_90, reporterFirstName, reporterLastName);
        inboxItemModelIntake = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelIntake, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelIntake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();

        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEViewAllDisplayedFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(caseDto1)).trigger();

        File file3 = getUniqueE2bPviAutoCaseForm(PVI_PM_ALGO_TEST_C_70_2);
        inboxItemModelCase2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file3);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelCase2, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelCase2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        caseDto2.setCaseNumber(TestContext.getCaseNumber());

        File file4 = getUniqueE2bPviAutoCaseForm(PVI_PM_ALGO_TEST_I_70_2);
        inboxItemModelIntake2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file4);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelIntake2, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();

        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEViewAllDisplayedFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(caseDto2)).trigger();
    }
}