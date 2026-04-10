package domain.web.featuresimpl.caseprocessing;

import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

public class CaseMergeOfScheduledCaseComparisonFromCCPageFeature extends CaseItemRecordBasePage implements Feature {
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseComparisonPage()
                .selectRelationshipWithoutExpandingSections(RelationshipStatus.PROCEED_TO_MERGE.getStatus())
                .clickOnSaveButton()
                .selectJustification(Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED.getValue())
                .clickOkButton();
        CaseIntakePageFactory.getCaseMerge()
                .clickOnCreateFollowUpAndAcceptPopUp();
    }

}
