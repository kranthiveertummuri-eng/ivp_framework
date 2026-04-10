package domain.web.featuresimpl.whole_test.beryllium.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TestContext;

public class CI_ELEM_124543_E2B_R3_Impl implements Feature {
    private final IInboxItemRecordPage inboxItemRecordPage = CaseIntakePageFactory.getWrappedInboxItemRecord();
    private final String inboxId;
    private final String studyName;
    private final String studyArmName;
    private final String studyProductName;
    private final String studyProductIdentifier;
    private final String suspectProductNameAsReported;
    private final String suspectProductName;
    private final String suspectProductIdentifier;
    private final String suspectProductIndicationAsReported;
    private final String suspectProductDosageStartDate;
    private final String suspectProductDosageEndDate;

    public CI_ELEM_124543_E2B_R3_Impl(String inboxId, String studyName, String studyArmName,
                                      String studyProductName, String studyProductIdentifier,
                                      String suspectProductNameAsReported,
                                      String suspectProductName, String suspectProductIdentifier,
                                      String suspectProductIndicationAsReported,
                                      String suspectProductDosageStartDate,
                                      String suspectProductDosageEndDate) {
        this.inboxId = inboxId;
        this.studyName = studyName;
        this.studyArmName = studyArmName;
        this.studyProductName = studyProductName;
        this.studyProductIdentifier = studyProductIdentifier;
        this.suspectProductNameAsReported = suspectProductNameAsReported;
        this.suspectProductName = suspectProductName;
        this.suspectProductIndicationAsReported = suspectProductIndicationAsReported;
        this.suspectProductIdentifier = suspectProductIdentifier;
        this.suspectProductDosageStartDate = suspectProductDosageStartDate;
        this.suspectProductDosageEndDate = suspectProductDosageEndDate;
    }

    @Override
    public void init() {
        final String intakeId = inboxItemRecordPage
                .processE2BInboxToGetIntake(inboxId).get(0);

        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intakeId, TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToIntakeById(intakeId)
                .waitUntilLoaded();
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .verifyStudyEncoding(studyName, true)
                .verifyStudyArmsEncoding(studyArmName, true)
                .verifyEventProductAssessmentGridContainsItem(studyProductName)
                .verifyEventProductAssessmentGridContainsItem(suspectProductName)
                .verifyProductEncoding(studyProductName, true)
                .verifyProductIdentifierInProductsGrid(studyProductName, studyProductIdentifier)
                .verifyProductEncoding(suspectProductNameAsReported, true)
                .verifyProductIdentifierInProductsGrid(suspectProductNameAsReported, suspectProductIdentifier)
                .clickOnProductInGrid(suspectProductNameAsReported)
                .verifyProductName(suspectProductName)
                .verifyThatProductIndicationGridContainsItem(suspectProductIndicationAsReported)
                .verifyThatDosageInformationGridContainsItem(suspectProductDosageStartDate)
                .verifyThatDosageInformationGridContainsItem(suspectProductDosageEndDate);
    }

}
