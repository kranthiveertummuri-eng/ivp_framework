package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class ELEM131960_Impl implements Feature {

    @Override
    public void init() {}

    @Override
    public void execute() {


        new IntakeRecordBaseFeature().openIntakeItemPage();
     /*   CaseIntakePageFactory.getIntakeCreationPage()
                .selectCaseCategory(LocalizationUtils.translate(UIStrings.CLINICAL_TRIAL))
                .clickOnsave();

        // verifying LRD, CRD missing mandate error
        CaseIntakePageFactory.getIntakeCreationPage()
                .verifyErrorMessageForInitialFollowUpSection(LocalizationUtils.translate(UIStrings.THE_CENTRAL_RECEIPT_DATE_IS_MANDATORY),
                        LocalizationUtils.translate(UIStrings.THE_Local_RECEIPT_DATE_IS_MANDATORY)).closethreeLinesButtonPopUp();
*/        CaseIntakePageFactory.getIntakeCreationPage()
                .enterLocalReceiptDate("2024-01-30").enterCentralReceiptDate("2024-01-20")
                .saveIntakeItemPage();

        // verifying LRD, CRD DVC message
      UnifiedPageFactory.getCaseDetailsPage().expandInitialFollowUpGrid()
                .clickInitialFollowUpEditIcon(LocalizationUtils.translate("Click to View"));
        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(LocalizationUtils.translate("Local Receipt Date"), "warnings",
                LocalizationUtils.translate(UIStrings.CENTRAL_RECEIPT_DATE_IS_BEFORE_THE_LOCAL_RECEIPT_DATE));

        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(LocalizationUtils.translate("Central Receipt Date"), "warnings",
                LocalizationUtils.translate(UIStrings.CENTRAL_RECEIPT_DATE_IS_BEFORE_THE_LOCAL_RECEIPT_DATE));
        UnifiedPageFactory.getCaseProcessingComponents().clickOnSaveButtonOverlay();

        // verifying event diagnosis / symptom DVC message
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReported("test")
                .searchDiagnosisSymptom(LocalizationUtils.translate("Symptom"))
                .clickOnSaveButton().clickEventEditIcon("test");

        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(LocalizationUtils.translate("Diagnosis / Symptom"), "warnings",
                LocalizationUtils.translate(UIStrings.EVENT_IS_MARKED_AS_A_SYMPTOM_BUT_NO_DIAGNOSIS_IS_LINKED));

    }
}
