package web.Chromium.Intake.dcde.ELEM_160888;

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
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseFormWithUniquePatientInitials;

public class ELEM_160888_VerifyDCDEAlgorithmsConfidenceScoreCalculation extends NoLoginWebTest {


    private final String patientInitials = Faker.instance().name().username();
    private final String patientInitials2 = Faker.instance().name().username();
    private final String matchingCriteria1 = "Pt(Ini,DoB,Sex),Prod , <5y";
    private final String matchingCriteria2 = "Pt(Ini,DoB,Sex),evnt , Prod , <30d";
    InboxComponentModel inboxItemModelCase;
    InboxComponentModel inboxItemModelCase2;
    InboxComponentModel inboxItemModelIntake;
    InboxComponentModel inboxItemModelIntake2;
    private DuplicateSearchResultsDto caseDto1;
    private DuplicateSearchResultsDto caseDto2;

    @TmsLinks({@TmsLink("ELEM-160888")})
    @Test(groups = {"ELEM-160888", "English", "Regression", "Formal", "V8"},
            description = "CI | DCDE | PM - 2 | Patient, Product, Event, Ref | Verify the DCDE algorithm's confidence score calculation.")
    public void ELEM_160888_VerifyDCDEAlgorithmsConfidenceScoreCalculation() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviAutoCaseFormWithUniquePatientInitials(PVI_PM_ALGO_ELEM_160888_CASE_4, patientInitials);
        inboxItemModelCase = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelCase, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelCase, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();

        File file2 = getUniqueE2bPviAutoCaseFormWithUniquePatientInitials(PVI_PM_ALGO_ELEM_160888_INTAKE_4, patientInitials);
        inboxItemModelIntake = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelIntake, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelIntake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();

        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEViewAllDisplayedFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        caseDto1 = DuplicateSearchResultsDto.builder()
                .caseNumber(TestContext.getCaseNumber())
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("70")
                .matchingCriteria(matchingCriteria1)
                .build();
        add(new VerifyResultsOnDuplicateSearchGridFeature(caseDto1)).trigger();

        File file3 = getUniqueE2bPviAutoCaseFormWithUniquePatientInitials(PVI_PM_ALGO_ELEM_160888_CASE_5, patientInitials2);
        inboxItemModelCase2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file3);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelCase2, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelCase2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();

        File file4 = getUniqueE2bPviAutoCaseFormWithUniquePatientInitials(PVI_PM_ALGO_ELEM_160888_INTAKE_5, patientInitials2);
        inboxItemModelIntake2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(file4);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelIntake2, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();

        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEViewAllDisplayedFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        caseDto2 = DuplicateSearchResultsDto.builder()
                .caseNumber(TestContext.getCaseNumber())
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("80")
                .matchingCriteria(matchingCriteria2)
                .build();
        add(new VerifyResultsOnDuplicateSearchGridFeature(caseDto2)).trigger();
    }
}