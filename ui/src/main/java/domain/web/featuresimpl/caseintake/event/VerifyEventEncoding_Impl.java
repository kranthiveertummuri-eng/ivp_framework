package domain.web.featuresimpl.caseintake.event;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyEventEncoding_Impl implements Feature {
    private final String eventAsReported;
    private final boolean shouldBeEncoded;

    public VerifyEventEncoding_Impl(String eventAsReported, boolean shouldProductBeEncoded) {
        this.eventAsReported = eventAsReported;
        this.shouldBeEncoded = shouldProductBeEncoded;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyEventEncoding(eventAsReported, shouldBeEncoded);
    }
}
