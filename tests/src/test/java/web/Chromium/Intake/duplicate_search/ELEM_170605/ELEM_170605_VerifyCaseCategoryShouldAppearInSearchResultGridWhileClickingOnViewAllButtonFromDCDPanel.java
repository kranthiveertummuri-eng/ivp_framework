package web.Chromium.Intake.duplicate_search.ELEM_170605;

import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyDuplicateSearchResultGridHaveColumns;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.StorageFileName.PVI_CT_ELEM_159640_INTAKE_1;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseFormWithUniqueStudyIdAndPatientId;

public class ELEM_170605_VerifyCaseCategoryShouldAppearInSearchResultGridWhileClickingOnViewAllButtonFromDCDPanel extends NoLoginWebTest {

    private final String studyId = "IVP" + System.currentTimeMillis();
    private final String patientId = "PAT" + System.currentTimeMillis();
    private final IIntakeItemScreen intakeScreenPage = CaseIntakePageFactory.getIntakeScreenPage();
    InboxComponentModel inboxItemModelCase;
    InboxComponentModel inboxItemModelIntake;
    List<String> gridColumnsDisplayed = List.of(DuplicateSearchResultColumns.CASE_CATEGORY.getValue());

    @TmsLinks({@TmsLink("ELEM-170605")})
    @Description("Full IVP - True | Duplicate Search | DCDE | Verify Case Category should appear in search result grid while clicking on View All button from Duplicate Case Detection panel")
    @Test(groups = {"ELEM-170605", "Formal", "Regression", "Sanity", "V9", "Chromium", "English"})
    public void ELEM_170605_VerifyCaseCategoryShouldAppearInSearchResultGridWhileClickingOnViewAllButtonFromDCDPanel() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviAutoCaseFormWithUniqueStudyIdAndPatientId(PVI_CT_ELEM_159640_INTAKE_1, studyId, patientId);
        inboxItemModelCase = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelCase, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelCase, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        String caseNumber = intakeScreenPage.getCase();

        File file2 = getUniqueE2bPviAutoCaseFormWithUniqueStudyIdAndPatientId(PVI_CT_ELEM_159640_INTAKE_1, studyId, patientId);
        inboxItemModelIntake = InboxItemsHelper.InboxItemCompute.createE2BInbox(file2);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelIntake, DocumentExtractionStatusCIIB.COMPLETE, UserType.US_SUPERVISOR_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelIntake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();

        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();

        add(new VerifyDuplicateSearchResultGridHaveColumns(gridColumnsDisplayed)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(
                DuplicateSearchResultsDto.builder()
                        .caseNumber(caseNumber)
                        .caseCategory(CLINICAL_TRIAL)
                        .build())).trigger();
        add(new VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature(LOCAL_RECEIPT_DATE, CASE_CATEGORY)).trigger();
    }
}