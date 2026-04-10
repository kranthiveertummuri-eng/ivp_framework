package domain.web.featuresimpl.caseintake.case_narrative;

import data.enums.CICP;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ReplaceNarrativeAndVerifyIfItContainsPhrase implements Feature {
    private final String caseNarrative;
    private final String template;
    private final String narrativePhrase;
    private CICP caseOrIntake = CICP.CP;
    private boolean shouldBePresent = true;

    public ReplaceNarrativeAndVerifyIfItContainsPhrase(String caseNarrative, String template, String narrativePhrase) {
        this.caseNarrative = caseNarrative;
        this.template = template;
        this.narrativePhrase = narrativePhrase;

    }

    public ReplaceNarrativeAndVerifyIfItContainsPhrase(String caseNarrative, String template, String narrativePhrase, CICP caseOrIntake, boolean shouldBePresent) {
        this.caseNarrative = caseNarrative;
        this.template = template;
        this.narrativePhrase = narrativePhrase;
        this.caseOrIntake = caseOrIntake;
        this.shouldBePresent = shouldBePresent;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (caseOrIntake.equals(CICP.CI)) {
            UnifiedPageFactory.getCaseDetailsPage()
                    .clickNewNarrative();
        } else {
            UnifiedPageFactory.getCaseDetailsPage()
                    .clickNarrativeEditIcon(caseNarrative);
        }
        UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit()
                .clickReplaceButton()
                .selectTemplates(template)
                .clickSelect()
                .clickYesButtonOnOverwriteConfirmationDialog()
                .verifyPhrasePresenceInCaseNarrativeTextarea(narrativePhrase, shouldBePresent)
                .clickOnCloseThisWindowButton();
    }
}
