package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalCaseNarrativeFieldsFeature implements Feature {

    private final LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel;

    public VerifyLocalCaseNarrativeFieldsFeature(LocalNarrativeAndCaseCommentsComponentModel localNarrativeAndCaseCommentsComponentModel) {
        this.localNarrativeAndCaseCommentsComponentModel = localNarrativeAndCaseCommentsComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickNarrativeCaseCommentsGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyAllFields(localNarrativeAndCaseCommentsComponentModel);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
