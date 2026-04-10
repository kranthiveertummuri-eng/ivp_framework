package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.dto.LocalNarrativeAndCaseCommentsFieldsBooleanDto;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalCaseNarrativeFieldsEnabledFeature implements Feature {

    private final LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsComponentModel;

    public VerifyLocalCaseNarrativeFieldsEnabledFeature(LocalNarrativeAndCaseCommentsFieldsBooleanDto localNarrativeAndCaseCommentsComponentModel) {
        this.localNarrativeAndCaseCommentsComponentModel = localNarrativeAndCaseCommentsComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickOnEditNarrativeCaseCommentsGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyIfFieldsAreEnabled(localNarrativeAndCaseCommentsComponentModel)
                .clickCancelButton();
    }
}
