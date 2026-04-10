package domain.web.featuresimpl.whole_test.beryllium.auto_narrative;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import utils.TestContext;

public class ELEM128008_Impl implements Feature {
    private final String template;
    private final String caseNarrativeInitial;
    private final String caseNarrative;

    public ELEM128008_Impl(String template, String caseNarrativeInitial, String caseNarrative) {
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
                .clickAppendButton()
                .selectTemplates(template)
                .clickSelect()
                .verifyCaseNarrativeExactValue(caseNarrativeInitial + caseNarrative);
    }

}
