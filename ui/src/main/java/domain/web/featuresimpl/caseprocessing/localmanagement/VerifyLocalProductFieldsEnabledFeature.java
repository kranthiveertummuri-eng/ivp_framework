package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.dto.LocalProductFieldsBooleanDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalProductFieldsEnabledFeature implements Feature {
    private final String productNameAsReported;
    private final LocalProductFieldsBooleanDto localNarrativeAndCaseCommentsComponentModel;

    public VerifyLocalProductFieldsEnabledFeature(String productNameAsReported, LocalProductFieldsBooleanDto localProductFieldsBooleanDto) {
        this.productNameAsReported = productNameAsReported;
        this.localNarrativeAndCaseCommentsComponentModel = localProductFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickEditOnLocalProductGridLink(productNameAsReported)
                .verifyIfFieldsAreEnabled(localNarrativeAndCaseCommentsComponentModel)
                .clickCancelButton();
    }
}
