package domain.web.featuresimpl.whole_test.beryllium.auto_narrative;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import utils.TestContext;

public class ELEM130178_Impl implements Feature {
    private final String template;
    private final String caseNarrativeInitial;
    private final String overwriteNarrativeDialogMessage = UIStrings.DO_YOU_WANT_TO_OVERWRITE_NARRATIVE;
    private final String caseNarrative;

    public ELEM130178_Impl(String template, String caseNarrativeInitial, String caseNarrative) {
        this.template = template;
        this.caseNarrativeInitial = caseNarrativeInitial;
        this.caseNarrative = caseNarrative;
    }

    @Override
    public void init() {
        if (TestContext.getCaseId() == null) {
            CaseProcessingPageFactory.getCaseDetailsPage()
                    .clickNewNarrative();

        } else {
            CaseProcessingPageFactory.getCaseDetailsPage()
                    .clickNarrativeEditIcon("");
        }
        UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit()
                .enterCaseNarrativeEn(caseNarrativeInitial)
                .clickSave()
                .verifyThatNarrativeAndCaseCommentGridContainsItem(caseNarrativeInitial);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNarrativeEditIconAndWaitBefore(caseNarrativeInitial)
                .verifyCaseNarrativeExactValue(caseNarrativeInitial)
                .clickReplaceButton()
                .selectTemplates(template)
                .clickSelect()
                .verifyMessageOfOverwriteConfirmationDialog(overwriteNarrativeDialogMessage)
                .clickYesButtonOnOverwriteConfirmationDialog()
                .verifyCaseNarrativeExactValue(caseNarrative)
                .clickSave()
                .verifyThatNarrativeAndCaseCommentGridContainsItem(caseNarrative)
                .clickOnNarrativeInGrid(caseNarrative)
                .verifyCaseNarrativeExactValue(caseNarrative);
    }
}
