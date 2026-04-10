package domain.web.featuresimpl.caseintake.case_narrative;

import data.constans.UIStrings;
import data.models.caseintake.NarrativeCaseCommentsModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.INarrativeOverlay;

import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class EditNarrativeAndCaseComment implements Feature {
    private NarrativeCaseCommentsModel narrativeCaseCommentsModel;

    public EditNarrativeAndCaseComment(NarrativeCaseCommentsModel narrativeCaseCommentsModel) {
        this.narrativeCaseCommentsModel = narrativeCaseCommentsModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        INarrativeCaseCommentsFullViewEdit narrativeOverlay = UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNarrativeEditIcon(UIStrings.CLICK_TO_VIEW);
        waitForHTML();
        narrativeOverlay.enterCaseNarrativeEn(narrativeCaseCommentsModel.getCaseNarrative())
                .enterNarrativeSupplementEn(narrativeCaseCommentsModel.getNarrativeSupplement())
                .enterReporterCommentsEn(narrativeCaseCommentsModel.getReporterComment())
                .clickSave();
        waitForHTML();


    }
}
