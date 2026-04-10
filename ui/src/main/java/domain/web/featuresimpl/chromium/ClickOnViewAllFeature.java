package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOnViewAllFeature implements Feature {

    private final String sectionName;

    public ClickOnViewAllFeature(String sectionName) {
        this.sectionName = sectionName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnViewAll(sectionName);
    }
}