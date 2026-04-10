package domain.web.featuresimpl.globalheader;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;

@Log
public class VerifyOwnerFeature implements Feature {
    private final String expectedOwner;

    public VerifyOwnerFeature(String expectedOwner) {
        this.expectedOwner = expectedOwner;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getRecordPageHeader()
                .verifyOwner(expectedOwner);
    }

}